package oOOO0O0O.OooOO0;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;

/* renamed from: oOOO0O0O.OooOO0.OooOOOo  reason: case insensitive filesystem */
public final class C0409OooOOOo implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ Object o0000OO0;
    public final /* synthetic */ C0411OooOOo0 o0000OOO;
    public final /* synthetic */ C0417OooOoO0 o0000OOo;
    public final /* synthetic */ cWbN6pumKk o0000Oo;
    public final /* synthetic */ Rect o0000Oo0;
    public final /* synthetic */ boolean o0000OoO;
    public final /* synthetic */ ArrayList o0000o;
    public final /* synthetic */ C0450Wja3o2vx62 o0000o0;
    public final /* synthetic */ View o0000o0O;
    public final /* synthetic */ cWbN6pumKk o0000o0o;
    public final /* synthetic */ ArrayList o0000oO0;

    public C0409OooOOOo(C0417OooOoO0 oooOoO0, C0450Wja3o2vx62 wja3o2vx62, Object obj, C0411OooOOo0 oooOOo0, ArrayList arrayList, View view, cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.o0000OOo = oooOoO0;
        this.o0000o0 = wja3o2vx62;
        this.o0000OO = obj;
        this.o0000OOO = oooOOo0;
        this.o0000o = arrayList;
        this.o0000o0O = view;
        this.o0000Oo = cwbn6pumkk;
        this.o0000o0o = cwbn6pumkk2;
        this.o0000OoO = z;
        this.o0000oO0 = arrayList2;
        this.o0000OO0 = obj2;
        this.o0000Oo0 = rect;
    }

    public final void run() {
        C0450Wja3o2vx62 wja3o2vx62 = this.o0000o0;
        Object obj = this.o0000OO;
        C0411OooOOo0 oooOOo0 = this.o0000OOO;
        C0450Wja3o2vx62 DxDJysLV5r = C0410OooOOo.DxDJysLV5r(wja3o2vx62, obj, oooOOo0);
        ArrayList arrayList = this.o0000o;
        if (DxDJysLV5r != null) {
            arrayList.addAll(DxDJysLV5r.values());
            arrayList.add(this.o0000o0O);
        }
        cWbN6pumKk cwbn6pumkk = this.o0000Oo;
        cWbN6pumKk cwbn6pumkk2 = this.o0000o0o;
        boolean z = this.o0000OoO;
        C0410OooOOo.eyd3OXAZgV(cwbn6pumkk, cwbn6pumkk2, z);
        if (obj != null) {
            this.o0000OOo.OooOO0(obj, this.o0000oO0, arrayList);
            View SJowARcXwM = C0410OooOOo.SJowARcXwM(DxDJysLV5r, oooOOo0, this.o0000OO0, z);
            if (SJowARcXwM != null) {
                C0417OooOoO0.OyIbF7L6XB(this.o0000Oo0, SJowARcXwM);
            }
        }
    }
}
