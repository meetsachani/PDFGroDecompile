package oOOO0O0O.o0oOoOO;

import android.os.SystemClock;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6374HISPj7KHQ7 implements View.OnClickListener {
    private final int interval = 1000;
    private long lastClickTime;
    @NotNull
    private final Function1<View, Unit> onSafeClick;

    public C6374HISPj7KHQ7(Function1 function1) {
        this.onSafeClick = function1;
    }

    public final void onClick(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        if (SystemClock.elapsedRealtime() - this.lastClickTime >= ((long) this.interval)) {
            this.lastClickTime = SystemClock.elapsedRealtime();
            this.onSafeClick.invoke(view);
        }
    }
}
