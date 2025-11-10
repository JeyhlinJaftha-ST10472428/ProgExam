import org.junit.Test;
import static org.junit.Assert.*;

public class ProductSalesTest {
    
    @Test
    public void testGetSalesOverLimit_ReturnsCorrectValue() {
        ProductSales ps = new ProductSales();
        int result = ps.GetSalesOverLimit();
        assertEquals(2, result);
    }
    
    @Test
    public void testGetSalesUnderLimit_ReturnsCorrectValue() {
        ProductSales ps = new ProductSales();
        int result = ps.GetSalesUnderLimit();
        assertEquals(4, result);
    }
    
    @Test
    public void testGetTotalSales_ReturnsSumOfAllSales() {
        ProductSales ps = new ProductSales();
        int total = ps.GetTotalSales();
        assertEquals(2200, total);
    }
    
    @Test
    public void testGetAverageSales_ReturnsCorrectAverage() {
        ProductSales ps = new ProductSales();
        double avg = ps.GetAverageSales();
        assertEquals(366.67, avg, 0.01); // delta 0.01 for rounding
    }
    
    @Test
    public void testGetProductsProcessed_ReturnsNumberOfYears() {
        ProductSales ps = new ProductSales();
        int years = ps.GetProductsProcessed();
        assertEquals(2, years);
    }
}
