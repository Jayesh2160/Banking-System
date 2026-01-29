package presentation;

import util.Util;

public class MenuRenderer {
    InputRenderer inputRenderer = new InputRenderer();
    public void mainMenu()
    {
        System.out.println("-------Welcome to BOB!!!------");
        System.out.println("1. Login");
        System.out.println("2. Create Account");
        System.out.println("3. Exit");
        System.out.print("Enter your Choice: ");
        int choice = inputRenderer.getInteger();

        switch (choice)
        {
            case 1:
                loginMenu();
                break;
            case 2:
                createAccMenu();
                break;
            case 3:
                System.exit(0);
//                break;
            default:
                System.out.println("Invalid choice!!");
        }
    }
    private void createAccMenu()
    {
        System.out.print("Enter Full Name -> ");
        String fullName = inputRenderer.getString();
        inputRenderer.readChar();

        System.out.print("Enter Area Address -> ");
        String areaAddress = inputRenderer.getString();
        inputRenderer.readChar();

        System.out.print("Enter Pincode -> ");
        int pincode= inputRenderer.getInteger();

        System.out.print("Enter Dist -> ");
        String dist = inputRenderer.getString();
        inputRenderer.readChar();

        System.out.print("Enter State -> ");
        String state = inputRenderer.getString();
        inputRenderer.readChar();

        System.out.print("Enter Gender -> ");
        String gender = inputRenderer.getString();
        inputRenderer.readChar();

        System.out.print("Enter Mob.No. -> ");
        long mobNo = inputRenderer.getLong();

        System.out.print("Enter DOB (dd/mm/yyyy) -> ");
        String dob = inputRenderer.getString();
        inputRenderer.readChar();

        System.out.print("Enter Aadhar Number -> ");
        long aadharNo = inputRenderer.getLong();

        System.out.print("Enter PassKey -> ");
        String passKey = inputRenderer.getString();
        inputRenderer.readChar();

        System.out.print("Enter Account Type (Saving / Current) -> ");
        String accType = inputRenderer.getString().toUpperCase();
        inputRenderer.readChar();

        System.out.print("Enter Nominee (if any or NA) -> ");
        String nominee = inputRenderer.getString().toUpperCase();
        inputRenderer.readChar();
    }

    private void loginMenu()
    {
        System.out.print("Enter Account Number -> ");
        long accNo = inputRenderer.getLong();

        System.out.print("Enter PassKey -> ");
        inputRenderer.readChar();
        String passKey = inputRenderer.getString();

        if (Util.isLoginValid(accNo,passKey))
        {
            System.out.println("1. Account Services");
            System.out.println("2. Money Transaction");
            System.out.println("3. Transaction History");
            System.out.println("4. Loan & Interest  ");
            System.out.println("5. Security and Account Control  ");
            System.out.println("6. Log Out");
            System.out.println("Enter your Choice: ");
            int choice = inputRenderer.getInteger();
            switch (choice)
            {
                case 1:
                    accServiceMenu();
                    break;
                case 2:
                    moneyTransacMenu();
                    break;
                case 3:
                    transHistory();
                    break;
                case 4:
                    lniMenu();
                    break;
                case 5:
                    securityAccControlMenu();
                    break;
                case 6:
                    mainMenu();
                    break;
                default:
                    System.out.println("Invalid choice!!");
            }
        }
        else
        {
            System.out.println("Account number and passkey is wrong.");
            Util.clrScr();
            loginMenu();
        }

    }
    private void accServiceMenu()
    {

    }
    private void moneyTransacMenu()
    {

    }

    private void transHistory()
    {

    }
    private void lniMenu()
    {

    }
    private void securityAccControlMenu()
    {

    }

}
