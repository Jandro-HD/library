package org.ies.tierno;

import org.ies.tierno.library.app.LibraryApp;
import org.ies.tierno.library.reader.BookReader;
import org.ies.tierno.library.reader.CustomerReader;
import org.ies.tierno.library.reader.LibraryReader;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        var customerReader = new CustomerReader(random);
        var bookReader = new BookReader(random);
        var libraryReader = new LibraryReader(random,bookReader, customerReader);

        var app = new LibraryApp(scanner, libraryReader);

        app.run();
    }
}