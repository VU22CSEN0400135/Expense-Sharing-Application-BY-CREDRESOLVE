import java.util.Map;

public class SplitDetailsInput {

    private String paidBy;
    private double paidAmt;
    private SplitType splitType;
    private Map<String, Double> userIdsMap;

    public String getPaidBy() {
        return paidBy;
    }

    public void setPaidBy(String paidBy) {
        this.paidBy = paidBy;
    }

    public double getPaidAmt() {
        return paidAmt;
    }

    public void setPaidAmt(double paidAmt) {
        this.paidAmt = paidAmt;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public void setSplitType(SplitType splitType) {
        this.splitType = splitType;
    }

    public Map<String, Double> getUserIdsMap() {
        return userIdsMap;
    }

    public void setUserIdsMap(Map<String, Double> userIdsMap) {
        this.userIdsMap = userIdsMap;
    }
}

