package oOOO0O0O.oO00OoOO;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterOutputStream;
import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO00OoOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7362eyd3OXAZgV extends FilterOutputStream {
    private static final char NEWLINE = '\n';
    private static final char OFFSET = '!';
    private static final char Z = 'z';
    private int count = 0;
    private boolean flushed = true;
    private byte[] indata = new byte[4];
    private int lineBreak = 72;
    private int maxline = 72;
    private byte[] outdata = new byte[5];
    private char terminator = '~';

    public C7362eyd3OXAZgV(OutputStream outputStream) {
        super(outputStream);
    }

    public final void Wja3o2vx62() {
        byte[] bArr = this.indata;
        long j = ((long) ((bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((bArr[0] << 8) | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 16) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8))) & 4294967295L;
        if (j == 0) {
            byte[] bArr2 = this.outdata;
            bArr2[0] = 122;
            bArr2[1] = 0;
            return;
        }
        long j2 = j / 52200625;
        byte[] bArr3 = this.outdata;
        bArr3[0] = (byte) ((int) (j2 + 33));
        long j3 = j - (j2 * 52200625);
        long j4 = j3 / 614125;
        bArr3[1] = (byte) ((int) (j4 + 33));
        long j5 = j3 - (j4 * 614125);
        long j6 = j5 / 7225;
        bArr3[2] = (byte) ((int) (j6 + 33));
        long j7 = j5 - (j6 * 7225);
        bArr3[3] = (byte) ((int) ((j7 / 85) + 33));
        bArr3[4] = (byte) ((int) ((j7 % 85) + 33));
    }

    public final void close() {
        try {
            flush();
            super.close();
        } finally {
            this.outdata = null;
            this.indata = null;
        }
    }

    public final void flush() {
        if (!this.flushed) {
            int i = this.count;
            if (i > 0) {
                while (i < 4) {
                    this.indata[i] = 0;
                    i++;
                }
                Wja3o2vx62();
                if (this.outdata[0] == 122) {
                    for (int i2 = 0; i2 < 5; i2++) {
                        this.outdata[i2] = 33;
                    }
                }
                for (int i3 = 0; i3 < this.count + 1; i3++) {
                    this.out.write(this.outdata[i3]);
                    int i4 = this.lineBreak - 1;
                    this.lineBreak = i4;
                    if (i4 == 0) {
                        this.out.write(10);
                        this.lineBreak = this.maxline;
                    }
                }
            }
            int i5 = this.lineBreak - 1;
            this.lineBreak = i5;
            if (i5 == 0) {
                this.out.write(10);
            }
            this.out.write(this.terminator);
            this.out.write(62);
            this.out.write(10);
            this.count = 0;
            this.lineBreak = this.maxline;
            this.flushed = true;
            super.flush();
        }
    }

    public final void write(int i) {
        byte b2;
        this.flushed = false;
        byte[] bArr = this.indata;
        int i2 = this.count;
        int i3 = i2 + 1;
        this.count = i3;
        bArr[i2] = (byte) i;
        if (i3 >= 4) {
            Wja3o2vx62();
            int i4 = 0;
            while (i4 < 5 && (b2 = this.outdata[i4]) != 0) {
                this.out.write(b2);
                int i5 = this.lineBreak - 1;
                this.lineBreak = i5;
                if (i5 == 0) {
                    this.out.write(10);
                    this.lineBreak = this.maxline;
                }
                i4++;
            }
            this.count = 0;
        }
    }
}
