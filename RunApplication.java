// Main class to run the application
public class RunApplication {
    public static void main(String[] args) {
        SalesModel model = new SalesModel();
        model.ShoeBrand = "NIKE";
        model.BrandSales = 100;

        PrintSales printObj = new PrintSales(model);
        printObj.Print();
    }
}
