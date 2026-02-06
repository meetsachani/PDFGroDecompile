package oOOO0O0O.o0oOoOoo;

import android.view.MotionEvent;
import android.view.View;
import oOOO0O0O.oO0000oo.C7194HISPj7KHQ7;
import oOOO0O0O.oO00oOo.C7533R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0oOoOoo.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C5646cWbN6pumKk implements View.OnTouchListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5646cWbN6pumKk(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 0:
                C5642OyIbF7L6XB.OooOOO((C5642OyIbF7L6XB) this.o0000OO, motionEvent);
                return false;
            case 1:
                ((C7194HISPj7KHQ7) this.o0000OO).dismiss();
                return false;
            default:
                return C7533R7N8DF4OVS.m4407bindListeners$lambda0((C7533R7N8DF4OVS) this.o0000OO, view, motionEvent);
        }
    }
}
