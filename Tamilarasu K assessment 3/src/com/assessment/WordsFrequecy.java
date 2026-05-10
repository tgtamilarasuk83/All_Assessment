package com.assessment;

import java.io.*;
import java.util.*;

public class WordsFrequecy {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        try {
        	
            BufferedReader buff = new BufferedReader(new FileReader("words.txt"));
            

            String line;

            while ((line = buff.readLine()) != null) {

                String[] words = line.split(" ");

                for (String W : words) {

                    if (!W.trim().isEmpty()) {

                        if (map.containsKey(W)) {
                            map.put(W, map.get(W) + 1);
                        } else {
                        	
                        	
                            map.put(W, 1);
                        }
                    }
                }
            }

            
            
            
            buff.close();

            for (String key : map.keySet()) {
            	
                System.out.println(key+":"+ map.get(key));
            }

            System.out.println("Unique words:"+ map.size());

      
        } catch (IOException e) {
        	System.out.println("Error :  words.txt not found");
           
        }
    }
}
