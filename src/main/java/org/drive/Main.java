package org.drive;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<String> availableBerths  =new ArrayList<>();
        int berthsize = 63;
        int n = 0;
        List<String> berthTemplate = Arrays.asList("L","M","U");
        while(n<berthsize)
        {
            availableBerths.add(berthTemplate.get(n%3));
            n++;
        }

        System.out.println("Availabel berth list : "+availableBerths);

    }
}