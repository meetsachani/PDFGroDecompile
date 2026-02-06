package oOOO0O0O.oO0OoOo0;

import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.X509Certificate;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.oO0OoOo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7966BsUTWEAMAI extends SJowARcXwM {
    private final String alias;
    private final KeyStore keyStore;
    private final String password;

    public C7966BsUTWEAMAI(KeyStore keyStore2, String str, String str2) {
        this.keyStore = keyStore2;
        this.alias = str;
        this.password = str2;
    }

    public final Key Oooo() {
        try {
            if (this.keyStore.size() == 1) {
                return this.keyStore.getKey(this.keyStore.aliases().nextElement(), this.password.toCharArray());
            } else if (this.keyStore.containsAlias(this.alias)) {
                return this.keyStore.getKey(this.alias, this.password.toCharArray());
            } else {
                throw new KeyStoreException("the keystore does not contain the given alias");
            }
        } catch (UnrecoverableKeyException e) {
            throw new KeyStoreException("the private key is not recoverable", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new KeyStoreException("the algorithm necessary to recover the key is not available", e2);
        }
    }

    public final X509Certificate Oooo0oo() {
        if (this.keyStore.size() == 1) {
            return (X509Certificate) this.keyStore.getCertificate(this.keyStore.aliases().nextElement());
        } else if (this.keyStore.containsAlias(this.alias)) {
            return (X509Certificate) this.keyStore.getCertificate(this.alias);
        } else {
            throw new KeyStoreException("the keystore does not contain the given alias");
        }
    }
}
