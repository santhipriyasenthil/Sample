package collection;

import java.util.ArrayList;
import java.util.List;

public class ListProgram {
	public static void main(String[] args) {
		//syntax: interface ref.name=new class of List();
		List l1=new ArrayList();
		l1.add("Greens");
		l1.add("Greens");
		l1.add('G');
		l1.add(true);
		l1.add("Greens");
		//add
		System.out.println(l1);
		//Size - length
		int size = l1.size();
		System.out.println(size);
		//get(index) 
		Object get = l1.get(2); //Object - Super class
		System.out.println(get);
		//add(index,value)
		l1.add(1,"Technology");
		System.out.println(l1);
		//remove(index)
		Object remove = l1.remove(3);
		System.out.println(remove);
		//set(index,value)
		l1.set(2,"java");
		System.out.println(l1);
		//indexofValue
		int indexOf = l1.indexOf("java");
		System.out.println(indexOf);
		//lastindexof(value) - Greens last value index
		int lastIndexOf = l1.lastIndexOf("Greens");
		System.out.println(lastIndexOf);
		//contains(value) - Value is present or not
		boolean contains = l1.contains("java");
		System.out.println(contains);
		//isEmpty
		boolean empty = l1.isEmpty();
		System.out.println(empty);
		//addall
		//l1.addAll
		
	}		
	}