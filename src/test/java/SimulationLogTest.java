import Utils.SimulationLog;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimulationLogTest {

    @Test
    void regroupeLesEvenementsEtMasqueLesDetailsPendantUnTour() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));

        try {
            SimulationLog.beginTurn();
            SimulationLog.event("Premier événement");
            SimulationLog.detail("Détail répétitif");
            SimulationLog.event("Deuxième événement");
            SimulationLog.endTurn();
        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString(StandardCharsets.UTF_8);
        assertTrue(result.indexOf("Premier événement") < result.indexOf("Deuxième événement"));
        assertTrue(result.contains("Premier événement" + System.lineSeparator() + System.lineSeparator()));
        assertFalse(result.contains("Détail répétitif"));
    }
}
