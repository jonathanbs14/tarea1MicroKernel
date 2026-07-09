package com.prueba.broken.tarea1microkernelmundial.service.impl;

import com.prueba.broken.tarea1microkernelmundial.service.MundialPlugin;
import java.util.*;
public class BettingService implements MundialPlugin {
    private Map<String, Double> apuestas = new HashMap<>();

    @Override
    public String getName() {
        return "BettingService";
    }

    @Override
    public void start() {
        System.out.println("BettingService iniciado...");
    }

    @Override
    public void stop() {
        System.out.println("BettingService detenido...");
    }

    public void apostar(String usuario, String partido, double monto) {
        apuestas.put(usuario + "-" + partido, monto);
        System.out.println(usuario + " apostó $" + monto + " al partido " + partido);
    }

    public void mostrarApuestas() {
        apuestas.forEach((k,v) -> System.out.println(k + " => $" + v));
    }
}
