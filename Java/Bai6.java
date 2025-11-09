import java.util.Scanner;

public class Bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Hay nhap so a:");
        double a = sc.nextDouble();
        System.out.println("Hay nhap so b: ");
        double b = sc.nextDouble();
        if(b == 0) throw new Exception("So chia phai khac 0");
        System.out.println("a/b="+(a/b));
        } catch(Exception e){
            System.out.println(e);
        }
    }

    for(int i = 0; i<n-1; i++)
        for(int j = 0; j<n; j++)
         if(arr[i] == arr[j]){
            remove(arr[j--])
            n--;
         }
}
