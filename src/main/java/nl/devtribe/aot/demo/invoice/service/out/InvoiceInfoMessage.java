package nl.devtribe.aot.demo.invoice.service.out;

import java.math.BigDecimal;
import java.util.List;

public record InvoiceInfoMessage(String fullName, String emailAddress, Address address, List<Product> products) {

    public record Address(String street, String city) {}

    public record Product(String brand, String equipment, BigDecimal price) {}
}
