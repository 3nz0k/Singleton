package fr.enzo.creationalSingleton;

public class Application {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        PasswordVault ps = PasswordVault.getInstance();
        PasswordVault ps2 = PasswordVault.getInstance();
        ps.addPassword("BDD", "ceciestmonpass");
        System.out.println(ps.getPassword("BDD"));
        System.out.println(ps2.getPassword("BDD"));
    }
}
