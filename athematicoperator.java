
public class athematicoperator
{
    public static void main(String[] args) {
        
        // Arithmetic
        int a = 10, b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        // Assignment
        int x = 5;
        x += 3;
        x -= 2;

        // Relational
        System.out.println(a > b);
        System.out.println(a == b);

        // Logical
        System.out.println((a > b) && (a > 0));

        // Unary
        int c = 5;
        c++;
        c--;

        // Bitwise
        System.out.println(a & b);
        System.out.println(a | b);

        // Ternary
        String result = (a > b) ? "A is bigger" : "B is bigger";
        System.out.println(result);
    }
}