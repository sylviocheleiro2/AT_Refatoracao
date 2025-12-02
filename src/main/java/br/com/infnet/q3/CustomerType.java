package br.com.infnet.q3;

/**
 * Enum para representar os tipos de cliente de forma explícita.
 * Substitui os "números mágicos" e encapsula a lógica de desconto base.
 */

public enum CustomerType
{
    REGULAR(1, 0.10),
    PREMIUM(2, 0.15),
    GUEST(0, 0.0); // Um tipo padrão para casos não especificados

    private final double discountPercentage;

    CustomerType(int id, double discountPercentage)
    {
        this.discountPercentage = discountPercentage;
    }

    public double getDiscountPercentage()
    {
        return discountPercentage;
    }

    public static CustomerType fromId(int typeId)
    {
        for (CustomerType type : values()) {
            if (type.ordinal() == typeId) { // Simplesmente usando a ordem para este exemplo
                return type;
            }
        }
        return GUEST;
    }
}
