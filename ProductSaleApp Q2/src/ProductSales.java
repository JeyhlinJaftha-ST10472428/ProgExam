public class ProductSales implements IProductSales {

    // 2D array storing product sales for each year
    private int[][] salesData = {
        {300, 150, 700},  // Year 1
        {250, 200, 600}   // Year 2
    };

    // Constant sales limit
    private final int SALES_LIMIT = 500;

    // Return the array of all sales
    @Override
    public int[][] GetProductSales() {
        return salesData;
    }

    // Calculate and return the total sales
    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }

    // Calculate and return the average sales
    @Override
    public double GetAverageSales() {
        int total = GetTotalSales();
        int count = salesData.length * salesData[0].length;
        return (double) total / count;
    }

    // Count how many sales are over the SALES_LIMIT
    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale > SALES_LIMIT)
                    count++;
            }
        }
        return count;
    }

    // Count how many sales are under or equal to the SALES_LIMIT
    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale <= SALES_LIMIT)
                    count++;
            }
        }
        return count;
    }

    // Return the number of years processed (rows in the array)
    @Override
    public int GetProductsProcessed() {
        return salesData.length;
    }
}
