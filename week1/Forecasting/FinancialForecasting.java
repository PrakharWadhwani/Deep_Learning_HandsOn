package week1.Forecasting;

public class FinancialForecasting {

    
    public static double calculateFutureValue(double presentValue, double growthRate, int years) {
        // 1. Base Case: If years is 0, the future value is just the current money
        if (years == 0) {
            return presentValue;
        }
        return calculateFutureValue(presentValue, growthRate, years - 1) * (1 + growthRate);
    }
}
