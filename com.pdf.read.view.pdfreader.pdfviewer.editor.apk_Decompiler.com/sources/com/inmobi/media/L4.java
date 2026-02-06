package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class L4 implements Runnable {
    public final String a = "L4";

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f4377b = new ArrayList();
    public final WeakReference c;

    public L4(M4 m4) {
        C8255OooO0o0.OooOOO0(m4, "impressionTracker");
        this.c = new WeakReference(m4);
    }

    public final void run() {
        C8255OooO0o0.OooOO0(this.a);
        M4 m4 = (M4) this.c.get();
        if (m4 != null) {
            for (Map.Entry entry : m4.f4383b.entrySet()) {
                View view = (View) entry.getKey();
                K4 k4 = (K4) entry.getValue();
                C8255OooO0o0.OooOO0(this.a);
                Objects.toString(k4);
                if (SystemClock.uptimeMillis() - k4.d >= ((long) k4.c)) {
                    C8255OooO0o0.OooOO0(this.a);
                    m4.h.a(view, k4.a);
                    this.f4377b.add(view);
                }
            }
            Iterator it2 = this.f4377b.iterator();
            while (it2.hasNext()) {
                m4.a((View) it2.next());
            }
            this.f4377b.clear();
            if (!m4.f4383b.isEmpty() && !m4.e.hasMessages(0)) {
                m4.e.postDelayed(m4.f, m4.g);
            }
        }
    }
}
