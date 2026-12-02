package nl.devtribe.aot.demo.invoice.service.out;

import io.smallrye.reactive.messaging.rabbitmq.OutgoingRabbitMQMetadata;
import jakarta.inject.Singleton;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.eclipse.microprofile.reactive.messaging.Metadata;

import java.util.function.Function;

import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;

@Singleton
public class InvoiceMessageCreator implements Function<InvoiceMessage, Message<InvoiceMessage>> {
    @Override
    public Message<InvoiceMessage> apply(InvoiceMessage invoiceMessage) {
        return Message.of(
                invoiceMessage,
                Metadata.of(OutgoingRabbitMQMetadata.builder()
                        .withContentType(APPLICATION_JSON)
                        .withHeader("message.customer", invoiceMessage.fullName())
                        .withHeader("message.email", invoiceMessage.emailAddress())
                        .build()));
    }
}
