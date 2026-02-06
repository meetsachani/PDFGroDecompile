package oOOO0O0O.Oooo000;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo000.OooOo0O  reason: case insensitive filesystem */
public final class C0597OooOo0O implements OnBackAnimationCallback {
    public final /* synthetic */ Function0 DxDJysLV5r;
    public final /* synthetic */ Function1 HISPj7KHQ7;
    public final /* synthetic */ Function1 Wja3o2vx62;
    public final /* synthetic */ Function0 eyd3OXAZgV;

    public C0597OooOo0O(Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
        this.HISPj7KHQ7 = function1;
        this.Wja3o2vx62 = function12;
        this.eyd3OXAZgV = function0;
        this.DxDJysLV5r = function02;
    }

    public final void onBackCancelled() {
        this.DxDJysLV5r.invoke();
    }

    public final void onBackInvoked() {
        this.eyd3OXAZgV.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        C8255OooO0o0.OooOOO0(backEvent, "backEvent");
        this.Wja3o2vx62.invoke(new Wja3o2vx62(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        C8255OooO0o0.OooOOO0(backEvent, "backEvent");
        this.HISPj7KHQ7.invoke(new Wja3o2vx62(backEvent));
    }
}
