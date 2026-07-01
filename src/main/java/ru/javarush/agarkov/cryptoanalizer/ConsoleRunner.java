package ru.javarush.agarkov.cryptoanalizer;

import java.util.Arrays;
import java.util.Locale;

public class ConsoleRunner {
    public static void main(String[] args) {
        String rus = "ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ";
        String eng = "QWERTYUIOPASDFGHJKLZXCVBNM";
        String cypher ="0123456789";
        String z = "!@#$%^&*()[]{}";
        String alphabet = rus+eng+rus.toLowerCase(Locale.ROOT)+eng.toLowerCase(Locale.ROOT) + cypher + z;

        Application application = new Application();
        Result result = application.run(args);
        System.out.println(result);
    }
}

//int key = 123; //< args
//String text = "Привет медвед!"; //< args
//String result = "......"; //< args
