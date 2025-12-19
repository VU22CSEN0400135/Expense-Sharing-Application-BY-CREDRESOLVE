import java.util.HashMap;

public class SplitApp {

    public static void main(String[] args) {

        UserDetails userDetails = new UserDetails();
        userDetails.addUser(new UserInfo("u1", "Alekhya"));
        userDetails.addUser(new UserInfo("u2", "Nandhini"));
        userDetails.addUser(new UserInfo("u3", "Anuradha"));
        userDetails.addUser(new UserInfo("u4", "Kotireddy"));

        OwesDetails owesDetails = new OwesDetails(userDetails);
        SplitDetails splitDetails = new SplitDetails(owesDetails);

        splitDetails.split(sampleEqual());
        splitDetails.split(sampleExact());
        splitDetails.split(samplePercent());

        owesDetails.showOwesDetails();
    }

    static SplitDetailsInput sampleEqual() {
        SplitDetailsInput s = new SplitDetailsInput();
        s.setPaidBy("u1");
        s.setPaidAmt(1000);
        s.setSplitType(SplitType.EQUAL);

        HashMap<String, Double> map = new HashMap<>();
        map.put("u1", 0.0);
        map.put("u2", 0.0);
        map.put("u3", 0.0);
        map.put("u4", 0.0);
        s.setUserIdsMap(map);
        return s;
    }

    static SplitDetailsInput sampleExact() {
        SplitDetailsInput s = new SplitDetailsInput();
        s.setPaidBy("u1");
        s.setPaidAmt(1250);
        s.setSplitType(SplitType.EXACT);

        HashMap<String, Double> map = new HashMap<>();
        map.put("u2", 370.0);
        map.put("u3", 880.0);
        s.setUserIdsMap(map);
        return s;
    }

    static SplitDetailsInput samplePercent() {
        SplitDetailsInput s = new SplitDetailsInput();
        s.setPaidBy("u4");
        s.setPaidAmt(1200);
        s.setSplitType(SplitType.PERCENT);

        HashMap<String, Double> map = new HashMap<>();
        map.put("u1", 40.0);
        map.put("u2", 20.0);
        map.put("u3", 20.0);
        map.put("u4", 20.0);
        s.setUserIdsMap(map);
        return s;
    }
}
