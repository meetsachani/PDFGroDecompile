package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.five_corp.ad.HISPj7KHQ7;
import java.util.Iterator;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.BsUTWEAMAI;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.C4018HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOOo.OooO0oO  reason: case insensitive filesystem */
public abstract class C4029OooO0oO extends FrameLayout {
    public static final /* synthetic */ int o0000o0 = 0;
    public final DxDJysLV5r o0000OO;
    public final Context o0000OO0;
    public final C4018HISPj7KHQ7 o0000OOO;
    public final HISPj7KHQ7 o0000OOo;
    public int o0000Oo;
    public final C4017HISPj7KHQ7 o0000Oo0;
    public int o0000OoO;

    static {
        C4029OooO0oO.class.toString();
    }

    public C4029OooO0oO(Context context, DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7, C4017HISPj7KHQ7 hISPj7KHQ72) {
        super(context);
        this.o0000OO0 = context;
        this.o0000OO = dxDJysLV5r;
        this.o0000OOo = hISPj7KHQ7;
        new Handler(Looper.getMainLooper());
        this.o0000Oo0 = hISPj7KHQ72;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        C4018HISPj7KHQ7 hISPj7KHQ73 = new C4018HISPj7KHQ7(context);
        hISPj7KHQ73.o0000OO = layoutParams;
        this.o0000OOO = hISPj7KHQ73;
        addView(hISPj7KHQ73, new FrameLayout.LayoutParams(-1, -1));
    }

    public abstract void BsUTWEAMAI();

    public abstract void DxDJysLV5r();

    public abstract void HISPj7KHQ7(oOOO0O0O.o0OO0oO0.HISPj7KHQ7 hISPj7KHQ7);

    public abstract void R7N8DF4OVS();

    public abstract void Wja3o2vx62(boolean z);

    public abstract void cWbN6pumKk();

    public abstract boolean eyd3OXAZgV();

    public abstract int getCurrentPositionMs();

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it2 = this.o0000Oo0.OooO0OO.OooOOOo().iterator();
        while (it2.hasNext()) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) it2.next();
            if (!bsUTWEAMAI.Wja3o2vx62) {
                bsUTWEAMAI.Wja3o2vx62 = true;
                if (bsUTWEAMAI.eyd3OXAZgV) {
                    bsUTWEAMAI.HISPj7KHQ7.R7N8DF4OVS();
                }
            }
        }
        DxDJysLV5r();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator it2 = this.o0000Oo0.OooO0OO.OooOOOo().iterator();
        while (it2.hasNext()) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) it2.next();
            boolean z = bsUTWEAMAI.Wja3o2vx62;
            boolean z2 = z && bsUTWEAMAI.eyd3OXAZgV;
            if (z) {
                bsUTWEAMAI.Wja3o2vx62 = false;
                if (z2) {
                    bsUTWEAMAI.HISPj7KHQ7.cWbN6pumKk();
                }
            }
        }
        BsUTWEAMAI();
    }

    public final void onMeasure(int i, int i2) {
        try {
            if (this.o0000Oo == i) {
                if (this.o0000OoO != i2) {
                }
                super.onMeasure(i, i2);
            }
            this.o0000Oo = i;
            this.o0000OoO = i2;
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            C4018HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOO;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(size, size2);
            hISPj7KHQ7.o0000OO = layoutParams;
            for (int i3 = 0; i3 < hISPj7KHQ7.getChildCount(); i3++) {
                hISPj7KHQ7.getChildAt(i3).setLayoutParams(layoutParams);
            }
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            Iterator it2 = this.o0000Oo0.OooO0O0.OooOOOo().iterator();
            while (it2.hasNext()) {
                oOOO0O0O.o0OO0o00.HISPj7KHQ7 hISPj7KHQ72 = (oOOO0O0O.o0OO0o00.HISPj7KHQ7) it2.next();
                C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ72.Wja3o2vx62, stackTraceString, hISPj7KHQ72.HISPj7KHQ7);
            }
        }
        super.onMeasure(i, i2);
    }
}
