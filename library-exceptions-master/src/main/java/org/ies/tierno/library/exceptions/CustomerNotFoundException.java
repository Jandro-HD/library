package org.ies.tierno.library.exceptions;

public class CustomerNotFoundException extends Exception {
    private final String nif;

    public CustomerNotFoundException(String nif) {
        super("No se ha encontrado el cliente con NIF " + nif);
        this.nif = nif;
    }

    public String getNif() {
        return nif;
    }

    @Override
    public String toString() {
        return "CustomerNotFoundException{" +
                "nif='" + nif + '\'' +
                '}';
    }
}
