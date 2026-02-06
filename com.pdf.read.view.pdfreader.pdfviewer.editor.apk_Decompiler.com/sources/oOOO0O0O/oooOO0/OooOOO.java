package oOOO0O0O.OooOO0;

import android.view.View;
import java.util.ArrayList;

public final class OooOOO implements Runnable {
    public final /* synthetic */ ArrayList o0000OO;
    public final /* synthetic */ Object o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ ArrayList o0000OOo;
    public final /* synthetic */ cWbN6pumKk o0000Oo;
    public final /* synthetic */ C0417OooOoO0 o0000Oo0;
    public final /* synthetic */ View o0000OoO;
    public final /* synthetic */ ArrayList o0000o0;

    public OooOOO(Object obj, C0417OooOoO0 oooOoO0, View view, cWbN6pumKk cwbn6pumkk, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.o0000OO0 = obj;
        this.o0000Oo0 = oooOoO0;
        this.o0000OoO = view;
        this.o0000Oo = cwbn6pumkk;
        this.o0000o0 = arrayList;
        this.o0000OO = arrayList2;
        this.o0000OOo = arrayList3;
        this.o0000OOO = obj2;
    }

    public final void run() {
        C0417OooOoO0 oooOoO0 = this.o0000Oo0;
        View view = this.o0000OoO;
        Object obj = this.o0000OO0;
        if (obj != null) {
            oooOoO0.OooO0OO(view, obj);
            this.o0000OO.addAll(C0410OooOOo.cWbN6pumKk(oooOoO0, obj, this.o0000Oo, this.o0000o0, view));
        }
        ArrayList arrayList = this.o0000OOo;
        if (arrayList != null) {
            Object obj2 = this.o0000OOO;
            if (obj2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                oooOoO0.OooO0Oo(obj2, arrayList, arrayList2);
            }
            arrayList.clear();
            arrayList.add(view);
        }
    }
}
