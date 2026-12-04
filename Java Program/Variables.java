//In Java, OOP files are blueprints, or templates for your programs

//Access modifier(keyword), class (keyword), class name (identifier)
public class Variables{

    //Main method that invokes your Java programs
    //Access modifier, can be used in multiple places, main method is simply invoked when we run the program
    //void is the return type - we are not returning anything (it is void)
    //main - is the method name
    //String[] - denotes a parameter that is a string array
    //args - arguments that we can pass into main method to invoke

    public static void main(String[] args) {
        int x = 5;
        int a = 1, b = 2, c = 3;
        String name = "Sam";

        //System class has an out object where the print or println method can be referenced to print in the console
        System.out.println(x + a + b + c + name);
    }
}
