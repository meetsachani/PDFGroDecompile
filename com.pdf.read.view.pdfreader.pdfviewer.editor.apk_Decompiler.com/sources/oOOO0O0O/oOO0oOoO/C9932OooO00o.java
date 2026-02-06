package oOOO0O0O.oOo0oooO;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo0oooO.OooO00o  reason: case insensitive filesystem */
public final class C9932OooO00o extends C9937Wja3o2vx62 {
    @NotNull
    private final byte[] bytes;
    @NotNull
    private final DxDJysLV5r contentType;
    @Nullable
    private final OooOOOO status = null;
    @NotNull
    private final String text;

    public C9932OooO00o(String str, DxDJysLV5r dxDJysLV5r) {
        byte[] bArr;
        C8255OooO0o0.OooOOO0(str, "text");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "contentType");
        this.text = str;
        this.contentType = dxDJysLV5r;
        Charset OooOO0 = C4651Wja3o2vx62.OooOO0(dxDJysLV5r);
        OooOO0 = OooOO0 == null ? eyd3OXAZgV.HISPj7KHQ7 : OooOO0;
        if (C8255OooO0o0.OooO0o(OooOO0, eyd3OXAZgV.HISPj7KHQ7)) {
            bArr = C8337OooOOo0.ooOO(str);
        } else {
            CharsetEncoder newEncoder = OooOO0.newEncoder();
            C8255OooO0o0.OooOO0o(newEncoder, "charset.newEncoder()");
            bArr = C9944HISPj7KHQ7.BsUTWEAMAI(newEncoder, str, str.length());
        }
        this.bytes = bArr;
    }

    public final byte[] DxDJysLV5r() {
        return this.bytes;
    }

    public final Long HISPj7KHQ7() {
        return Long.valueOf((long) this.bytes.length);
    }

    public final DxDJysLV5r Wja3o2vx62() {
        return this.contentType;
    }

    public final String toString() {
        return "TextContent[" + this.contentType + "] \"" + OooOO0.o0000oOo(30, this.text) + '\"';
    }
}
