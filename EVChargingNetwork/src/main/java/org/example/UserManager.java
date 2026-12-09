package org.example;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class UserManager {
    private record Account(Customer customer, byte[] salt, byte[] passwordHash) {}

    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private final SecureRandom random = new SecureRandom();

    public Customer registerCustomer(String name, String email, String password) {
        String normalizedEmail = normalizeEmail(email);
        if (name == null || name.isBlank()
                || password == null || password.isBlank()
                || !normalizedEmail.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new IllegalArgumentException("Name, valid email and password are required");
        }
        if (accounts.containsKey(normalizedEmail)) {
            throw new IllegalArgumentException("Email is already registered");
        }

        Customer customer = new Customer(name, normalizedEmail);
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        accounts.put(normalizedEmail, new Account(customer, salt, hash(password, salt)));
        return customer;
    }

    public boolean login(String email, String password) {
        Account account = accounts.get(normalizeEmail(email));
        return account != null && password != null
                && MessageDigest.isEqual(account.passwordHash(), hash(password, account.salt()));
    }

    public List<Customer> getCustomers() {
        return accounts.values().stream().map(Account::customer).toList();
    }

    private static String normalizeEmail(String email) {
        return email == null ? "" : email.strip().toLowerCase(Locale.ROOT);
    }

    private static byte[] hash(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 600_000, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec)
                    .getEncoded();
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Could not derive password hash", exception);
        } finally {
            spec.clearPassword();
        }
    }
}