package lexico;
public class Main {
    public static void main(String[] args) {
        Token id = new Token("ID", "2");
        Token num = new Token("NUM", "3");
        Token parentese = new Token("LParentese", "(");

        System.out.println(id);
        System.out.println(num);
        System.out.println(parentese);
    }
    
}