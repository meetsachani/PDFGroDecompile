package org.koin.core.scope;

import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0oO.C9233HISPj7KHQ7;
import oOOO0O0O.oOOO0oo0.C9236HISPj7KHQ7;
import oOOO0O0O.oOOOO0O0.Wja3o2vx62;

final class Scope$close$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Scope$close$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final void invoke() {
        Wja3o2vx62 BsUTWEAMAI = this.this$0.OyIbF7L6XB().BsUTWEAMAI();
        BsUTWEAMAI.HISPj7KHQ7("|- (-) Scope - id:'" + this.this$0.BsUTWEAMAI() + '\'');
        ArrayList<C9236HISPj7KHQ7> HISPj7KHQ7 = this.this$0._callbacks;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        for (C9236HISPj7KHQ7 hISPj7KHQ72 : HISPj7KHQ7) {
            hISPj7KHQ72.getClass();
            C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
            LifecycleOwner lifecycleOwner = hISPj7KHQ72.HISPj7KHQ7;
            C8255OooO0o0.OooOO0O(lifecycleOwner, "null cannot be cast to non-null type org.koin.android.scope.AndroidScopeComponent");
            C9233HISPj7KHQ7 hISPj7KHQ73 = (C9233HISPj7KHQ7) lifecycleOwner;
        }
        this.this$0._callbacks.clear();
        this.this$0.OooO0o0((Object) null);
        this.this$0._closed = true;
        this.this$0.OyIbF7L6XB().SJowARcXwM().eyd3OXAZgV(this.this$0);
    }
}
