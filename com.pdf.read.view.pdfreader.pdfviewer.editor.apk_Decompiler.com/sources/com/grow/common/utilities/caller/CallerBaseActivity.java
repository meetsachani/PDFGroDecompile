package com.grow.common.utilities.caller;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import oOOO0O0O.o0o0OoOo.C6321HISPj7KHQ7;
import oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;
import oOOO0O0O.oOOO0OO.C9210OooO0o0;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CallerBaseActivity extends AppCompatActivity {
    @NotNull
    private final C6326HISPj7KHQ7 callerDataHelper = C6326HISPj7KHQ7.HISPj7KHQ7.with();
    @Nullable
    private CallerBaseActivity context;

    public final C6326HISPj7KHQ7 OooO0Oo() {
        return this.callerDataHelper;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        r0 = r0.getWindow();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void StatusbarColorUpdate(int r4) {
        /*
            r3 = this;
            com.grow.common.utilities.caller.CallerBaseActivity r0 = r3.context
            if (r0 == 0) goto L_0x000d
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L_0x000d
            r0.setStatusBarColor(r4)
        L_0x000d:
            boolean r4 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.DxDJysLV5r(r4)
            com.grow.common.utilities.caller.CallerBaseActivity r0 = r3.context
            r1 = 0
            if (r0 == 0) goto L_0x0021
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L_0x0021
            android.view.View r0 = r0.getDecorView()
            goto L_0x0022
        L_0x0021:
            r0 = r1
        L_0x0022:
            if (r0 == 0) goto L_0x002d
            int r2 = r0.getSystemUiVisibility()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x002e
        L_0x002d:
            r2 = r1
        L_0x002e:
            if (r4 == 0) goto L_0x003d
            if (r2 == 0) goto L_0x0049
            int r4 = r2.intValue()
            r4 = r4 | 8192(0x2000, float:1.14794E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            goto L_0x0049
        L_0x003d:
            if (r2 == 0) goto L_0x0049
            int r4 = r2.intValue()
            r4 = r4 & -8193(0xffffffffffffdfff, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L_0x0049:
            if (r1 == 0) goto L_0x0054
            if (r0 == 0) goto L_0x0054
            int r4 = r1.intValue()
            r0.setSystemUiVisibility(r4)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.caller.CallerBaseActivity.StatusbarColorUpdate(int):void");
    }

    @C9210OooO0o0(sticky = true, threadMode = ThreadMode.MAIN)
    public void handleEvents(@NotNull C6321HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, NotificationCompat.CATEGORY_EVENT);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C9203BsUTWEAMAI.Wja3o2vx62().OooO00o(this);
    }

    public void onDestroy() {
        C9203BsUTWEAMAI.Wja3o2vx62().OooO0OO(this);
        super.onDestroy();
    }
}
