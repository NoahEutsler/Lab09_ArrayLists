import java.util.ArrayList;
import java.util.Scanner;
public class main {
    public static void main() {
        String whenQuit = "";
        String addOn = "";
        Scanner in = new Scanner(System.in);
        ArrayList<String> myArrList = new ArrayList<>();
        while (!addOn.equalsIgnoreCase("quit")) {
            System.out.println("Enter a person's first name (type quit to end this)");
            addOn = in.next();
            if (!addOn.equalsIgnoreCase("quit")) {
                myArrList.add(addOn);
            }
        }
        int arrSize = myArrList.size();
        System.out.print("You have added " + arrSize + " names. Here is a list of them: ");
        for(int i = 0; i < arrSize; i++) {
            System.out.print(myArrList.get(i) + " ");
        }
        System.out.print(".");
    }
}
