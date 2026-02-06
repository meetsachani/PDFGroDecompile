package oOOO0O0O.oO0oOo00;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public abstract class eyd3OXAZgV {
    public static final Charset HISPj7KHQ7;
    public static final Charset Wja3o2vx62;
    public static final Charset eyd3OXAZgV;
    @Nullable
    private static volatile Charset utf_32;
    @Nullable
    private static volatile Charset utf_32be;
    @Nullable
    private static volatile Charset utf_32le;

    static {
        Charset forName = Charset.forName(C.UTF8_NAME);
        C8255OooO0o0.OooOO0o(forName, "forName(...)");
        HISPj7KHQ7 = forName;
        C8255OooO0o0.OooOO0o(Charset.forName(C.UTF16_NAME), "forName(...)");
        C8255OooO0o0.OooOO0o(Charset.forName("UTF-16BE"), "forName(...)");
        C8255OooO0o0.OooOO0o(Charset.forName("UTF-16LE"), "forName(...)");
        Charset forName2 = Charset.forName(C.ASCII_NAME);
        C8255OooO0o0.OooOO0o(forName2, "forName(...)");
        Wja3o2vx62 = forName2;
        Charset forName3 = Charset.forName("ISO-8859-1");
        C8255OooO0o0.OooOO0o(forName3, "forName(...)");
        eyd3OXAZgV = forName3;
    }

    public static Charset HISPj7KHQ7() {
        Charset charset = utf_32be;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        C8255OooO0o0.OooOO0o(forName, "forName(...)");
        utf_32be = forName;
        return forName;
    }

    public static Charset Wja3o2vx62() {
        Charset charset = utf_32le;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        C8255OooO0o0.OooOO0o(forName, "forName(...)");
        utf_32le = forName;
        return forName;
    }
}
