package nl.devtribe.aot.demo.invoice.service.out;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class InvoiceProducer {
    private final Emitter<InvoiceMessage> invoiceEmitter;
    private final InvoiceMessageCreator invoiceMessageCreator;
    private final InvoiceEnricher invoiceEnricher;

    public InvoiceProducer(
            @Channel("invoice-out") Emitter<InvoiceMessage> invoiceEmitter,
            InvoiceMessageCreator invoiceMessageCreator,
            InvoiceEnricher invoiceEnricher) {
        this.invoiceEmitter = invoiceEmitter;
        this.invoiceMessageCreator = invoiceMessageCreator;
        this.invoiceEnricher = invoiceEnricher;
    }

    public void createInvoice(InvoiceInfoMessage invoiceInfoMessage) {
        invoiceEmitter.send(invoiceMessageCreator.apply(toMessage(invoiceInfoMessage)));
    }

    private InvoiceMessage toMessage(InvoiceInfoMessage message) {
        return invoiceEnricher.apply(message);
    }
}
