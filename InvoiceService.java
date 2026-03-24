package solid.order;

public interface InvoiceService {
  void generate(OrderRequest request, double total, String fileName);
}
