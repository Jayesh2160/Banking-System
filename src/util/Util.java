package util;

public class Util {
    public static boolean isLoginValid(long accNo, String passKey)
    {
        return false;
    }

    public static void clrScr()
    {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
//for(int i=0;i<n.size();i++)
//        {
//            if(a[i].acc == accNo)
//        {
//            int index=i;
//            boolean is = (a[i].passkey.equals(passKey)) ? true:false;
//        }
//        }