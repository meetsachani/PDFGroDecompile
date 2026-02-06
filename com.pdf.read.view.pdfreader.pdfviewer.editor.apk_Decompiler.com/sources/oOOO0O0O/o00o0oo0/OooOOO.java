package oOOO0O0O.o00O0OO0;

import android.net.Uri;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o00O00OO.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOOO implements R7N8DF4OVS {
    private int bytesUntilMetadata;
    private final OooOOO0 listener;
    private final int metadataIntervalBytes;
    private final byte[] metadataLengthByteHolder;
    private final R7N8DF4OVS upstream;

    public OooOOO(R7N8DF4OVS r7n8df4ovs, int i, OooOOO0 oooOOO0) {
        C8253OooO0Oo.OooO0oo(i > 0);
        this.upstream = r7n8df4ovs;
        this.metadataIntervalBytes = i;
        this.listener = oooOOO0;
        this.metadataLengthByteHolder = new byte[1];
        this.bytesUntilMetadata = i;
    }

    public final void Wja3o2vx62(OooOOO0 oooOOO0) {
        oooOOO0.getClass();
        this.upstream.Wja3o2vx62(oooOOO0);
    }

    public final void close() {
        throw new UnsupportedOperationException();
    }

    public final long eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        throw new UnsupportedOperationException();
    }

    public final Map getResponseHeaders() {
        return this.upstream.getResponseHeaders();
    }

    public final Uri getUri() {
        return this.upstream.getUri();
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (this.bytesUntilMetadata == 0) {
            int i3 = 0;
            if (this.upstream.read(this.metadataLengthByteHolder, 0, 1) != -1) {
                int i4 = (this.metadataLengthByteHolder[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
                if (i4 != 0) {
                    byte[] bArr2 = new byte[i4];
                    int i5 = i4;
                    while (i5 > 0) {
                        int read = this.upstream.read(bArr2, i3, i5);
                        if (read != -1) {
                            i3 += read;
                            i5 -= read;
                        }
                    }
                    while (i4 > 0 && bArr2[i4 - 1] == 0) {
                        i4--;
                    }
                    if (i4 > 0) {
                        ((C2104Oooo0oO) this.listener).cWbN6pumKk(new C1913OooOOOo(bArr2, i4));
                    }
                }
                this.bytesUntilMetadata = this.metadataIntervalBytes;
            }
            return -1;
        }
        int read2 = this.upstream.read(bArr, i, Math.min(this.bytesUntilMetadata, i2));
        if (read2 != -1) {
            this.bytesUntilMetadata -= read2;
        }
        return read2;
    }
}
