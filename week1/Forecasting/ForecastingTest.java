package week1.Forecasting;

public class ForecastingTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Financial Forecasting Utility --- \n");

        double initialInvestment = 1000.00; // $1,000 principal
        double annualGrowthRate = 0.05;     // 5% interest rate
        int forecastYears = 5;              // Predict 5 years into the future

        System.out.println("Initial Investment: $" + initialInvestment);
        System.out.println("Annual Growth Rate: " + (annualGrowthRate * 100) + "%");
        System.out.println("Forecast Period: " + forecastYears + " years\n");

        // Execute the recursive calculation
        double futureValue = FinancialForecasting.calculateFutureValue(initialInvestment, annualGrowthRate, forecastYears);

        // Explicit, clean output formatting
        System.out.println("--- Forecast Result ---");
        System.out.printf("Estimated Future Value: $%.2f\n", futureValue);
        System.out.println("------------------------");
    }
}
