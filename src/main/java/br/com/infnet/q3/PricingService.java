package br.com.infnet.q3;

public class PricingService
{
    private static final double HOLIDAY_ADDITIONAL_DISCOUNT = 0.05;

    public double calculatePrice(double basePrice, int customerTypeId, boolean isHoliday)
    {
        CustomerType customerType = CustomerType.fromId(customerTypeId);
        return calculateFinalPrice(basePrice, customerType, isHoliday);
    }

    public double calculateFinalPrice(double basePrice,
                                      CustomerType customerType,
                                      boolean isHoliday)
    {
        double customerDiscount = getCustomerDiscount(customerType);
        double holidayDiscount = getHolidayDiscount(isHoliday);

        double totalDiscount = customerDiscount + holidayDiscount;

        return applyDiscount(basePrice, totalDiscount);
    }

    private double getCustomerDiscount(CustomerType customerType)
    {
        return customerType.getDiscountPercentage();
    }

    private double getHolidayDiscount(boolean isHoliday)
    {
        return isHoliday ? HOLIDAY_ADDITIONAL_DISCOUNT : 0.0;
    }


    private double applyDiscount(double price, double discountPercentage)
    {
        double finalPrice = price * (1 - discountPercentage);
        return finalPrice;
    }
}
