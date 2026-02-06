package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Arrays;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0Ooo0.C5297BsUTWEAMAI;
import oOOO0O0O.o0Ooo0.C5302eyd3OXAZgV;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

class ClockFaceView extends C5297BsUTWEAMAI implements C5302eyd3OXAZgV {
    private static final float EPSILON = 0.001f;
    private static final int INITIAL_CAPACITY = 12;
    private static final String VALUE_PLACEHOLDER = "";
    /* access modifiers changed from: private */
    public final int clockHandPadding;
    /* access modifiers changed from: private */
    public final ClockHandView clockHandView;
    private final int clockSize;
    private float currentHandRotation;
    private final int[] gradientColors;
    private final float[] gradientPositions;
    private final int minimumHeight;
    private final int minimumWidth;
    private final RectF scratch = new RectF();
    private final Rect scratchLineBounds = new Rect();
    private final ColorStateList textColor;
    /* access modifiers changed from: private */
    public final SparseArray<TextView> textViewPool;
    /* access modifiers changed from: private */
    public final Rect textViewRect = new Rect();
    private final C1565Wja3o2vx62 valueAccessibilityDelegate;
    private String[] values;

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.textViewPool = sparseArray;
        this.gradientPositions = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.cWbN6pumKk, R.attr.materialClockStyle, 2132018524);
        Resources resources = getResources();
        ColorStateList HISPj7KHQ7 = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 1);
        this.textColor = HISPj7KHQ7;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, this, true);
        ClockHandView clockHandView2 = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.clockHandView = clockHandView2;
        this.clockHandPadding = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = HISPj7KHQ7.getColorForState(new int[]{16842913}, HISPj7KHQ7.getDefaultColor());
        this.gradientColors = new int[]{colorForState, colorForState, HISPj7KHQ7.getDefaultColor()};
        clockHandView2.HISPj7KHQ7(this);
        int defaultColor = Wja3o2vx62.getColorStateList(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList HISPj7KHQ72 = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 0);
        setBackgroundColor(HISPj7KHQ72 != null ? HISPj7KHQ72.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new Wja3o2vx62(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.valueAccessibilityDelegate = new eyd3OXAZgV(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.values = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z = false;
        for (int i = 0; i < Math.max(this.values.length, size); i++) {
            TextView textView = this.textViewPool.get(i);
            if (i >= this.values.length) {
                removeView(textView);
                this.textViewPool.remove(i);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, this, false);
                    this.textViewPool.put(i, textView);
                    addView(textView);
                }
                textView.setText(this.values[i]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i));
                int i2 = (i / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i2));
                z = i2 > 1 ? true : z;
                C1550OoooOo0.OooO0o0(textView, this.valueAccessibilityDelegate);
                textView.setTextColor(this.textColor);
            }
        }
        this.clockHandView.SJowARcXwM(z);
        this.minimumHeight = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.minimumWidth = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.clockSize = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    public final void OooO0o(int i) {
        if (i != OooO0o0()) {
            super.OooO0o(i);
            this.clockHandView.BsUTWEAMAI(OooO0o0());
        }
    }

    public final void OooO0oO() {
        super.OooO0oO();
        for (int i = 0; i < this.textViewPool.size(); i++) {
            this.textViewPool.get(i).setVisibility(0);
        }
    }

    public final void OooOO0o() {
        RectF Wja3o2vx62 = this.clockHandView.Wja3o2vx62();
        float f = Float.MAX_VALUE;
        TextView textView = null;
        for (int i = 0; i < this.textViewPool.size(); i++) {
            TextView textView2 = this.textViewPool.get(i);
            if (textView2 != null) {
                textView2.getHitRect(this.textViewRect);
                this.scratch.set(this.textViewRect);
                this.scratch.union(Wja3o2vx62);
                float height = this.scratch.height() * this.scratch.width();
                if (height < f) {
                    textView = textView2;
                    f = height;
                }
            }
        }
        for (int i2 = 0; i2 < this.textViewPool.size(); i2++) {
            TextView textView3 = this.textViewPool.get(i2);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(this.textViewRect);
                this.scratch.set(this.textViewRect);
                textView3.getLineBounds(0, this.scratchLineBounds);
                RectF rectF = this.scratch;
                Rect rect = this.scratchLineBounds;
                rectF.inset((float) rect.left, (float) rect.top);
                textView3.getPaint().setShader(!RectF.intersects(Wja3o2vx62, this.scratch) ? null : new RadialGradient(Wja3o2vx62.centerX() - this.scratch.left, Wja3o2vx62.centerY() - this.scratch.top, 0.5f * Wja3o2vx62.width(), this.gradientColors, this.gradientPositions, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    public final void OooOOO0(float f) {
        if (Math.abs(this.currentHandRotation - f) > EPSILON) {
            this.currentHandRotation = f;
            OooOO0o();
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        new R7N8DF4OVS(accessibilityNodeInfo).OooOoo(C9206OooO00o.Wja3o2vx62(1, this.values.length, 1, false));
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        OooOO0o();
    }

    public final void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (((float) this.clockSize) / Math.max(Math.max(((float) this.minimumHeight) / ((float) displayMetrics.heightPixels), ((float) this.minimumWidth) / ((float) displayMetrics.widthPixels)), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
