import java.util.Scanner;
public class products {
        private int product_id;
        private String product_name;
        private int price;
        private int quantity;

        public products(int product_id, String product_name, int price, int quantity) {
            this.product_id = product_id;
            this.product_name = product_name;
            this.price = price;
            this.quantity = quantity;
        }

        public int getProduct_id() {
            return product_id;
        }

        public void setProduct_id(int product_id) {
            this.product_id = product_id;
        }

        public String getProduct_name() {
            return product_name;
        }

        public void setProduct_name(String product_name) {
            this.product_name = product_name;
        }

        public int getPrice() {
            return price;
        }

        public void setPrice(int price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        void display_product() {
            System.out.println("Product ID: " + getProduct_id());
            System.out.println("Product Name: " + getProduct_name());
            System.out.println("Price: " + getPrice());
            System.out.println("Quantity: " + getQuantity());
        }
    }

