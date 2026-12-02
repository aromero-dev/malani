import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Scanner;

public class GeneradorHash {
    public static void main(String[] args) {
        System.out.print("Contraseña: ");
        String password = new Scanner(System.in).nextLine();

        if (password.length() < 8) {
            System.out.println("Tiene que tener al menos 8 caracteres");
            return;
        }
        System.out.println(new BCryptPasswordEncoder().encode(password));
    }
}