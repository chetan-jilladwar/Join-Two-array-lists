import java.util.ArrayList;

public class A15 {

	public static void main(String[] args) {
ArrayList<String> al=new ArrayList<>();
		
		al.add("Red");
		al.add("Green");
		al.add("Black");
		al.add("White");
		al.add("Pink");
		System.out.println(al);
		ArrayList<String> al1=new ArrayList<>();
		al1.add("Red");
		al1.add("Green");
		al1.add("Black");
		al1.add("Pink");
		al1.addAll(al);
		System.out.println(al1);
	}
}
