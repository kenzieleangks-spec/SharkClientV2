package com.shark.client.module;

import com.shark.client.module.impl.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final ModuleManager INSTANCE = new ModuleManager();
    private final List<Module> modules = new ArrayList<>();

    public void init() {
        modules.add(new CoordsModule());
        modules.add(new DeathInfoModule());
        modules.add(new FpsCounterModule());
        modules.add(new PingCounterModule());
        modules.add(new KeystrokeModule());
        modules.add(new CpsCounterModule());
        modules.add(new ServerInfoModule());
        modules.add(new FullBrightModule());
        modules.add(new BlockOutlineModule());
        modules.add(new WhoAmIModule());
    }

    public List<Module> getModules() { return modules; }

    public Module get(String name) {
        return modules.stream()
            .filter(m -> m.getName().equalsIgnoreCase(name))
            .findFirst().orElse(null);
    }
}
