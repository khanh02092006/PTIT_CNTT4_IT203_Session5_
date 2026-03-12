import java.util.*;
import java.util.stream.*;

public class ProductManager {

    private List<Product> products = new ArrayList<>();

    // thêm sản phẩm
    public void addProduct(Product product) throws InvalidProductException {

        boolean exists = products.stream()
                .anyMatch(p -> p.getId() == product.getId());

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }

        products.add(product);
    }

    // hiển thị
    public void displayProducts() {

        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Price", "Qty", "Category");

        products.forEach(p ->
                System.out.printf("%-5d %-15s %-10.2f %-10d %-15s\n",
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getQuantity(),
                        p.getCategory()));
    }

    // cập nhật số lượng
    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {

        Optional<Product> product = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (product.isPresent()) {
            product.get().setQuantity(newQuantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }
    }

    // xóa sản phẩm hết hàng
    public void removeOutOfStock() {
        products.removeIf(p -> p.getQuantity() == 0);
    }
}