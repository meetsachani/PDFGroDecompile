package com.five_corp.ad;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.five_corp.ad.internal.hub.ad_instance.a;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.Iterator;
import java.util.Objects;
import oOOO0O0O.o00OOO.C2318Oooo0OO;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0Ooo.OooO0o;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.OooO0OO;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOOoo.C4039HISPj7KHQ7;

public class AdActivity extends Activity {
    public C4017HISPj7KHQ7 o0000OO;
    public HISPj7KHQ7 o0000OO0;

    public interface Callback {
        void onAdActivityBackPressed();
    }

    public final void onBackPressed() {
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.onAdActivityBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.getDecorView().getWindowInsetsController().hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
            window.getInsetsController().setSystemBarsBehavior(2);
        } else {
            window.addFlags(1536);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(2822);
            decorView.setOnSystemUiVisibilityChangeListener(new OooO0o(window));
        }
        if (OooO0O0.o0000OOO == null) {
            OooO0O0.o0000OOO = new Wja3o2vx62(27);
        }
        Wja3o2vx62 wja3o2vx62 = OooO0O0.o0000OOO;
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) wja3o2vx62.o0000OOO;
        wja3o2vx62.o0000OOO = null;
        if (hISPj7KHQ7 != null) {
            this.o0000OO0 = hISPj7KHQ7;
            this.o0000OO = hISPj7KHQ7.OooOOOo;
            C3981OooO0Oo oooO0Oo = hISPj7KHQ7.OooO0o;
            Handler handler = oooO0Oo.HISPj7KHQ7;
            C3982OooO0o0 oooO0o0 = oooO0Oo.Wja3o2vx62;
            Objects.requireNonNull(oooO0o0);
            handler.post(new OooO0OO(oooO0o0, 1));
            synchronized (hISPj7KHQ7.OooO0Oo) {
                i = hISPj7KHQ7.OooOO0o;
            }
            if (i == 1) {
                DxDJysLV5r dxDJysLV5r = hISPj7KHQ7.OooO0OO;
                C2318Oooo0OO oooo0OO = dxDJysLV5r.DxDJysLV5r.eyd3OXAZgV;
                if (oooo0OO != null) {
                    oOOO0O0O.o0OOO00.Wja3o2vx62 wja3o2vx622 = new oOOO0O0O.o0OOO00.Wja3o2vx62(this, hISPj7KHQ7.SJowARcXwM, dxDJysLV5r, oooo0OO, hISPj7KHQ7, hISPj7KHQ7.Wja3o2vx62.OooO00o, hISPj7KHQ7.OooOOOo, hISPj7KHQ7.OyIbF7L6XB, hISPj7KHQ7.OooOOO);
                    hISPj7KHQ7.OooOOO0 = wja3o2vx622;
                    wja3o2vx622.Wja3o2vx62();
                    C4039HISPj7KHQ7 hISPj7KHQ72 = wja3o2vx622.OooO00o;
                    FrameLayout frameLayout = wja3o2vx622.cWbN6pumKk;
                    hISPj7KHQ72.R7N8DF4OVS = frameLayout;
                    wja3o2vx622.HISPj7KHQ7.setContentView(frameLayout);
                    return;
                }
            }
            finish();
            hISPj7KHQ7.Wja3o2vx62(0, new cWbN6pumKk(n.AD_CONTROLLER_AD_VIEW_UNAVAILABLE_SHOW_FULLSCREEN, (String) null, (Throwable) null));
            return;
        }
        finish();
    }

    public final void onDestroy() {
        super.onDestroy();
        C4017HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO;
        if (hISPj7KHQ7 != null) {
            Iterator it2 = hISPj7KHQ7.OooO00o.OooOOOo().iterator();
            while (it2.hasNext()) {
                HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) ((a) it2.next());
                hISPj7KHQ72.getClass();
                try {
                    oOOO0O0O.o0OOO00.Wja3o2vx62 wja3o2vx62 = hISPj7KHQ72.OooOOO0;
                    C3981OooO0Oo oooO0Oo = hISPj7KHQ72.OooO0o;
                    if (wja3o2vx62 != null) {
                        int currentPositionMs = hISPj7KHQ72.SJowARcXwM.getCurrentPositionMs();
                        hISPj7KHQ72.HISPj7KHQ7(currentPositionMs);
                        oOOO0O0O.o0OOO00.Wja3o2vx62 wja3o2vx622 = hISPj7KHQ72.OooOOO0;
                        if (!wja3o2vx622.OooO0Oo.getAndSet(true)) {
                            wja3o2vx622.cWbN6pumKk.removeAllViews();
                            wja3o2vx622.OooO0O0 = null;
                            wja3o2vx622.OooO0OO = null;
                            wja3o2vx622.HISPj7KHQ7.finish();
                        }
                        hISPj7KHQ72.OooOOO0 = null;
                        oooO0Oo.HISPj7KHQ7.post(new oOOO0O0O.o0OO0o00.OooO0O0(oooO0Oo, (long) currentPositionMs, hISPj7KHQ72.OooOO0O, 6));
                    }
                    Handler handler = oooO0Oo.HISPj7KHQ7;
                    C3982OooO0o0 oooO0o0 = oooO0Oo.Wja3o2vx62;
                    Objects.requireNonNull(oooO0o0);
                    handler.post(new OooO0OO(oooO0o0, 0));
                } catch (Exception e) {
                    String stackTraceString = Log.getStackTraceString(e);
                    Iterator it3 = hISPj7KHQ72.OooOOOo.OooO0O0.OooOOOo().iterator();
                    while (it3.hasNext()) {
                        HISPj7KHQ7 hISPj7KHQ73 = (HISPj7KHQ7) it3.next();
                        C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ73.Wja3o2vx62, stackTraceString, hISPj7KHQ73.HISPj7KHQ7);
                    }
                }
            }
        }
    }
}
