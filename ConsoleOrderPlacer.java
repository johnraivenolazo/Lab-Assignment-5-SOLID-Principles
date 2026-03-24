package solid.order;

public class ConsoleOrderPlacer implements OrderPlacer {
  @Override
  public void place(OrderRequest request) {
    System.out.println(
        "Order placed for " + request.getCustomerName() + " at " + request.getAddress());
  }
}
