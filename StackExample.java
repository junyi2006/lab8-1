import java.util.LinkedList;

class MyStack<T> {

    // 使用 JCF 的 LinkedList 當底層儲存（符合老師要求：可使用或繼承任意 JCF class）
    private LinkedList<T> stack;

    public MyStack() {
        stack = new LinkedList<>();
    }

    public void push(T item) {
        stack.addLast(item);  // 尾端代表 stack top
    }

    public T pop() {
        if (stack.isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        return stack.removeLast(); // 移除並返回最上層元素
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public int size() {
        return stack.size();
    }
}


public class StackExample {
    public static void main(String[] args) {
        MyStack<Integer> stack = new MyStack<>();
        // do some test if needed
    }
}


//-----------------------------------------------------------
// 以下老師說不要修改
//-----------------------------------------------------------
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
