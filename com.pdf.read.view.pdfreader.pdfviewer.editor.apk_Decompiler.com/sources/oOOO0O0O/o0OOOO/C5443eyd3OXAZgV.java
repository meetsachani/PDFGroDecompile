package oOOO0O0O.o0Oooo;

import com.google.common.io.BaseEncoding$DecodingException;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Oooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5443eyd3OXAZgV extends C5438DxDJysLV5r {
    public C5443eyd3OXAZgV(String str, String str2) {
        this(new C5439HISPj7KHQ7(str, str2.toCharArray()), Character.valueOf(dc.T));
    }

    public final int DxDJysLV5r(byte[] bArr, CharSequence charSequence) {
        CharSequence cWbN6pumKk = cWbN6pumKk(charSequence);
        int length = cWbN6pumKk.length();
        C5439HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        if (hISPj7KHQ7.DxDJysLV5r(length)) {
            int i = 0;
            int i2 = 0;
            while (i < cWbN6pumKk.length()) {
                int i3 = i + 2;
                int Wja3o2vx62 = (hISPj7KHQ7.Wja3o2vx62(cWbN6pumKk.charAt(i + 1)) << 12) | (hISPj7KHQ7.Wja3o2vx62(cWbN6pumKk.charAt(i)) << 18);
                int i4 = i2 + 1;
                bArr[i2] = (byte) (Wja3o2vx62 >>> 16);
                if (i3 < cWbN6pumKk.length()) {
                    int i5 = i + 3;
                    int Wja3o2vx622 = Wja3o2vx62 | (hISPj7KHQ7.Wja3o2vx62(cWbN6pumKk.charAt(i3)) << 6);
                    int i6 = i2 + 2;
                    bArr[i4] = (byte) ((Wja3o2vx622 >>> 8) & 255);
                    if (i5 < cWbN6pumKk.length()) {
                        i += 4;
                        i2 += 3;
                        bArr[i6] = (byte) ((Wja3o2vx622 | hISPj7KHQ7.Wja3o2vx62(cWbN6pumKk.charAt(i5))) & 255);
                    } else {
                        i2 = i6;
                        i = i5;
                    }
                } else {
                    i2 = i4;
                    i = i3;
                }
            }
            return i2;
        }
        throw new BaseEncoding$DecodingException("Invalid input length " + cWbN6pumKk.length());
    }

    public final C5437BsUTWEAMAI OooO00o(C5439HISPj7KHQ7 hISPj7KHQ7, Character ch) {
        return new C5443eyd3OXAZgV(hISPj7KHQ7, ch);
    }

    public final void R7N8DF4OVS(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        C5505OooOOO0.OoooOO0(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = (bArr[i2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
            i2 += 3;
            byte b2 = i5 | ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            C5439HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
            sb.append(hISPj7KHQ7.eyd3OXAZgV(b2 >>> 18));
            sb.append(hISPj7KHQ7.eyd3OXAZgV((b2 >>> 12) & 63));
            sb.append(hISPj7KHQ7.eyd3OXAZgV((b2 >>> 6) & 63));
            sb.append(hISPj7KHQ7.eyd3OXAZgV(b2 & 63));
        }
        if (i2 < i) {
            OyIbF7L6XB(i2, i - i2, sb, bArr);
        }
    }

    public C5443eyd3OXAZgV(C5439HISPj7KHQ7 hISPj7KHQ7, Character ch) {
        super(hISPj7KHQ7, ch);
        C5505OooOOO0.Oooo0o(hISPj7KHQ7.chars.length == 64);
    }
}
