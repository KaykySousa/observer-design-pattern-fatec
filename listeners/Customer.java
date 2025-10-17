package listeners;

public class Customer implements Listener {

    private String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void receive(String message) {
        System.out.printf("Cliente %s recebeu a mensagem: %s\n", this.name, message);
    }
    
}
