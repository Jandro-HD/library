package org.ies.tierno.library.app;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j;
import org.ies.tierno.library.exceptions.BookNotFoundException;
import org.ies.tierno.library.exceptions.CustomerNotFoundException;
import org.ies.tierno.library.model.Library;
import org.ies.tierno.library.reader.LibraryReader;

import java.util.InputMismatchException;
import java.util.Scanner;

@Log4j
@AllArgsConstructor
public class LibraryApp {
    private final Scanner scanner;
    private final LibraryReader libraryReader;


    public void run() {
        Library library = libraryReader.read();

        int opt;
        do {
            opt = chooseOption();

            if (opt == 1) {
                library.showBooks();
            } else if (opt == 2) {
                library.showCustomers();
            } else if (opt == 3) {
                long isbn = askIsbn();
                try {
                    var book = library.findBook(isbn);
                    book.showInfo();
                } catch (BookNotFoundException e) {
                    log.error(e.getMessage());
                }
            } else if (opt == 4) {
                log.info("Introduce el NIF");
                String nif = scanner.nextLine();
                try {
                    var customer = library.findCustomer(nif);
                    customer.showInfo();
                } catch (CustomerNotFoundException e) {
                    log.error(e.getMessage());
                }
            } else if (opt == 5) {
                long isbn = askIsbn();
                log.info("Introduce el NIF");
                String nif = scanner.nextLine();
                try {
                    var lent = library.hasLentBook(nif, isbn);
                    if (lent) {
                        log.info("Lo ha tomado prestado");
                    } else {
                        log.info("No lo ha tomado prestado");
                    }
                } catch (BookNotFoundException e) {
                    log.error(e.getMessage());
                } catch (CustomerNotFoundException e) {
                    log.error(e.getMessage());
                }
            } else if (opt == 6) {
                log.info("Saliendo...");
            } else {
                log.info("Opción inválida");
            }

        } while (opt != 6);
    }

    private int chooseOption() {
        Integer opt = null;
        do {
            log.info("Elige una opción:");
            log.info("1. Mostrar libros");
            log.info("2. Mostrar clientes");
            log.info("3. Mostrar libro");
            log.info("4. Mostrar cliente");
            log.info("5. Ha tomado prestado el libro");
            log.info("6. Salir");
            try {
                opt = scanner.nextInt();
            } catch (InputMismatchException e) {
                log.error("Opción inválida, debe ser un número entero");
            } finally {
                scanner.nextLine();
            }
        } while (opt == null);
        return opt;
    }

    private long askIsbn() {
        Long isbn = null;
        do {
            try {
                log.info("Introduce el ISBN");
                isbn = scanner.nextLong();
            } catch (InputMismatchException e) {
                log.error("El ISBN debe ser un número");
            } finally {
                scanner.nextLine();
            }

        } while (isbn == null);
        return isbn;
    }
}
