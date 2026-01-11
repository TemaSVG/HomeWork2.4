public class App {
    
    static class WrongLoginException extends Exception {
        public WrongLoginException(String message) {
            super(message);
        }
    }

    static class WrongPasswordException extends Exception {
        public WrongPasswordException(String message) {
            super(message);
        }
    }

    public static void validateCredentials(String login, String password, String confirmPassword)
            throws WrongLoginException, WrongPasswordException {
                if (login == null || login.length() > 20) {
                    throw new WrongLoginException("Логин не может быть null или длинее 20 символов");
                }
                if (!login.matches("[a-zA-Z0-9_]+")) {
                    throw new WrongLoginException("Логин может содержать только латинские буквы, цифры и знак подчеркивания");
                }
                if (password == null || password.length() > 20) {
                    throw new WrongPasswordException("Пароль не может быть null или длиннее 20 символов");
                }
                if (!password.matches("[a-zA-Z0-9_]+")) {
                    throw new WrongPasswordException("Пароль может содержать только латинские буквы, цифры и знак подчеркивания");
                }
                if (!password.equals(confirmPassword)) {
                    throw new WrongPasswordException("Пароль и подтверждение пароля не совпадают");
                }
    }

    public static void main(String[] args) {
        try {
            validateCredentials("java_skypro_go", "D_1hWiKjjP_9", "D_1hWiKjjP_9");
            System.out.println("Валидация успешна!");
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("Ошибка валидации: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
