package oOOO0O0O.oOo000oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.logging.Level;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo0;
import oOOO0O0O.oO0oooOO.Oooo000;

/* renamed from: oOOO0O0O.oOo000oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9751R7N8DF4OVS implements Oooo000 {
    public byte o0000OO;
    public int o0000OO0;
    public int o0000OOO;
    public int o0000OOo;
    public short o0000Oo0;
    private final C8770OooO0O0 source;

    public C9751R7N8DF4OVS(C8794OooOoOO oooOoOO) {
        this.source = oooOoOO;
    }

    public final void close() {
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        int i;
        int readInt;
        do {
            int i2 = this.o0000OOo;
            if (i2 == 0) {
                this.source.skip((long) this.o0000Oo0);
                this.o0000Oo0 = 0;
                if ((this.o0000OO & 4) != 0) {
                    return -1;
                }
                i = this.o0000OOO;
                int eyd3OXAZgV = OooO00o.eyd3OXAZgV(this.source);
                this.o0000OOo = eyd3OXAZgV;
                this.o0000OO0 = eyd3OXAZgV;
                byte readByte = (byte) (this.source.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                this.o0000OO = (byte) (this.source.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                if (OooO00o.logger.isLoggable(Level.FINE)) {
                    OooO00o.logger.fine(C9754cWbN6pumKk.HISPj7KHQ7(true, this.o0000OOO, this.o0000OO0, readByte, this.o0000OO));
                }
                readInt = this.source.readInt() & Integer.MAX_VALUE;
                this.o0000OOO = readInt;
                if (readByte != 9) {
                    OooO00o.BsUTWEAMAI("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
                    throw null;
                }
            } else {
                long read = this.source.read(oyIbF7L6XB, Math.min(j, (long) i2));
                if (read == -1) {
                    return -1;
                }
                this.o0000OOo -= (int) read;
                return read;
            }
        } while (readInt == i);
        OooO00o.BsUTWEAMAI("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    public final Oooo0 timeout() {
        return this.source.timeout();
    }
}
