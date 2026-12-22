package dev.codex.gtaliketeleport;

import java.util.Collection;
import java.util.Locale;

public final class TeleportCommandMatcher {
    private static final String[] VANILLA_COMMANDS = {"minecraft:teleport", "minecraft:tp", "teleport", "tp"};

    private TeleportCommandMatcher() {
    }

    public static boolean isTeleportCommand(String command) {
        return getArgumentString(command) != null;
    }

    public static boolean isVanillaTeleportCommand(String command) {
        MatchResult result = match(command, GtaLikeTeleportConfig.getModdedTeleportCommands());
        return result != null && result.vanilla();
    }

    public static boolean isModdedTeleportCommand(String command) {
        MatchResult result = match(command, GtaLikeTeleportConfig.getModdedTeleportCommands());
        return result != null && !result.vanilla();
    }

    public static String getArgumentString(String command) {
        return getArgumentString(command, GtaLikeTeleportConfig.getModdedTeleportCommands());
    }

    static String getArgumentString(String command, Collection<String> moddedCommands) {
        MatchResult result = match(command, moddedCommands);
        return result == null ? null : result.arguments();
    }

    private static MatchResult match(String command, Collection<String> moddedCommands) {
        if (command == null) {
            return null;
        }

        String normalized = command.stripLeading();
        if (normalized.startsWith("/")) {
            normalized = normalized.substring(1).stripLeading();
        }
        if (normalized.isEmpty()) {
            return null;
        }

        String lowerCase = normalized.toLowerCase(Locale.ROOT);
        int firstSpace = findFirstWhitespace(lowerCase);
        String firstToken = firstSpace < 0 ? lowerCase : lowerCase.substring(0, firstSpace);
        String remaining = firstSpace < 0 ? "" : normalized.substring(firstSpace).stripLeading();

        for (String name : VANILLA_COMMANDS) {
            if (firstToken.equals(name)) {
                return new MatchResult(true, remaining);
            }
        }

        if (moddedCommands != null) {
            int colonIndex = firstToken.indexOf(':');
            String unnamespacedToken = colonIndex >= 0 ? firstToken.substring(colonIndex + 1) : firstToken;
            for (String moddedName : moddedCommands) {
                if (moddedName == null || moddedName.isEmpty()) {
                    continue;
                }
                if (firstToken.equals(moddedName) || (!moddedName.contains(":") && unnamespacedToken.equals(moddedName))) {
                    return new MatchResult(false, remaining);
                }
            }
        }

        if (firstToken.equals("execute")) {
            int runIndex = lowerCase.indexOf(" run ");
            if (runIndex >= 0) {
                return match(normalized.substring(runIndex + 5).stripLeading(), moddedCommands);
            }
        }

        return null;
    }

    private static int findFirstWhitespace(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (Character.isWhitespace(text.charAt(i))) {
                return i;
            }
        }
        return -1;
    }

    private record MatchResult(boolean vanilla, String arguments) {
    }
}
