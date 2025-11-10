package productsales;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

// Unit tests for ProductSales class
public class ProductSalesTest {

    private ProductSales sales;
    private int[][] productSales;

    @Before
    public void setUp() {
        // Initialize before each test
        sales = new ProductSales();
        productSales = new int[][] {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };
    }

    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        assertEquals(2200, sales.TotalSales(productSales));
    }

    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        assertEquals(2200 / 6.0, sales.AverageSales(productSales), 0.001);
    }

    @Test
    public void MaxSale_ReturnsMaximumSale() {
        assertEquals(700, sales.MaxSale(productSales));
    }

    @Test
    public void MinSale_ReturnsMinimumSale() {
        assertEquals(150, sales.MinSale(productSales));
    }
}
