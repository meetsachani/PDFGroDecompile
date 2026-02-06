package oOOO0O0O.o0Oo0Oo0;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import java.net.URLDecoder;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

public final class OooO0O0 extends SJowARcXwM {
    private int bytesRemaining;
    @Nullable
    private byte[] data;
    @Nullable
    private C4658OooO0oO dataSpec;
    private int readPosition;

    public final void close() {
        if (this.data != null) {
            this.data = null;
            BsUTWEAMAI();
        }
        this.dataSpec = null;
    }

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
        R7N8DF4OVS();
        this.dataSpec = oooO0oO;
        Uri uri = oooO0oO.HISPj7KHQ7;
        String scheme = uri.getScheme();
        boolean equals = "data".equals(scheme);
        C3607eyd3OXAZgV.OooO0O0(equals, "Unsupported scheme: " + scheme);
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length == 2) {
            String str = split[1];
            if (split[0].contains(";base64")) {
                try {
                    this.data = Base64.decode(str, 0);
                } catch (IllegalArgumentException e) {
                    throw ParserException.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e);
                }
            } else {
                this.data = URLDecoder.decode(str, C5391OyIbF7L6XB.HISPj7KHQ7.name()).getBytes(C5391OyIbF7L6XB.eyd3OXAZgV);
            }
            byte[] bArr = this.data;
            long j = oooO0oO.R7N8DF4OVS;
            if (j <= ((long) bArr.length)) {
                int i2 = (int) j;
                this.readPosition = i2;
                int length = bArr.length - i2;
                this.bytesRemaining = length;
                long j2 = oooO0oO.cWbN6pumKk;
                int i3 = (j2 > -1 ? 1 : (j2 == -1 ? 0 : -1));
                if (i3 != 0) {
                    this.bytesRemaining = (int) Math.min((long) length, j2);
                }
                cWbN6pumKk(oooO0oO);
                return i3 != 0 ? j2 : (long) this.bytesRemaining;
            }
            this.data = null;
            throw new DataSourceException(2008);
        }
        throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + uri, (Throwable) null);
    }

    public final Uri getUri() {
        C4658OooO0oO oooO0oO = this.dataSpec;
        if (oooO0oO != null) {
            return oooO0oO.HISPj7KHQ7;
        }
        return null;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.bytesRemaining;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.data;
        int i4 = C4650Oooo0o0.HISPj7KHQ7;
        System.arraycopy(bArr2, this.readPosition, bArr, i, min);
        this.readPosition += min;
        this.bytesRemaining -= min;
        DxDJysLV5r(min);
        return min;
    }
}
