import listeners.Customer;
import publisher.MessageKind;
import publisher.Newsletter;

public class ObserverPattern {
    public static void main(String[] args) {
        Customer gustavo = new Customer("Gustavo");
        Customer melissa = new Customer("Melissa");
        Customer guilherme = new Customer("Guilherme");
        Customer kayky = new Customer("Kayky");

        Newsletter newsletter = new Newsletter();
        newsletter.subscribe(MessageKind.NEW_PRODUCT, gustavo);
        newsletter.subscribe(MessageKind.NEW_PRODUCT, melissa);
        newsletter.subscribe(MessageKind.DISCOUNT, guilherme);
        newsletter.subscribe(MessageKind.NEW_PRODUCT, guilherme);
        newsletter.subscribe(MessageKind.BANKRUPT, kayky);

        newsletter.sendMessage(MessageKind.NEW_PRODUCT, "O produto chegou!");
        newsletter.sendMessage(MessageKind.DISCOUNT, "O produto está com desconto!");
        newsletter.sendMessage(MessageKind.BANKRUPT, "A loja faliu :)");

        newsletter.unsubscribe(MessageKind.BANKRUPT, kayky);

        newsletter.sendMessage(MessageKind.BANKRUPT, "A loja faliu :)");
    }
}