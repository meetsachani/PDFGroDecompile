package com.inmobi.media;

import android.view.OrientationEventListener;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.ironsource.d9;
import java.util.HashSet;
import kotlin.reflect.KProperty;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R4 extends OrientationEventListener {
    public static final /* synthetic */ KProperty[] d = {C0810OooO0o.OooOOO(R4.class, "currentOrientation", "getCurrentOrientation()Lcom/inmobi/ads/rendering/orientation/Orientation;", 0)};
    public final InMobiAdActivity a;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f4415b = new HashSet();
    public final Q4 c = new Q4(J9.a(N3.g()), this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R4(InMobiAdActivity inMobiAdActivity) {
        super(inMobiAdActivity);
        C8255OooO0o0.OooOOO0(inMobiAdActivity, "activity");
        this.a = inMobiAdActivity;
    }

    public final void a(K9 k9) {
        C8255OooO0o0.OooOOO0(k9, "orientationProperties");
        try {
            if (!k9.a) {
                String str = k9.f4374b;
                if (C8255OooO0o0.OooO0o(str, d9.h.C)) {
                    this.a.setRequestedOrientation(6);
                } else if (C8255OooO0o0.OooO0o(str, d9.h.D)) {
                    this.a.setRequestedOrientation(7);
                } else {
                    this.a.setRequestedOrientation(13);
                }
            } else {
                this.a.setRequestedOrientation(13);
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void b() {
        int i = this.a.getResources().getConfiguration().orientation;
        byte g = N3.g();
        int i2 = 1;
        if (!(g == 1 || g == 2 || (g != 3 && g != 4))) {
            i2 = 2;
        }
        if (i == i2) {
            this.c.setValue(this, d[0], J9.a(N3.g()));
        }
    }

    public final void onOrientationChanged(int i) {
        b();
    }

    public final void a() {
        if (this.f4415b.isEmpty()) {
            disable();
        } else {
            enable();
        }
    }
}
