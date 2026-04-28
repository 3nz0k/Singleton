package fr.enzo.creationalSingleton;

import java.util.HashMap;

public class PasswordVault {

    private static PasswordVault instance;

    private HashMap<String, String> password = new HashMap<String, String>();

    private PasswordVault() {

    }

    public static PasswordVault getInstance() {
        if (instance == null) {
            instance = new PasswordVault();
        }
        return instance;
    }

    public void addPassword(String service, String tpassword) {
        password.put(service, tpassword);
    }

    public String getPassword(String service) {
        return password.get(service);
    }
}
