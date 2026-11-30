//class Info{
//        int roll_num = 14;
//        String name = "Fizza";
//}
//public class Main{
//    public static void main(String[] args) {
//
//        Info obj = new Info();
//        System.out.println();
//        System.out.println("Name: " + obj.name);
//        System.out.println("Roll No: " + obj.roll_num);
//    }
//}

class Info{
    int roll_num ;
    String name;

    public Info(int roll_num, String name) {
        this.roll_num = roll_num;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Info{" +
                "roll_num=" + roll_num +
                ", name='" + name + '\'' +
                '}';
    }
}
public class Main{
    public static void main(String[] args) {

        Info i = new Info(14, "Fizza");
        System.out.println(i);
    }
}