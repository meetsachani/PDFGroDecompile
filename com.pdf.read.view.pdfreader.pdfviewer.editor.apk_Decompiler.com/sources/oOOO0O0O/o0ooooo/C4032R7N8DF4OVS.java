package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.five_corp.ad.internal.view.f;
import java.util.Iterator;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4032R7N8DF4OVS implements View.OnTouchListener {
    public final f o0000OO;
    public final int o0000OO0;
    public final C4017HISPj7KHQ7 o0000OOO;

    public C4032R7N8DF4OVS(Context context, R7N8DF4OVS r7n8df4ovs, C4017HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.o0000OO = r7n8df4ovs;
        this.o0000OOO = hISPj7KHQ7;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            int max = Math.max(view.getWidth(), 1);
            int max2 = Math.max(view.getHeight(), 1);
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (motionEvent.getActionMasked() == 1) {
                int i = this.o0000OO0;
                float f = (float) (-i);
                if (f <= x && x <= ((float) (max + i)) && f <= y && y <= ((float) (max2 + i))) {
                    this.o0000OO.a(x, y);
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            Iterator it2 = this.o0000OOO.OooO0O0.OooOOOo().iterator();
            while (it2.hasNext()) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
                C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ7.Wja3o2vx62, stackTraceString, hISPj7KHQ7.HISPj7KHQ7);
            }
            return false;
        }
    }
}
