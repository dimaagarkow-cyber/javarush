package ru.javarush.agarkov.cryptoanalizer.constants;

import java.io.File;
import java.util.Locale;

public class Constants {
   private static final String rus = "ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ";
   private static final String eng = "QWERTYUIOPASDFGHJKLZXCVBNM";
   private static final String cypher ="0123456789";
   private static final String z = "!@#$%^&*()[]{}";
   public static final String ALPHABET = rus+eng+rus.toLowerCase(Locale.ROOT)+eng.toLowerCase(Locale.ROOT) + cypher + z;
   public static final String TXT_FOLDER = System.getProperty("user.dir") + File.separator+"text" + File.separator;
}
