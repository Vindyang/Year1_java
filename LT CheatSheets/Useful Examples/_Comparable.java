import java.util.*;

public class _Comparable implements Comparable<_Comparator>{

    private int num;
    private String name;

    public _Comparator(String name, int num){
        this.name = name;
        this.num = num;
    }

    public int getNum(){
        return this.num;
    }
    public String getName(){
        return this.name;
    }

    public int compareTo(_Comparable anotherNote){
       
        int result = this.name.compareTo(anotherNote.name);

        if (result < 0) {
            System.out.println(this.name + " comes before " + anotherNote.name);
        } else if (result > 0) {
            System.out.println(this.name + " comes after " + anotherNote.name);
        } else {
            System.out.println(this.name + " is equal to " + anotherNote.name);
        }

        return result;
         //return Integer.compare(this.num, anotherNote.num);
         //return Double.compare(num, anotherNote.num);
    }

    public String toString(){
        return "name: " + this.name + " num: " + this.num;
    }

    public static void main(String[] args) {
        List<_Comparable> newList = new ArrayList<>();
        newList.add(new _Comparable("a", 1));
        newList.add(new _Comparable("b", 2));
        Collections.sort(newList);
        System.out.println(newList);
    }
}