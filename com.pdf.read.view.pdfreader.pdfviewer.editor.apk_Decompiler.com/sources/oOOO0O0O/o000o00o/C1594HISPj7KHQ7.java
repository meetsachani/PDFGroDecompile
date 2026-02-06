package oOOO0O0O.o000o00o;

import android.view.View;
import android.view.ViewParent;
import androidx.core.view.HISPj7KHQ7;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8311OooO0O0;
import oOOO0O0O.oO0oOOoo.C8315OooO0o0;

/* renamed from: oOOO0O0O.o000o00o.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C1594HISPj7KHQ7 {
    private static final int IsPoolingContainerTag = 2131362670;
    private static final int PoolingContainerListenerHolderTag = 2131363254;

    public static final void DxDJysLV5r(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        view.setTag(IsPoolingContainerTag, Boolean.TRUE);
    }

    public static final void HISPj7KHQ7(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        C8311OooO0O0 HISPj7KHQ7 = C8315OooO0o0.HISPj7KHQ7((Function2) HISPj7KHQ7.HISPj7KHQ7(view).Wja3o2vx62);
        while (HISPj7KHQ7.hasNext()) {
            Wja3o2vx62((View) HISPj7KHQ7.next()).Wja3o2vx62();
        }
    }

    public static final C1596eyd3OXAZgV Wja3o2vx62(View view) {
        int i = PoolingContainerListenerHolderTag;
        C1596eyd3OXAZgV eyd3oxazgv = (C1596eyd3OXAZgV) view.getTag(i);
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        C1596eyd3OXAZgV eyd3oxazgv2 = new C1596eyd3OXAZgV();
        view.setTag(i, eyd3oxazgv2);
        return eyd3oxazgv2;
    }

    public static final boolean eyd3OXAZgV(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        Iterator it2 = HISPj7KHQ7.Wja3o2vx62(view).iterator();
        while (true) {
            boolean z = false;
            if (!it2.hasNext()) {
                return false;
            }
            ViewParent viewParent = (ViewParent) it2.next();
            if (viewParent instanceof View) {
                View view2 = (View) viewParent;
                C8255OooO0o0.OooOOO0(view2, "<this>");
                Object tag = view2.getTag(IsPoolingContainerTag);
                Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                if (bool != null) {
                    z = bool.booleanValue();
                }
                if (z) {
                    return true;
                }
            }
        }
    }
}
