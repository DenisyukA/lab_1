import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("----- МЕНЮ БІБЛІОТЕКИ -----");
            System.out.println("1. Додати нову книгу");
            System.out.println("2. Список усіх книг");
            System.out.println("3. Зареєструвати читача");
            System.out.println("4. Список усіх читачів");
            System.out.println("5. Видати книгу читачу");
            System.out.println("6. Повернути книгу в бібліотеку");
            System.out.println("7. Вийти з програми");
            System.out.println("8. Зберегти дані у файл");
            System.out.println("9. Завантажити дані з файлу");
            System.out.print("Ваш вибір: ");

            int option = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (option) {
                case 1:
                    System.out.print("Введіть назву книги: ");
                    String title = scanner.nextLine();
                    System.out.print("Введіть автора книги: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(title, author));
                    System.out.println("Успішно додано!");
                    break;

                case 2:
                    System.out.println("\n----- КНИГИ В НАЯВНОСТІ -----");
                    for (int i = 0; i < library.getBooks().size(); i++) {
                        Book b = library.getBooks().get(i);
                        System.out.println(i + ". " + b.getTitle() + " (" + b.getAuthor() + ") Доступна: " + b.isAvailable());
                    }
                    break;

                case 3:
                    System.out.print("Введіть ім'я читача: ");
                    String name = scanner.nextLine();
                    library.addReader(new Reader(name));
                    System.out.println("Читача додано!");
                    break;

                case 4:
                    System.out.println("\n----- ЗАРЕЄСТРОВАНІ ЧИТАЧІ -----");
                    for (int i = 0; i < library.getReaders().size(); i++) {
                        System.out.println(i + ". " + library.getReaders().get(i).getName());
                    }
                    break;

                case 5:
                    System.out.print("Введіть номер читача: ");
                    int rIdx = scanner.nextInt();
                    System.out.print("Введіть номер книги: ");
                    int bIdx = scanner.nextInt();
                    library.borrowBook(library.getReaders().get(rIdx), library.getBooks().get(bIdx));
                    System.out.println("Книгу успішно видано!");
                    break;

                case 6:
                    System.out.print("Введіть номер читача: ");
                    int readerId = scanner.nextInt();
                    System.out.print("Введіть номер книги: ");
                    int bookId = scanner.nextInt();
                    library.returnBook(library.getReaders().get(readerId), library.getBooks().get(bookId));
                    System.out.println("Книгу повернено!");
                    break;

                case 7:
                    System.out.println("Вихід з системи...");
                    return;

                case 8:
                    try {
                        library.save("library_data.json");
                        System.out.println("Дані збережено у файл!");
                    } catch (Exception e) {
                        System.out.println("Помилка збереження: " + e.getMessage());
                    }
                    break;

                case 9:
                    try {
                        library = Library.load("library_data.json");
                        System.out.println("Дані завантажено!");
                    } catch (Exception e) {
                        System.out.println("Помилка завантаження: " + e.getMessage());
                    }
                    break;

                default:
                    System.out.println("Невірний пункт меню. Спробуйте ще раз.");
                    break;
            }
        }
    }
}