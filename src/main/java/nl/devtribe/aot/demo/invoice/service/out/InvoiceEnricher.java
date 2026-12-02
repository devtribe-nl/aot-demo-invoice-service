package nl.devtribe.aot.demo.invoice.service.out;

import jakarta.inject.Singleton;

import java.util.UUID;
import java.util.function.Function;

@Singleton
public class InvoiceEnricher implements Function<InvoiceInfoMessage, InvoiceMessage> {
    @Override
    public InvoiceMessage apply(InvoiceInfoMessage invoiceInfoMessage) {

        return new InvoiceMessage(
                UUID.randomUUID(),
                invoiceInfoMessage.fullName(),
                invoiceInfoMessage.emailAddress(),
                new InvoiceMessage.Address(
                        invoiceInfoMessage.address().street(),
                        invoiceInfoMessage.address().city()),
                invoiceInfoMessage.products().stream()
                        .map(product ->
                                new InvoiceMessage.Product(product.brand(), product.equipment(), product.price()))
                        .toList());
    }
}
