package androidx.fragment.app;

import android.content.Intent;
import android.content.res.Configuration;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;

/* renamed from: androidx.fragment.app.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C0360OooO0Oo implements C1505Wja3o2vx62 {
    public final /* synthetic */ FragmentActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0360OooO0Oo(FragmentActivity fragmentActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = fragmentActivity;
    }

    public final void accept(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Configuration configuration = (Configuration) obj;
                this.o0000OO.mFragments.OooO0OO();
                return;
            default:
                Intent intent = (Intent) obj;
                this.o0000OO.mFragments.OooO0OO();
                return;
        }
    }
}
