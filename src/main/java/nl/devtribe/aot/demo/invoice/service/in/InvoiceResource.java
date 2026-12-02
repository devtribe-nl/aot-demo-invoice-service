package nl.devtribe.aot.demo.invoice.service.in;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import nl.devtribe.aot.demo.invoice.service.out.InvoiceInfoMessage;
import nl.devtribe.aot.demo.invoice.service.out.InvoiceProducer;

@ApplicationScoped
@Path("/invoice")
public class InvoiceResource {

    private final InvoiceProducer invoiceProducer;

    public InvoiceResource(InvoiceProducer invoiceProducer) {
        this.invoiceProducer = invoiceProducer;
    }

    @POST
    public InvoiceInfo create(InvoiceInfo invoiceInfoMessage) {
        invoiceProducer.createInvoice(toMessage(invoiceInfoMessage));
        return invoiceInfoMessage;
    }

    private InvoiceInfoMessage toMessage(InvoiceInfo invoiceInfoMessage) {

        return new InvoiceInfoMessage(
                invoiceInfoMessage.fullName(),
                invoiceInfoMessage.emailAddress(),
                new InvoiceInfoMessage.Address(
                        invoiceInfoMessage.address().street(),
                        invoiceInfoMessage.address().city()),
                invoiceInfoMessage.products().stream()
                        .map(product ->
                                new InvoiceInfoMessage.Product(product.brand(), product.equipment(), product.price()))
                        .toList());
    }
}
