package oOOO0O0O.o0oo0OO;

import android.view.MotionEvent;
import android.view.View;
import com.inmobi.ads.rendering.InMobiAdActivity;

/* renamed from: oOOO0O0O.o0oo0OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6515HISPj7KHQ7 implements View.OnTouchListener {
    public final /* synthetic */ InMobiAdActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6515HISPj7KHQ7(InMobiAdActivity inMobiAdActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = inMobiAdActivity;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 0:
                return InMobiAdActivity.a(this.o0000OO, view, motionEvent);
            case 1:
                return InMobiAdActivity.b(this.o0000OO, view, motionEvent);
            case 2:
                return InMobiAdActivity.c(this.o0000OO, view, motionEvent);
            default:
                return InMobiAdActivity.d(this.o0000OO, view, motionEvent);
        }
    }
}
