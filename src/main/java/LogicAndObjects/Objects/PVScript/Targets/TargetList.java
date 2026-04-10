package LogicAndObjects.Objects.PVScript.Targets;

import java.util.ArrayList;

public class TargetList extends ArrayList<TargetInfo> {

    public TargetList() {
    }

    public TargetList(TargetInfo testNote) {
        add(testNote);
    }

    public TargetInfo getLast() {
        if (size() == 0) return null;
        return get(size()-1);
    }

}
