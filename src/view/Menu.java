package view;

import model.BookData;
import model.Result;
import service.APIConsumer;
import service.DataConverter;

import java.util.Optional;
import java.util.Scanner;

public class Menu {

    private static final String URL_BASE = "https://gutendex.com/books/";
    private APIConsumer consumer = new APIConsumer();
    private DataConverter converter = new DataConverter();
    private Scanner scanner = new Scanner(System.in);
    private String json;

    private String menu = """
            ----------
            Choose option:
            1- find book by title
            
            """;

    private void showMenu(){
        System.out.println(menu);
    }

    public void run(){
        showMenu();
        int option = Integer.parseInt(scanner.nextLine());
        switch (option){
            case 1:
                findBookByTitle();
                break;
            case 2:
                listBooks();
                break;
            default:
                System.out.println("Invalid option");
                break;
        }
    }

    private void listBooks() {

    }

    private void findBookByTitle() {
        System.out.println("Enter title: ");
        String title = scanner.nextLine();
        json = consumer.getData(URL_BASE + "?search=" + title.replace(" ", "+"));
        //System.out.println(json);
        BookData data = getBookData(title);
        System.out.println(data);
    }

    private BookData getBookData(String title) {
        Result data = converter.getData(json, Result.class);
        return data.results().stream()
                .filter(book -> book.title().toUpperCase().contains(title.toUpperCase()))
                .findFirst().orElse(null);
    }
}
