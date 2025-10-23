import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your height in meters : ");
            float heightTsitarenka = scanner.nextFloat();
            
            System.out.print("Enter your weight in kilograms: ");
            float weightTsitarenka = scanner.nextFloat();
            
            float bmi = (float)(weightTsitarenka / Math.pow(heightTsitarenka, 2));
            
            bmi = Math.round(bmi * 100f) / 100f;
            
            
            String category;
            
            if (bmi >= 16.00 && bmi <= 16.99) {
                category = "Starvation";
            } else if (bmi >= 17.00 && bmi <= 18.49) {
                category = "Underweight";
            } else if (bmi >= 18.50 && bmi <= 22.99) {
                category = "Normal, low range";
            } else if (bmi >= 23.00 && bmi <= 24.99) {
                category = "Normal, high range";
            } else if (bmi >= 25.00 && bmi <= 27.49) {
                category = "Overweight, low range";
            } else if (bmi >= 27.50 && bmi <= 29.99) {
                category = "Overweight, high range";
            } else if (bmi < 16.00) {
                category = "Starvation";
            } else { // bmi >= 30
                category = "Obese";
            }
            
            System.out.println("\nYour BMI: " + bmi);
            System.out.println("Category: " + category);
        }
    }
}


