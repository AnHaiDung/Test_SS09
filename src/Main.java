import entity.Product;
import factory.ProductFactory;
import service.ProductDatabase;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();
        while (true) {
            System.out.println("""
                    ---------------------- QUẢN LÝ SẢN PHẨM ----------------------
                    1. Thêm mới sản phẩm
                    2. Xem danh sách sản phẩm
                    3. Cập nhật thông tin sản phẩm
                    4. Xoá sản phẩm
                    5. Thoát
                    -----------------------------------------------------------------------
                    Lựa chọn của bạn
                    """);
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("""
                            Chon loai
                            1. vat ly
                            2. ky thuat so 
                            """);
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("nhap id: ");
                    String id = sc.nextLine();
                    System.out.print("nhap ten: ");
                    String name = sc.nextLine();
                    System.out.print("nhap gia: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print(type == 1 ? "nhap trong luong: " : "nhap dung luong: ");
                    double extra = Double.parseDouble(sc.nextLine());
                    db.addProduct(ProductFactory.createProduct(type, id, name, price, extra));
                    break;
                case 2:
                    db.getAllProducts().forEach(Product::displayInfo);
                    break;
                case 3:
                    System.out.print("nhap id : ");
                    String updateId = sc.nextLine();
                    Product p = db.findById(updateId);
                    if (p != null) {
                        System.out.print("ten moi: "); p.setName(sc.nextLine());
                        System.out.print("gia moi: "); p.setPrice(Double.parseDouble(sc.nextLine()));
                    } else {
                        System.out.println("khong thay san pham");
                    }
                    break;

                case 4:
                    System.out.print("nhap id: ");
                    if (db.deleteProduct(sc.nextLine())){
                        System.out.println("da xoa san pham");
                    } else {
                        System.out.println("khong thay san pham");
                    }
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh");
                    return;
                default:
                    System.out.println("khong thuoc menu");
            }
        }
    }
}