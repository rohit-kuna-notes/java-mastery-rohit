package strings;

public class StringBuilderTest {
    public static void main(String[] args){

        StringBuilder sb=new StringBuilder("cool").reverse();
        sb.append("Rakesh");
        sb.append("Khanna");
        sb.length();

        StringBuffer s2=new StringBuffer();
        s2.append("Hi");
        s2.append("hello");

        System.out.println(s2);

        System.out.print(sb);
    }
}
