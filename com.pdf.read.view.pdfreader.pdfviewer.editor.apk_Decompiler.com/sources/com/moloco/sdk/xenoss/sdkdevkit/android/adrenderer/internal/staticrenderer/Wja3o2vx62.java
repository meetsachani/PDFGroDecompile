package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.services.C6902OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6916OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8494OoooOo0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 extends C6916OooO0o0 implements R7N8DF4OVS {
    public final C8365OooOo0 o0000OO;
    public final boolean o0000OOO;
    public final eyd3OXAZgV o0000OOo;
    public final C7028OooOOoo o0000Oo;
    public final C8492OoooOOO o0000Oo0;
    public final C8492OoooOOO o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(Context context, C6902OooOO0o oooOO0o, cWbN6pumKk cwbn6pumkk, boolean z, int i) {
        super(context);
        int i2 = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        z = (i & 16) != 0 ? false : z;
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(HISPj7KHQ7, oooOO0o, cwbn6pumkk);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooOO0o, "clickthroughService");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "buttonTracker");
        this.o0000OO = HISPj7KHQ7;
        this.o0000OOO = z;
        this.o0000OOo = eyd3oxazgv;
        setWebViewClient(eyd3oxazgv);
        setScrollBarStyle(0);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        setBackgroundColor(0);
        setVisibility(8);
        this.o0000Oo0 = eyd3oxazgv.o0000o0O;
        this.o0000Oo = eyd3oxazgv.o0000o;
        this.o0000OoO = eyd3oxazgv.o0000OoO;
    }

    public final void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "button");
        this.o0000OOo.HISPj7KHQ7(eyd3oxazgv);
    }

    public final void Wja3o2vx62(a$a$c$a a_a_c_a) {
        throw null;
    }

    public final void destroy() {
        super.destroy();
        C6887OooO0oo.OooO0oo(this.o0000OO, (CancellationException) null);
    }

    @NotNull
    public final C8494OoooOo0 getClickthroughEvent() {
        return this.o0000Oo;
    }

    @NotNull
    public final C8501OooooOo getUnrecoverableError() {
        return this.o0000Oo0;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (this.o0000OOO) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(C8179OooO0oO.o00ooo(iArr), C8179OooO0oO.o0OOO0o(iArr), getHeight(), getWidth(), (int) (motionEvent.getX() + ((float) C8179OooO0oO.o00ooo(iArr))), (int) (motionEvent.getY() + ((float) C8179OooO0oO.o0OOO0o(iArr))));
            eyd3OXAZgV eyd3oxazgv = this.o0000OOo;
            eyd3oxazgv.getClass();
            eyd3oxazgv.o0000oO0 = hISPj7KHQ7;
        }
        return super.onTouchEvent(motionEvent);
    }
}
