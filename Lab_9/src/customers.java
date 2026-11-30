public class customers {
        private int customer_id;
        private String name;

        public customers(int customer_id, String name) {
            this.customer_id= customer_id;
            this.name = name;
        }

        public int getCustomer_id() {
            return customer_id;
        }

        public void setCustomer_id(int customer_id) {
            this.customer_id = customer_id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        void display_customer(){
            System.out.println("Customer ID: " + getCustomer_id());
            System.out.println("Name: " + getName());

        }
    }

