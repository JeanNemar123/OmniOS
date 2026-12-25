package com.omnios.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * First interactive OmniOS desktop.
 * The desktop is a client GUI opened by interacting with the in-world computer.
 */
public final class OmniDesktopScreen extends Screen {
    private String activeApp = "home";

    public OmniDesktopScreen() {
        super(Component.literal("OmniOS Desktop"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 92;

        addRenderableWidget(Button.builder(Component.literal("Accueil"), b -> activeApp = "home")
                .bounds(left + 8, top + 36, 88, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Fichiers"), b -> activeApp = "files")
                .bounds(left + 8, top + 60, 88, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Réseau"), b -> activeApp = "network")
                .bounds(left + 8, top + 84, 88, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Écrans"), b -> activeApp = "display")
                .bounds(left + 8, top + 108, 88, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Système"), b -> activeApp = "system")
                .bounds(left + 8, top + 132, 88, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Éteindre"), b -> onClose())
                .bounds(left + 190, top + 154, 104, 20).build());
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, 0xD908101D);
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 92;
        graphics.fill(left, top, left + 300, top + 184, 0xFF101B2D);
        graphics.fill(left, top, left + 300, top + 25, 0xFF172A46);
        graphics.fill(left, top + 25, left + 300, top + 27, 0xFF18DCE8);
        graphics.fill(left + 105, top + 34, left + 294, top + 148, 0xFF0B1422);
        graphics.fill(left + 105, top + 34, left + 294, top + 35, 0xFF245A85);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        int left = this.width / 2 - 150;
        int top = this.height / 2 - 92;
        graphics.text(this.font, "OMNIOS", left + 10, top + 8, 0xFF35E8F0);
        graphics.text(this.font, "v0.6  |  Bureau local", left + 190, top + 8, 0xFFB8D7E8);

        String heading;
        String line1;
        String line2;
        String line3;

        switch (activeApp) {
            case "files" -> {
                heading = "Explorateur de fichiers";
                line1 = "Stockage local : prêt";
                line2 = "Aucun volume externe connecté";
                line3 = "Gestion des fichiers : prochaine étape";
            }
            case "network" -> {
                heading = "OmniLink";
                line1 = "Module réseau : détecté";
                line2 = "Routeur et récepteurs : diagnostic";
                line3 = "Transport réseau réel : prochaine étape";
            }
            case "display" -> {
                heading = "Gestion des écrans";
                line1 = "Omni Display carré";
                line2 = "État graphique : interface de contrôle";
                line3 = "Mur synchronisé : prochaine étape";
            }
            case "system" -> {
                heading = "Informations système";
                line1 = "OmniOS 0.6.0";
                line2 = "Minecraft Fabric 26.3";
                line3 = "Interface graphique locale active";
            }
            default -> {
                heading = "Bienvenue dans OmniOS";
                line1 = "Ordinateur démarré.";
                line2 = "Choisis une application dans le menu.";
                line3 = "Cette interface est le premier bureau interactif.";
            }
        }

        graphics.text(this.font, heading, left + 116, top + 46, 0xFFFFFFFF);
        graphics.text(this.font, line1, left + 116, top + 70, 0xFFB8D7E8);
        graphics.text(this.font, line2, left + 116, top + 86, 0xFFB8D7E8);
        graphics.text(this.font, line3, left + 116, top + 102, 0xFF67DDE8);
        graphics.text(this.font, "OmniOS • interface de démonstration fonctionnelle", left + 10, top + 166, 0xFF7893AA);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
