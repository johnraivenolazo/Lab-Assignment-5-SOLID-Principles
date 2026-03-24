package solid.order;

public class ConsoleInvoiceService implements InvoiceService {
  @Override
  public void generate(OrderRequest request, double total, String fileName) {
    System.out.println("Invoice generated: " + fileName);
    System.out.println(
        "Invoice details -> Customer: "
            + request.getCustomerName()
            + ", Item: "
            + request.getItemName()
            + ", Quantity: "
            + request.getQuantity()
            + ", Total: $"
            + total);
  }
}
