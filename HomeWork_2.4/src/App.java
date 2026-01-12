import validate.ValidateCredentials;
import exception.WrongLoginException;
import exception.WrongPasswordException;

public class App {
    public static void main(String[] args) {
        ValidateCredentials validate = new ValidateCredentials();
        try {
            validate.validateCredentials("java_skypro_go", "D_1hWiKjjP_9", "D_1hWiKjjP_9");
            System.out.println("Валидация успешна!");
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("Ошибка валидации: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
