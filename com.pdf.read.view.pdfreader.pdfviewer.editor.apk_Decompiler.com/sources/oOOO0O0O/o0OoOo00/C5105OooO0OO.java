package oOOO0O0O.o0OoOo00;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o00OoO.o00oO0O;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

/* renamed from: oOOO0O0O.o0OoOo00.OooO0OO  reason: case insensitive filesystem */
public final class C5105OooO0OO extends o00oO0O {
    public final /* synthetic */ C5107OooO0o Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5105OooO0OO(C5107OooO0o oooO0o, RecyclerView recyclerView) {
        super(recyclerView);
        this.Wja3o2vx62 = oooO0o;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        r7n8df4ovs.OooOoo(new C9206OooO00o(AccessibilityNodeInfo.CollectionInfo.obtain(this.Wja3o2vx62.o0000OOO.eyd3OXAZgV(), 1, false)));
    }
}
