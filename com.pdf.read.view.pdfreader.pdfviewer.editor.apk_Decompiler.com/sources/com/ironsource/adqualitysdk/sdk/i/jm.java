package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

public final class jm {
    /* access modifiers changed from: private */

    /* renamed from: ﻛ  reason: contains not printable characters */
    public boolean f2757 = false;

    /* renamed from: ｋ  reason: contains not printable characters */
    private jh f2758;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private Handler f2759;
    /* access modifiers changed from: private */

    /* renamed from: ﾒ  reason: contains not printable characters */
    public jo f2760;

    public jm(jo joVar) {
        this.f2760 = joVar;
        this.f2759 = new Handler(Looper.getMainLooper());
        this.f2758 = new jf() {
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                jm.this.f2759.removeCallbacksAndMessages((Object) null);
            }

            public final void onActivityDestroyed(Activity activity) {
                jm.this.f2759.removeCallbacksAndMessages((Object) null);
            }

            public final void onActivityPaused(Activity activity) {
                jm.this.f2759.postDelayed(new it(activity) {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m3722() {
                        boolean unused = jm.this.f2757 = true;
                        if (jm.this.f2760 != null) {
                            jm.this.f2760.m3725(r3);
                        }
                    }
                }, 500);
            }

            public final void onActivityResumed(Activity activity) {
                jm.m3719(jm.this, activity);
            }

            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                jm.this.f2759.removeCallbacksAndMessages((Object) null);
            }

            public final void onActivityStarted(Activity activity) {
                jm.this.f2759.removeCallbacksAndMessages((Object) null);
            }

            public final void onActivityStopped(Activity activity) {
                jm.this.f2759.removeCallbacksAndMessages((Object) null);
            }
        };
        ji.m3669().m3672(this.f2758);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m3719(jm jmVar, Activity activity) {
        if (jmVar.f2757) {
            jmVar.f2757 = false;
            jo joVar = jmVar.f2760;
            if (joVar != null) {
                joVar.m3726(activity);
            }
        }
        jmVar.f2759.removeCallbacksAndMessages((Object) null);
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3721() {
        this.f2759.removeCallbacksAndMessages((Object) null);
        if (this.f2758 != null) {
            ji.m3669().m3671(this.f2758);
            this.f2758 = null;
        }
    }
}
