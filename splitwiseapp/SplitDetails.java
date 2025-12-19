import java.util.Map;

public class SplitDetails {

    private OwesDetails owesDetails;

    public SplitDetails(OwesDetails owesDetails) {
        this.owesDetails = owesDetails;
    }

    public void split(SplitDetailsInput input) {

        int size = input.getUserIdsMap().size();

        for (Map.Entry<String, Double> entry : input.getUserIdsMap().entrySet()) {

            String user = entry.getKey();

            // Skip payer
            if (user.equals(input.getPaidBy())) continue;

            double amount = getAmount(
                    input.getPaidAmt(),
                    size,
                    input.getSplitType(),
                    entry.getValue()
            );

            owesDetails.getUserOwesDetails(user)
                    .merge(input.getPaidBy(), amount, Double::sum);
        }
    }

    private double getAmount(double total, int size, SplitType type, Double val) {

        switch (type) {
            case EQUAL:
                return total / size;
            case EXACT:
                return val;
            case PERCENT:
                return (total * val) / 100;
            default:
                throw new RuntimeException("Invalid Split Type");
        }
    }
}
