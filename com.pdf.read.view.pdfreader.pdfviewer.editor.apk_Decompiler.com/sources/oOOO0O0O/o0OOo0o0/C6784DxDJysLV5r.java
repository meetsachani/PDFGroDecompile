package oOOO0O0O.o0ooO0o0;

import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o0ooO0o0.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C6784DxDJysLV5r {
    private static C6787eyd3OXAZgV arcfour = new C6787eyd3OXAZgV();

    static {
        C6787eyd3OXAZgV eyd3oxazgv = arcfour;
        byte[] bytes = (System.currentTimeMillis() + Marker.ANY_NON_NULL_MARKER + Runtime.getRuntime().freeMemory()).getBytes();
        eyd3oxazgv.getClass();
        eyd3oxazgv.Wja3o2vx62(bytes.length, bytes);
    }

    public static byte[] HISPj7KHQ7(int i) {
        byte[] bArr = new byte[i];
        synchronized (arcfour) {
            C6787eyd3OXAZgV eyd3oxazgv = arcfour;
            eyd3oxazgv.getClass();
            eyd3oxazgv.HISPj7KHQ7(bArr, 0, i, bArr);
        }
        return bArr;
    }
}
