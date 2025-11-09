import java.util.Scanner;

class BaiTap{
    static Scanner sc = new Scanner(System.in);
// 1. Viết chương trình tính tổng của các chữ số của một số nguyên n trong java. Số nguyên 
// dương n được nhập từ bàn phím.
    private static void Bai1() {
        System.out.println("Hay nhap mot so nguyen");
        int n = sc.nextInt();
        int k = 0;
        while(n!=0){
            k = k+ n%10;
            n/=10;
        }
        System.out.println("Tong cac chu so la: "+ k);
    }
// 2. Viết chương trình chuyển đổi số nguyên dương n từ hệ thập phân sang hệ nhị phân. 
    private static void Bai2(){
        System.out.println("Hay nhap mot so nguyen");
        int n = sc.nextInt();
        String binary = "";
        do{
            binary=(n%2) + binary;
            n/=2;
        }
        while(n!=0); 
        System.out.println("Chuoi nhi phan: "+ binary);
    }
// 3. Viết chương trình liệt kê tất cả số nguyên tố có 5 chữ số trong java. 
    private static void Bai3(){
        boolean isPrime;
        for(int i=10000; i<=99999; i++){
            isPrime = true;
            for(int j=2; j<=Math.sqrt(j); j++)
                if(i%j==0){
                    isPrime = false;
                    break;
                }
            if(isPrime) System.out.print(i+"; ");
        }
    }
// 4. Nhập một mảng số nguyên a0, a1, a2, ..., an-1. In ra màn hình các phần tử xuất hiện trong 
// mảng đúng 1 lần. 
    private static void Bai4(){
        System.out.println("Hay nhap so luong phan tu : ");
        int n = sc.nextInt();
        System.out.println("Hay nhap cac phan tu cua mang");
        int a[] = new int[n];
        System.out.println("Cac phan tu xuat hien trong mang dung 1 lan");
        for(int i=0; i<n; i++)
            a[i] = sc.nextInt();
        // Cach 1:
        int count;
        for(int i=0; i<n; i++){
            count = 0;
            for(int j=0; j<n; j++)
                if(a[i]==a[j]) count++;
                if(count==1) System.out.println(a[i]+"; ");
        }
    }
// 5. Viết chương trình thực hiện nhập một xâu ký tự và tìm từ dài nhất trong xâu đó. Từ đó 
// xuất hiện ở vị trí nào? 
    private static void Bai5(){
        System.out.println("Hay nhap mot cau: ");
        String sentence = sc.nextLine();
        String arr[] = sentence.split("[\s]");
        String max_str = "";
        int max_len = 0;
        int len;
        for (String str: arr){
            len = str.length();
            if(len > max_len){
                max_str = str;
                max_len = len; 
            }
        }
        System.out.println("Vi tri can tim: "+sentence.indexOf(max_str));
    }

    public static void main(String[] args) {
        System.out.println("Menu");
        System.out.println("1. Viết chương trình tính tổng của các chữ số của một số nguyên n trong java.");
        System.out.println("2. Viết chương trình chuyển đổi số nguyên dương n từ hệ thập phân sang hệ nhị phân.");
        System.out.println("3. Viết chương trình liệt kê tất cả số nguyên tố có 5 chữ số trong java.");
        System.out.println("4. Nhập một mảng số nguyên a0, a1, a2, ..., an-1. In ra màn hình các phần tử xuất hiện trong mảng đúng 1 lần");
        System.out.println("5. Viết chương trình thực hiện nhập một xâu ký tự và tìm từ dài nhất trong xâu đó");

        System.out.println("Moi ban nhap lua chon");
        int luachon = sc.nextInt();
        switch (luachon) {
            case 1: Bai1(); break;
            case 2: Bai2(); break;
            case 3: Bai3(); break;
            case 4: Bai4(); break;
            case 5: Bai5(); break;
        }
    }
}

