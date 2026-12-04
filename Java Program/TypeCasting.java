public class TypeCasting {

    public static void main(String[] args) {
        int x = 15;
    double y = x;
    
    System.out.println(y);
    double price = 19.99;

    // Casting a product price from double to int removes the decimal part, so $19.99 would become $19 and could
    // cause incorrect prices or totals in an e-commerce website.
    
    int whole = (int) price;
    
    System.out.println(whole);
    String num = "54";
    int parsed = Integer.parseInt(num);
    System.out.println(parsed + 6);


    double gpa = 3.74;
    int rounded = (int) gpa;
    
    int score = 83;
    String text = String.valueOf(score);
    int back = Integer.parseInt(text);
    System.out.println(rounded);
    System.out.println(text + back);
    }
}