package main.java.com.pratique01;

import main.java.com.pratique01.view.MessageManager;

import java.util.Scanner;

public class Main {

    static {
        MessageManager.chooseLanguage();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== " + MessageManager.getMessage("menu.title") + " ===");
        System.out.println("1 - " + MessageManager.getMessage("menu.create.account"));
        System.out.println("2 - " + MessageManager.getMessage("menu.login"));
        System.out.print(MessageManager.getMessage("menu.chosse.option") + ": ");

        int option = scanner.nextInt();

        switch (option) {
            case 1:
                System.out.println("Você escolheu: Cadastrar");
                break;
            case 2:
                System.out.println("Você escolheu: Olhar");
                break;
            default:
                System.out.println("Opção inválida");
        }
    }
}