package org.bouncycastle.jcajce.provider.symmetric.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import javax.security.auth.Destroyable;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10051OooOOoo;
import oOOO0O0O.ooooOOo0.OooOo00;

public class BCPBEKey implements PBEKey, Destroyable {
    String algorithm;
    int digest;
    private final AtomicBoolean hasBeenDestroyed = new AtomicBoolean(false);
    private final int iterationCount;
    int ivSize;
    int keySize;
    C8812OooO oid;
    private final C8949eyd3OXAZgV param;
    private final char[] password;
    private final byte[] salt;
    boolean tryWrong = false;
    int type;

    public BCPBEKey(String str, C8812OooO oooO, int i, int i2, int i3, int i4, PBEKeySpec pBEKeySpec, C8949eyd3OXAZgV eyd3oxazgv) {
        this.algorithm = str;
        this.oid = oooO;
        this.type = i;
        this.digest = i2;
        this.keySize = i3;
        this.ivSize = i4;
        this.password = pBEKeySpec.getPassword();
        this.iterationCount = pBEKeySpec.getIterationCount();
        this.salt = pBEKeySpec.getSalt();
        this.param = eyd3oxazgv;
    }

    public static void checkDestroyed(Destroyable destroyable) {
        if (destroyable.isDestroyed()) {
            throw new IllegalStateException("key has been destroyed");
        }
    }

    public void destroy() {
        if (!this.hasBeenDestroyed.getAndSet(true)) {
            char[] cArr = this.password;
            if (cArr != null) {
                Arrays.fill(cArr, 0);
            }
            byte[] bArr = this.salt;
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
        }
    }

    public String getAlgorithm() {
        checkDestroyed(this);
        return this.algorithm;
    }

    public int getDigest() {
        checkDestroyed(this);
        return this.digest;
    }

    public byte[] getEncoded() {
        checkDestroyed(this);
        C8949eyd3OXAZgV eyd3oxazgv = this.param;
        if (eyd3oxazgv != null) {
            if (eyd3oxazgv instanceof OooOo00) {
                eyd3oxazgv = ((OooOo00) eyd3oxazgv).Wja3o2vx62();
            }
            return ((C10051OooOOoo) eyd3oxazgv).HISPj7KHQ7();
        }
        int i = this.type;
        if (i == 2) {
            return C8253OooO0Oo.OooO00o(this.password);
        }
        if (i == 5) {
            char[] cArr = this.password;
            if (cArr == null) {
                return new byte[0];
            }
            int i2 = OooO00o.HISPj7KHQ7;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                OooO00o.BsUTWEAMAI(cArr, byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                throw new IllegalStateException("cannot encode string to byte array!");
            }
        } else {
            char[] cArr2 = this.password;
            if (cArr2 == null) {
                return new byte[0];
            }
            int length = cArr2.length;
            byte[] bArr = new byte[length];
            for (int i3 = 0; i3 != length; i3++) {
                bArr[i3] = (byte) cArr2[i3];
            }
            return bArr;
        }
    }

    public String getFormat() {
        return "RAW";
    }

    public int getIterationCount() {
        checkDestroyed(this);
        return this.iterationCount;
    }

    public int getIvSize() {
        checkDestroyed(this);
        return this.ivSize;
    }

    public int getKeySize() {
        checkDestroyed(this);
        return this.keySize;
    }

    public C8812OooO getOID() {
        checkDestroyed(this);
        return this.oid;
    }

    public C8949eyd3OXAZgV getParam() {
        checkDestroyed(this);
        return this.param;
    }

    public char[] getPassword() {
        checkDestroyed(this);
        char[] cArr = this.password;
        if (cArr != null) {
            return (char[]) cArr.clone();
        }
        throw new IllegalStateException("no password available");
    }

    public byte[] getSalt() {
        checkDestroyed(this);
        return C3607eyd3OXAZgV.OooO0o(this.salt);
    }

    public int getType() {
        checkDestroyed(this);
        return this.type;
    }

    public boolean isDestroyed() {
        return this.hasBeenDestroyed.get();
    }

    public void setTryWrongPKCS12Zero(boolean z) {
        this.tryWrong = z;
    }

    public boolean shouldTryWrongPKCS12() {
        return this.tryWrong;
    }

    public BCPBEKey(String str, C8949eyd3OXAZgV eyd3oxazgv) {
        this.algorithm = str;
        this.param = eyd3oxazgv;
        this.password = null;
        this.iterationCount = -1;
        this.salt = null;
    }
}
