package solid.order;

public class OrderProcessor {
  private final TotalCalculator totalCalculator;
  private final OrderPlacer orderPlacer;
  private final InvoiceService invoiceService;
  private final NotificationService notificationService;

  public OrderProcessor(
      TotalCalculator totalCalculator,
      OrderPlacer orderPlacer,
      InvoiceService invoiceService,
      NotificationService notificationService) {
    this.totalCalculator = totalCalculator;
    this.orderPlacer = orderPlacer;
    this.invoiceService = invoiceService;
    this.notificationService = notificationService;
  }

  public void process(OrderRequest request, boolean generateInvoice, boolean sendNotification) {
    double total = totalCalculator.calculate(request);
    System.out.println("Order total: $" + total);

    orderPlacer.place(request);

    if (generateInvoice) {
      String fileName = "invoice_" + request.getCustomerName().replace(" ", "_") + ".pdf";
      invoiceService.generate(request, total, fileName);
    }

    if (sendNotification) {
      String message = "Your order for " + request.getItemName() + " has been placed.";
      notificationService.send(request.getEmail(), message);
    }
  }
}
