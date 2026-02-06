package oOOO0O0O.o000OoOo;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import androidx.work.impl.foreground.SystemForegroundService;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.n;
import com.google.android.material.datepicker.MaterialCalendar;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import java.util.List;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.oO0Oo0oo.C7934DxDJysLV5r;
import oOOO0O0O.oOo0000O.OooO0OO;
import oOOO0O0O.ooOOOOoo.C9951HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000OoOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1467HISPj7KHQ7 implements Runnable {
    public int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public C1467HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = 2;
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OO = 0;
    }

    public final void run() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        C9951HISPj7KHQ7 hISPj7KHQ7;
        ValueAnimator valueAnimator;
        switch (this.o0000OO0) {
            case 0:
                ((C1470OooO0OO) this.o0000OOO).HISPj7KHQ7(this.o0000OO);
                return;
            case 1:
                ((SystemForegroundService) this.o0000OOO).o0000OO.cancel(this.o0000OO);
                return;
            case 2:
                int i = this.o0000OO;
                this.o0000OO = i + 1;
                if (((long) i) <= 25) {
                    HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) this.o0000OOO;
                    Context context = hISPj7KHQ72.HISPj7KHQ7;
                    ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null)) {
                        String packageName = context.getPackageName();
                        for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
                            if (next.importance == 100 && next.processName.equals(packageName)) {
                                hISPj7KHQ72.DxDJysLV5r.postDelayed(this, 200);
                                return;
                            }
                        }
                    }
                    try {
                        hISPj7KHQ72.DxDJysLV5r();
                        return;
                    } catch (Exception e) {
                        hISPj7KHQ72.Wja3o2vx62(hISPj7KHQ72.SJowARcXwM.getCurrentPositionMs(), new cWbN6pumKk(n.AD_CONTROLLER_POST_EXIT_AFTER_REDIRECTING, (String) null, e));
                        return;
                    }
                } else {
                    return;
                }
            case 3:
                ((MaterialCalendar) this.o0000OOO).recyclerView.smoothScrollToPosition(this.o0000OO);
                return;
            case 4:
                C7934DxDJysLV5r dxDJysLV5r = (C7934DxDJysLV5r) this.o0000OOO;
                SmartRefreshLayout smartRefreshLayout = dxDJysLV5r.o0000Oo0;
                if (!smartRefreshLayout.o000Oo0o || this.o0000OO >= 0) {
                    hISPj7KHQ7 = null;
                } else {
                    hISPj7KHQ7 = smartRefreshLayout.o000ooO.eyd3OXAZgV(smartRefreshLayout.o0000OO);
                    if (hISPj7KHQ7 != null) {
                        hISPj7KHQ7.onAnimationUpdate(ValueAnimator.ofInt(new int[]{0, 0}));
                    }
                }
                C0385OooOo0O oooOo0O = new C0385OooOo0O(this, 17);
                SmartRefreshLayout smartRefreshLayout2 = dxDJysLV5r.o0000Oo0;
                int i2 = smartRefreshLayout2.o0000OO;
                if (i2 > 0) {
                    valueAnimator = smartRefreshLayout2.o000ooo.OooO0oo(0);
                } else {
                    if (hISPj7KHQ7 != null || i2 == 0) {
                        ValueAnimator valueAnimator2 = smartRefreshLayout2.o00O00O;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0);
                            smartRefreshLayout2.o00O00O.cancel();
                            smartRefreshLayout2.o00O00O = null;
                        }
                        smartRefreshLayout2.o000ooo.OooOO0O(0, false);
                        smartRefreshLayout2.o000ooo.OooOOo0(RefreshState.None);
                    } else if (!dxDJysLV5r.o0000OOO || !smartRefreshLayout2.o000OO0o) {
                        valueAnimator = smartRefreshLayout2.o000ooo.OooO0oo(0);
                    } else {
                        int i3 = -smartRefreshLayout2.o000o0o;
                        if (i2 >= i3) {
                            smartRefreshLayout2.OooOO0(RefreshState.None);
                        } else {
                            valueAnimator = smartRefreshLayout2.o000ooo.OooO0oo(i3);
                        }
                    }
                    valueAnimator = null;
                }
                if (valueAnimator != null) {
                    valueAnimator.addListener(oooOo0O);
                    return;
                } else {
                    oooOo0O.onAnimationEnd((Animator) null);
                    return;
                }
            default:
                ((OooO0OO) this.o0000OOO).storedListener.Wja3o2vx62(this.o0000OO);
                return;
        }
    }

    public /* synthetic */ C1467HISPj7KHQ7(Object obj, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOO = obj;
        this.o0000OO = i;
    }
}
