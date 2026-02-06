package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class I4 implements ud {
    public final /* synthetic */ M4 a;

    public I4(M4 m4) {
        this.a = m4;
    }

    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList, "visibleViews");
        C8255OooO0o0.OooOOO0(arrayList2, "invisibleViews");
        C8255OooO0o0.OooOO0o(this.a.d, "access$getTAG$p(...)");
        Objects.toString(arrayList);
        Objects.toString(arrayList2);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            K4 k4 = (K4) this.a.a.get(view);
            if (k4 == null) {
                this.a.a(view);
            } else {
                K4 k42 = (K4) this.a.f4383b.get(view);
                if (!C8255OooO0o0.OooO0o(k4.a, k42 != null ? k42.a : null)) {
                    k4.d = SystemClock.uptimeMillis();
                    this.a.f4383b.put(view, k4);
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            this.a.f4383b.remove((View) it3.next());
        }
        M4 m4 = this.a;
        if (!m4.e.hasMessages(0)) {
            m4.e.postDelayed(m4.f, m4.g);
        }
    }
}
