package org.bouncycastle.crypto.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOO00oOo.C8965Wja3o2vx62;

public class JournalingSecureRandom extends SecureRandom {
    private static byte[] EMPTY_TRANSCRIPT = new byte[0];
    private final SecureRandom base;
    private int index;
    private C8965Wja3o2vx62 tOut;
    private byte[] transcript;

    public JournalingSecureRandom() {
        this(C8944OyIbF7L6XB.Wja3o2vx62());
    }

    public void clear() {
        Arrays.fill(this.transcript, (byte) 0);
        this.tOut.Wja3o2vx62();
    }

    public byte[] getFullTranscript() {
        int i = this.index;
        byte[] bArr = this.transcript;
        return i == bArr.length ? this.tOut.toByteArray() : C3607eyd3OXAZgV.OooO0o(bArr);
    }

    public byte[] getTranscript() {
        return this.tOut.toByteArray();
    }

    public final void nextBytes(byte[] bArr) {
        if (this.index >= this.transcript.length) {
            this.base.nextBytes(bArr);
        } else {
            int i = 0;
            while (i != bArr.length) {
                int i2 = this.index;
                byte[] bArr2 = this.transcript;
                if (i2 >= bArr2.length) {
                    break;
                }
                this.index = i2 + 1;
                bArr[i] = bArr2[i2];
                i++;
            }
            if (i != bArr.length) {
                int length = bArr.length - i;
                byte[] bArr3 = new byte[length];
                this.base.nextBytes(bArr3);
                System.arraycopy(bArr3, 0, bArr, i, length);
            }
        }
        try {
            this.tOut.write(bArr);
        } catch (IOException e) {
            throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("unable to record transcript: ")));
        }
    }

    public void reset() {
        this.index = 0;
        if (this.transcript.length == 0) {
            this.transcript = this.tOut.toByteArray();
        }
        this.tOut.reset();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO00oOo.Wja3o2vx62, java.io.ByteArrayOutputStream] */
    public JournalingSecureRandom(SecureRandom secureRandom) {
        this.tOut = new ByteArrayOutputStream();
        this.index = 0;
        this.base = secureRandom;
        this.transcript = EMPTY_TRANSCRIPT;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO00oOo.Wja3o2vx62, java.io.ByteArrayOutputStream] */
    public JournalingSecureRandom(byte[] bArr, SecureRandom secureRandom) {
        this.tOut = new ByteArrayOutputStream();
        this.index = 0;
        this.base = secureRandom;
        this.transcript = C3607eyd3OXAZgV.OooO0o(bArr);
    }
}
