package com.prueba.broken.tarea1microkernelmundial.main;

import com.prueba.broken.tarea1microkernelmundial.core.MicroKernel;
import com.prueba.broken.tarea1microkernelmundial.service.impl.BettingService;
import com.prueba.broken.tarea1microkernelmundial.service.impl.MatchService;

public class MundialBetApp {
    public static void main(String[] args) {
        MicroKernel kernel = new MicroKernel();

        BettingService betting = new BettingService();
        kernel.registerPlugin(betting);

        betting.apostar("Jonathan", "Argentina vs Brasil", 50.0);
        betting.mostrarApuestas();

        MatchService match = new MatchService();
        kernel.registerPlugin(betting);
        kernel.registerPlugin(match);

        // Usar getPlugin para obtener un módulo específico
        BettingService bettingPlugin = (BettingService) kernel.getPlugin("BettingService");
        bettingPlugin.apostar("Jonathan", "Argentina vs Brasil", 50.0);

        // Mostrar apuestas
        bettingPlugin.mostrarApuestas();

        // Detener un plugin con stopPlugin
        kernel.stopPlugin("MatchService");
    }
}
