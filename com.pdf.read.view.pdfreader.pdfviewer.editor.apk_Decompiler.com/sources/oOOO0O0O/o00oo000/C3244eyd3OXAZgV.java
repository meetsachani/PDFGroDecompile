package oOOO0O0O.o00oo000;

import b.HISPj7KHQ7;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8806Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oo000.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3244eyd3OXAZgV extends InputStream {
    public final /* synthetic */ ReadableByteChannel o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3244eyd3OXAZgV(ReadableByteChannel readableByteChannel, int i) {
        this.o0000OO0 = i;
        this.o0000OO = readableByteChannel;
    }

    private final void Wja3o2vx62() {
    }

    private final void eyd3OXAZgV() {
    }

    public final int available() {
        switch (this.o0000OO0) {
            case 0:
                return (int) Math.min(((HISPj7KHQ7) this.o0000OO).o0000OO, 2147483647L);
            case 1:
                OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.o0000OO;
                if (!oyIbF7L6XB.o0000OOO) {
                    return (int) Math.min(oyIbF7L6XB.o0000OO0.o0000OO, 2147483647L);
                }
                throw new IOException("closed");
            case 2:
                return (int) Math.min(((C8803OyIbF7L6XB) this.o0000OO).o000oOoO(), (long) Integer.MAX_VALUE);
            default:
                C8794OooOoOO oooOoOO = (C8794OooOoOO) this.o0000OO;
                if (!oooOoOO.o0000OOO) {
                    return (int) Math.min(oooOoOO.o0000OO.o000oOoO(), (long) Integer.MAX_VALUE);
                }
                throw new IOException("closed");
        }
    }

    public final void close() {
        switch (this.o0000OO0) {
            case 0:
                return;
            case 1:
                ((OyIbF7L6XB) this.o0000OO).close();
                return;
            case 2:
                return;
            default:
                ((C8794OooOoOO) this.o0000OO).close();
                return;
        }
    }

    public final int read() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.o0000OO;
                if (hISPj7KHQ7.o0000OO > 0) {
                    return hISPj7KHQ7.OooO0oo() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                }
                return -1;
            case 1:
                OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.o0000OO;
                if (!oyIbF7L6XB.o0000OOO) {
                    HISPj7KHQ7 hISPj7KHQ72 = oyIbF7L6XB.o0000OO0;
                    if (hISPj7KHQ72.o0000OO == 0 && oyIbF7L6XB.o0000OO.o00000OO(hISPj7KHQ72, 8192) == -1) {
                        return -1;
                    }
                    return oyIbF7L6XB.o0000OO0.OooO0oo() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                }
                throw new IOException("closed");
            case 2:
                C8803OyIbF7L6XB oyIbF7L6XB2 = (C8803OyIbF7L6XB) this.o0000OO;
                if (oyIbF7L6XB2.o000oOoO() > 0) {
                    return oyIbF7L6XB2.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                }
                return -1;
            default:
                C8794OooOoOO oooOoOO = (C8794OooOoOO) this.o0000OO;
                if (oooOoOO.o0000OOO) {
                    throw new IOException("closed");
                } else if (oooOoOO.o0000OO.o000oOoO() == 0 && oooOoOO.o0000OO0.read(oooOoOO.o0000OO, 8192) == -1) {
                    return -1;
                } else {
                    return oooOoOO.o0000OO.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                }
        }
    }

    public final String toString() {
        switch (this.o0000OO0) {
            case 0:
                return ((HISPj7KHQ7) this.o0000OO) + ".inputStream()";
            case 1:
                return ((OyIbF7L6XB) this.o0000OO) + ".inputStream()";
            case 2:
                return ((C8803OyIbF7L6XB) this.o0000OO) + ".inputStream()";
            default:
                return ((C8794OooOoOO) this.o0000OO) + ".inputStream()";
        }
    }

    public final int read(byte[] bArr, int i, int i2) {
        switch (this.o0000OO0) {
            case 0:
                return ((HISPj7KHQ7) this.o0000OO).Wja3o2vx62(bArr, i, i2);
            case 1:
                OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.o0000OO;
                if (!oyIbF7L6XB.o0000OOO) {
                    OooO0o.HISPj7KHQ7((long) bArr.length, (long) i, (long) i2);
                    HISPj7KHQ7 hISPj7KHQ7 = oyIbF7L6XB.o0000OO0;
                    if (hISPj7KHQ7.o0000OO == 0 && oyIbF7L6XB.o0000OO.o00000OO(hISPj7KHQ7, 8192) == -1) {
                        return -1;
                    }
                    return oyIbF7L6XB.o0000OO0.Wja3o2vx62(bArr, i, i2);
                }
                throw new IOException("closed");
            case 2:
                C8255OooO0o0.OooOOO0(bArr, "sink");
                return ((C8803OyIbF7L6XB) this.o0000OO).read(bArr, i, i2);
            default:
                C8255OooO0o0.OooOOO0(bArr, "data");
                C8794OooOoOO oooOoOO = (C8794OooOoOO) this.o0000OO;
                if (!oooOoOO.o0000OOO) {
                    C8806Wja3o2vx62.Wja3o2vx62((long) bArr.length, (long) i, (long) i2);
                    if (oooOoOO.o0000OO.o000oOoO() == 0 && oooOoOO.o0000OO0.read(oooOoOO.o0000OO, 8192) == -1) {
                        return -1;
                    }
                    return oooOoOO.o0000OO.read(bArr, i, i2);
                }
                throw new IOException("closed");
        }
    }
}
