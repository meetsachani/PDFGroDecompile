package oOOO0O0O.o00oo000;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public abstract class OooO0o {
    public static final Charset HISPj7KHQ7 = Charset.forName(C.UTF8_NAME);

    public static void HISPj7KHQ7(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("size=", " offset=", j);
            OooOO0o.append(j2);
            OooOO0o.append(" byteCount=");
            OooOO0o.append(j3);
            throw new ArrayIndexOutOfBoundsException(OooOO0o.toString());
        }
    }
}
