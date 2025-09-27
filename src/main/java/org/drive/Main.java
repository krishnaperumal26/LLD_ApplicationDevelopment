package org.drive;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
       public static void main(String[] args) {

//        int a = 5;
//        int b = 05;
//        Integer c = a;
//    Map<StringBuffer, Integer> map = new HashMap<>();
//    StringBuffer buffer = new StringBuffer();
//    buffer.append("KP");
//    map.put(buffer, 26);

//           double a = 5.0;
//           float b = 5.0f;
//           int c = 5;
//           System.out.println(b==c);

           Map<String, Integer> map = new HashMap<>();
           map.put("Apple", 1);
           map.put("Banana", 2);
           map.put("Orange", 3);

           for (Map.Entry<String, Integer> entry : map.entrySet()) {
               String key = entry.getKey();
               Integer value = entry.getValue();
               System.out.println("Key: " + key + ", Value: " + value);
           }

           Map<String, Integer> maps = new HashMap<>();
           for(Map.Entry<String,Integer> entry : maps.entrySet())
           {

           }




//        List<String> availableBerths  =new ArrayList<>();
//        int berthsize = 63;
//        int n = 0;
//        List<String> berthTemplate = Arrays.asList("L","M","U");
//        while(n<berthsize)
//        {
//            availableBerths.add(berthTemplate.get(n%3));
//            n++;
//        }
//
//        System.out.println("Availabel berth list : "+availableBerths);

    }
}