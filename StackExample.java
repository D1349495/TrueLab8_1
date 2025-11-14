import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * MyStack<T> 可以放任意類型物件
 */
class MyStack<T> {
    private ArrayList<T> list;

    public MyStack() {
        list = new ArrayList<>();
    }

    /** 將 item 放入 stack 頂端 */
    public void push(T item) {
        list.add(item);
    }

    /** 移除並回傳 stack 頂端元素，若空則拋出例外 */
    public T pop() {
        if (list.isEmpty()) {
            throw new EmptyStackException();  // 改用標準 Stack 例外
        }
        return list.remove(list.size() - 1);
    }

    /** 回傳 stack 頂端元素但不移除，若空則拋出例外 */
    public T peek() {
        if (list.isEmpty()) {
            throw new EmptyStackException();
        }
        return list.get(list.size() - 1);
    }

    /** stack 是否為空 */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /** stack 元素個數 */
    public int size() {
        return list.size();
    }

    /** 清空 stack */
    public void clear() {
        list.clear();
    }

    /** 方便列印 stack */
    @Override
    public String toString() {
        return "MyStack" + list.toString();
    }
}


public class StackExample{
    public static void main(String[] args) {
        MyStack<Integer> stack = new MyStack<>();
        //do some test if needed
    }
}



//我的Junit測試會測這個Object，這邊以下請不要修改
//---------------------------------------------------------------------------------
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
//---------------------------------------------------------------------------------