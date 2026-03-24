package solid.order;

public class OrderRequest {
  private final String customerName;
  private final String address;
  private final String email;
  private final String itemName;
  private final double unitPrice;
  private final int quantity;

  public OrderRequest(
      String customerName,
      String address,
      String email,
      String itemName,
      double unitPrice,
      int quantity) {
    this.customerName = customerName;
    this.address = address;
    this.email = email;
    this.itemName = itemName;
    this.unitPrice = unitPrice;
    this.quantity = quantity;
  }

  public String getCustomerName() {
    return customerName;
  }

  public String getAddress() {
    return address;
  }

  public String getEmail() {
    return email;
  }

  public String getItemName() {
    return itemName;
  }

  public double getUnitPrice() {
    return unitPrice;
  }

  public int getQuantity() {
    return quantity;
  }

  public double calculateSubTotal() {
    return unitPrice * quantity;
  }
}
