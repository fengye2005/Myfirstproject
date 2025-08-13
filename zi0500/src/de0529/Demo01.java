package de0529;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Demo01 {
    public static void main(String[] args) {
            ArrayList<String> list = new ArrayList<>();


            Collection<String> collection = new ArrayList<>();

            System.out.println(collection.size());
            collection.add("apple");
            collection.add("banana");


            list.addAll(collection);
            System.out.println(list.size());
            int index = 0;
            list.addAll(index, collection);
            System.out.println(list.size());

            List<String> collection1 = new ArrayList<>();
            List<String> collection2 = new ArrayList<>();
            int index0 = 0;
            collection1.addAll(index0, collection2);


            System.out.println(collection.size());
            System.out.println(collection.toString());
            if (collection.size() >= 1) {
                ((ArrayList<String>)collection).add(1, "java");
            } else {
                System.out.println("Cannot add element at index 1 because the list is too small.");
            }
            System.out.println(collection.toString());


            ((ArrayList<String>)collection).add(1, "java");
            System.out.println(collection.toString());
            collection.addAll(collection);
            System.out.println(collection.toString());
                    ((ArrayList<String>)collection).addAll(2, collection);
            System. out.println(collection.toString());

            //去第一个java
            System.out.println(collection.toString());
            collection.remove("java");
            System.out.println(collection.toString());

             //去banana
            ((ArrayList<String>)collection).remove(1);
            System.out.println(collection.toString());
            Collection<String> reStr=new ArrayList<>();
            reStr.add("banana");
            collection.removeAll(reStr);
            System.out.println(collection.toString());

             //第一换list
            ((ArrayList<String>)collection).set(0,"list");
            System.out.println(collection.toString());
            System.out.println(((ArrayList<String>)collection).get(0));


            //迭代
            Iterator<String> iterator = collection.iterator();
            while (iterator.hasNext()) {
                String next = iterator.next();
                System.out.print(next + "\t");
            }
            System.out.println();

            //foreach
            for (String v : collection) {
                System.out.print(v + "\t");
            }
            System.out.println();

            //索引遍历
            for (int i = 0; i < collection.size(); i++) {
                System.out.print(((List<String>) collection).get(i) + "\t");
            }
            System.out.println();

           //判断为空
           System. out.println(collection.isEmpty());

           //比较包含
           System.out.println(collection.contains("list" ));
           System. out. println(collection.containsAll(reStr));

           System.out.println(collection.equals( list ));


           //clear清除
           System.out.println(collection.size());
           collection.clear();
           System.out.println(collection.size());


    }
}
