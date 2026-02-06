package oOOO0O0O.o0Oooo;

import com.google.common.io.BaseEncoding$DecodingException;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Oooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5441Wja3o2vx62 extends C5438DxDJysLV5r {
    public final char[] eyd3OXAZgV = new char[512];

    public C5441Wja3o2vx62(C5439HISPj7KHQ7 hISPj7KHQ7) {
        super(hISPj7KHQ7, (Character) null);
        C5505OooOOO0.Oooo0o(hISPj7KHQ7.chars.length == 16);
        for (int i = 0; i < 256; i++) {
            this.eyd3OXAZgV[i] = hISPj7KHQ7.eyd3OXAZgV(i >>> 4);
            this.eyd3OXAZgV[i | 256] = hISPj7KHQ7.eyd3OXAZgV(i & 15);
        }
    }

    public final int DxDJysLV5r(byte[] bArr, CharSequence charSequence) {
        if (charSequence.length() % 2 != 1) {
            int i = 0;
            int i2 = 0;
            while (i < charSequence.length()) {
                char charAt = charSequence.charAt(i);
                C5439HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
                bArr[i2] = (byte) ((hISPj7KHQ7.Wja3o2vx62(charAt) << 4) | hISPj7KHQ7.Wja3o2vx62(charSequence.charAt(i + 1)));
                i += 2;
                i2++;
            }
            return i2;
        }
        throw new BaseEncoding$DecodingException("Invalid input length " + charSequence.length());
    }

    public final C5437BsUTWEAMAI OooO00o(C5439HISPj7KHQ7 hISPj7KHQ7, Character ch) {
        return new C5441Wja3o2vx62(hISPj7KHQ7);
    }

    public final void R7N8DF4OVS(StringBuilder sb, byte[] bArr, int i) {
        C5505OooOOO0.OoooOO0(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            byte b2 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            char[] cArr = this.eyd3OXAZgV;
            sb.append(cArr[b2]);
            sb.append(cArr[b2 | PublisherCallbacks.NORMAL_FLOW]);
        }
    }
}
