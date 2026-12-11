package com.thenest.hack;

import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ThenestHackAddon extends MeteorAddon {
    public static final Logger LOG = LoggerFactory.getLogger("Thenest Hack");
    public static final Category CATEGORY = new Category("Thenest Hack", Items.ENDER_CHEST.getDefaultInstance());
    public static final HudGroup HUD_GROUP = new HudGroup("Thenest Hack");

    @Override
    public void onInitialize() {
        LOG.info("Initializing Thenest Hack Addon");
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getWebsite() {
        return "https://github.com/lehuunamvuong123-eng/thenest-hack-1.21.11";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("lehuunamvuong123-eng", "thenest-hack-1.21.11");
    }

    @Override
    public String getCommit() {
        return FabricLoader.getInstance()
                .getModContainer("thenest-hack")
                .map(c -> c.getMetadata().getCustomValue("github:sha"))
                .map(v -> v.getAsString().trim())
                .filter(s -> !s.isEmpty())
                .orElse(null);
    }

    @Override
    public String getPackage() {
        return "com.thenest.hack";
    }
}
