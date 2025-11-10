public class Main {
    public static void main(String[] args) {
        int[][] number = {{300, 150, 700},{250, 100, 600}  // Year 2
        };

        ProductSales ps = new ProductSales();

        int total = ps.TotalSales(number);
        double average = ps.AverageSales(number);
        int max = ps.MaxSales(number);
        int min = ps.MinSales(number);

        System.out.println("PRODUCT SALES REPORT");
        System.out.println("_________________________");
        System.out.println("TOTAL SALES:      " + total);
        System.out.println("AVERAGE SALES:    " + (int)average);
        System.out.println("MAXIMUM:          " + max);
        System.out.println("MINIMUM:          " + min);
        System.out.println("_________________________");
    }
}

