package de.reachmod.gui;

import de.reachmod.config.ReachConfig;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Environment(EnvType.CLIENT)
public class ReachConfigScreen extends Screen {

    private final Screen parent;
    private final ReachConfig config;

    // Waffenkategorien: Name, Emoji/Symbol, Getter, Setter
    private record Category(String name, String icon,
                            Supplier<Float> getter, Consumer<Float> setter) {}

    private final List<Category> categories = new ArrayList<>();
    private final List<ReachSlider> sliders  = new ArrayList<>();

    private static final int ENTRY_H   = 44;
    private static final int LIST_TOP  = 52;
    private static final int SLIDER_W  = 220;
    private static final int LABEL_W   = 130;

    public ReachConfigScreen(Screen parent) {
        super(Text.literal("ReachTweaker"));
        this.parent = parent;
        this.config = ReachConfig.getInstance();
    }

    @Override
    protected void init() {
        categories.clear();
        categories.add(new Category("Bloße Hand",   "✊", config::getReachHand,    config::setReachHand));
        categories.add(new Category("Schwert",      "⚔", config::getReachSword,   config::setReachSword));
        categories.add(new Category("Axt",          "🪓", config::getReachAxe,     config::setReachAxe));
        categories.add(new Category("Spitzhacke",   "⛏", config::getReachPickaxe, config::setReachPickaxe));
        categories.add(new Category("Schaufel",     "🪝", config::getReachShovel,  config::setReachShovel));
        categories.add(new Category("Hacke",        "🌿", config::getReachHoe,     config::setReachHoe));
        categories.add(new Category("Dreizack",     "🔱", config::getReachTrident, config::setReachTrident));
        categories.add(new Category("Keule",        "🔨", config::getReachMace,    config::setReachMace));
        categories.add(new Category("Sonstiges",    "📦", config::getReachOther,   config::setReachOther));

        sliders.clear();

        int totalH   = categories.size() * ENTRY_H;
        int panelW   = LABEL_W + SLIDER_W + 80;
        int panelX   = (this.width - panelW) / 2;

        for (int i = 0; i < categories.size(); i++) {
            Category cat = categories.get(i);
            int sliderX = panelX + LABEL_W + 10;
            int sliderY = LIST_TOP + i * ENTRY_H + 12;
            ReachSlider s = new ReachSlider(sliderX, sliderY, SLIDER_W, 20, cat);
            sliders.add(s);
            addDrawableChild(s);
        }

        // Reset-Button
        addDrawableChild(ButtonWidget.builder(
                Text.literal("§cAlle zurücksetzen"), b -> {
                    config.resetAll();
                    config.save();
                    // Slider-Werte aktualisieren
                    rebuildSliders();
                })
                .dimensions(this.width / 2 - 125, this.height - 28, 120, 20)
                .build());

        // Speichern & Schließen
        addDrawableChild(ButtonWidget.builder(
                Text.literal("§aSpeichern & Schließen"), b -> {
                    config.save();
                    this.client.setScreen(parent);
                })
                .dimensions(this.width / 2 + 5, this.height - 28, 120, 20)
                .build());
    }

    private void rebuildSliders() {
        sliders.forEach(this::remove);
        sliders.clear();
        int panelW = LABEL_W + SLIDER_W + 80;
        int panelX = (this.width - panelW) / 2;
        for (int i = 0; i < categories.size(); i++) {
            Category cat = categories.get(i);
            int sliderX = panelX + LABEL_W + 10;
            int sliderY = LIST_TOP + i * ENTRY_H + 12;
            ReachSlider s = new ReachSlider(sliderX, sliderY, SLIDER_W, 20, cat);
            sliders.add(s);
            addDrawableChild(s);
        }
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        renderBackground(ctx, mx, my, delta);

        int panelW = LABEL_W + SLIDER_W + 80;
        int panelX = (this.width - panelW) / 2;
        int panelH = categories.size() * ENTRY_H + 10;

        // Panel-Hintergrund
        ctx.fill(panelX - 8, LIST_TOP - 8,
                 panelX + panelW + 8, LIST_TOP + panelH,
                 0xAA101018);
        // Panel-Rahmen
        ctx.fill(panelX - 8, LIST_TOP - 8, panelX + panelW + 8, LIST_TOP - 7, 0xFFE0A020);
        ctx.fill(panelX - 8, LIST_TOP + panelH - 1, panelX + panelW + 8, LIST_TOP + panelH, 0xFFE0A020);

        // Titel
        ctx.drawCenteredTextWithShadow(textRenderer,
                Text.literal("§6§lReachTweaker  §r§7– Angriffsreichweite pro Kategorie"),
                this.width / 2, 18, 0xFFFFFFFF);

        // Kategorien
        for (int i = 0; i < categories.size(); i++) {
            Category cat = categories.get(i);
            int rowY = LIST_TOP + i * ENTRY_H;

            // Zebra-Hintergrund
            if (i % 2 == 0) {
                ctx.fill(panelX - 6, rowY + 2,
                         panelX + panelW + 6, rowY + ENTRY_H - 2,
                         0x18FFFFFF);
            }

            // Icon + Name
            ctx.drawTextWithShadow(textRenderer,
                    Text.literal("§f" + cat.icon() + "  " + cat.name()),
                    panelX + 4, rowY + 15, 0xFFFFFFFF);

            // Aktueller Wert rechts vom Slider
            float val = cat.getter().get();
            String valTxt = String.format("%.1f Blk", val);
            ctx.drawTextWithShadow(textRenderer,
                    Text.literal("§e" + valTxt),
                    panelX + LABEL_W + SLIDER_W + 16, rowY + 15, 0xFFFFFFFF);

            // Trennlinie
            if (i > 0) {
                ctx.fill(panelX - 4, rowY + 1, panelX + panelW + 4, rowY + 2, 0x33FFFFFF);
            }
        }

        // Hinweis unten
        ctx.drawCenteredTextWithShadow(textRenderer,
                Text.literal("§7Vanilla-Standard: §f3.0 §7Blöcke  |  Bereich: §f0.5 – 20.0"),
                this.width / 2, this.height - 44, 0xFFAAAAAA);

        super.render(ctx, mx, my, delta);
    }

    @Override
    public boolean shouldPause() { return false; }

    @Override
    public void close() {
        config.save();
        this.client.setScreen(parent);
    }

    // ---- Slider ----
    private static class ReachSlider extends SliderWidget {
        private final Category cat;

        ReachSlider(int x, int y, int w, int h, Category cat) {
            super(x, y, w, h, Text.empty(), toSlider(cat.getter().get()));
            this.cat = cat;
            updateMessage();
        }

        private static double toSlider(float v) {
            return (v - ReachConfig.MIN_REACH) / (ReachConfig.MAX_REACH - ReachConfig.MIN_REACH);
        }

        private float fromSlider() {
            float raw = ReachConfig.MIN_REACH + (float) this.value
                    * (ReachConfig.MAX_REACH - ReachConfig.MIN_REACH);
            // Auf 0.1er-Schritte runden
            return Math.round(raw * 10f) / 10f;
        }

        @Override
        protected void updateMessage() {
            setMessage(Text.empty()); // Wert wird extern gerendert
        }

        @Override
        protected void applyValue() {
            cat.setter().accept(fromSlider());
        }
    }
}
