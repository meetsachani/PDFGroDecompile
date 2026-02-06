package oOOO0O0O.oOO0;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import org.bouncycastle.crypto.io.InvalidCipherTextIOException;

public final class HISPj7KHQ7 extends FilterInputStream {
    private byte[] buf;
    private int bufOff;
    private final Cipher cipher;
    private boolean finalized = false;
    private final byte[] inputBuffer = new byte[512];
    private int maxBuf;

    public HISPj7KHQ7(ByteArrayInputStream byteArrayInputStream, Cipher cipher2) {
        super(byteArrayInputStream);
        this.cipher = cipher2;
    }

    public final byte[] Wja3o2vx62() {
        try {
            if (this.finalized) {
                return null;
            }
            this.finalized = true;
            return this.cipher.doFinal();
        } catch (GeneralSecurityException e) {
            throw new InvalidCipherTextIOException("Error finalising cipher", e);
        }
    }

    public final int available() {
        return this.maxBuf - this.bufOff;
    }

    public final void close() {
        try {
            this.in.close();
            this.bufOff = 0;
            this.maxBuf = 0;
        } finally {
            if (!this.finalized) {
                Wja3o2vx62();
            }
        }
    }

    public final int eyd3OXAZgV() {
        if (this.finalized) {
            return -1;
        }
        this.bufOff = 0;
        this.maxBuf = 0;
        while (true) {
            int i = this.maxBuf;
            if (i != 0) {
                return i;
            }
            int read = this.in.read(this.inputBuffer);
            if (read == -1) {
                byte[] Wja3o2vx62 = Wja3o2vx62();
                this.buf = Wja3o2vx62;
                if (Wja3o2vx62 == null || Wja3o2vx62.length == 0) {
                    return -1;
                }
                int length = Wja3o2vx62.length;
                this.maxBuf = length;
                return length;
            }
            byte[] update = this.cipher.update(this.inputBuffer, 0, read);
            this.buf = update;
            if (update != null) {
                this.maxBuf = update.length;
            }
        }
    }

    public final void mark(int i) {
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read() {
        if (this.bufOff >= this.maxBuf && eyd3OXAZgV() < 0) {
            return -1;
        }
        byte[] bArr = this.buf;
        int i = this.bufOff;
        this.bufOff = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final void reset() {
    }

    public final long skip(long j) {
        if (j <= 0) {
            return 0;
        }
        int min = (int) Math.min(j, (long) available());
        this.bufOff += min;
        return (long) min;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (this.bufOff >= this.maxBuf && eyd3OXAZgV() < 0) {
            return -1;
        }
        int min = Math.min(i2, available());
        System.arraycopy(this.buf, this.bufOff, bArr, i, min);
        this.bufOff += min;
        return min;
    }
}
