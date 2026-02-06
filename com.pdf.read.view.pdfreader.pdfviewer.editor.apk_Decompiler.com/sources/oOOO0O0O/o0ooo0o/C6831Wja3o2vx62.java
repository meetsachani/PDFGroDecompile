package oOOO0O0O.o0ooo0o;

import java.io.OutputStream;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0ooo0oo.C6836OooO00o;
import oOOO0O0O.o0ooo0oo.C6840OooO0o;
import oOOO0O0O.o0ooo0oo.C6842OooO0oO;
import oOOO0O0O.o0oooO0.C6849DxDJysLV5r;

/* renamed from: oOOO0O0O.o0ooo0o.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6831Wja3o2vx62 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static C6832eyd3OXAZgV schema = new C6840OooO0o();
    private static C6829DxDJysLV5r versionInfo = null;

    public static C6832eyd3OXAZgV HISPj7KHQ7() {
        return schema;
    }

    public static synchronized C6829DxDJysLV5r Wja3o2vx62() {
        C6829DxDJysLV5r dxDJysLV5r;
        synchronized (C6831Wja3o2vx62.class) {
            try {
                if (versionInfo == null) {
                    versionInfo = new C6668Wja3o2vx62(16);
                }
            } catch (Throwable th) {
                throw th;
            }
            dxDJysLV5r = versionInfo;
        }
        return dxDJysLV5r;
    }

    public static void eyd3OXAZgV(C6836OooO00o oooO00o, OutputStream outputStream, C6849DxDJysLV5r dxDJysLV5r) {
        if (oooO00o instanceof C6836OooO00o) {
            if (dxDJysLV5r == null) {
                dxDJysLV5r = new C6849DxDJysLV5r();
            }
            if (dxDJysLV5r.DxDJysLV5r(8192)) {
                oooO00o.OyIbF7L6XB();
            }
            new C6842OooO0oO().SJowARcXwM(oooO00o, outputStream, dxDJysLV5r);
            return;
        }
        throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
    }
}
