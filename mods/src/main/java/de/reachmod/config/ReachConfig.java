package de.reachmod.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.file.Path;

public class ReachConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir().resolve("reachmod.json");

    public static final float DEFAULT_REACH = 3.0f;
    public static final float MIN_REACH = 0.5f;
    public static final float MAX_REACH = 20.0f;

    // Eine Reichweite pro Kategorie
    private float reachHand      = DEFAULT_REACH;
    private float reachSword     = DEFAULT_REACH;
    private float reachAxe       = DEFAULT_REACH;
    private float reachPickaxe   = DEFAULT_REACH;
    private float reachShovel    = DEFAULT_REACH;
    private float reachHoe       = DEFAULT_REACH;
    private float reachTrident   = DEFAULT_REACH;
    private float reachMace      = DEFAULT_REACH;
    private float reachOther     = DEFAULT_REACH;

    private static ReachConfig instance;

    public static ReachConfig getInstance() {
        if (instance == null) instance = load();
        return instance;
    }

    // ---------- Getter ----------
    public float getReachHand()    { return reachHand; }
    public float getReachSword()   { return reachSword; }
    public float getReachAxe()     { return reachAxe; }
    public float getReachPickaxe() { return reachPickaxe; }
    public float getReachShovel()  { return reachShovel; }
    public float getReachHoe()     { return reachHoe; }
    public float getReachTrident() { return reachTrident; }
    public float getReachMace()    { return reachMace; }
    public float getReachOther()   { return reachOther; }

    // ---------- Setter ----------
    public void setReachHand(float v)    { reachHand    = clamp(v); }
    public void setReachSword(float v)   { reachSword   = clamp(v); }
    public void setReachAxe(float v)     { reachAxe     = clamp(v); }
    public void setReachPickaxe(float v) { reachPickaxe = clamp(v); }
    public void setReachShovel(float v)  { reachShovel  = clamp(v); }
    public void setReachHoe(float v)     { reachHoe     = clamp(v); }
    public void setReachTrident(float v) { reachTrident = clamp(v); }
    public void setReachMace(float v)    { reachMace    = clamp(v); }
    public void setReachOther(float v)   { reachOther   = clamp(v); }

    /** Liefert die Reichweite anhand des gehaltenen Item-Identifiers. */
    public float getReachForItemId(String id) {
        if (id.equals("minecraft:air"))          return reachHand;
        if (id.endsWith("_sword"))               return reachSword;
        if (id.endsWith("_axe"))                 return reachAxe;
        if (id.endsWith("_pickaxe"))             return reachPickaxe;
        if (id.endsWith("_shovel"))              return reachShovel;
        if (id.endsWith("_hoe"))                 return reachHoe;
        if (id.equals("minecraft:trident"))      return reachTrident;
        if (id.equals("minecraft:mace"))         return reachMace;
        return reachOther;
    }

    public void resetAll() {
        reachHand = reachSword = reachAxe = reachPickaxe =
        reachShovel = reachHoe = reachTrident = reachMace =
        reachOther = DEFAULT_REACH;
    }

    private float clamp(float v) {
        return Math.max(MIN_REACH, Math.min(MAX_REACH, v));
    }

    public static ReachConfig load() {
        File f = CONFIG_PATH.toFile();
        if (f.exists()) {
            try (Reader r = new FileReader(f)) {
                ReachConfig cfg = GSON.fromJson(r, ReachConfig.class);
                if (cfg != null) return cfg;
            } catch (Exception ignored) {}
        }
        return new ReachConfig();
    }

    public void save() {
        try (Writer w = new FileWriter(CONFIG_PATH.toFile())) {
            GSON.toJson(this, w);
        } catch (Exception e) {
            de.reachmod.ReachMod.LOGGER.error("Konnte Config nicht speichern!", e);
        }
    }
}
