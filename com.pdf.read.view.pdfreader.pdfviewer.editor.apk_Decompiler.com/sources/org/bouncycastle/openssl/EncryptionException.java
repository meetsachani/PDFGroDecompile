package org.bouncycastle.openssl;

public class EncryptionException extends PEMException {
    private Throwable cause;

    public EncryptionException(String str) {
        super(str);
    }

    public Throwable getCause() {
        return this.cause;
    }

    public EncryptionException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
