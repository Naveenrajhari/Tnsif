package com.tnsif.collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {

    public static void main(String[] args) {

        List<Object> list1 = new ArrayList<>();
        System.out.println("Size: " + list1.size());
        System.out.println("Is list empty: " + list1.isEmpty());

        list1.add(10);
        list1.add(20);
        list1.add(true);
        list1.add(false);
        list1.add(20);
        list1.add("Hello");
        list1.add(56.72);
        list1.add(20);
        list1.add(5, "Hi");
        list1.add(20);

        System.out.println("List is: " + list1);

        System.out.println("Does list contain 15? " + list1.contains(15));

        list1.remove(false);
        System.out.println("List after removing false: " + list1);

        System.out.println("Element at 5th Position is: " + list1.get(5));

        System.out.println("Element Removed (last occurrence of 20): " + list1.remove(list1.lastIndexOf(20)));
        System.out.println("Element Removed (first occurrence of 20): " + list1.remove(list1.indexOf(20)));

        list1.clear();
        System.out.println("List after clear: " + list1);

        
        List<String> names = new ArrayList<>();

        names.add("Sandhiya");
        names.add("Swetha");
        names.add("Janani");
        names.add("Giridharan");
        names.add("Shruthi");

        System.out.println("Name List: " + names);

        Collections.reverse(names);
        System.out.println("Reversed Name List: " + names);

        Collections.sort(names);
        System.out.println("Sorted Name List: " + names);

        Collections.reverse(names);
        System.out.println("Reversed Sorted Name List: " + names);

    }
}
