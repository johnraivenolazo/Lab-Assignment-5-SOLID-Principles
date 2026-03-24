package solid.order;

public class OrderApp {
  public static void main(String[] args) {
    OrderRequest request =
        new OrderRequest(
            "John Doe",
            "123 Main St",
            "johndoe@example.com",
            "Notebook",
            10.0,
            2);

    OrderProcessor orderProcessor =
        new OrderProcessor(
            new StandardTotalCalculator(),
            new ConsoleOrderPlacer(),
            new ConsoleInvoiceService(),
            new EmailNotificationService());

    orderProcessor.process(request, true, true);
  }
}
