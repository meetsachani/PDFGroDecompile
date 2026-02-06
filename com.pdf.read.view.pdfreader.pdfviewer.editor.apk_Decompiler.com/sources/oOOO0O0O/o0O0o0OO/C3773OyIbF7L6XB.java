package oOOO0O0O.o0O0O0oo;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O0O0oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3773OyIbF7L6XB {
    public static Integer HISPj7KHQ7;
    private static final int PENDING_SIZE = 0;
    private final List<C3774R7N8DF4OVS> cbs = new ArrayList();
    @Nullable
    private C3775SJowARcXwM layoutListener;
    private final View view;

    public C3773OyIbF7L6XB(View view2) {
        this.view = view2;
    }

    public final int BsUTWEAMAI() {
        int paddingBottom = this.view.getPaddingBottom() + this.view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        return DxDJysLV5r(this.view.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
    }

    public final int DxDJysLV5r(int i, int i2, int i3) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        if (this.view.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        if (Log.isLoggable("ViewTarget", 4)) {
            Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        }
        Context context = this.view.getContext();
        if (HISPj7KHQ7 == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            C8368OooOo0o.OooOOo0(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            HISPj7KHQ7 = Integer.valueOf(Math.max(point.x, point.y));
        }
        return HISPj7KHQ7.intValue();
    }

    public final void HISPj7KHQ7() {
        if (!this.cbs.isEmpty()) {
            int R7N8DF4OVS = R7N8DF4OVS();
            int BsUTWEAMAI = BsUTWEAMAI();
            if (R7N8DF4OVS <= 0 && R7N8DF4OVS != Integer.MIN_VALUE) {
                return;
            }
            if (BsUTWEAMAI > 0 || BsUTWEAMAI == Integer.MIN_VALUE) {
                Iterator it2 = new ArrayList(this.cbs).iterator();
                while (it2.hasNext()) {
                    ((HISPj7KHQ7) ((C3774R7N8DF4OVS) it2.next())).OooO0Oo(R7N8DF4OVS, BsUTWEAMAI);
                }
                Wja3o2vx62();
            }
        }
    }

    public final int R7N8DF4OVS() {
        int paddingRight = this.view.getPaddingRight() + this.view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        return DxDJysLV5r(this.view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
    }

    public final void Wja3o2vx62() {
        ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.layoutListener);
        }
        this.layoutListener = null;
        this.cbs.clear();
    }

    public final void cWbN6pumKk(C3774R7N8DF4OVS r7n8df4ovs) {
        this.cbs.remove(r7n8df4ovs);
    }

    public final void eyd3OXAZgV(C3774R7N8DF4OVS r7n8df4ovs) {
        int R7N8DF4OVS = R7N8DF4OVS();
        int BsUTWEAMAI = BsUTWEAMAI();
        if ((R7N8DF4OVS > 0 || R7N8DF4OVS == Integer.MIN_VALUE) && (BsUTWEAMAI > 0 || BsUTWEAMAI == Integer.MIN_VALUE)) {
            ((HISPj7KHQ7) r7n8df4ovs).OooO0Oo(R7N8DF4OVS, BsUTWEAMAI);
            return;
        }
        if (!this.cbs.contains(r7n8df4ovs)) {
            this.cbs.add(r7n8df4ovs);
        }
        if (this.layoutListener == null) {
            ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
            C3775SJowARcXwM sJowARcXwM = new C3775SJowARcXwM(this);
            this.layoutListener = sJowARcXwM;
            viewTreeObserver.addOnPreDrawListener(sJowARcXwM);
        }
    }
}
