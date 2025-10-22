import java.util.Scanner;

class InvalidNumberException extends Exception {
    public InvalidNumberException(String message) {
        super(message);
    }
}

public class ValidasiInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan angka positif: ");

        try {
            int n = scanner.nextInt();

            if (n < 0) {
                throw new InvalidNumberException("Angka tidak valid, masukkan angka positif.");
            }

            System.out.println("Angka valid: " + n);

        } catch (InvalidNumberException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Input harus berupa angka!");
        }

        scanner.close();
    }
}
