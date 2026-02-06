package oOOO0O0O.o00O00OO;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import java.net.URLDecoder;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class DxDJysLV5r extends Wja3o2vx62 {
    private int bytesRemaining;
    private byte[] data;
    private OyIbF7L6XB dataSpec;
    private int readPosition;

    public final void close() {
        if (this.data != null) {
            this.data = null;
            BsUTWEAMAI();
        }
        this.dataSpec = null;
    }

    public final long eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        R7N8DF4OVS();
        this.dataSpec = oyIbF7L6XB;
        Uri normalizeScheme = oyIbF7L6XB.HISPj7KHQ7.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        boolean equals = "data".equals(scheme);
        C8253OooO0Oo.OooO(equals, "Unsupported scheme: " + scheme);
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        int i = C1919OooOo0o.HISPj7KHQ7;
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
            long j = oyIbF7L6XB.R7N8DF4OVS;
            if (j <= ((long) bArr.length)) {
                int i2 = (int) j;
                this.readPosition = i2;
                int length = bArr.length - i2;
                this.bytesRemaining = length;
                long j2 = oyIbF7L6XB.cWbN6pumKk;
                int i3 = (j2 > -1 ? 1 : (j2 == -1 ? 0 : -1));
                if (i3 != 0) {
                    this.bytesRemaining = (int) Math.min((long) length, j2);
                }
                cWbN6pumKk(oyIbF7L6XB);
                return i3 != 0 ? j2 : (long) this.bytesRemaining;
            }
            this.data = null;
            throw new DataSourceException(2008);
        }
        throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + normalizeScheme, (Throwable) null);
    }

    public final Uri getUri() {
        OyIbF7L6XB oyIbF7L6XB = this.dataSpec;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.HISPj7KHQ7;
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
        int i4 = C1919OooOo0o.HISPj7KHQ7;
        System.arraycopy(bArr2, this.readPosition, bArr, i, min);
        this.readPosition += min;
        this.bytesRemaining -= min;
        DxDJysLV5r(min);
        return min;
    }
}
