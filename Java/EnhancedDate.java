import java.util.Vector;
import java.util.Scanner;

public class EnhancedDate extends Date{
    public EnhancedDate(int day, int month, int year){
        super(day, month, year);
    }

    public boolean isLeapYear(){
        int year = getYear();
        // nam nhuan la nam chia het cho 4 nhung khong chia het cho 100
        if(year/4 == 0 && year/100 != 0) return true;
        return false;
    }

    public Date prevDay(){
        int day = getDay();
        int month = getMonth();
        int year = getYear();
        if(day != 1) day--;
        else{
            switch (month) {
                case 1:
                    day = 31;
                    month = 12;
                    year--;
                    break;
                case 3:
                if(isLeapYear()) day = 29;
                break;
                case 2:
                case 4:
                case 6:
                case 8:
                case 9:
                case 11: day = 31; break;
                default: day = 30; break;
            }
            month--;
        }
        setDate(day, month, year);
        return this;
    }

    public Date nexDate(){
        int day = getDay();
        int month = getMonth();
        int year = getYear();
        
        if(day>=1 && day<28) day++;
        else{
            switch (day) {
                case 1, 3, 5, 7, 8, 10, 12:
                    if(day == 31){
                        day = 1;
                        if(month==12){
                            month=1;
                            year++;
                        }
                        else month++;
                    }
                    break;
                case 2:
                    if((isLeapYear() && day==29) || day==28){
                        day = 1;
                        month++;
                    }
                    break;
                case 4, 6, 9, 11:
                    if(day == 30){
                        day = 1;
                        month++;
                    }
                    break;
            }
        }
        setDate(day, month, year);
        return this;
    }

    public int compareTo(Date d){
        int year = getYear();
        int d_year = getYear();
        int result = 0;
        if(year > d_year) result = 1;
        else if(year < d_year) result = -1;
        else{
            int month = getMonth();
            int d_month = getMonth();
            if(month > d_month) result = 1;
            else if(month < d_month) result = -1;
            else{
                int day = getDay();
                int d_day = getDay();
                if(day > d_day) result = 1;
                else if(day < d_day) result = -1;
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Cau a:
        Vector<Date> days = new Vector<Date>();
        System.out.println("Nhap so ngay: ");
        int n = sc.nextInt();
        int d = 0;
        int m = 0;
        int y = 0;
        for(int i=0; i<n; i++){
            System.out.println("Ngay thu "+i);
            System.out.println("Nhap ngay: ");
            d = sc.nextInt();
            System.out.println("Nhap thang: ");
            m = sc.nextInt();
            System.out.println("Nhap nam: ");
            y = sc.nextInt();
            try{
                Date.isValidDate(d, m, y);
                days.add(new Date(d, m, y));
            } catch(Exception e){
                System.out.println("Ngay khong hop le");
            }
            
        }

        //Cau b:
        for (Date date : days) {
            if(date.isLeapYear())
        }

    }
}
