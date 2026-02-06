package androidx.compose.foundation;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public abstract class DxDJysLV5r {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final long TapIndicationDelay = ((long) ViewConfiguration.getTapTimeout());

    public static final long HISPj7KHQ7() {
        return TapIndicationDelay;
    }

    public static final Function0 Wja3o2vx62(C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1990508712);
        Clickable_androidKt$isComposeRootInScrollableContainer$1 clickable_androidKt$isComposeRootInScrollableContainer$1 = new Clickable_androidKt$isComposeRootInScrollableContainer$1((View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk()));
        dxDJysLV5r.OooOo(false);
        return clickable_androidKt$isComposeRootInScrollableContainer$1;
    }
}
