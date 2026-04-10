package LogicAndObjects.JsonAndConfigs.DivaModManagerJSON;

import java.util.HashMap;

public class DMMBase {
    String CurrentGame;
    private HashMap<String, DMMConfig> divaMM;
    Double LeftGridWidth;
    Double RightGridWidth;
    Double TopGridHeight;
    Double BottomGridHeight;
    Integer Height;
    Integer Width;
    Boolean Maximized;
    Boolean AddModToTop;

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("{\n");
        builder.append("\t\"CurrentGame\": ").append(CurrentGame).append(",\n");
        builder.append("\t\"").append("Configs").append("\"").append(": {\n");
        divaMM.forEach((name, cfg) -> {
            builder.append("\t\t\"").append(name).append("\"").append(": {\n");
            builder.append(cfg.toString());
            builder.append("\t\t").append("}").append("\n");
        });

        builder.append("\t}").append("\n");
        builder.append("\t\"LeftGridWidth\": ").append(LeftGridWidth).append(",\n");
        builder.append("\t\"RightGridWidth\": ").append(RightGridWidth).append(",\n");
        builder.append("\t\"TopGridHeight\": ").append(TopGridHeight).append(",\n");
        builder.append("\t\"BottomGridHeight\": ").append(BottomGridHeight).append(",\n");
        builder.append("\t\"Height\": ").append(Height).append(",\n");
        builder.append("\t\"Width\": ").append(Width).append(",\n");
        builder.append("\t\"Maximized\": ").append(Maximized).append(",\n");
        builder.append("\t\"AddModToTop\": ").append(AddModToTop).append(",\n");
        builder.append("}");
        return builder.toString();
//        return "{\n" +
//                "" + CurrentGame + ",\n"
//                + Configs.toString() +
//                '}';
    }

    public DMMConfig addConfig(String name) {
        if (divaMM == null) divaMM = new HashMap<>();
        divaMM.put(name, new DMMConfig());
        return getConfig(name);
    }

    public DMMConfig getConfig(String name) {
        return divaMM.get(name);
    }

    public DMMConfig getCurrentConfig() {
        return divaMM.get(CurrentGame);
    }
}
