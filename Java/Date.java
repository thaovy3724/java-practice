import java.util.Scanner;

public class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year){
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public void setDate(int day, int month, int year){
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    public static void isValidDate (int day, int month, int year) throws IllegalAccessException{
        boolean isValid = true;
        // year
        if(year < 1 || year > 9999) isValid = false;
        // month
        else if(month < 1 || month > 12) isValid = false;
        // day
        else if(day<1) isValid = false;
        else if(month == 2 && ((year/4==0 && year/100!=0 && day>29) || day>28))
                isValid = false;
        else switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                if(day > 31) isValid = false;
                break;
            default:
                if(day>30) isValid = false;
                break;
        }
        if(!isValid) throw new IllegalArgumentException();
    }

    public void setDay(int day){
        this.day = day;
    }

    public void setMonth(int month){
        this.month = month;
    }

    public void setYear(int year){
        this.year = year;
    }

    public int getDay(){
        return day;
    }

    public int getMonth(){
        return month;
    }

    public int getYear(){
        return year;
    }

    public void display(){
        System.out.println(day+"-"+month+"-"+year);
    }

}
