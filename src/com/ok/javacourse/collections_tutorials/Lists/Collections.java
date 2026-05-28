package com.ok.javacourse.collections_tutorials.Lists;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Collections {
    public static void main(String[] args)  {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list.size());
        for (Integer integer : list) {
            System.out.println(integer);
        }

        System.out.println(list.contains(3));
        list.remove(2);
//      this adds the data in between the list
        list.add(1, 4);
//      this replaces the data on specified index
        list.set(1,5);

// There is no direct way to access the capacity of list but we can do that using reflection in java
// Below code is the way to see the capacity on the list but for that we need to create a configuration file with vm options "--add-opens java.base/java.util=ALL-UNNAMED"
// Otherwise, it will throw error. Also use some throws exceptions to see the capacity of list on main function. Thats why commenting below code as it will not work without a configutation

//        Field field = ArrayList.class.getDeclaredField("elementData");
//        field.setAccessible(true);
//        Object[] elementData = (Object[]) field.get(list);
//
//        System.out.println(elementData.length);

//     Arrays.asList returns a fixed size list so we can not add or remove but can set things
        List<String> list1 = Arrays.asList("Wednesday", "Thursday");
        list1.set(1,"Friday");
        System.out.println(list1);

        List<Integer> integers = List.of(1, 2, 3);
//       Below line will throw error because list.of returns unmodifiable list so you can not add, set or remove from the list.
//        integers.add(3,1);

        List<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(2);
        list2.add(5);
        list2.add(42);
//      If you try to remove 2 from list 2 then it will remove 5 because in remove method we are sending the index, to avoid this we need to explicitly cast it in the datatype of list to specify it.
        list2.remove(Integer.valueOf(2));

        Integer[] array = list2.toArray(new Integer[0]);

        List<String> fruits = new ArrayList<>();
        fruits.add("banana");
        fruits.add("apple");
        fruits.add("guava");

        //java.util.Collections.sort(fruits);
        // fruits.sort(null);

        fruits.sort((a,b) -> a.compareTo(b));
        System.out.println(fruits);


    }
}

class StringLengthComparator implements Comparator<String>{
    @Override
    public int compare(String o1, String o2) {
        return o1.length() - o2.length();
    }
}
