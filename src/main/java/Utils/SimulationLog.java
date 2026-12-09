package Utils;

import java.util.ArrayList;
import java.util.List;

public final class SimulationLog {
    private static final List<String> turnEvents = new ArrayList<>();
    private static boolean collectingTurn;

    private SimulationLog() {
    }

    public static void beginTurn() {
        turnEvents.clear();
        collectingTurn = true;
    }

    public static void event(String message) {
        if (collectingTurn) {
            turnEvents.add(message);
        } else {
            System.out.println(message);
        }
    }

    public static void detail(String message) {
        if (!collectingTurn) {
            System.out.println(message);
        }
    }

    public static void endTurn() {
        collectingTurn = false;
        if (turnEvents.isEmpty()) {
            return;
        }

        System.out.println();
        for (String event : turnEvents) {
            System.out.println(event);
            System.out.println();
        }
        turnEvents.clear();
    }
}
