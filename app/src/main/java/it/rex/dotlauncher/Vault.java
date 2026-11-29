package it.rex.dotlauncher;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.util.Base64;

import java.security.KeyStore;
import java.util.ArrayList;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/**
 * Le chiavi API, cifrate con una chiave AES che resta nell'Android Keystore del telefono (non esce e non si
 * può copiare). Il file "secret" è già escluso dai backup; qui in più chi lo leggesse senza la chiave del
 * telefono troverebbe solo testo cifrato. Le chiavi salvate in chiaro da versioni precedenti si cifrano alla
 * prima lettura. Se il Keystore del telefono non funziona, la chiave resta com'era (meglio che perderla).
 */
final class Vault {
    private static final String ALIAS = "dot_vault";
    private static final String PREFIX = "enc:";
    private static final String FILE = "secret";

    private Vault() {
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    /** Il valore salvato, oppure "" se non c'è o non si riesce a decifrare (la chiave va reinserita). */
    static String get(Context c, String name) {
        String v = prefs(c).getString(name, "");
        if (v.isEmpty()) return "";
        if (!v.startsWith(PREFIX)) {
            put(c, name, v); // salvata in chiaro da una versione precedente: si cifra adesso
            return v;
        }
        try {
            byte[] all = Base64.decode(v.substring(PREFIX.length()), Base64.NO_WRAP);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, key(), new GCMParameterSpec(128, all, 0, 12));
            return new String(cipher.doFinal(all, 12, all.length - 12), java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception e) {
            return "";
        }
    }

    static void put(Context c, String name, String value) {
        String stored = value;
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, key());
            byte[] iv = cipher.getIV();
            byte[] ct = cipher.doFinal(value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            byte[] all = new byte[iv.length + ct.length];
            System.arraycopy(iv, 0, all, 0, iv.length);
            System.arraycopy(ct, 0, all, iv.length, ct.length);
            stored = PREFIX + Base64.encodeToString(all, Base64.NO_WRAP);
        } catch (Exception ignored) {
            // Keystore non disponibile su questo telefono: resta in chiaro, nel file escluso dai backup
        }
        prefs(c).edit().putString(name, stored).apply();
    }

    static void remove(Context c, String name) {
        prefs(c).edit().remove(name).apply();
    }

    /** Cifra tutte le chiavi API rimaste in chiaro. */
    static void migrate(Context c) {
        for (String k : new ArrayList<>(prefs(c).getAll().keySet())) {
            if (k.startsWith("aiKey_")) get(c, k);
        }
    }

    private static SecretKey key() throws Exception {
        KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        if (!ks.containsAlias(ALIAS)) {
            KeyGenerator g = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
            g.init(new KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                    .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                    .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                    .setKeySize(256)
                    .build());
            return g.generateKey();
        }
        return (SecretKey) ks.getKey(ALIAS, null);
    }
}
