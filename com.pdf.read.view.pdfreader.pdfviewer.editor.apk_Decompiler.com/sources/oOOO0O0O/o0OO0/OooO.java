package oOOO0O0O.o0Oo0;

import android.net.Uri;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;

public final class OooO implements C4656OooO0Oo {
    private int bytesUntilMetadata;
    private final C4509OooO0oo listener;
    private final int metadataIntervalBytes;
    private final byte[] metadataLengthByteHolder;
    private final C4656OooO0Oo upstream;

    public OooO(C4656OooO0Oo oooO0Oo, int i, C4509OooO0oo oooO0oo) {
        C3607eyd3OXAZgV.OooO00o(i > 0);
        this.upstream = oooO0Oo;
        this.metadataIntervalBytes = i;
        this.listener = oooO0oo;
        this.metadataLengthByteHolder = new byte[1];
        this.bytesUntilMetadata = i;
    }

    public final void Wja3o2vx62(C4676Oooo00o oooo00o) {
        oooo00o.getClass();
        this.upstream.Wja3o2vx62(oooo00o);
    }

    public final void close() {
        throw new UnsupportedOperationException();
    }

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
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
                        ((C4528Oooo0O0) this.listener).cWbN6pumKk(new C4643OooOoo0(bArr2, i4));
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
