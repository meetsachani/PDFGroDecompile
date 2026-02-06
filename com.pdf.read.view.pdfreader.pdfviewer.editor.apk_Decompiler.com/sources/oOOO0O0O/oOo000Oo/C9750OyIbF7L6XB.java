package oOOO0O0O.oOo000oo;

import com.inmobi.commons.core.configs.AdConfig;
import io.grpc.okhttp.internal.framed.ErrorCode;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo000oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C9750OyIbF7L6XB implements C9747HISPj7KHQ7 {
    private final boolean client = true;
    private boolean closed;
    private final C8803OyIbF7L6XB hpackBuffer;
    private final C9746DxDJysLV5r hpackWriter;
    private int maxFrameSize;
    private final C8769OooO00o sink;

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public C9750OyIbF7L6XB(C8792OooOoO oooOoO) {
        this.sink = oooOoO;
        ? obj = new Object();
        this.hpackBuffer = obj;
        this.hpackWriter = new C9746DxDJysLV5r(obj);
        this.maxFrameSize = 16384;
    }

    public final synchronized void OooOOOO(C9748OooO0Oo oooO0Oo) {
        if (!this.closed) {
            this.maxFrameSize = oooO0Oo.eyd3OXAZgV(this.maxFrameSize);
            Wja3o2vx62(0, 0, (byte) 4, (byte) 1);
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void OooOoo(int i, List list, boolean z) {
        if (!this.closed) {
            eyd3OXAZgV(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void Oooo0oo(C9748OooO0Oo oooO0Oo) {
        try {
            if (!this.closed) {
                int i = 0;
                Wja3o2vx62(0, oooO0Oo.R7N8DF4OVS() * 6, (byte) 4, (byte) 0);
                while (i < 10) {
                    if (oooO0Oo.DxDJysLV5r(i)) {
                        this.sink.writeShort(i == 4 ? 3 : i == 7 ? 4 : i);
                        this.sink.writeInt(oooO0Oo.HISPj7KHQ7(i));
                    }
                    i++;
                }
                this.sink.flush();
            } else {
                throw new IOException("closed");
            }
        } finally {
        }
    }

    public final synchronized void Ooooooo(ErrorCode errorCode, byte[] bArr) {
        try {
            if (this.closed) {
                throw new IOException("closed");
            } else if (errorCode.httpCode != -1) {
                Wja3o2vx62(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.sink.writeInt(0);
                this.sink.writeInt(errorCode.httpCode);
                if (bArr.length > 0) {
                    this.sink.write(bArr);
                }
                this.sink.flush();
            } else {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void Wja3o2vx62(int i, int i2, byte b2, byte b3) {
        if (OooO00o.logger.isLoggable(Level.FINE)) {
            OooO00o.logger.fine(C9754cWbN6pumKk.HISPj7KHQ7(false, i, i2, b2, b3));
        }
        int i3 = this.maxFrameSize;
        if (i2 > i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i3, i2, "FRAME_SIZE_ERROR length > ", ": "));
        } else if ((Integer.MIN_VALUE & i) == 0) {
            C8769OooO00o oooO00o = this.sink;
            oooO00o.writeByte((i2 >>> 16) & 255);
            oooO00o.writeByte((i2 >>> 8) & 255);
            oooO00o.writeByte(i2 & 255);
            this.sink.writeByte(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.sink.writeByte(b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.sink.writeInt(i & Integer.MAX_VALUE);
        } else {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "reserved bit set: "));
        }
    }

    public final synchronized void close() {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void connectionPreface() {
        try {
            if (this.closed) {
                throw new IOException("closed");
            } else if (this.client) {
                if (OooO00o.logger.isLoggable(Level.FINE)) {
                    Logger Wja3o2vx62 = OooO00o.logger;
                    String hex = OooO00o.CONNECTION_PREFACE.hex();
                    Wja3o2vx62.fine(">> CONNECTION " + hex);
                }
                this.sink.write(OooO00o.CONNECTION_PREFACE.toByteArray());
                this.sink.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void data(boolean z, int i, C8803OyIbF7L6XB oyIbF7L6XB, int i2) {
        if (!this.closed) {
            Wja3o2vx62(i, i2, (byte) 0, z ? (byte) 1 : 0);
            if (i2 > 0) {
                this.sink.write(oyIbF7L6XB, (long) i2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final void eyd3OXAZgV(boolean z, int i, List list) {
        if (!this.closed) {
            this.hpackWriter.eyd3OXAZgV(list);
            long o000oOoO = this.hpackBuffer.o000oOoO();
            int min = (int) Math.min((long) this.maxFrameSize, o000oOoO);
            long j = (long) min;
            int i2 = (o000oOoO > j ? 1 : (o000oOoO == j ? 0 : -1));
            byte b2 = i2 == 0 ? (byte) 4 : 0;
            if (z) {
                b2 = (byte) (b2 | 1);
            }
            Wja3o2vx62(i, min, (byte) 1, b2);
            this.sink.write(this.hpackBuffer, j);
            if (i2 > 0) {
                long j2 = o000oOoO - j;
                while (j2 > 0) {
                    int min2 = (int) Math.min((long) this.maxFrameSize, j2);
                    long j3 = (long) min2;
                    j2 -= j3;
                    Wja3o2vx62(i, min2, (byte) 9, j2 == 0 ? (byte) 4 : 0);
                    this.sink.write(this.hpackBuffer, j3);
                }
                return;
            }
            return;
        }
        throw new IOException("closed");
    }

    public final synchronized void flush() {
        if (!this.closed) {
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final int maxDataLength() {
        return this.maxFrameSize;
    }

    public final synchronized void o0000oo(int i, ErrorCode errorCode) {
        if (this.closed) {
            throw new IOException("closed");
        } else if (errorCode.httpCode != -1) {
            Wja3o2vx62(i, 4, (byte) 3, (byte) 0);
            this.sink.writeInt(errorCode.httpCode);
            this.sink.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void ping(boolean z, int i, int i2) {
        if (!this.closed) {
            Wja3o2vx62(0, 8, (byte) 6, z ? (byte) 1 : 0);
            this.sink.writeInt(i);
            this.sink.writeInt(i2);
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void windowUpdate(int i, long j) {
        if (this.closed) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j);
        } else {
            Wja3o2vx62(i, 4, (byte) 8, (byte) 0);
            this.sink.writeInt((int) j);
            this.sink.flush();
        }
    }
}
