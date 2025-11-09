import java.util.Scanner;

// sap xep tu nho toi lon
public class Sort {
    public static void xuat(int[] a, int n){
        System.out.println("----------------");
        System.out.println("Mang da sap xep: ");
        for(int i=0; i<n; i++)
            System.out.println(a[i]);
    }

    // Insertion sort
    public static void insertSort(int[] a, int n){
        int tmp;
        for(int i=0; i<n-1; i++)
            for(int j=i+1; j<n; j++)
                if(a[i] > a[j]){
                    tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
    }

    // Buble sort
    public static void bubleSort(int[] a, int n){
        int tmp;
        for(int i=1; i<n; i++)
            for(int j=0; j<n-i; j++)
                if(a[j] > a[j+1]){
                    tmp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = tmp;
                }
    }

    // merge sort
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // nhap mang
        System.out.println("Hay nhap n");
        int n = sc.nextInt();
        int[] a = new int[n];
        int tmp;
        for(int i = 0; i<n; i++){
            System.out.println("Nhap phan tu: ");
            a[i] = sc.nextInt();
        }

        //insertSort(a, n); //insertion sort
        bubleSort(a, n);

        xuat(a,n);
    }
}
