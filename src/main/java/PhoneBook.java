import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class PhoneBook {
    private final Map<String, String> nameToNumber = new HashMap<>();
    private final Map<String, String> numberToName = new HashMap<>();
    private final Set<String> sortedNames = new TreeSet<>();

    public int add(String name, String number) {
        if (!nameToNumber.containsKey(name)) {
            nameToNumber.put(name, number);
            numberToName.put(number, name);
            sortedNames.add(name);
        }
        return nameToNumber.size();
    }

    public String findByNumber(String number) {
        return numberToName.getOrDefault(number, null);
    }

    public String findByName(String name) {
        return nameToNumber.getOrDefault(name, null);
    }

    public String printAllNames() {
        return String.join(", ", sortedNames);
    }
}
