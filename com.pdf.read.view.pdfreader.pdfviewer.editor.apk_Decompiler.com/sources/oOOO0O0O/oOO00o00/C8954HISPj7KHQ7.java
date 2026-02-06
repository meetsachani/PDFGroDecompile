package oOOO0O0O.oOO00o00;

import oOOO0O0O.oOO00Ooo.C8937DxDJysLV5r;
import org.bouncycastle.crypto.CryptoServicePurpose;

/* renamed from: oOOO0O0O.oOO00o00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8954HISPj7KHQ7 implements C8937DxDJysLV5r {
    private final String algorithm;
    private final int bitsOfSecurity;
    private final Object params;
    private final CryptoServicePurpose purpose;

    public C8954HISPj7KHQ7() {
        this(256, (Object) null, CryptoServicePurpose.ANY);
    }

    public final String HISPj7KHQ7() {
        return this.algorithm;
    }

    public C8954HISPj7KHQ7(int i, Object obj, CryptoServicePurpose cryptoServicePurpose) {
        this.algorithm = "AES";
        this.bitsOfSecurity = i;
        this.params = obj;
        if (!(obj instanceof CryptoServicePurpose)) {
            this.purpose = cryptoServicePurpose;
            return;
        }
        throw new IllegalArgumentException("params should not be CryptoServicePurpose");
    }
}
