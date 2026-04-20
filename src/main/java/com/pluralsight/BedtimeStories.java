package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class BedtimeStories {
    static  Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
       scanner();
       bufferedReader();

    }
    public static void  scanner (){

        String userInput;
        String print;
        System.out.println("Using Scanner.");
        System.out.println("please enter 1-3");
        userInput = scanner.nextLine();


        try {
            Scanner goldilocks = new Scanner(new File("src/main/resources/goldilocks.txt") );
            Scanner hanselAndGretel = new Scanner(new File("src/main/resources/hansel_and_gretel.txt"));
            Scanner maryHadALittleLamb = new Scanner(new File("src/main/resources/mary_had_a_little_lamb.txt"));
            switch (userInput){
                case "1"->{
                    System.out.println("You picked : Gold Locks ");
                    while (goldilocks.hasNext()){
                        print = goldilocks.nextLine();
                        System.out.println(print);
                    }
                }
                case "2"->{
                    System.out.println("You picked : Hansel and Gret ");
                    while (hanselAndGretel.hasNext()){
                        print = hanselAndGretel.nextLine();
                        System.out.println(print);
                    }
                }
                case  "3" -> {
                    System.out.println("You picked : Mary had a little lamb");
                    while (maryHadALittleLamb.hasNext()){
                        print = maryHadALittleLamb.nextLine();
                        System.out.println(print);
                    }
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
    public static void bufferedReader(){
        int userInput;
        String[] fileNames = {"src/main/resources/goldilocks.txt","src/main/resources/hansel_and_gretel.txt","src/main/resources/mary_had_a_little_lamb.txt"};
        System.out.println("Using buffer.");
        System.out.println("please enter 1-3");
        userInput = Integer.parseInt(scanner.nextLine())-1;
        try {
            FileReader files = new FileReader(fileNames[userInput]);
            BufferedReader myBufferReader =  new BufferedReader(files);
            String print;
            while ( myBufferReader.readLine()!= null){
                print = myBufferReader.readLine();
                System.out.println(print);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
