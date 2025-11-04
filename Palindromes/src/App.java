public class App {
    public static void main(String[] args) throws Exception {
        ArrayStack<Integer> myStack = new ArrayStack<>();
        System.out.print("El texto: Anita lava la tina es: ");
        System.out.println(myStack.isPalindrome("Anita lava la tina"));

        System.out.print("El texto: Hola es: ");
        System.out.println(myStack.isPalindrome("Hola"));

        System.out.print("El texto: aibofobia es: ");
        System.out.println(myStack.isPalindrome("aibofobia"));

        System.out.print("El texto: guau es: ");
        System.out.println(myStack.isPalindrome("guau"));
    }
}
