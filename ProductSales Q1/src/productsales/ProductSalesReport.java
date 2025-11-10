package productsales;

// Main class to generate the product sales report
public class ProductSalesReport {
    public static void main(String[] args) {
        int[][] productSales = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };

        ProductSales sales = new ProductSales();

        System.out.println("Product Sales Report");
        System.out.println("-------------------");
        System.out.println("Total sales : " + sales.TotalSales(productSales));
        System.out.println("Average sales: " + (int) sales.AverageSales(productSales));
        System.out.println("Maximum sales : " + sales.MaxSale(productSales));
        System.out.println("Minimum sales: " + sales.MinSale(productSales));
    }
}
