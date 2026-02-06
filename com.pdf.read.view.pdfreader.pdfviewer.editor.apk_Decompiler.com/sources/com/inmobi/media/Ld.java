package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00ooOO.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Ld {
    public final ArrayList a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f4380b;

    public Ld(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        this.f4380b = new WeakReference(view);
        if (E3.a.F()) {
            view.setOnApplyWindowInsetsListener(new OooOo00(this, 1));
        }
    }

    public static final WindowInsets a(Ld ld, View view, WindowInsets windowInsets) {
        Nd nd;
        int i;
        C8255OooO0o0.OooOOO0(ld, "this$0");
        C8255OooO0o0.OooOOO0(view, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(windowInsets, "windowInsets");
        if (ld.a.isEmpty()) {
            return windowInsets;
        }
        Iterator it2 = ld.a.iterator();
        while (it2.hasNext()) {
            Pd pd = (Pd) ((Kd) it2.next());
            pd.getClass();
            pd.a.a(windowInsets);
            try {
                Activity activity = (Activity) pd.e.get();
                if (!pd.a.a()) {
                    C5810f5 f5Var = pd.f4406b;
                    if (f5Var != null) {
                        ((C5825g5) f5Var).a("WindowInsetsHandler", "listener is not interested in computing insets, skipping");
                    }
                } else if (activity == null) {
                    C5810f5 f5Var2 = pd.f4406b;
                    if (f5Var2 != null) {
                        ((C5825g5) f5Var2).b("WindowInsetsHandler", "Activity is null, skipping safeArea computation");
                    }
                } else {
                    if (C6083y2.a((Context) activity)) {
                        nd = C5846hb.b(windowInsets);
                    } else {
                        nd = C5846hb.a(windowInsets);
                    }
                    Integer f = N3.f();
                    if (f != null) {
                        i = f.intValue();
                    } else {
                        i = N3.a(windowInsets);
                    }
                    N3.a(Integer.valueOf(i));
                    pd.a(nd, i);
                }
            } catch (Exception e) {
                C5810f5 f5Var3 = pd.f4406b;
                if (f5Var3 != null) {
                    ((C5825g5) f5Var3).a("WindowInsetsHandler", "Exception in getting safeArea", e);
                }
            } catch (Error e2) {
                C5810f5 f5Var4 = pd.f4406b;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).b("WindowInsetsHandler", "Error in getting safeArea " + e2.getMessage());
                }
            }
        }
        return windowInsets;
    }

    public final void a() {
        View view;
        this.a.clear();
        if (E3.a.F() && (view = (View) this.f4380b.get()) != null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) null);
        }
    }
}
