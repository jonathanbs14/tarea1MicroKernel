package com.prueba.broken.tarea1microkernelmundial.core;

import com.prueba.broken.tarea1microkernelmundial.service.MundialPlugin;

import java.util.*;

public class MicroKernel {
    private final Map<String, MundialPlugin> plugins = new HashMap<>();

    public void registerPlugin(MundialPlugin plugin) {
        plugins.put(plugin.getName(), plugin);
        plugin.start();
        System.out.println("Plugin registrado: " + plugin.getName());
    }

    public MundialPlugin getPlugin(String name) {
        return plugins.get(name);
    }

    public void stopPlugin(String name) {
        MundialPlugin plugin = plugins.get(name);
        if (plugin != null) {
            plugin.stop();
            System.out.println("Plugin detenido: " + name);
        }
    }
}
