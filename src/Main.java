//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main
{

    public static void main(String[] args)
    {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please Enter User Name : ");
        String userName = scanner.nextLine();

        System.out.println("Please Enter Password : ");
        String password = scanner.nextLine();

        System.out.println(userName + "\n" + password);


    }

}