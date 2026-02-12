package webDriver;
import java.util.*;

public class vectorall {
	public static void main(String[] args) {
		Vector<String> a= new Vector<>();
		a.add("hii");
    	a.add("hello");
		a.add("maa");
		a.add("paa");
		System.out.println(a);
		
		Vector<String> b = new Vector<>();
		b.add("maa");
		b.add("paa");
		b.add("mee");
		
		System.out.println(b);
		System.out.println("--------adding---------");
		System.out.println(a.addAll(b));
		System.out.println(b);
		
		a.add(2,"maa");
		System.out.println(a);
		
		System.out.println(a.addAll(2, b));
		
		for(String ele : a) {
			System.out.println(ele);
		}
		     System.out.println("--------Accessing---------");
		//iterator()
		
				Iterator<String> a1 = a.iterator();
				while(a1.hasNext()) {
					System.out.println(a1.next());
				}
				
				System.out.println("listiterator method");
				ListIterator<String> a2 = a.listIterator();
				while (a2.hasNext()) {
					System.out.println(a2.next());
				}
				
				//list iterator(int index)
				//forward traversal
				System.out.println("list interator forward traveresal");
				ListIterator<String> a3 = a.listIterator();
				while (a3.hasNext()) {
					System.out.println(a3.next());
				}
				
				//backward traversal
				System.out.println("backward travesal");
				ListIterator<String> a4 = a.listIterator(a.size());
				while(a4.hasPrevious()) {
					System.out.println(a4.previous());
				}
				
				//get(int index)
				System.out.println(a.get(2));
				
				//forward trversal
				
				for(int x= 0;x<a.size();x++) {
					System.out.println(a.get(x));
				}
				
				//backward traversal
				
				System.out.println("get backward");
				
				for (int x= a.size()-1;x>=0;x--) {
					System.out.println(a.get(x));
				}
				
				
				
				
				

				System.out.println("-------Searching----------");
				a.contains("paa");
				System.out.println(a.containsAll(b));
				System.out.println(a.indexOf("maa"));
				
				System.out.println(a.lastIndexOf("maa"));
				
				System.out.println("-------Sorting-------");
				Collections.sort(a);
				System.out.println(a);
				
				Collections.reverse(a);
				System.out.println(a);

				System.out.println("---------Removing -------------");
				//remove all
				a.removeAll(b);
				System.out.println(a);
				System.out.println(b);
				
			    //retain all
				a.retainAll(b);
				System.out.println(a);
				
				
				//clear
				a.clear();
				System.out.println(a);
				System.out.println(a.isEmpty());
				
				
		}

}
