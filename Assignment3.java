public class Assignment3 {

    public static void main(String[] args) {

      
        double width = 5.5;
        double height = 3.2;

        double area = width * height;
        double perimeter = 2 * (width + height);

        System.out.println("Rectangle Area: " + area);
        System.out.println("Rectangle Perimeter: " + perimeter);
        System.out.println();

      
        int price = 500;
        float discountPercent = 10.5f;

        double discountAmount = (price * discountPercent) / 100;
        double finalPrice = price - discountAmount;

        System.out.println("Original Price: " + price);
        System.out.println("Final Price after Discount: " + finalPrice);
        System.out.println();

        
        int dailyWage = 500;
        int daysWorked = 20;

        int totalSalary = dailyWage * daysWorked;

        System.out.println("Daily Wage: " + dailyWage);
        System.out.println("Days Worked: " + daysWorked);
        System.out.println("Total Salary: " + totalSalary);
        System.out.println();

        
        int a = 10;
        int b = 20;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println();

      
        double celsius = 100;
        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Temperature in Celsius: " + celsius);
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);
    }
}
