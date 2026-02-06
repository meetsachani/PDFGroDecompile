package oOOO0O0O.o0OOO0oO;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOO0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4018HISPj7KHQ7 extends FrameLayout {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;

    public /* synthetic */ C4018HISPj7KHQ7(Context context) {
        super(context);
    }

    public void addView(View view) {
        switch (this.o0000OO0) {
            case 1:
                addView(view, (FrameLayout.LayoutParams) this.o0000OO);
                return;
            default:
                super.addView(view);
                return;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.o0000OO0) {
            case 0:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OO;
                try {
                    return wja3o2vx62.HISPj7KHQ7(motionEvent.getX(), motionEvent.getY()) != null;
                } catch (Exception e) {
                    C4017HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx62.DxDJysLV5r;
                    String stackTraceString = Log.getStackTraceString(e);
                    Iterator it2 = hISPj7KHQ7.OooO0O0.OooOOOo().iterator();
                    while (it2.hasNext()) {
                        HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) it2.next();
                        C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ72.Wja3o2vx62, stackTraceString, hISPj7KHQ72.HISPj7KHQ7);
                    }
                    return false;
                }
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4018HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, Context context) {
        super(context);
        this.o0000OO = wja3o2vx62;
    }
}
