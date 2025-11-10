import static org.junit.Assert.*;
import org.junit.Test;

public class ProductSalesTest {

    int[][] number = {
            {300, 150, 700},
            {250, 100, 600}
    };

    ProductSales ps = new ProductSales();

    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int result = ps.TotalSales(number);
        assertEquals(2100, result);
    }

    @Test
    public void AverageSales_ReturnsAverageProductsSales() {
        double result = ps.AverageSales(number);
        assertEquals(350.0, result, 0.01);
    }
}
