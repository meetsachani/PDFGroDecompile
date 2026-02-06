package oOOO0O0O.o0Ooo0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o000O.C1403OooO0oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOooO.C5163OyIbF7L6XB;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

/* renamed from: oOOO0O0O.o0Ooo0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C5297BsUTWEAMAI extends ConstraintLayout {
    private static final String SKIP_TAG = "skip";
    private C5165SJowARcXwM background;
    private int radius;
    private final Runnable updateLayoutParametersRunnable = new C4299cWbN6pumKk(this, 8);

    public C5297BsUTWEAMAI(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM();
        this.background = sJowARcXwM;
        sJowARcXwM.OooOOoo(new C5163OyIbF7L6XB(0.5f));
        this.background.OooOo0(ColorStateList.valueOf(-1));
        C5165SJowARcXwM sJowARcXwM2 = this.background;
        int i = C1550OoooOo0.HISPj7KHQ7;
        setBackground(sJowARcXwM2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.OooOOo, R.attr.materialClockStyle, 0);
        this.radius = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }

    public void OooO0o(int i) {
        this.radius = i;
        OooO0oO();
    }

    public final int OooO0o0() {
        return this.radius;
    }

    public void OooO0oO() {
        C1403OooO0oo oooO0oo = new C1403OooO0oo();
        oooO0oo.eyd3OXAZgV(this);
        HashMap hashMap = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != R.id.circle_center && !SKIP_TAG.equals(childAt.getTag())) {
                int i2 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!hashMap.containsKey(i2)) {
                    hashMap.put(i2, new ArrayList());
                }
                ((List) hashMap.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List<View> list = (List) entry.getValue();
            int round = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(((float) this.radius) * 0.66f) : this.radius;
            float f = 0.0f;
            for (View id : list) {
                oooO0oo.DxDJysLV5r(f, id.getId(), round);
                f += 360.0f / ((float) list.size());
            }
        }
        oooO0oo.Wja3o2vx62(this);
        setConstraintSet((C1403OooO0oo) null);
        requestLayout();
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.updateLayoutParametersRunnable);
            handler.post(this.updateLayoutParametersRunnable);
        }
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        OooO0oO();
    }

    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.updateLayoutParametersRunnable);
            handler.post(this.updateLayoutParametersRunnable);
        }
    }

    public final void setBackgroundColor(int i) {
        this.background.OooOo0(ColorStateList.valueOf(i));
    }
}
