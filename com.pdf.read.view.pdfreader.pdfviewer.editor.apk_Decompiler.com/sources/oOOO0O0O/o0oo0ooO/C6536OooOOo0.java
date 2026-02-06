package oOOO0O0O.o0oo0OOO;

import android.view.MotionEvent;
import android.view.View;
import com.inmobi.media.Q3;

/* renamed from: oOOO0O0O.o0oo0OOO.OooOOo0  reason: case insensitive filesystem */
public final /* synthetic */ class C6536OooOOo0 implements View.OnTouchListener {
    public final /* synthetic */ Q3 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6536OooOOo0(Q3 q3, int i) {
        this.o0000OO0 = i;
        this.o0000OO = q3;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 0:
                return Q3.a(this.o0000OO, view, motionEvent);
            case 1:
                return Q3.c(this.o0000OO, view, motionEvent);
            case 2:
                return Q3.b(this.o0000OO, view, motionEvent);
            default:
                return Q3.d(this.o0000OO, view, motionEvent);
        }
    }
}
