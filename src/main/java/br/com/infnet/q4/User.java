package br.com.infnet.q4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User
{
    private final String name;
    private final String email;
    private final List<Address> addresses;

    public User(String name, String email) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("O e-mail é inválido.");
        }
        this.name = name;
        this.email = email;
        this.addresses = new ArrayList<>();
    }

    public void addAddress(Address address)
    {
        if (address == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }
        this.addresses.add(address);
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Address> getAddresses() { return Collections.unmodifiableList(this.addresses);}
}
