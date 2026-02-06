package oOOO0O0O.o0ooOOoo;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: oOOO0O0O.o0ooOOoo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5659cWbN6pumKk {
    @Nullable
    private final C5656R7N8DF4OVS backCallbackDelegate;
    @NonNull
    private final C5658Wja3o2vx62 backHandler;
    @NonNull
    private final View view;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.o0ooOOoo.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.o0ooOOoo.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: oOOO0O0O.o0ooOOoo.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: oOOO0O0O.o0ooOOoo.R7N8DF4OVS} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C5659cWbN6pumKk(oOOO0O0O.o0ooOOoo.C5658Wja3o2vx62 r3, android.view.View r4) {
        /*
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L_0x000f
            oOOO0O0O.o0ooOOoo.BsUTWEAMAI r0 = new oOOO0O0O.o0ooOOoo.BsUTWEAMAI
            r0.<init>()
            goto L_0x001a
        L_0x000f:
            r1 = 33
            if (r0 < r1) goto L_0x0019
            oOOO0O0O.o0ooOOoo.eyd3OXAZgV r0 = new oOOO0O0O.o0ooOOoo.eyd3OXAZgV
            r0.<init>()
            goto L_0x001a
        L_0x0019:
            r0 = 0
        L_0x001a:
            r2.backCallbackDelegate = r0
            r2.backHandler = r3
            r2.view = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooOOoo.C5659cWbN6pumKk.<init>(oOOO0O0O.o0ooOOoo.Wja3o2vx62, android.view.View):void");
    }

    public final boolean HISPj7KHQ7() {
        return this.backCallbackDelegate != null;
    }

    public final void Wja3o2vx62(boolean z) {
        C5656R7N8DF4OVS r7n8df4ovs = this.backCallbackDelegate;
        if (r7n8df4ovs != null) {
            ((C5660eyd3OXAZgV) r7n8df4ovs).eyd3OXAZgV(this.backHandler, this.view, z);
        }
    }

    public final void eyd3OXAZgV() {
        C5656R7N8DF4OVS r7n8df4ovs = this.backCallbackDelegate;
        if (r7n8df4ovs != null) {
            ((C5660eyd3OXAZgV) r7n8df4ovs).DxDJysLV5r(this.view);
        }
    }
}
