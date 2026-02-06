package oOOO0O0O.oO00ooo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* renamed from: oOOO0O0O.oO00ooo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C7636OooO0Oo {
    public static final String[] HISPj7KHQ7 = new String[0];
    public static final Charset Wja3o2vx62 = Charset.forName(C.UTF8_NAME);

    public static Object[] HISPj7KHQ7(Object[] objArr, Object[] objArr2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            int length = objArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Object obj2 = objArr2[i];
                if (obj.equals(obj2)) {
                    arrayList.add(obj2);
                    break;
                }
                i++;
            }
        }
        return arrayList.toArray((Object[]) Array.newInstance(String.class, arrayList.size()));
    }
}
