package com.lapisdev.vanillacraft.discord;

import com.lapisdev.vanillacraft.discord.link.LinkModule;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.hooks.AnnotatedEventManager;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class VanillacraftDiscord {
    static void main() throws InterruptedException {
        JDABuilder builder = JDABuilder.createDefault(System.getenv("VANILLA_DISCORD_BOT_TOKEN"));
        builder.enableIntents(GatewayIntent.MESSAGE_CONTENT);
        JDA jda = builder.build();
        new LinkModule(jda);
        jda.awaitReady();
    }
}
