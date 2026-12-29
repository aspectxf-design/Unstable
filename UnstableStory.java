package unstable.story;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;

/** Point d'entrée Java. Les missions restent dans les fonctions du datapack. */
public class UnstableStory implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) ->
            dispatcher.register(Commands.literal("story")
                .executes(c -> run(c.getSource(), "dialog show %s regress:menu"))
                .then(Commands.literal("archives")
                    .executes(c -> run(c.getSource(), "dialog show %s regress:archives")))
                .then(Commands.literal("stop")
                    .executes(c -> run(c.getSource(), "execute as %s at @s run function regress:arret")))));
    }

    private static int run(CommandSourceStack source, String command) throws CommandSyntaxException {
        String name = source.getPlayerOrException().getScoreboardName();
        MinecraftServer server = source.getServer();
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), String.format(command, name));
        return 1;
    }
}
