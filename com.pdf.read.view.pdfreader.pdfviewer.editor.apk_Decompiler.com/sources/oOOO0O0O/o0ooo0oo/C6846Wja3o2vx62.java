package oOOO0O0O.o0ooo0oo;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* renamed from: oOOO0O0O.o0ooo0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6846Wja3o2vx62 {
    private byte[] buffer;
    private String encoding;
    private int length;

    public C6846Wja3o2vx62(int i) {
        this.encoding = null;
        this.buffer = new byte[i];
        this.length = 0;
    }

    public final ByteArrayInputStream BsUTWEAMAI() {
        return new ByteArrayInputStream(this.buffer, 0, this.length);
    }

    public final void DxDJysLV5r(int i) {
        byte[] bArr = this.buffer;
        if (i > bArr.length) {
            byte[] bArr2 = new byte[(bArr.length * 2)];
            this.buffer = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public final void HISPj7KHQ7(byte b2) {
        DxDJysLV5r(this.length + 1);
        byte[] bArr = this.buffer;
        int i = this.length;
        this.length = i + 1;
        bArr[i] = b2;
    }

    public final String R7N8DF4OVS() {
        if (this.encoding == null) {
            int i = this.length;
            if (i < 2) {
                this.encoding = C.UTF8_NAME;
            } else {
                byte[] bArr = this.buffer;
                byte b2 = bArr[0];
                if (b2 == 0) {
                    if (i < 4 || bArr[1] != 0) {
                        this.encoding = "UTF-16BE";
                    } else if ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 254 && (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255) {
                        this.encoding = "UTF-32BE";
                    } else {
                        this.encoding = "UTF-32";
                    }
                } else if ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128) {
                    if (bArr[1] != 0) {
                        this.encoding = C.UTF8_NAME;
                    } else if (i < 4 || bArr[2] != 0) {
                        this.encoding = "UTF-16LE";
                    } else {
                        this.encoding = "UTF-32LE";
                    }
                } else if ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 239) {
                    this.encoding = C.UTF8_NAME;
                } else if ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 254) {
                    this.encoding = C.UTF16_NAME;
                } else if (i < 4 || bArr[2] != 0) {
                    this.encoding = C.UTF16_NAME;
                } else {
                    this.encoding = "UTF-32";
                }
            }
        }
        return this.encoding;
    }

    public final void Wja3o2vx62(int i, byte[] bArr) {
        DxDJysLV5r(this.length + i);
        System.arraycopy(bArr, 0, this.buffer, this.length, i);
        this.length += i;
    }

    public final int cWbN6pumKk() {
        return this.length;
    }

    public final int eyd3OXAZgV(int i) {
        if (i < this.length) {
            return this.buffer[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
    }

    public C6846Wja3o2vx62(byte[] bArr) {
        this.encoding = null;
        this.buffer = bArr;
        this.length = bArr.length;
    }

    public C6846Wja3o2vx62(InputStream inputStream) {
        this.encoding = null;
        this.length = 0;
        this.buffer = new byte[16384];
        while (true) {
            int read = inputStream.read(this.buffer, this.length, 16384);
            if (read > 0) {
                int i = this.length + read;
                this.length = i;
                if (read == 16384) {
                    DxDJysLV5r(i + 16384);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
