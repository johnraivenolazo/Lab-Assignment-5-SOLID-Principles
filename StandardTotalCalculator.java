package solid.order;

public class StandardTotalCalculator implements TotalCalculator {
  @Override
  public double calculate(OrderRequest request) {
    return request.calculateSubTotal();
  }
}
