package com.prueba.broken.tarea1microkernelmundial.service.impl;

import com.prueba.broken.tarea1microkernelmundial.service.MundialPlugin;
import java.util.*;
public class MatchService implements MundialPlugin {
    private final List<String> partidos = new ArrayList<>();

    @Override
    public String getName() {
        return "MatchService";
    }

    @Override
    public void start() {
        System.out.println("MatchService iniciado...");
        cargarPartidos();
    }

    @Override
    public void stop() {
        System.out.println("MatchService detenido...");
        partidos.clear();
    }

    private void cargarPartidos() {
        partidos.add("Argentina vs Brasil");
        partidos.add("España vs Francia");
        partidos.add("Inglaterra vs Alemania");
    }

    public void mostrarPartidos() {
        System.out.println("📅 Partidos disponibles:");
        partidos.forEach(System.out::println);
    }

    public String obtenerResultado(String partido) {
        return switch (partido) {
            case "Argentina vs Brasil" -> "Argentina 2 - 1 Brasil";
            case "España vs Francia" -> "Francia 1 - 0 España";
            case "Inglaterra vs Alemania" -> "Empate 2 - 2";
            default -> "Partido no encontrado";
        };
    }
    public boolean existePartido(String partido) {
        return partidos.contains(partido);
    }
}
