package com.felipeburgos.perfil.auth;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.felipeburgos.perfil.comun.ReglaDeNegocioException;

@Service
public class IntentosLoginService {

    private record Registro(int fallos, Instant primerFallo, Instant bloqueadoHasta) { }

    private final Map<String, Registro> registros = new ConcurrentHashMap<>();
    private final int maxIntentos;
    private final Duration bloqueo;

    public IntentosLoginService(@Value("${app.login.max-intentos}") int maxIntentos,
                                @Value("${app.login.bloqueo-minutos}") long bloqueoMinutos) {
        this.maxIntentos = maxIntentos;
        this.bloqueo = Duration.ofMinutes(bloqueoMinutos);
    }

    /** Lanza 429 si esa IP está bloqueada. */
    public void verificar(String ip) {
        Registro r = registros.get(ip);
        Instant ahora = Instant.now();
        if (r != null && r.bloqueadoHasta() != null && ahora.isBefore(r.bloqueadoHasta())) {
            long minutos = Math.max(1, Duration.between(ahora, r.bloqueadoHasta()).toMinutes() + 1);
            throw new ReglaDeNegocioException(HttpStatus.TOO_MANY_REQUESTS, "Demasiados intentos",
                    "Demasiados intentos fallidos. Probá de nuevo en " + minutos + " minuto(s)");
        }
    }

    public void registrarFallo(String ip) {
        Instant ahora = Instant.now();
        registros.compute(ip, (clave, r) -> {
            // Sin registro previo, o la ventana anterior ya venció: empieza a contar de nuevo
            if (r == null || ahora.isAfter(r.primerFallo().plus(bloqueo))) {
                r = new Registro(0, ahora, null);
            }
            int fallos = r.fallos() + 1;
            Instant hasta = fallos >= maxIntentos ? ahora.plus(bloqueo) : null;
            return new Registro(fallos, r.primerFallo(), hasta);
        });
        limpiarSiHaceFalta(ahora);
    }

    public void registrarExito(String ip) {
        registros.remove(ip);
    }

    /** Evita que el mapa crezca sin límite: borra registros viejos cuando hay muchos. */
    private void limpiarSiHaceFalta(Instant ahora) {
        if (registros.size() > 1000) {
            registros.entrySet().removeIf(e -> {
                Registro r = e.getValue();
                boolean bloqueoVencido = r.bloqueadoHasta() == null || ahora.isAfter(r.bloqueadoHasta());
                return bloqueoVencido && ahora.isAfter(r.primerFallo().plus(bloqueo));
            });
        }
    }
}