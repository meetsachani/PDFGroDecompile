package oOOO0O0O.oOOoOOO0;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;
import oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOoOOO0.OooO  reason: case insensitive filesystem */
public final class C9558OooO extends C9574Wja3o2vx62 {
    public static final boolean o0000OO0 = Boolean.getBoolean("com.tom_roush.pdfbox.forceParsing");
    private byte[] bytes;
    private boolean forceHexForm;

    public C9558OooO(String str) {
        for (char HISPj7KHQ7 : str.toCharArray()) {
            if (!C9569OooOO0o.HISPj7KHQ7(HISPj7KHQ7)) {
                byte[] bytes2 = str.getBytes(C7421HISPj7KHQ7.Wja3o2vx62);
                byte[] bArr = new byte[(bytes2.length + 2)];
                this.bytes = bArr;
                bArr[0] = -2;
                bArr[1] = -1;
                System.arraycopy(bytes2, 0, bArr, 2, bytes2.length);
                return;
            }
        }
        this.bytes = C9569OooOO0o.Wja3o2vx62(str);
    }

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).Oooo0o(this);
        return null;
    }

    public final byte[] OooOOOo() {
        return this.bytes;
    }

    public final boolean OooOo0o() {
        return this.forceHexForm;
    }

    public final String OooOoOO() {
        byte[] bArr = this.bytes;
        if (bArr.length >= 2) {
            byte b2 = bArr[0];
            if ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 254 && (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255) {
                return new String(bArr, 2, bArr.length - 2, C7421HISPj7KHQ7.Wja3o2vx62);
            }
            if ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255 && (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 254) {
                return new String(bArr, 2, bArr.length - 2, C7421HISPj7KHQ7.eyd3OXAZgV);
            }
        }
        return C9569OooOO0o.DxDJysLV5r(bArr);
    }

    public final void Oooo000(byte[] bArr) {
        this.bytes = (byte[]) bArr.clone();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9558OooO)) {
            return false;
        }
        C9558OooO oooO = (C9558OooO) obj;
        return OooOoOO().equals(oooO.OooOoOO()) && this.forceHexForm == oooO.forceHexForm;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.bytes) + (this.forceHexForm ? 17 : 0);
    }

    public final String toString() {
        return "COSString{" + OooOoOO() + "}";
    }

    public C9558OooO(byte[] bArr) {
        Oooo000(bArr);
    }
}
