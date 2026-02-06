package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.y7  reason: case insensitive filesystem */
public final class C6088y7 implements ud {
    public final /* synthetic */ C6102z7 a;

    public C6088y7(C6102z7 z7Var) {
        this.a = z7Var;
    }

    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList, "visibleViews");
        C8255OooO0o0.OooOOO0(arrayList2, "invisibleViews");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            rd rdVar = (rd) this.a.f.get(view);
            if (rdVar != null) {
                rdVar.a(view, true);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            View view2 = (View) it3.next();
            rd rdVar2 = (rd) this.a.f.get(view2);
            if (rdVar2 != null) {
                rdVar2.a(view2, false);
            }
        }
    }
}
