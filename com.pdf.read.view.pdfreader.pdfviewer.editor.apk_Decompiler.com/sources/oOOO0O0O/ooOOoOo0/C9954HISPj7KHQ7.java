package oOOO0O0O.ooOOOoO0;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooOOOoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9954HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final byte[] RN_BYTES;

    static {
        byte[] bArr;
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        if (C8255OooO0o0.OooO0o(charset, charset)) {
            bArr = C8337OooOOo0.ooOO("\r\n");
        } else {
            CharsetEncoder newEncoder = charset.newEncoder();
            C8255OooO0o0.OooOO0o(newEncoder, "charset.newEncoder()");
            bArr = C9944HISPj7KHQ7.BsUTWEAMAI(newEncoder, "\r\n", 2);
        }
        RN_BYTES = bArr;
    }
}
