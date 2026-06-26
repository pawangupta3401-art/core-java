package pawan;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
	public static void main(String[] args) {
		LinkedHashSet<String> names = new LinkedHashSet<String>();
		names.add("aditya");
		names.add("rahul");
		names.add("pawan");
		names.add("aditya");
		names.add("rohan");
		System.out.println(names);
	}

}