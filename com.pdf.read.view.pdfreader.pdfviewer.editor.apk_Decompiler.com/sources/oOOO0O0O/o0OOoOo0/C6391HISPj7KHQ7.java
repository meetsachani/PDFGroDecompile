package oOOO0O0O.o0oOoOo0;

import android.content.Context;
import com.grow.common.utilities.subscription_module.SubscriptionBuilder;
import java.util.List;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oOoO.C6367DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6391HISPj7KHQ7 {
    public static final void HISPj7KHQ7(Context context, List list, List list2, Function1 function1) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        try {
            SubscriptionBuilder.Companion.getInstance().getAllPurchaseData(context, list, list2, new C6367DxDJysLV5r(function1, 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r1 = r1.getActivity();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean Wja3o2vx62(androidx.fragment.app.Fragment r1) {
        /*
            if (r1 == 0) goto L_0x001c
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L_0x001c
            androidx.fragment.app.FragmentActivity r1 = r1.getActivity()
            if (r1 == 0) goto L_0x001c
            boolean r0 = r1.isFinishing()
            if (r0 != 0) goto L_0x001c
            boolean r1 = r1.isDestroyed()
            if (r1 != 0) goto L_0x001c
            r1 = 1
            goto L_0x001d
        L_0x001c:
            r1 = 0
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoOo0.C6391HISPj7KHQ7.Wja3o2vx62(androidx.fragment.app.Fragment):boolean");
    }
}
