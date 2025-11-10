package productsales;

// Class implementing IProductSales interface
public class ProductSales implements IProductSales {

    // Calculate total sales
    public int TotalSales(int[][] productSales) {
        int total = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }

    // Calculate average sales
    public double AverageSales(int[][] productSales) {
        int total = TotalSales(productSales);
        int count = productSales.length * productSales[0].length;
        return (double) total / count;
    }

    // Find maximum sale
    public int MaxSale(int[][] productSales) {
        int max = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > max) {
                    max = sale;
                }
            }
        }
        return max;
    }

    // Find minimum sale
    public int MinSale(int[][] productSales) {
        int min = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < min) {
                    min = sale;
                }
            }
        }
        return min;
    }
}
