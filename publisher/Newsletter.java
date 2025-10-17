package publisher;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import listeners.Listener;

public class Newsletter {
    private Map<MessageKind, Set<Listener>> subscribers = new HashMap<>();

    public void subscribe(MessageKind messageKind, Listener listener) {
        Set<Listener> customers = subscribers.get(messageKind);
        if (customers == null) {
            customers = new HashSet<>();
            subscribers.put(messageKind, customers);
        }
        customers.add(listener);
    }

    public void unsubscribe(MessageKind messageKind, Listener listener) {
        Set<Listener> customers = subscribers.get(messageKind);
        if (customers == null) return;
        customers.remove(listener);
    }

    public void sendMessage(MessageKind messageKind, String message) {
        Set<Listener> customers = subscribers.get(messageKind);
        if (customers == null) return;

        for (Listener listener : customers) {
            listener.receive(message);
        }
    }
} 