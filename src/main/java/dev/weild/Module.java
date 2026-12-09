package dev.weild;

public class Module {
    public final String name;
    public final String description;
    public boolean enabled;

    public Module(String name, String description, boolean enabled) {
        this.name = name;
        this.description = description;
        this.enabled = enabled;
    }

    public void toggle() { enabled = !enabled; }
}
