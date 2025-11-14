import java.util.*;

interface LightAction {
    void activate();
}

public class SmartHome {
    public static void main(String[] args) {
        Map<String, LightAction> triggers = new HashMap<>();

        triggers.put("motion", () -> System.out.println("Lights ON - Motion detected"));
        triggers.put("night", () -> System.out.println("Dim lights for night mode"));
        triggers.put("voice", () -> System.out.println("Lights toggled via voice command"));

        triggers.get("motion").activate();
        triggers.get("night").activate();
        triggers.get("voice").activate();
    }
}
