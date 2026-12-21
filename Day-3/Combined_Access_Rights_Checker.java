// 10. Combined Access Rights Checker (View, Edit, Delete)
// Scenario
// At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
// Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
// Flag Weights: View = 1, Edit = 2, Delete = 4.
// Separate Checks: Report Yes or No for View, Edit, and Delete independently.
// Problem Requirement
// Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
// Sample Input
// Permission Code: 5
// Sample Output
// Code 5 -> View: Yes | Edit: No | Delete: Yes
import java.util.Scanner;
public class Combined_Access_Rights_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the permission code:");
        int code = sc.nextInt();
        if (code < 1 || code > 7) {
            System.out.println("Invalid permission code");
        } else {
            String view = (code & 1) != 0 ? "Yes" : "No";
            String edit = (code & 2) != 0 ? "Yes" : "No";
            String delete = (code & 4) != 0 ? "Yes" : "No";
            System.out.println("Code " + code +" -> View: " + view +" | Edit: " + edit +" | Delete: " + delete);
        }
        sc.close();
    }
}

