package futurevalue;

/**
 * Represents an investment calculation, including the
 * monthly investment, annual interest rate, duration,
 * and calculated future value.
 */
public class FutureValue implements Comparable<FutureValue> {

    private double monthlyInvestment;
    private double annualInterestRate;
    private int years;
    private double futureValue;

    /**
     * Constructs a FutureValue object and calculates
     * the future value of the investment.
     *
     * @param monthlyInvestment monthly investment amount
     * @param annualInterestRate annual interest rate as a percentage
     * @param years number of investment years
     */
    public FutureValue(double monthlyInvestment,
                       double annualInterestRate,
                       int years) {

        this.monthlyInvestment = monthlyInvestment;
        this.annualInterestRate = annualInterestRate;
        this.years = years;
        this.futureValue = calculateFutureValue();
    }

    /**
     * Calculates the future value using monthly compounding.
     *
     * @return calculated future value
     */
    private double calculateFutureValue() {

        double monthlyRate = annualInterestRate / 100 / 12;
        int months = years * 12;
        double total = 0;

        for (int i = 0; i < months; i++) {
            total += monthlyInvestment;
            total *= (1 + monthlyRate);
        }

        return total;
    }

    /**
     * Returns the monthly investment amount.
     *
     * @return monthly investment amount
     */
    public double getMonthlyInvestment() {
        return monthlyInvestment;
    }

    /**
     * Returns the annual interest rate.
     *
     * @return annual interest rate as a percentage
     */
    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    /**
     * Returns the investment duration.
     *
     * @return number of investment years
     */
    public int getYears() {
        return years;
    }

    /**
     * Returns the calculated future value.
     *
     * @return future value of the investment
     */
    public double getFutureValue() {
        return futureValue;
    }
    /**
     * Compares this investment calculation with another
     * calculation based on their future values.
     *
     * @param other the FutureValue object to compare
     * @return a negative integer, zero, or a positive integer
     *         when this future value is less than, equal to,
     *         or greater than the other future value
     */
    @Override
    public int compareTo(FutureValue other) {
        return Double.compare(this.futureValue, other.futureValue);
    }
}