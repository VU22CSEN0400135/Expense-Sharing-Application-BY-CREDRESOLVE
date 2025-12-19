import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OwesDetails {

    private Map<String, Map<String, Double>> owesDetailsMap;

    public OwesDetails(UserDetails userDetails) {
        owesDetailsMap = new HashMap<>();
        for (String userId : userDetails.getUserMap().keySet()) {
            owesDetailsMap.put(userId, new ConcurrentHashMap<>());
        }
    }

    public Map<String, Double> getUserOwesDetails(String id) {
        return owesDetailsMap.get(id);
    }

    public void showOwesDetails() {
        System.out.println("\n--- FINAL OWES DETAILS ---");
        for (String from : owesDetailsMap.keySet()) {
            for (Map.Entry<String, Double> to : owesDetailsMap.get(from).entrySet()) {
                if (to.getValue() > 0) {
                    System.out.println(from + " owes " + to.getKey() + " : " + to.getValue());
                }
            }
        }
    }
}
