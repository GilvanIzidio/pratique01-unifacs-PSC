package main.java.com.pratique01.view;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Locale;
import java.util.Scanner;

public class MessageManager {
    private static Properties messages;
    private static Locale currentLocale = new Locale("pt", "BR");
    private static final Scanner scanner = new Scanner(System.in);

    static {
        loadMessages();
    }

    private static void loadMessages() {
        messages = new Properties();
        String fileName = "messages_" + currentLocale.getLanguage() + ".properties";

        try {
            InputStream input = MessageManager.class.getResourceAsStream(fileName);

            if (input == null) {
                input = MessageManager.class
                        .getResourceAsStream("messages.properties");
            }

            if (input != null) {
                messages.load(input);
                input.close();
            }

        } catch (IOException e) {
            System.err.println("Error when load messages : " + e.getMessage());
        }
    }

    public static String getMessage(String key) {
        return messages.getProperty(key, key);
    }

    public static void setLocale(Locale locale) {
        currentLocale = locale;
        loadMessages();
    }

    public static void chooseLanguage() {
        System.out.println("=== " + MessageManager.getMessage("language.title") + " ===");
        System.out.println("1 - " + MessageManager.getMessage("language.portuguese"));
        System.out.println("2 - " + MessageManager.getMessage("language.english"));

        int option = scanner.nextInt();

        switch (option) {
            case 1:
                setLocale(new Locale("pt", "BR"));
                break;
            case 2:
                setLocale(new Locale("en", "US"));
                break;
        }
    }
}