import java.util.Arrays;

public class ArrayStack<T> implements MyStack<T> {

    private Object[] data;
    private int top; 

    public ArrayStack(){ //Constructor 1: invoca al constructor 2 pasando un 10
        this(10);
    }
    public ArrayStack(int initialCapacity){ //Constructor 2, inicializa el arreglo

        this.data = new Object[initialCapacity];
    }

    @Override
    public void push(T value) {
        //top vale 0
        this.data[top++] = value;
        //top vale su valor + 1
    }

    @SuppressWarnings("unchecked") //Quita los errores en amarillo
    @Override
    public T pop() {
        if (isEmpty()){
            System.out.println("No hay elementos en la Stack");
            return null;
        }
        T value = (T) data[--top]; //obteniendo el ultimo elemento de la stack
        data[top] = null;
        return value;
    }

    @SuppressWarnings("unchecked")
    @Override
    public T peek() {
        if (isEmpty()){
            System.out.println("La pila esta vacia, no puedes obtener ningun elemento");
            return null;
        }
        return (T) data[top];
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public int size() {
        return top;
    }

    @Override
    public void clear() {
        for (int i = 0; i < top; i++) {
            data[i] = null;
        }
        top = 0;
    }

    public void addCapacity(){
        if (top == data.length){ //Si el arreglo esta lleno, vamos a aumentar la capacidad
            int newCap = data.length*2;
            //Crear nuevo arreglo para pasarle los datos que estan actualmente al nuevo
            data = Arrays.copyOf(data, newCap);
        }
    }
    @Override
    public void printStack() {
        if (isEmpty()){
            System.out.println("Esta Vacia, agrega elementos a la pila");
            return;
        }
        System.out.println("La pila tiene: ");
        for (int i = top - 1; i >= 0; i--){
            System.out.println(data[i]);
        }
    }

    public boolean isPalindrome(String text){
        text = text.toLowerCase(); //Investigue como hacer que no afecten los simbolos o mayusculas y vi que "toLowerCase" sirve para hacer todas minusculas

        String soloTexto = "";

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') { 
                soloTexto += c;
            }
        }

        ArrayStack<Character> stack = new ArrayStack<>(soloTexto.length());

        for (int i = 0; i < soloTexto.length(); i++) {
            stack.push(soloTexto.charAt(i));
        }

        for (int i = 0; i < soloTexto.length(); i++) {
            if (soloTexto.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }

}