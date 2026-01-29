package presentation;

import java.util.Scanner;

public class InputRenderer {
    Scanner s = new Scanner(System.in);

    int getInteger()
    {
        return s.nextInt();
    }

    long getLong()
    {
        return  s.nextLong();
    }

    double getDouble()
    {
        return s.nextDouble();
    }

    String getString()
    {
        return s.nextLine();
    }

    void readChar()
    {
        s.next();
    }

}
