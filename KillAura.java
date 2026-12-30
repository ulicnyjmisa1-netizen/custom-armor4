package com.example.killaura;

/**
 * Menu-state placeholder. This build provides a configurable module UI only;
 * it does not automate attacks or interact with entities.
 */
public final class KillAura {
    public static boolean enabled = false;

    private KillAura() {}

    public static void toggle() {
        enabled = !enabled;
    }
}
