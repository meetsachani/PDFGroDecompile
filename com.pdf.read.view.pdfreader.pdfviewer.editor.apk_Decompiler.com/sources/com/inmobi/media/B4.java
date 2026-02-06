package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class B4 implements ud {
    public final /* synthetic */ C4 a;

    public B4(C4 c4) {
        this.a = c4;
    }

    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList, "visibleViews");
        C8255OooO0o0.OooOOO0(arrayList2, "invisibleViews");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            rd rdVar = (rd) this.a.i.get(view);
            if (rdVar != null) {
                rdVar.a(view, true);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            View view2 = (View) it3.next();
            rd rdVar2 = (rd) this.a.i.get(view2);
            if (rdVar2 != null) {
                rdVar2.a(view2, false);
            }
        }
    }
}
