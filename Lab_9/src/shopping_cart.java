public class shopping_cart {
        private products p1;
        private products p2;

        void addProduct(products p){
            if (p1 == null){
                p1 = p;
            }
            else {
                p2 = p;
            }

        }
        void display_cart(){
            if (p1 != null){
                p1.display_product();
            }
            if (p2 != null){
                p2.display_product();
            }
        }
}
