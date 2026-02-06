package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import oOOO0O0O.OooooOo.C0968OooOo00;
import oOOO0O0O.OooooOo.C0985Oooo0o;
import oOOO0O0O.OooooOo.C0990OoooO00;
import oOOO0O0O.OooooOo.C0994Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

/* renamed from: androidx.compose.foundation.layout.OooOO0o  reason: case insensitive filesystem */
public final class C0298OooOO0o {
    public static final C0994Wja3o2vx62 HISPj7KHQ7(int i, String str) {
        int i2 = C0990OoooO00.HISPj7KHQ7;
        return new C0994Wja3o2vx62(i, str);
    }

    public static final C0985Oooo0o Wja3o2vx62(int i, String str) {
        int i2 = C0990OoooO00.HISPj7KHQ7;
        return new C0985Oooo0o(new C0968OooOo00(0, 0, 0, 0), str);
    }

    public static C0990OoooO00 eyd3OXAZgV(C3061cWbN6pumKk cwbn6pumkk) {
        C0990OoooO00 ooooO00;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1366542614);
        View view = (View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk());
        synchronized (C0990OoooO00.viewMap) {
            try {
                WeakHashMap HISPj7KHQ7 = C0990OoooO00.viewMap;
                Object obj = HISPj7KHQ7.get(view);
                if (obj == null) {
                    obj = new C0990OoooO00(view);
                    HISPj7KHQ7.put(view, obj);
                }
                ooooO00 = (C0990OoooO00) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        C3017OooOo.Wja3o2vx62(ooooO00, new WindowInsetsHolder$Companion$current$1(ooooO00, view), dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        return ooooO00;
    }
}
