package fr.uge.slice;

public final class Account {
    public boolean check(String input) {
        var unused = 42;
        var password = "azerty123";
        return input == password;
    }

    public int size(String text) {
        if (text == null) {
            return text.length();
        }
        return 0;
    }
}
