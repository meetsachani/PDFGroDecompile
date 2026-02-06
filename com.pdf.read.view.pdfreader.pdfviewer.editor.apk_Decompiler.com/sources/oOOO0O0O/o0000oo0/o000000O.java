package oOOO0O0O.o0000Oo0;

import android.view.ViewGroup;

public abstract class o000000O {
    private static final ViewGroup.LayoutParams DefaultLayoutParams = new ViewGroup.LayoutParams(-2, -2);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = "Wrapper";

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: androidx.compose.ui.platform.OooOO0o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final androidx.compose.ui.platform.C0352OooOO0o HISPj7KHQ7(androidx.compose.ui.platform.HISPj7KHQ7 r4, oOOO0O0O.o00oO0o.C3002OooO0Oo r5, androidx.compose.runtime.internal.HISPj7KHQ7 r6) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            androidx.compose.ui.platform.OooO0OO.HISPj7KHQ7()
            int r0 = r4.getChildCount()
            r1 = 0
            if (r0 <= 0) goto L_0x001d
            r0 = 0
            android.view.View r0 = r4.getChildAt(r0)
            boolean r2 = r0 instanceof androidx.compose.ui.platform.eyd3OXAZgV
            if (r2 == 0) goto L_0x001b
            androidx.compose.ui.platform.eyd3OXAZgV r0 = (androidx.compose.ui.platform.eyd3OXAZgV) r0
            goto L_0x0021
        L_0x001b:
            r0 = r1
            goto L_0x0021
        L_0x001d:
            r4.removeAllViews()
            goto L_0x001b
        L_0x0021:
            if (r0 != 0) goto L_0x003a
            androidx.compose.ui.platform.eyd3OXAZgV r0 = new androidx.compose.ui.platform.eyd3OXAZgV
            android.content.Context r2 = r4.getContext()
            java.lang.String r3 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            r0.<init>(r2)
            android.view.View r2 = r0.getView()
            android.view.ViewGroup$LayoutParams r3 = DefaultLayoutParams
            r4.addView((android.view.View) r2, (android.view.ViewGroup.LayoutParams) r3)
        L_0x003a:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r4 < r2) goto L_0x0079
            oOOO0O0O.o0000Oo0.o000000 r4 = oOOO0O0O.o0000Oo0.o000000.HISPj7KHQ7
            java.util.Map r4 = r4.HISPj7KHQ7(r0)
            boolean r4 = r4.isEmpty()
            r2 = 1
            r4 = r4 ^ r2
            if (r4 == 0) goto L_0x0079
            java.util.WeakHashMap r4 = new java.util.WeakHashMap
            r4.<init>()
            java.util.Set r4 = java.util.Collections.newSetFromMap(r4)
            r3 = 2131362663(0x7f0a0367, float:1.8345113E38)
            r0.setTag(r3, r4)
            boolean r4 = androidx.compose.ui.platform.C0348OooO0Oo.eyd3OXAZgV()
            if (r4 != 0) goto L_0x0079
            java.lang.Class<androidx.compose.ui.platform.OooO0Oo> r4 = androidx.compose.ui.platform.C0348OooO0Oo.class
            java.lang.String r3 = "isDebugInspectorInfoEnabled"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r3)     // Catch:{ Exception -> 0x0072 }
            r4.setAccessible(r2)     // Catch:{ Exception -> 0x0072 }
            r4.setBoolean(r1, r2)     // Catch:{ Exception -> 0x0072 }
            goto L_0x0079
        L_0x0072:
            java.lang.String r4 = TAG
            java.lang.String r2 = "Could not access isDebugInspectorInfoEnabled. Please set explicitly."
            android.util.Log.w(r4, r2)
        L_0x0079:
            oOOO0O0O.o0000OOo.OooOoo0 r4 = new oOOO0O0O.o0000OOo.OooOoo0
            androidx.compose.ui.node.BsUTWEAMAI r2 = r0.getRoot()
            java.lang.String r3 = "root"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            r4.<init>(r2)
            oOOO0O0O.o00oO0o.OooO0oO r2 = new oOOO0O0O.o00oO0o.OooO0oO
            r2.<init>(r5, r4)
            android.view.View r4 = r0.getView()
            r5 = 2131363823(0x7f0a07ef, float:1.8347466E38)
            java.lang.Object r4 = r4.getTag(r5)
            boolean r3 = r4 instanceof androidx.compose.ui.platform.C0352OooOO0o
            if (r3 == 0) goto L_0x009e
            r1 = r4
            androidx.compose.ui.platform.OooOO0o r1 = (androidx.compose.ui.platform.C0352OooOO0o) r1
        L_0x009e:
            if (r1 != 0) goto L_0x00ac
            androidx.compose.ui.platform.OooOO0o r1 = new androidx.compose.ui.platform.OooOO0o
            r1.<init>(r0, r2)
            android.view.View r4 = r0.getView()
            r4.setTag(r5, r1)
        L_0x00ac:
            r1.Wja3o2vx62(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000Oo0.o000000O.HISPj7KHQ7(androidx.compose.ui.platform.HISPj7KHQ7, oOOO0O0O.o00oO0o.OooO0Oo, androidx.compose.runtime.internal.HISPj7KHQ7):androidx.compose.ui.platform.OooOO0o");
    }
}
