package Objects.Mods.ModsLogic;

import Objects.Mods.Mods;

import java.util.Collection;
import java.util.stream.Stream;

public class ModsHelper {

    public static Stream<Mods> findMods(Collection<Mods> list, String toFind) {
        final String finalStr = toFind.toLowerCase();
        return list.parallelStream().filter(mods -> mods.toString().toLowerCase().contains(finalStr));
    }
}
