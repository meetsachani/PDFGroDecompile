package androidx.activity.compose;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3007OooOO0;
import oOOO0O0O.o00oO0o.C3041OoooO0O;
import oOOO0O0O.o00oO0o.C3045OoooOo0;

final class LocalActivityKt$LocalActivity$1 extends Lambda implements Function1<C3007OooOO0, Activity> {
    public static final LocalActivityKt$LocalActivity$1 INSTANCE = new LocalActivityKt$LocalActivity$1();

    public LocalActivityKt$LocalActivity$1() {
        super(1);
    }

    public final Activity invoke(C3007OooOO0 oooOO0) {
        C3045OoooOo0 DxDJysLV5r = AndroidCompositionLocals_androidKt.DxDJysLV5r();
        C3041OoooO0O ooooO0O = (C3041OoooO0O) oooOO0;
        ooooO0O.getClass();
        Activity activity = (Context) DxDJysLV5r.OooOo(ooooO0O, DxDJysLV5r);
        while (true) {
            if (!(activity instanceof ContextWrapper)) {
                activity = null;
                break;
            } else if (activity instanceof Activity) {
                break;
            } else {
                activity = ((ContextWrapper) activity).getBaseContext();
            }
        }
        return activity;
    }
}
