package oOOO0O0O.o0Oooo;

import com.google.common.io.BaseEncoding$DecodingException;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import java.util.Objects;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Oooo.DxDJysLV5r  reason: case insensitive filesystem */
public class C5438DxDJysLV5r extends C5437BsUTWEAMAI {
    public final C5439HISPj7KHQ7 HISPj7KHQ7;
    public final Character Wja3o2vx62;
    private volatile C5437BsUTWEAMAI ignoreCase;
    private volatile C5437BsUTWEAMAI lowerCase;
    private volatile C5437BsUTWEAMAI upperCase;

    public C5438DxDJysLV5r(C5439HISPj7KHQ7 hISPj7KHQ7, Character ch) {
        hISPj7KHQ7.getClass();
        this.HISPj7KHQ7 = hISPj7KHQ7;
        C5505OooOOO0.Oooo0o0(ch, "Padding character %s was already in alphabet", ch == null || !hISPj7KHQ7.BsUTWEAMAI(ch.charValue()));
        this.Wja3o2vx62 = ch;
    }

    public int DxDJysLV5r(byte[] bArr, CharSequence charSequence) {
        int i;
        int i2;
        CharSequence cWbN6pumKk = cWbN6pumKk(charSequence);
        int length = cWbN6pumKk.length();
        C5439HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        if (hISPj7KHQ7.DxDJysLV5r(length)) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < cWbN6pumKk.length()) {
                long j = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    i = hISPj7KHQ7.Wja3o2vx62;
                    i2 = hISPj7KHQ7.eyd3OXAZgV;
                    if (i5 >= i2) {
                        break;
                    }
                    j <<= i;
                    if (i3 + i5 < cWbN6pumKk.length()) {
                        j |= (long) hISPj7KHQ7.Wja3o2vx62(cWbN6pumKk.charAt(i6 + i3));
                        i6++;
                    }
                    i5++;
                }
                int i7 = hISPj7KHQ7.DxDJysLV5r;
                int i8 = (i7 * 8) - (i6 * i);
                int i9 = (i7 - 1) * 8;
                while (i9 >= i8) {
                    bArr[i4] = (byte) ((int) ((j >>> i9) & 255));
                    i9 -= 8;
                    i4++;
                }
                i3 += i2;
            }
            return i4;
        }
        throw new BaseEncoding$DecodingException("Invalid input length " + cWbN6pumKk.length());
    }

    public C5437BsUTWEAMAI OooO00o(C5439HISPj7KHQ7 hISPj7KHQ7, Character ch) {
        return new C5438DxDJysLV5r(hISPj7KHQ7, ch);
    }

    public final void OyIbF7L6XB(int i, int i2, StringBuilder sb, byte[] bArr) {
        C5505OooOOO0.OoooOO0(i, i + i2, bArr.length);
        C5439HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        int i3 = 0;
        C5505OooOOO0.Oooo0o(i2 <= hISPj7KHQ7.DxDJysLV5r);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | ((long) (bArr[i + i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) << 8;
        }
        int i5 = hISPj7KHQ7.Wja3o2vx62;
        int i6 = ((i2 + 1) * 8) - i5;
        while (i3 < i2 * 8) {
            sb.append(hISPj7KHQ7.eyd3OXAZgV(((int) (j >>> (i6 - i3))) & hISPj7KHQ7.HISPj7KHQ7));
            i3 += i5;
        }
        Character ch = this.Wja3o2vx62;
        if (ch != null) {
            while (i3 < hISPj7KHQ7.DxDJysLV5r * 8) {
                sb.append(ch.charValue());
                i3 += i5;
            }
        }
    }

    public void R7N8DF4OVS(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        C5505OooOOO0.OoooOO0(0, i, bArr.length);
        while (i2 < i) {
            C5439HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
            OyIbF7L6XB(i2, Math.min(hISPj7KHQ7.DxDJysLV5r, i - i2), sb, bArr);
            i2 += hISPj7KHQ7.DxDJysLV5r;
        }
    }

    public final C5437BsUTWEAMAI SJowARcXwM() {
        C5437BsUTWEAMAI bsUTWEAMAI = this.upperCase;
        if (bsUTWEAMAI == null) {
            C5439HISPj7KHQ7 R7N8DF4OVS = this.HISPj7KHQ7.R7N8DF4OVS();
            bsUTWEAMAI = R7N8DF4OVS == this.HISPj7KHQ7 ? this : OooO00o(R7N8DF4OVS, this.Wja3o2vx62);
            this.upperCase = bsUTWEAMAI;
        }
        return bsUTWEAMAI;
    }

    public final CharSequence cWbN6pumKk(CharSequence charSequence) {
        Character ch = this.Wja3o2vx62;
        if (ch == null) {
            return charSequence;
        }
        char charValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == charValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5438DxDJysLV5r)) {
            return false;
        }
        C5438DxDJysLV5r dxDJysLV5r = (C5438DxDJysLV5r) obj;
        return this.HISPj7KHQ7.equals(dxDJysLV5r.HISPj7KHQ7) && Objects.equals(this.Wja3o2vx62, dxDJysLV5r.Wja3o2vx62);
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode() ^ Objects.hashCode(this.Wja3o2vx62);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        C5439HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        sb.append(hISPj7KHQ7);
        if (8 % hISPj7KHQ7.Wja3o2vx62 != 0) {
            Character ch = this.Wja3o2vx62;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public C5438DxDJysLV5r(String str, String str2) {
        this(new C5439HISPj7KHQ7(str, str2.toCharArray()), Character.valueOf(dc.T));
    }
}
