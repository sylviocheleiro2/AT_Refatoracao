package br.com.infnet.q4;

/**
 * Representa um endereço como um Objeto de Valor (Value Object).
 * É imutável e encapsula os detalhes de um endereço.
 */
public final class Address { // 'final' para reforçar a imutabilidade
    private final String street;
    private final String city;
    private final String state;
    private final String zipCode;

    public Address(String street, String city, String state, String zipCode)
    {
        if (street == null || street.trim().isEmpty()) {
            throw new IllegalArgumentException("A rua não pode ser nula ou vazia.");
        }
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("A cidade não pode ser nula ou vazia.");
        }
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
    }

    // Getters para acesso aos dados
    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getZipCode() {
        return zipCode;
    }

    @Override
    public String toString() {
        return "Address{" +
               "street='" + street + '\'' +
               ", city='" + city + '\'' +
               ", state='" + state + '\'' +
               ", zipCode='" + zipCode + '\'' +
               '}';
    }
}
