package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import com.artifex.sonui.editor.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o000O.C1403OooO0oo;
import oOOO0O0O.o000O.C1404OooOO0o;
import oOOO0O0O.o000O.OooO;
import oOOO0O0O.o000O.OooO00o;
import oOOO0O0O.o000O.OooOO0O;
import oOOO0O0O.o000O.eyd3OXAZgV;
import oOOO0O0O.o000O0.BsUTWEAMAI;
import oOOO0O0O.o000O0o0.OooO0O0;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;
import oOOO0O0O.o000O0o0.cWbN6pumKk;

public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final /* synthetic */ int o0000Oo = 0;
    private static C1404OooOO0o sSharedValues;
    /* access modifiers changed from: private */
    public ArrayList<eyd3OXAZgV> mConstraintHelpers = new ArrayList<>(4);
    private C1403OooO0oo mConstraintSet = null;
    private int mConstraintSetId = -1;
    private HashMap<String, Integer> mDesignIds = new HashMap<>();
    private int mLastMeasureHeight = -1;
    private int mLastMeasureWidth = -1;
    private int mMaxHeight = Integer.MAX_VALUE;
    private int mMaxWidth = Integer.MAX_VALUE;
    private BsUTWEAMAI mMetrics;
    private int mMinHeight = 0;
    private int mMinWidth = 0;
    private ArrayList<Object> mModifiers;
    private int mOnMeasureHeightMeasureSpec = 0;
    private int mOnMeasureWidthMeasureSpec = 0;
    /* access modifiers changed from: private */
    public int mOptimizationLevel = 257;
    private SparseArray<R7N8DF4OVS> mTempMapIdToWidget = new SparseArray<>();
    public final cWbN6pumKk o0000OO = new cWbN6pumKk();
    public final SparseArray o0000OO0 = new SparseArray();
    public boolean o0000OOO = true;
    public OooO00o o0000OOo = null;
    public final oOOO0O0O.o000O.cWbN6pumKk o0000Oo0 = new oOOO0O0O.o000O.cWbN6pumKk(this, this);

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OooO0OO(attributeSet, 0);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o000O.R7N8DF4OVS, android.view.ViewGroup$MarginLayoutParams] */
    public static oOOO0O0O.o000O.R7N8DF4OVS OyIbF7L6XB() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.HISPj7KHQ7 = -1;
        marginLayoutParams.Wja3o2vx62 = -1;
        marginLayoutParams.eyd3OXAZgV = -1.0f;
        marginLayoutParams.DxDJysLV5r = true;
        marginLayoutParams.BsUTWEAMAI = -1;
        marginLayoutParams.R7N8DF4OVS = -1;
        marginLayoutParams.cWbN6pumKk = -1;
        marginLayoutParams.SJowARcXwM = -1;
        marginLayoutParams.OyIbF7L6XB = -1;
        marginLayoutParams.OooO00o = -1;
        marginLayoutParams.OooO0O0 = -1;
        marginLayoutParams.OooO0OO = -1;
        marginLayoutParams.OooO0Oo = -1;
        marginLayoutParams.OooO0o0 = -1;
        marginLayoutParams.OooO0o = -1;
        marginLayoutParams.OooO0oO = -1;
        marginLayoutParams.OooO0oo = 0;
        marginLayoutParams.OooO = 0.0f;
        marginLayoutParams.OooOO0 = -1;
        marginLayoutParams.OooOO0O = -1;
        marginLayoutParams.OooOO0o = -1;
        marginLayoutParams.OooOOO0 = -1;
        marginLayoutParams.OooOOO = Integer.MIN_VALUE;
        marginLayoutParams.OooOOOO = Integer.MIN_VALUE;
        marginLayoutParams.OooOOOo = Integer.MIN_VALUE;
        marginLayoutParams.OooOOo0 = Integer.MIN_VALUE;
        marginLayoutParams.OooOOo = Integer.MIN_VALUE;
        marginLayoutParams.OooOOoo = Integer.MIN_VALUE;
        marginLayoutParams.OooOo00 = Integer.MIN_VALUE;
        marginLayoutParams.OooOo0 = 0;
        marginLayoutParams.OooOo0O = 0.5f;
        marginLayoutParams.OooOo0o = 0.5f;
        marginLayoutParams.OooOo = null;
        marginLayoutParams.OooOoO0 = -1.0f;
        marginLayoutParams.OooOoO = -1.0f;
        marginLayoutParams.OooOoOO = 0;
        marginLayoutParams.OooOoo0 = 0;
        marginLayoutParams.OooOoo = 0;
        marginLayoutParams.OooOooO = 0;
        marginLayoutParams.OooOooo = 0;
        marginLayoutParams.Oooo000 = 0;
        marginLayoutParams.Oooo00O = 0;
        marginLayoutParams.Oooo00o = 0;
        marginLayoutParams.Oooo0 = 1.0f;
        marginLayoutParams.Oooo0O0 = 1.0f;
        marginLayoutParams.Oooo0OO = -1;
        marginLayoutParams.Oooo0o0 = -1;
        marginLayoutParams.Oooo0o = -1;
        marginLayoutParams.Oooo0oO = false;
        marginLayoutParams.Oooo0oo = false;
        marginLayoutParams.Oooo = null;
        marginLayoutParams.OoooO00 = 0;
        marginLayoutParams.OoooO0 = true;
        marginLayoutParams.OoooO0O = true;
        marginLayoutParams.OoooO = false;
        marginLayoutParams.OoooOO0 = false;
        marginLayoutParams.o000oOoO = false;
        marginLayoutParams.OoooOOO = -1;
        marginLayoutParams.OoooOOo = -1;
        marginLayoutParams.OoooOo0 = -1;
        marginLayoutParams.OoooOoO = -1;
        marginLayoutParams.OoooOoo = Integer.MIN_VALUE;
        marginLayoutParams.Ooooo00 = Integer.MIN_VALUE;
        marginLayoutParams.Ooooo0o = 0.5f;
        marginLayoutParams.Oooooo0 = new R7N8DF4OVS();
        return marginLayoutParams;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    public static C1404OooOO0o getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new C1404OooOO0o();
        }
        return sSharedValues;
    }

    public final Object OooO00o(String str) {
        HashMap<String, Integer> hashMap;
        if (!(str instanceof String) || (hashMap = this.mDesignIds) == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public final R7N8DF4OVS OooO0O0(View view) {
        if (view == this) {
            return this.o0000OO;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof oOOO0O0O.o000O.R7N8DF4OVS) {
            return ((oOOO0O0O.o000O.R7N8DF4OVS) view.getLayoutParams()).Oooooo0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof oOOO0O0O.o000O.R7N8DF4OVS) {
            return ((oOOO0O0O.o000O.R7N8DF4OVS) view.getLayoutParams()).Oooooo0;
        }
        return null;
    }

    public final void OooO0OO(AttributeSet attributeSet, int i) {
        cWbN6pumKk cwbn6pumkk = this.o0000OO;
        cwbn6pumkk.OoooO00(this);
        oOOO0O0O.o000O.cWbN6pumKk cwbn6pumkk2 = this.o0000Oo0;
        cwbn6pumkk.OoooO = cwbn6pumkk2;
        cwbn6pumkk.OoooO0O.OooO0Oo(cwbn6pumkk2);
        this.o0000OO0.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.Wja3o2vx62, i, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 17) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 14) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 15) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 113) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            this.o0000OOo = new OooO00o(getContext(), this, resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.o0000OOo = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C1403OooO0oo oooO0oo = new C1403OooO0oo();
                        this.mConstraintSet = oooO0oo;
                        oooO0oo.cWbN6pumKk(resourceId2, getContext());
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        cwbn6pumkk.o0Oo0oo(this.mOptimizationLevel);
    }

    public final void OooO0Oo(R7N8DF4OVS r7n8df4ovs, oOOO0O0O.o000O.R7N8DF4OVS r7n8df4ovs2, SparseArray sparseArray, int i, ConstraintAnchor$Type constraintAnchor$Type) {
        View view = (View) this.o0000OO0.get(i);
        R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) sparseArray.get(i);
        if (r7n8df4ovs3 != null && view != null && (view.getLayoutParams() instanceof oOOO0O0O.o000O.R7N8DF4OVS)) {
            r7n8df4ovs2.OoooO = true;
            ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.BASELINE;
            if (constraintAnchor$Type == constraintAnchor$Type2) {
                oOOO0O0O.o000O.R7N8DF4OVS r7n8df4ovs4 = (oOOO0O0O.o000O.R7N8DF4OVS) view.getLayoutParams();
                r7n8df4ovs4.OoooO = true;
                r7n8df4ovs4.Oooooo0.o000oOoO(true);
            }
            r7n8df4ovs.OyIbF7L6XB(constraintAnchor$Type2).Wja3o2vx62(r7n8df4ovs3.OyIbF7L6XB(constraintAnchor$Type), r7n8df4ovs2.OooOo0, r7n8df4ovs2.OooOo00, true);
            r7n8df4ovs.o000oOoO(true);
            r7n8df4ovs.OyIbF7L6XB(ConstraintAnchor$Type.TOP).OooO0Oo();
            r7n8df4ovs.OyIbF7L6XB(ConstraintAnchor$Type.BOTTOM).OooO0Oo();
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof oOOO0O0O.o000O.R7N8DF4OVS;
    }

    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<eyd3OXAZgV> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.mConstraintHelpers.get(i).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i4 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = (float) i3;
                        float f2 = (float) i4;
                        float f3 = (float) (i3 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        Canvas canvas2 = canvas;
                        float f4 = f2;
                        float f5 = f2;
                        float f6 = f3;
                        float f7 = f;
                        Paint paint2 = paint;
                        canvas2.drawLine(f, f4, f6, f5, paint);
                        float parseInt4 = (float) (i4 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        float f8 = f3;
                        float f9 = parseInt4;
                        canvas2.drawLine(f8, f5, f6, f9, paint);
                        float f10 = parseInt4;
                        float f11 = f7;
                        canvas2.drawLine(f8, f10, f11, f9, paint);
                        float f12 = f7;
                        canvas2.drawLine(f12, f10, f11, f5, paint);
                        paint.setColor(-16711936);
                        float f13 = f3;
                        Paint paint3 = paint;
                        canvas2.drawLine(f12, f5, f13, parseInt4, paint);
                        canvas2.drawLine(f12, parseInt4, f13, f5, paint);
                    }
                }
            }
        }
    }

    public final void forceLayout() {
        this.o0000OOO = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        super.forceLayout();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return OyIbF7L6XB();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, oOOO0O0O.o000O.R7N8DF4OVS, android.view.ViewGroup$MarginLayoutParams, java.lang.Object] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.HISPj7KHQ7 = -1;
        marginLayoutParams.Wja3o2vx62 = -1;
        marginLayoutParams.eyd3OXAZgV = -1.0f;
        marginLayoutParams.DxDJysLV5r = true;
        marginLayoutParams.BsUTWEAMAI = -1;
        marginLayoutParams.R7N8DF4OVS = -1;
        marginLayoutParams.cWbN6pumKk = -1;
        marginLayoutParams.SJowARcXwM = -1;
        marginLayoutParams.OyIbF7L6XB = -1;
        marginLayoutParams.OooO00o = -1;
        marginLayoutParams.OooO0O0 = -1;
        marginLayoutParams.OooO0OO = -1;
        marginLayoutParams.OooO0Oo = -1;
        marginLayoutParams.OooO0o0 = -1;
        marginLayoutParams.OooO0o = -1;
        marginLayoutParams.OooO0oO = -1;
        marginLayoutParams.OooO0oo = 0;
        marginLayoutParams.OooO = 0.0f;
        marginLayoutParams.OooOO0 = -1;
        marginLayoutParams.OooOO0O = -1;
        marginLayoutParams.OooOO0o = -1;
        marginLayoutParams.OooOOO0 = -1;
        marginLayoutParams.OooOOO = Integer.MIN_VALUE;
        marginLayoutParams.OooOOOO = Integer.MIN_VALUE;
        marginLayoutParams.OooOOOo = Integer.MIN_VALUE;
        marginLayoutParams.OooOOo0 = Integer.MIN_VALUE;
        marginLayoutParams.OooOOo = Integer.MIN_VALUE;
        marginLayoutParams.OooOOoo = Integer.MIN_VALUE;
        marginLayoutParams.OooOo00 = Integer.MIN_VALUE;
        marginLayoutParams.OooOo0 = 0;
        marginLayoutParams.OooOo0O = 0.5f;
        marginLayoutParams.OooOo0o = 0.5f;
        marginLayoutParams.OooOo = null;
        marginLayoutParams.OooOoO0 = -1.0f;
        marginLayoutParams.OooOoO = -1.0f;
        marginLayoutParams.OooOoOO = 0;
        marginLayoutParams.OooOoo0 = 0;
        marginLayoutParams.OooOoo = 0;
        marginLayoutParams.OooOooO = 0;
        marginLayoutParams.OooOooo = 0;
        marginLayoutParams.Oooo000 = 0;
        marginLayoutParams.Oooo00O = 0;
        marginLayoutParams.Oooo00o = 0;
        marginLayoutParams.Oooo0 = 1.0f;
        marginLayoutParams.Oooo0O0 = 1.0f;
        marginLayoutParams.Oooo0OO = -1;
        marginLayoutParams.Oooo0o0 = -1;
        marginLayoutParams.Oooo0o = -1;
        marginLayoutParams.Oooo0oO = false;
        marginLayoutParams.Oooo0oo = false;
        marginLayoutParams.Oooo = null;
        marginLayoutParams.OoooO00 = 0;
        marginLayoutParams.OoooO0 = true;
        marginLayoutParams.OoooO0O = true;
        marginLayoutParams.OoooO = false;
        marginLayoutParams.OoooOO0 = false;
        marginLayoutParams.o000oOoO = false;
        marginLayoutParams.OoooOOO = -1;
        marginLayoutParams.OoooOOo = -1;
        marginLayoutParams.OoooOo0 = -1;
        marginLayoutParams.OoooOoO = -1;
        marginLayoutParams.OoooOoo = Integer.MIN_VALUE;
        marginLayoutParams.Ooooo00 = Integer.MIN_VALUE;
        marginLayoutParams.Ooooo0o = 0.5f;
        marginLayoutParams.Oooooo0 = new R7N8DF4OVS();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.Wja3o2vx62);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            int i2 = oOOO0O0O.o000O.BsUTWEAMAI.HISPj7KHQ7.get(index);
            switch (i2) {
                case 1:
                    marginLayoutParams.Oooo0o = obtainStyledAttributes.getInt(index, marginLayoutParams.Oooo0o);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooO0oO);
                    marginLayoutParams.OooO0oO = resourceId;
                    if (resourceId != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooO0oO = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 3:
                    marginLayoutParams.OooO0oo = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooO0oo);
                    break;
                case 4:
                    float f = obtainStyledAttributes.getFloat(index, marginLayoutParams.OooO) % 360.0f;
                    marginLayoutParams.OooO = f;
                    if (f >= 0.0f) {
                        break;
                    } else {
                        marginLayoutParams.OooO = (360.0f - f) % 360.0f;
                        break;
                    }
                case 5:
                    marginLayoutParams.HISPj7KHQ7 = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.HISPj7KHQ7);
                    break;
                case 6:
                    marginLayoutParams.Wja3o2vx62 = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.Wja3o2vx62);
                    break;
                case 7:
                    marginLayoutParams.eyd3OXAZgV = obtainStyledAttributes.getFloat(index, marginLayoutParams.eyd3OXAZgV);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.BsUTWEAMAI);
                    marginLayoutParams.BsUTWEAMAI = resourceId2;
                    if (resourceId2 != -1) {
                        break;
                    } else {
                        marginLayoutParams.BsUTWEAMAI = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.R7N8DF4OVS);
                    marginLayoutParams.R7N8DF4OVS = resourceId3;
                    if (resourceId3 != -1) {
                        break;
                    } else {
                        marginLayoutParams.R7N8DF4OVS = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.cWbN6pumKk);
                    marginLayoutParams.cWbN6pumKk = resourceId4;
                    if (resourceId4 != -1) {
                        break;
                    } else {
                        marginLayoutParams.cWbN6pumKk = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.SJowARcXwM);
                    marginLayoutParams.SJowARcXwM = resourceId5;
                    if (resourceId5 != -1) {
                        break;
                    } else {
                        marginLayoutParams.SJowARcXwM = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OyIbF7L6XB);
                    marginLayoutParams.OyIbF7L6XB = resourceId6;
                    if (resourceId6 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OyIbF7L6XB = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooO00o);
                    marginLayoutParams.OooO00o = resourceId7;
                    if (resourceId7 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooO00o = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooO0O0);
                    marginLayoutParams.OooO0O0 = resourceId8;
                    if (resourceId8 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooO0O0 = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooO0OO);
                    marginLayoutParams.OooO0OO = resourceId9;
                    if (resourceId9 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooO0OO = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooO0Oo);
                    marginLayoutParams.OooO0Oo = resourceId10;
                    if (resourceId10 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooO0Oo = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooOO0);
                    marginLayoutParams.OooOO0 = resourceId11;
                    if (resourceId11 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooOO0 = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooOO0O);
                    marginLayoutParams.OooOO0O = resourceId12;
                    if (resourceId12 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooOO0O = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooOO0o);
                    marginLayoutParams.OooOO0o = resourceId13;
                    if (resourceId13 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooOO0o = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooOOO0);
                    marginLayoutParams.OooOOO0 = resourceId14;
                    if (resourceId14 != -1) {
                        break;
                    } else {
                        marginLayoutParams.OooOOO0 = obtainStyledAttributes.getInt(index, -1);
                        break;
                    }
                case 21:
                    marginLayoutParams.OooOOO = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOOO);
                    break;
                case 22:
                    marginLayoutParams.OooOOOO = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOOOO);
                    break;
                case 23:
                    marginLayoutParams.OooOOOo = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOOOo);
                    break;
                case 24:
                    marginLayoutParams.OooOOo0 = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOOo0);
                    break;
                case 25:
                    marginLayoutParams.OooOOo = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOOo);
                    break;
                case 26:
                    marginLayoutParams.OooOOoo = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOOoo);
                    break;
                case 27:
                    marginLayoutParams.Oooo0oO = obtainStyledAttributes.getBoolean(index, marginLayoutParams.Oooo0oO);
                    break;
                case 28:
                    marginLayoutParams.Oooo0oo = obtainStyledAttributes.getBoolean(index, marginLayoutParams.Oooo0oo);
                    break;
                case 29:
                    marginLayoutParams.OooOo0O = obtainStyledAttributes.getFloat(index, marginLayoutParams.OooOo0O);
                    break;
                case 30:
                    marginLayoutParams.OooOo0o = obtainStyledAttributes.getFloat(index, marginLayoutParams.OooOo0o);
                    break;
                case 31:
                    int i3 = obtainStyledAttributes.getInt(index, 0);
                    marginLayoutParams.OooOoo = i3;
                    if (i3 != 1) {
                        break;
                    } else {
                        Log.e(TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    }
                case 32:
                    int i4 = obtainStyledAttributes.getInt(index, 0);
                    marginLayoutParams.OooOooO = i4;
                    if (i4 != 1) {
                        break;
                    } else {
                        Log.e(TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    }
                case 33:
                    try {
                        marginLayoutParams.OooOooo = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOooo);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.OooOooo) != -2) {
                            break;
                        } else {
                            marginLayoutParams.OooOooo = -2;
                            break;
                        }
                    }
                case 34:
                    try {
                        marginLayoutParams.Oooo00O = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.Oooo00O);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.Oooo00O) != -2) {
                            break;
                        } else {
                            marginLayoutParams.Oooo00O = -2;
                            break;
                        }
                    }
                case 35:
                    marginLayoutParams.Oooo0 = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.Oooo0));
                    marginLayoutParams.OooOoo = 2;
                    break;
                case 36:
                    try {
                        marginLayoutParams.Oooo000 = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.Oooo000);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.Oooo000) != -2) {
                            break;
                        } else {
                            marginLayoutParams.Oooo000 = -2;
                            break;
                        }
                    }
                case 37:
                    try {
                        marginLayoutParams.Oooo00o = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.Oooo00o);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, marginLayoutParams.Oooo00o) != -2) {
                            break;
                        } else {
                            marginLayoutParams.Oooo00o = -2;
                            break;
                        }
                    }
                case 38:
                    marginLayoutParams.Oooo0O0 = Math.max(0.0f, obtainStyledAttributes.getFloat(index, marginLayoutParams.Oooo0O0));
                    marginLayoutParams.OooOooO = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            C1403OooO0oo.OooO0O0(marginLayoutParams, obtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            marginLayoutParams.OooOoO0 = obtainStyledAttributes.getFloat(index, marginLayoutParams.OooOoO0);
                            break;
                        case 46:
                            marginLayoutParams.OooOoO = obtainStyledAttributes.getFloat(index, marginLayoutParams.OooOoO);
                            break;
                        case 47:
                            marginLayoutParams.OooOoOO = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            marginLayoutParams.OooOoo0 = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            marginLayoutParams.Oooo0OO = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.Oooo0OO);
                            break;
                        case 50:
                            marginLayoutParams.Oooo0o0 = obtainStyledAttributes.getDimensionPixelOffset(index, marginLayoutParams.Oooo0o0);
                            break;
                        case 51:
                            marginLayoutParams.Oooo = obtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooO0o0);
                            marginLayoutParams.OooO0o0 = resourceId15;
                            if (resourceId15 != -1) {
                                break;
                            } else {
                                marginLayoutParams.OooO0o0 = obtainStyledAttributes.getInt(index, -1);
                                break;
                            }
                        case 53:
                            int resourceId16 = obtainStyledAttributes.getResourceId(index, marginLayoutParams.OooO0o);
                            marginLayoutParams.OooO0o = resourceId16;
                            if (resourceId16 != -1) {
                                break;
                            } else {
                                marginLayoutParams.OooO0o = obtainStyledAttributes.getInt(index, -1);
                                break;
                            }
                        case 54:
                            marginLayoutParams.OooOo0 = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOo0);
                            break;
                        case 55:
                            marginLayoutParams.OooOo00 = obtainStyledAttributes.getDimensionPixelSize(index, marginLayoutParams.OooOo00);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    C1403OooO0oo.OooO00o(marginLayoutParams, obtainStyledAttributes, index, 0);
                                    break;
                                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /*65*/:
                                    C1403OooO0oo.OooO00o(marginLayoutParams, obtainStyledAttributes, index, 1);
                                    break;
                                case R.styleable.AppCompatTheme_editTextBackground /*66*/:
                                    marginLayoutParams.OoooO00 = obtainStyledAttributes.getInt(index, marginLayoutParams.OoooO00);
                                    break;
                                case R.styleable.AppCompatTheme_editTextColor /*67*/:
                                    marginLayoutParams.DxDJysLV5r = obtainStyledAttributes.getBoolean(index, marginLayoutParams.DxDJysLV5r);
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
        marginLayoutParams.HISPj7KHQ7();
        return marginLayoutParams;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.o0000OO.o00ooo();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        cWbN6pumKk cwbn6pumkk = this.o0000OO;
        if (cwbn6pumkk.cWbN6pumKk == null) {
            int id2 = getId();
            if (id2 != -1) {
                cwbn6pumkk.cWbN6pumKk = getContext().getResources().getResourceEntryName(id2);
            } else {
                cwbn6pumkk.cWbN6pumKk = "parent";
            }
        }
        if (cwbn6pumkk.OooO0O0() == null) {
            cwbn6pumkk.OoooO0(cwbn6pumkk.cWbN6pumKk);
            Log.v(TAG, " setDebugName " + cwbn6pumkk.OooO0O0());
        }
        Iterator it2 = cwbn6pumkk.OoooO00.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            View view = (View) r7n8df4ovs.OooO00o();
            if (view != null) {
                if (r7n8df4ovs.cWbN6pumKk == null && (id = view.getId()) != -1) {
                    r7n8df4ovs.cWbN6pumKk = getContext().getResources().getResourceEntryName(id);
                }
                if (r7n8df4ovs.OooO0O0() == null) {
                    r7n8df4ovs.OoooO0(r7n8df4ovs.cWbN6pumKk);
                    Log.v(TAG, " setDebugName " + r7n8df4ovs.OooO0O0());
                }
            }
        }
        cwbn6pumkk.OooOO0O(sb);
        return sb.toString();
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            oOOO0O0O.o000O.R7N8DF4OVS r7n8df4ovs = (oOOO0O0O.o000O.R7N8DF4OVS) childAt.getLayoutParams();
            R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs.Oooooo0;
            if (childAt.getVisibility() != 8 || r7n8df4ovs.OoooOO0 || r7n8df4ovs.o000oOoO || isInEditMode) {
                int OooOOOo = r7n8df4ovs2.OooOOOo();
                int OooOOo0 = r7n8df4ovs2.OooOOo0();
                childAt.layout(OooOOOo, OooOOo0, r7n8df4ovs2.OooOOOO() + OooOOOo, r7n8df4ovs2.OooO0Oo() + OooOOo0);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.mConstraintHelpers.get(i6).OooO00o();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:161:0x0334  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x034e A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x036e  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x038a  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x03af  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x03cb  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03f0  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x03fd  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x041e  */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x0426  */
    /* JADX WARNING: Removed duplicated region for block: B:333:0x06b4  */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x06e1  */
    /* JADX WARNING: Removed duplicated region for block: B:355:0x072a  */
    /* JADX WARNING: Removed duplicated region for block: B:356:0x072d  */
    /* JADX WARNING: Removed duplicated region for block: B:359:0x0734  */
    /* JADX WARNING: Removed duplicated region for block: B:360:0x0737  */
    /* JADX WARNING: Removed duplicated region for block: B:363:0x077f  */
    /* JADX WARNING: Removed duplicated region for block: B:365:0x0782  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r27, int r28) {
        /*
            r26 = this;
            r6 = r26
            r7 = r27
            r8 = r28
            boolean r0 = r6.o0000OOO
            java.util.ArrayList<java.lang.Object> r1 = r6.mModifiers
            oOOO0O0O.o000O0o0.cWbN6pumKk r15 = r6.o0000OO
            r2 = 0
            if (r1 != 0) goto L_0x0010
            goto L_0x004c
        L_0x0010:
            android.view.View.MeasureSpec.getSize(r27)
            android.view.View.MeasureSpec.getSize(r28)
            java.util.ArrayList<java.lang.Object> r1 = r6.mModifiers
            java.util.Iterator r1 = r1.iterator()
        L_0x001c:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x004c
            java.lang.Object r3 = r1.next()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r3)
            java.util.ArrayList r3 = r15.OoooO00
            java.util.Iterator r3 = r3.iterator()
            boolean r4 = r3.hasNext()
            if (r4 != 0) goto L_0x0036
            goto L_0x001c
        L_0x0036:
            java.lang.Object r0 = r3.next()
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r0
            java.lang.Object r0 = r0.OooO00o()
            android.view.View r0 = (android.view.View) r0
            r0.getId()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            oOOO0O0O.o000O.R7N8DF4OVS r0 = (oOOO0O0O.o000O.R7N8DF4OVS) r0
            throw r2
        L_0x004c:
            r6.o0000OOO = r0
            r14 = 0
            r9 = 1
            if (r0 != 0) goto L_0x0069
            int r0 = r26.getChildCount()
            r1 = r14
        L_0x0057:
            if (r1 >= r0) goto L_0x0069
            android.view.View r3 = r6.getChildAt(r1)
            boolean r3 = r3.isLayoutRequested()
            if (r3 == 0) goto L_0x0066
            r6.o0000OOO = r9
            goto L_0x0069
        L_0x0066:
            int r1 = r1 + 1
            goto L_0x0057
        L_0x0069:
            r6.mOnMeasureWidthMeasureSpec = r7
            r6.mOnMeasureHeightMeasureSpec = r8
            android.content.Context r0 = r26.getContext()
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()
            int r0 = r0.flags
            r10 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r10
            if (r0 == 0) goto L_0x0084
            int r0 = r26.getLayoutDirection()
            if (r9 != r0) goto L_0x0084
            r0 = r9
            goto L_0x0085
        L_0x0084:
            r0 = r14
        L_0x0085:
            r15.oo0o0Oo(r0)
            boolean r0 = r6.o0000OOO
            if (r0 == 0) goto L_0x05db
            r6.o0000OOO = r14
            int r0 = r26.getChildCount()
            r1 = r14
        L_0x0093:
            if (r1 >= r0) goto L_0x00a4
            android.view.View r3 = r6.getChildAt(r1)
            boolean r3 = r3.isLayoutRequested()
            if (r3 == 0) goto L_0x00a1
            r11 = r9
            goto L_0x00a5
        L_0x00a1:
            int r1 = r1 + 1
            goto L_0x0093
        L_0x00a4:
            r11 = r14
        L_0x00a5:
            if (r11 == 0) goto L_0x05d4
            boolean r12 = r26.isInEditMode()
            int r13 = r26.getChildCount()
            r0 = r14
        L_0x00b0:
            if (r0 >= r13) goto L_0x00c3
            android.view.View r1 = r6.getChildAt(r0)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r6.OooO0O0(r1)
            if (r1 != 0) goto L_0x00bd
            goto L_0x00c0
        L_0x00bd:
            r1.Oooo0O0()
        L_0x00c0:
            int r0 = r0 + 1
            goto L_0x00b0
        L_0x00c3:
            r5 = -1
            if (r12 == 0) goto L_0x014f
            r0 = r14
        L_0x00c7:
            if (r0 >= r13) goto L_0x014f
            android.view.View r1 = r6.getChildAt(r0)
            android.content.res.Resources r3 = r26.getResources()     // Catch:{ NotFoundException -> 0x0148 }
            int r4 = r1.getId()     // Catch:{ NotFoundException -> 0x0148 }
            java.lang.String r3 = r3.getResourceName(r4)     // Catch:{ NotFoundException -> 0x0148 }
            int r4 = r1.getId()     // Catch:{ NotFoundException -> 0x0148 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ NotFoundException -> 0x0148 }
            boolean r10 = r3 instanceof java.lang.String     // Catch:{ NotFoundException -> 0x0148 }
            if (r10 == 0) goto L_0x0105
            java.util.HashMap<java.lang.String, java.lang.Integer> r10 = r6.mDesignIds     // Catch:{ NotFoundException -> 0x0148 }
            if (r10 != 0) goto L_0x00f0
            java.util.HashMap r10 = new java.util.HashMap     // Catch:{ NotFoundException -> 0x0148 }
            r10.<init>()     // Catch:{ NotFoundException -> 0x0148 }
            r6.mDesignIds = r10     // Catch:{ NotFoundException -> 0x0148 }
        L_0x00f0:
            java.lang.String r10 = "/"
            int r10 = r3.indexOf(r10)     // Catch:{ NotFoundException -> 0x0148 }
            if (r10 == r5) goto L_0x00ff
            int r10 = r10 + 1
            java.lang.String r10 = r3.substring(r10)     // Catch:{ NotFoundException -> 0x0148 }
            goto L_0x0100
        L_0x00ff:
            r10 = r3
        L_0x0100:
            java.util.HashMap<java.lang.String, java.lang.Integer> r9 = r6.mDesignIds     // Catch:{ NotFoundException -> 0x0148 }
            r9.put(r10, r4)     // Catch:{ NotFoundException -> 0x0148 }
        L_0x0105:
            r4 = 47
            int r4 = r3.indexOf(r4)     // Catch:{ NotFoundException -> 0x0148 }
            if (r4 == r5) goto L_0x0113
            int r4 = r4 + 1
            java.lang.String r3 = r3.substring(r4)     // Catch:{ NotFoundException -> 0x0148 }
        L_0x0113:
            int r1 = r1.getId()     // Catch:{ NotFoundException -> 0x0148 }
            if (r1 != 0) goto L_0x011b
        L_0x0119:
            r1 = r15
            goto L_0x0145
        L_0x011b:
            android.util.SparseArray r4 = r6.o0000OO0     // Catch:{ NotFoundException -> 0x0148 }
            java.lang.Object r4 = r4.get(r1)     // Catch:{ NotFoundException -> 0x0148 }
            android.view.View r4 = (android.view.View) r4     // Catch:{ NotFoundException -> 0x0148 }
            if (r4 != 0) goto L_0x0136
            android.view.View r4 = r6.findViewById(r1)     // Catch:{ NotFoundException -> 0x0148 }
            if (r4 == 0) goto L_0x0136
            if (r4 == r6) goto L_0x0136
            android.view.ViewParent r1 = r4.getParent()     // Catch:{ NotFoundException -> 0x0148 }
            if (r1 != r6) goto L_0x0136
            r6.onViewAdded(r4)     // Catch:{ NotFoundException -> 0x0148 }
        L_0x0136:
            if (r4 != r6) goto L_0x0139
            goto L_0x0119
        L_0x0139:
            if (r4 != 0) goto L_0x013d
            r1 = r2
            goto L_0x0145
        L_0x013d:
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()     // Catch:{ NotFoundException -> 0x0148 }
            oOOO0O0O.o000O.R7N8DF4OVS r1 = (oOOO0O0O.o000O.R7N8DF4OVS) r1     // Catch:{ NotFoundException -> 0x0148 }
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r1.Oooooo0     // Catch:{ NotFoundException -> 0x0148 }
        L_0x0145:
            r1.OoooO0(r3)     // Catch:{ NotFoundException -> 0x0148 }
        L_0x0148:
            int r0 = r0 + 1
            r9 = 1
            r10 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00c7
        L_0x014f:
            int r0 = r6.mConstraintSetId
            if (r0 == r5) goto L_0x0160
            r0 = r14
        L_0x0154:
            if (r0 >= r13) goto L_0x0160
            android.view.View r1 = r6.getChildAt(r0)
            r1.getId()
            int r0 = r0 + 1
            goto L_0x0154
        L_0x0160:
            oOOO0O0O.o000O.OooO0oo r0 = r6.mConstraintSet
            if (r0 == 0) goto L_0x0167
            r0.Wja3o2vx62(r6)
        L_0x0167:
            java.util.ArrayList r0 = r15.OoooO00
            r0.clear()
            java.util.ArrayList<oOOO0O0O.o000O.eyd3OXAZgV> r0 = r6.mConstraintHelpers
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x020f
            r1 = r14
        L_0x0175:
            if (r1 >= r0) goto L_0x020f
            java.util.ArrayList<oOOO0O0O.o000O.eyd3OXAZgV> r3 = r6.mConstraintHelpers
            java.lang.Object r3 = r3.get(r1)
            oOOO0O0O.o000O.eyd3OXAZgV r3 = (oOOO0O0O.o000O.eyd3OXAZgV) r3
            boolean r4 = r3.isInEditMode()
            if (r4 == 0) goto L_0x018a
            java.lang.String r4 = r3.o0000Oo0
            r3.setIds(r4)
        L_0x018a:
            oOOO0O0O.o000O0o0.OooO0OO r4 = r3.o0000OOo
            if (r4 != 0) goto L_0x0190
            goto L_0x0208
        L_0x0190:
            r4.OoooO0 = r14
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r4 = r4.OoooO00
            java.util.Arrays.fill(r4, r2)
            r4 = r14
        L_0x0198:
            int r10 = r3.o0000OO
            if (r4 >= r10) goto L_0x0203
            int[] r10 = r3.o0000OO0
            r10 = r10[r4]
            android.util.SparseArray r2 = r6.o0000OO0
            java.lang.Object r2 = r2.get(r10)
            android.view.View r2 = (android.view.View) r2
            if (r2 != 0) goto L_0x01cf
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.util.HashMap r5 = r3.o0000OoO
            java.lang.Object r10 = r5.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            int r14 = r3.cWbN6pumKk(r6, r10)
            if (r14 == 0) goto L_0x01cf
            int[] r2 = r3.o0000OO0
            r2[r4] = r14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)
            r5.put(r2, r10)
            android.util.SparseArray r2 = r6.o0000OO0
            java.lang.Object r2 = r2.get(r14)
            android.view.View r2 = (android.view.View) r2
        L_0x01cf:
            if (r2 == 0) goto L_0x01fd
            oOOO0O0O.o000O0o0.OooO0OO r5 = r3.o0000OOo
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r6.OooO0O0(r2)
            r5.getClass()
            if (r2 == r5) goto L_0x01fd
            if (r2 != 0) goto L_0x01df
            goto L_0x01fd
        L_0x01df:
            int r10 = r5.OoooO0
            r14 = 1
            int r10 = r10 + r14
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r14 = r5.OoooO00
            int r9 = r14.length
            if (r10 <= r9) goto L_0x01f3
            int r9 = r14.length
            r10 = 2
            int r9 = r9 * r10
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r14, r9)
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r9 = (oOOO0O0O.o000O0o0.R7N8DF4OVS[]) r9
            r5.OoooO00 = r9
        L_0x01f3:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r9 = r5.OoooO00
            int r10 = r5.OoooO0
            r9[r10] = r2
            r2 = 1
            int r10 = r10 + r2
            r5.OoooO0 = r10
        L_0x01fd:
            int r4 = r4 + 1
            r2 = 0
            r5 = -1
            r14 = 0
            goto L_0x0198
        L_0x0203:
            oOOO0O0O.o000O0o0.OooO0OO r2 = r3.o0000OOo
            r2.ooOO()
        L_0x0208:
            int r1 = r1 + 1
            r2 = 0
            r5 = -1
            r14 = 0
            goto L_0x0175
        L_0x020f:
            r0 = 0
        L_0x0210:
            if (r0 >= r13) goto L_0x0218
            r6.getChildAt(r0)
            int r0 = r0 + 1
            goto L_0x0210
        L_0x0218:
            android.util.SparseArray<oOOO0O0O.o000O0o0.R7N8DF4OVS> r0 = r6.mTempMapIdToWidget
            r0.clear()
            android.util.SparseArray<oOOO0O0O.o000O0o0.R7N8DF4OVS> r0 = r6.mTempMapIdToWidget
            r1 = 0
            r0.put(r1, r15)
            android.util.SparseArray<oOOO0O0O.o000O0o0.R7N8DF4OVS> r0 = r6.mTempMapIdToWidget
            int r1 = r26.getId()
            r0.put(r1, r15)
            r0 = 0
        L_0x022d:
            if (r0 >= r13) goto L_0x0243
            android.view.View r1 = r6.getChildAt(r0)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r6.OooO0O0(r1)
            android.util.SparseArray<oOOO0O0O.o000O0o0.R7N8DF4OVS> r3 = r6.mTempMapIdToWidget
            int r1 = r1.getId()
            r3.put(r1, r2)
            int r0 = r0 + 1
            goto L_0x022d
        L_0x0243:
            r9 = 0
        L_0x0244:
            if (r9 >= r13) goto L_0x05d4
            android.view.View r0 = r6.getChildAt(r9)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r10 = r6.OooO0O0(r0)
            if (r10 != 0) goto L_0x0256
        L_0x0250:
            r17 = r13
            r0 = 2
            r7 = -1
            goto L_0x05c8
        L_0x0256:
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r14 = r1
            oOOO0O0O.o000O.R7N8DF4OVS r14 = (oOOO0O0O.o000O.R7N8DF4OVS) r14
            java.util.ArrayList r1 = r15.OoooO00
            r1.add(r10)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r10.OooOo
            if (r1 == 0) goto L_0x0270
            oOOO0O0O.o000O0o0.cWbN6pumKk r1 = (oOOO0O0O.o000O0o0.cWbN6pumKk) r1
            java.util.ArrayList r1 = r1.OoooO00
            r1.remove(r10)
            r10.Oooo0O0()
        L_0x0270:
            r10.OooOo = r15
            android.util.SparseArray<oOOO0O0O.o000O0o0.R7N8DF4OVS> r3 = r6.mTempMapIdToWidget
            r14.HISPj7KHQ7()
            int r1 = r0.getVisibility()
            r10.OooooOo(r1)
            r10.OoooO00(r0)
            boolean r1 = r0 instanceof oOOO0O0O.o000O.eyd3OXAZgV
            if (r1 == 0) goto L_0x028e
            oOOO0O0O.o000O.eyd3OXAZgV r0 = (oOOO0O0O.o000O.eyd3OXAZgV) r0
            boolean r1 = r15.o00oO0o()
            r0.OyIbF7L6XB(r10, r1)
        L_0x028e:
            boolean r0 = r14.OoooOO0
            if (r0 == 0) goto L_0x02c3
            oOOO0O0O.o000O0o0.OooO0O0 r10 = (oOOO0O0O.o000O0o0.OooO0O0) r10
            int r0 = r14.OooooO0
            int r1 = r14.OooooOO
            float r2 = r14.OooooOo
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x02ac
            if (r4 <= 0) goto L_0x02aa
            r10.OoooO00 = r2
            r2 = -1
            r10.OoooO0 = r2
            r10.OoooO0O = r2
            goto L_0x0250
        L_0x02aa:
            r2 = -1
            goto L_0x0250
        L_0x02ac:
            r2 = -1
            if (r0 == r2) goto L_0x02b8
            if (r0 <= r2) goto L_0x0250
            r10.OoooO00 = r3
            r10.OoooO0 = r0
            r10.OoooO0O = r2
            goto L_0x0250
        L_0x02b8:
            if (r1 == r2) goto L_0x0250
            if (r1 <= r2) goto L_0x0250
            r10.OoooO00 = r3
            r10.OoooO0 = r2
            r10.OoooO0O = r1
            goto L_0x0250
        L_0x02c3:
            int r0 = r14.OoooOOO
            int r1 = r14.OoooOOo
            int r2 = r14.OoooOo0
            int r4 = r14.OoooOoO
            int r5 = r14.OoooOoo
            r17 = r13
            int r13 = r14.Ooooo00
            float r8 = r14.Ooooo0o
            int r7 = r14.OooO0oO
            r6 = -1
            if (r7 == r6) goto L_0x02f8
            java.lang.Object r0 = r3.get(r7)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x02f5
            float r0 = r14.OooO
            int r1 = r14.OooO0oo
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER
            r25 = 0
            r20 = r10
            r21 = r23
            r24 = r1
            r20.OooOo0O(r21, r22, r23, r24, r25)
            r10.OooOO0o = r0
        L_0x02f5:
            r7 = -1
            goto L_0x0428
        L_0x02f8:
            if (r0 == r6) goto L_0x0315
            java.lang.Object r0 = r3.get(r0)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x0313
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            int r0 = r14.leftMargin
            r20 = r10
            r21 = r23
            r24 = r0
            r25 = r5
            r20.OooOo0O(r21, r22, r23, r24, r25)
        L_0x0313:
            r0 = -1
            goto L_0x0332
        L_0x0315:
            r0 = r6
            if (r1 == r0) goto L_0x0332
            java.lang.Object r0 = r3.get(r1)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x0313
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r21 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            int r0 = r14.leftMargin
            r20 = r10
            r24 = r0
            r25 = r5
            r20.OooOo0O(r21, r22, r23, r24, r25)
            goto L_0x0313
        L_0x0332:
            if (r2 == r0) goto L_0x034e
            java.lang.Object r0 = r3.get(r2)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x0369
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r21 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            int r0 = r14.rightMargin
            r20 = r10
            r24 = r0
            r25 = r13
            r20.OooOo0O(r21, r22, r23, r24, r25)
            goto L_0x0369
        L_0x034e:
            if (r4 == r0) goto L_0x0369
            java.lang.Object r0 = r3.get(r4)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x0369
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            int r0 = r14.rightMargin
            r20 = r10
            r21 = r23
            r24 = r0
            r25 = r13
            r20.OooOo0O(r21, r22, r23, r24, r25)
        L_0x0369:
            int r0 = r14.OyIbF7L6XB
            r1 = -1
            if (r0 == r1) goto L_0x038a
            java.lang.Object r0 = r3.get(r0)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x03aa
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            int r0 = r14.topMargin
            int r1 = r14.OooOOOO
            r20 = r10
            r21 = r23
            r24 = r0
            r25 = r1
            r20.OooOo0O(r21, r22, r23, r24, r25)
            goto L_0x03aa
        L_0x038a:
            int r0 = r14.OooO00o
            r1 = -1
            if (r0 == r1) goto L_0x03aa
            java.lang.Object r0 = r3.get(r0)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x03aa
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r21 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            int r0 = r14.topMargin
            int r1 = r14.OooOOOO
            r20 = r10
            r24 = r0
            r25 = r1
            r20.OooOo0O(r21, r22, r23, r24, r25)
        L_0x03aa:
            int r0 = r14.OooO0O0
            r1 = -1
            if (r0 == r1) goto L_0x03cb
            java.lang.Object r0 = r3.get(r0)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x03eb
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r21 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            int r0 = r14.bottomMargin
            int r1 = r14.OooOOo0
            r20 = r10
            r24 = r0
            r25 = r1
            r20.OooOo0O(r21, r22, r23, r24, r25)
            goto L_0x03eb
        L_0x03cb:
            int r0 = r14.OooO0OO
            r1 = -1
            if (r0 == r1) goto L_0x03eb
            java.lang.Object r0 = r3.get(r0)
            r22 = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r22 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r22
            if (r22 == 0) goto L_0x03eb
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r23 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            int r0 = r14.bottomMargin
            int r1 = r14.OooOOo0
            r20 = r10
            r21 = r23
            r24 = r0
            r25 = r1
            r20.OooOo0O(r21, r22, r23, r24, r25)
        L_0x03eb:
            int r4 = r14.OooO0Oo
            r5 = -1
            if (r4 == r5) goto L_0x03fd
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r6 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE
            r0 = r26
            r1 = r10
            r2 = r14
            r7 = r5
            r5 = r6
            r0.OooO0Oo(r1, r2, r3, r4, r5)
        L_0x03fb:
            r0 = 0
            goto L_0x041a
        L_0x03fd:
            r7 = r5
            int r4 = r14.OooO0o0
            if (r4 == r7) goto L_0x040c
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            r0 = r26
            r1 = r10
            r2 = r14
            r0.OooO0Oo(r1, r2, r3, r4, r5)
            goto L_0x03fb
        L_0x040c:
            int r4 = r14.OooO0o
            if (r4 == r7) goto L_0x03fb
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            r0 = r26
            r1 = r10
            r2 = r14
            r0.OooO0Oo(r1, r2, r3, r4, r5)
            goto L_0x03fb
        L_0x041a:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 < 0) goto L_0x0420
            r10.Oooo00o = r8
        L_0x0420:
            float r1 = r14.OooOo0o
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x0428
            r10.Oooo0 = r1
        L_0x0428:
            if (r12 == 0) goto L_0x0438
            int r0 = r14.Oooo0OO
            if (r0 != r7) goto L_0x0432
            int r1 = r14.Oooo0o0
            if (r1 == r7) goto L_0x0438
        L_0x0432:
            int r1 = r14.Oooo0o0
            r10.OooOoo = r0
            r10.OooOooO = r1
        L_0x0438:
            boolean r0 = r14.OoooO0
            r1 = -2
            if (r0 != 0) goto L_0x046f
            int r0 = r14.width
            if (r0 != r7) goto L_0x0465
            boolean r0 = r14.Oooo0oO
            if (r0 == 0) goto L_0x044b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            r10.OoooOOo(r0)
            goto L_0x0450
        L_0x044b:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            r10.OoooOOo(r0)
        L_0x0450:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r10.OyIbF7L6XB(r0)
            int r2 = r14.leftMargin
            r0.DxDJysLV5r = r2
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r10.OyIbF7L6XB(r0)
            int r2 = r14.rightMargin
            r0.DxDJysLV5r = r2
            goto L_0x0482
        L_0x0465:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            r10.OoooOOo(r0)
            r0 = 0
            r10.Oooooo0(r0)
            goto L_0x0482
        L_0x046f:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r10.OoooOOo(r0)
            int r0 = r14.width
            r10.Oooooo0(r0)
            int r0 = r14.width
            if (r0 != r1) goto L_0x0482
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            r10.OoooOOo(r0)
        L_0x0482:
            boolean r0 = r14.OoooO0O
            if (r0 != 0) goto L_0x04b8
            int r0 = r14.height
            if (r0 != r7) goto L_0x04ae
            boolean r0 = r14.Oooo0oo
            if (r0 == 0) goto L_0x0494
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            r10.OooooOO(r0)
            goto L_0x0499
        L_0x0494:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            r10.OooooOO(r0)
        L_0x0499:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r10.OyIbF7L6XB(r0)
            int r1 = r14.topMargin
            r0.DxDJysLV5r = r1
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r10.OyIbF7L6XB(r0)
            int r1 = r14.bottomMargin
            r0.DxDJysLV5r = r1
            goto L_0x04cb
        L_0x04ae:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            r10.OooooOO(r0)
            r0 = 0
            r10.OoooOOO(r0)
            goto L_0x04cb
        L_0x04b8:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r10.OooooOO(r0)
            int r0 = r14.height
            r10.OoooOOO(r0)
            int r0 = r14.height
            if (r0 != r1) goto L_0x04cb
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            r10.OooooOO(r0)
        L_0x04cb:
            java.lang.String r0 = r14.OooOo
            if (r0 == 0) goto L_0x04d5
            int r1 = r0.length()
            if (r1 != 0) goto L_0x04d8
        L_0x04d5:
            r1 = 0
            goto L_0x0564
        L_0x04d8:
            int r1 = r0.length()
            r2 = 44
            int r2 = r0.indexOf(r2)
            if (r2 <= 0) goto L_0x0505
            int r3 = r1 + -1
            if (r2 >= r3) goto L_0x0505
            r3 = 0
            java.lang.String r4 = r0.substring(r3, r2)
            java.lang.String r3 = "W"
            boolean r3 = r4.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x04f7
            r5 = 0
            goto L_0x0502
        L_0x04f7:
            java.lang.String r3 = "H"
            boolean r3 = r4.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0501
            r5 = 1
            goto L_0x0502
        L_0x0501:
            r5 = r7
        L_0x0502:
            int r2 = r2 + 1
            goto L_0x0507
        L_0x0505:
            r5 = r7
            r2 = 0
        L_0x0507:
            r3 = 58
            int r3 = r0.indexOf(r3)
            if (r3 < 0) goto L_0x054a
            int r1 = r1 + -1
            if (r3 >= r1) goto L_0x054a
            java.lang.String r1 = r0.substring(r2, r3)
            int r3 = r3 + 1
            java.lang.String r0 = r0.substring(r3)
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x0559
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x0559
            float r1 = java.lang.Float.parseFloat(r1)     // Catch:{ NumberFormatException -> 0x0559 }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x0559 }
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0559
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0559
            r2 = 1
            if (r5 != r2) goto L_0x0543
            float r0 = r0 / r1
            float r0 = java.lang.Math.abs(r0)     // Catch:{ NumberFormatException -> 0x0559 }
            goto L_0x0548
        L_0x0543:
            float r1 = r1 / r0
            float r0 = java.lang.Math.abs(r1)     // Catch:{ NumberFormatException -> 0x0559 }
        L_0x0548:
            r1 = 0
            goto L_0x055b
        L_0x054a:
            java.lang.String r0 = r0.substring(r2)
            int r1 = r0.length()
            if (r1 <= 0) goto L_0x0559
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x0559 }
            goto L_0x0548
        L_0x0559:
            r0 = 0
            goto L_0x0548
        L_0x055b:
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L_0x0566
            r10.OooOoOO = r0
            r10.OooOoo0 = r5
            goto L_0x0566
        L_0x0564:
            r10.OooOoOO = r1
        L_0x0566:
            float r0 = r14.OooOoO0
            float[] r1 = r10.Oooo0o0
            r2 = 0
            r1[r2] = r0
            float r0 = r14.OooOoO
            r2 = 1
            r1[r2] = r0
            int r0 = r14.OooOoOO
            r10.Oooo0O0 = r0
            int r0 = r14.OooOoo0
            r10.Oooo0OO = r0
            int r0 = r14.OoooO00
            r10.Oooooo(r0)
            int r0 = r14.OooOoo
            int r1 = r14.OooOooo
            int r2 = r14.Oooo00O
            float r3 = r14.Oooo0
            r10.OooO00o = r0
            r10.OooO0Oo = r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L_0x0591
            r2 = 0
        L_0x0591:
            r10.OooO0o0 = r2
            r10.OooO0o = r3
            r2 = 0
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r4 <= 0) goto L_0x05a5
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x05a5
            if (r0 != 0) goto L_0x05a5
            r0 = 2
            r10.OooO00o = r0
        L_0x05a5:
            int r0 = r14.OooOooO
            int r3 = r14.Oooo000
            int r4 = r14.Oooo00o
            float r5 = r14.Oooo0O0
            r10.OooO0O0 = r0
            r10.OooO0oO = r3
            if (r4 != r1) goto L_0x05b4
            r4 = 0
        L_0x05b4:
            r10.OooO0oo = r4
            r10.OooO = r5
            r1 = 0
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x05c7
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x05c7
            if (r0 != 0) goto L_0x05c7
            r0 = 2
            r10.OooO0O0 = r0
            goto L_0x05c8
        L_0x05c7:
            r0 = 2
        L_0x05c8:
            int r9 = r9 + 1
            r6 = r26
            r7 = r27
            r8 = r28
            r13 = r17
            goto L_0x0244
        L_0x05d4:
            if (r11 == 0) goto L_0x05db
            oOOO0O0O.o000O0oO.DxDJysLV5r r0 = r15.OoooO0
            r0.DxDJysLV5r(r15)
        L_0x05db:
            oOOO0O0O.o000O0.DxDJysLV5r r0 = r15.OoooOO0
            r0.getClass()
            r0 = r26
            int r11 = r0.mOptimizationLevel
            int r12 = android.view.View.MeasureSpec.getMode(r27)
            int r1 = android.view.View.MeasureSpec.getSize(r27)
            int r14 = android.view.View.MeasureSpec.getMode(r28)
            int r2 = android.view.View.MeasureSpec.getSize(r28)
            int r3 = r26.getPaddingTop()
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
            int r5 = r26.getPaddingBottom()
            int r5 = java.lang.Math.max(r4, r5)
            int r4 = r3 + r5
            int r6 = r26.getPaddingWidth()
            oOOO0O0O.o000O.cWbN6pumKk r7 = r0.o0000Oo0
            r7.Wja3o2vx62 = r3
            r7.eyd3OXAZgV = r5
            r7.DxDJysLV5r = r6
            r7.BsUTWEAMAI = r4
            r5 = r27
            r7.R7N8DF4OVS = r5
            r8 = r28
            r7.cWbN6pumKk = r8
            int r9 = r26.getPaddingStart()
            r10 = 0
            int r9 = java.lang.Math.max(r10, r9)
            int r13 = r26.getPaddingEnd()
            int r13 = java.lang.Math.max(r10, r13)
            if (r9 > 0) goto L_0x063c
            if (r13 <= 0) goto L_0x0633
            goto L_0x063c
        L_0x0633:
            int r9 = r26.getPaddingLeft()
            int r9 = java.lang.Math.max(r10, r9)
            goto L_0x065b
        L_0x063c:
            android.content.Context r10 = r26.getContext()
            android.content.pm.ApplicationInfo r10 = r10.getApplicationInfo()
            int r10 = r10.flags
            r16 = 4194304(0x400000, float:5.877472E-39)
            r10 = r10 & r16
            if (r10 == 0) goto L_0x0657
            int r10 = r26.getLayoutDirection()
            r16 = r9
            r9 = 1
            if (r9 != r10) goto L_0x0659
            r9 = r13
            goto L_0x065b
        L_0x0657:
            r16 = r9
        L_0x0659:
            r9 = r16
        L_0x065b:
            int r13 = r1 - r6
            int r1 = r2 - r4
            int r2 = r7.BsUTWEAMAI
            int r4 = r7.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            int r7 = r26.getChildCount()
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r12 == r10) goto L_0x069f
            if (r12 == 0) goto L_0x0685
            r10 = 1073741824(0x40000000, float:2.0)
            if (r12 == r10) goto L_0x0679
            r17 = r6
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = 0
            goto L_0x06b2
        L_0x0679:
            int r10 = r0.mMaxWidth
            int r10 = r10 - r4
            int r10 = java.lang.Math.min(r10, r13)
            r17 = r6
        L_0x0682:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x06b2
        L_0x0685:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            r17 = r6
            if (r7 != 0) goto L_0x0699
            int r6 = r0.mMinWidth
            r18 = r10
            r10 = 0
            int r19 = java.lang.Math.max(r10, r6)
            r6 = r18
            r10 = r19
            goto L_0x0682
        L_0x0699:
            r18 = r10
            r10 = 0
        L_0x069c:
            r6 = r18
            goto L_0x0682
        L_0x069f:
            r17 = r6
            r10 = 0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            r18 = r6
            if (r7 != 0) goto L_0x06b0
            int r6 = r0.mMinWidth
            int r6 = java.lang.Math.max(r10, r6)
            r10 = r6
            goto L_0x069c
        L_0x06b0:
            r10 = r13
            goto L_0x0682
        L_0x06b2:
            if (r14 == r8) goto L_0x06e1
            if (r14 == 0) goto L_0x06c8
            r8 = 1073741824(0x40000000, float:2.0)
            if (r14 == r8) goto L_0x06be
            r8 = r17
            r7 = 0
            goto L_0x06ef
        L_0x06be:
            int r7 = r0.mMaxHeight
            int r7 = r7 - r2
            int r7 = java.lang.Math.min(r7, r1)
            r8 = r17
            goto L_0x06ef
        L_0x06c8:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r7 != 0) goto L_0x06da
            int r7 = r0.mMinHeight
            r16 = r8
            r8 = 0
            int r19 = java.lang.Math.max(r8, r7)
            r8 = r16
            r7 = r19
            goto L_0x06ef
        L_0x06da:
            r16 = r8
            r8 = 0
            r7 = r8
        L_0x06de:
            r8 = r16
            goto L_0x06ef
        L_0x06e1:
            r8 = 0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r16 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r7 != 0) goto L_0x06ed
            int r7 = r0.mMinHeight
            int r7 = java.lang.Math.max(r8, r7)
            goto L_0x06de
        L_0x06ed:
            r7 = r1
            goto L_0x06de
        L_0x06ef:
            int r5 = r15.OooOOOO()
            if (r10 != r5) goto L_0x06fe
            int r5 = r15.OooO0Oo()
            if (r7 == r5) goto L_0x06fc
            goto L_0x06fe
        L_0x06fc:
            r5 = 0
            goto L_0x0704
        L_0x06fe:
            oOOO0O0O.o000O0oO.cWbN6pumKk r5 = r15.OoooO0O
            r5.OooO00o()
            goto L_0x06fc
        L_0x0704:
            r15.OooOoo = r5
            r15.OooOooO = r5
            int r5 = r0.mMaxWidth
            int r5 = r5 - r4
            r15.Ooooo0o(r5)
            int r5 = r0.mMaxHeight
            int r5 = r5 - r2
            r15.Ooooo00(r5)
            r5 = 0
            r15.Oooo000 = r5
            r15.Oooo00O = r5
            r15.OoooOOo(r6)
            r15.Oooooo0(r10)
            r15.OooooOO(r8)
            r15.OoooOOO(r7)
            int r6 = r0.mMinWidth
            int r6 = r6 - r4
            if (r6 >= 0) goto L_0x072d
            r15.Oooo000 = r5
            goto L_0x072f
        L_0x072d:
            r15.Oooo000 = r6
        L_0x072f:
            int r4 = r0.mMinHeight
            int r4 = r4 - r2
            if (r4 >= 0) goto L_0x0737
            r15.Oooo00O = r5
            goto L_0x0739
        L_0x0737:
            r15.Oooo00O = r4
        L_0x0739:
            r15.o000oOoO = r9
            r15.OoooOOO = r3
            oOOO0O0O.o000O0oO.DxDJysLV5r r9 = r15.OoooO0
            r10 = r15
            r2 = r5
            r3 = r15
            r15 = r1
            r9.eyd3OXAZgV(r10, r11, r12, r13, r14, r15)
            int r1 = r3.OooOOOO()
            int r4 = r3.OooO0Oo()
            boolean r5 = r3.o00oO0O()
            boolean r3 = r3.oo000o()
            oOOO0O0O.o000O.cWbN6pumKk r6 = r0.o0000Oo0
            int r7 = r6.BsUTWEAMAI
            int r6 = r6.DxDJysLV5r
            int r1 = r1 + r6
            int r4 = r4 + r7
            r6 = r27
            int r1 = android.view.View.resolveSizeAndState(r1, r6, r2)
            r6 = r28
            int r2 = android.view.View.resolveSizeAndState(r4, r6, r2)
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = r1 & r4
            r2 = r2 & r4
            int r4 = r0.mMaxWidth
            int r1 = java.lang.Math.min(r4, r1)
            int r4 = r0.mMaxHeight
            int r2 = java.lang.Math.min(r4, r2)
            r4 = 16777216(0x1000000, float:2.3509887E-38)
            if (r5 == 0) goto L_0x0780
            r1 = r1 | r4
        L_0x0780:
            if (r3 == 0) goto L_0x0783
            r2 = r2 | r4
        L_0x0783:
            r0.setMeasuredDimension(r1, r2)
            r0.mLastMeasureWidth = r1
            r0.mLastMeasureHeight = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        R7N8DF4OVS OooO0O0 = OooO0O0(view);
        if ((view instanceof Guideline) && !(OooO0O0 instanceof OooO0O0)) {
            oOOO0O0O.o000O.R7N8DF4OVS r7n8df4ovs = (oOOO0O0O.o000O.R7N8DF4OVS) view.getLayoutParams();
            OooO0O0 oooO0O0 = new OooO0O0();
            r7n8df4ovs.Oooooo0 = oooO0O0;
            r7n8df4ovs.OoooOO0 = true;
            oooO0O0.o00Oo0(r7n8df4ovs.Oooo0o);
        }
        if (view instanceof eyd3OXAZgV) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) view;
            eyd3oxazgv.OooO0O0();
            ((oOOO0O0O.o000O.R7N8DF4OVS) view.getLayoutParams()).o000oOoO = true;
            if (!this.mConstraintHelpers.contains(eyd3oxazgv)) {
                this.mConstraintHelpers.add(eyd3oxazgv);
            }
        }
        this.o0000OO0.put(view.getId(), view);
        this.o0000OOO = true;
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.o0000OO0.remove(view.getId());
        R7N8DF4OVS OooO0O0 = OooO0O0(view);
        this.o0000OO.OoooO00.remove(OooO0O0);
        OooO0O0.Oooo0O0();
        this.mConstraintHelpers.remove(view);
        this.o0000OOO = true;
    }

    public final void requestLayout() {
        this.o0000OOO = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        super.requestLayout();
    }

    public void setConstraintSet(C1403OooO0oo oooO0oo) {
        this.mConstraintSet = oooO0oo;
    }

    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.o0000OO0;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i != this.mMaxHeight) {
            this.mMaxHeight = i;
            requestLayout();
        }
    }

    public void setMaxWidth(int i) {
        if (i != this.mMaxWidth) {
            this.mMaxWidth = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.mMinHeight) {
            this.mMinHeight = i;
            requestLayout();
        }
    }

    public void setMinWidth(int i) {
        if (i != this.mMinWidth) {
            this.mMinWidth = i;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(OooO oooO) {
        OooO00o oooO00o = this.o0000OOo;
        if (oooO00o != null) {
            oooO00o.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.mOptimizationLevel = i;
        this.o0000OO.o0Oo0oo(i);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        OooO0OO(attributeSet, i);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, oOOO0O0O.o000O.R7N8DF4OVS, android.view.ViewGroup$MarginLayoutParams] */
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.HISPj7KHQ7 = -1;
        marginLayoutParams.Wja3o2vx62 = -1;
        marginLayoutParams.eyd3OXAZgV = -1.0f;
        marginLayoutParams.DxDJysLV5r = true;
        marginLayoutParams.BsUTWEAMAI = -1;
        marginLayoutParams.R7N8DF4OVS = -1;
        marginLayoutParams.cWbN6pumKk = -1;
        marginLayoutParams.SJowARcXwM = -1;
        marginLayoutParams.OyIbF7L6XB = -1;
        marginLayoutParams.OooO00o = -1;
        marginLayoutParams.OooO0O0 = -1;
        marginLayoutParams.OooO0OO = -1;
        marginLayoutParams.OooO0Oo = -1;
        marginLayoutParams.OooO0o0 = -1;
        marginLayoutParams.OooO0o = -1;
        marginLayoutParams.OooO0oO = -1;
        marginLayoutParams.OooO0oo = 0;
        marginLayoutParams.OooO = 0.0f;
        marginLayoutParams.OooOO0 = -1;
        marginLayoutParams.OooOO0O = -1;
        marginLayoutParams.OooOO0o = -1;
        marginLayoutParams.OooOOO0 = -1;
        marginLayoutParams.OooOOO = Integer.MIN_VALUE;
        marginLayoutParams.OooOOOO = Integer.MIN_VALUE;
        marginLayoutParams.OooOOOo = Integer.MIN_VALUE;
        marginLayoutParams.OooOOo0 = Integer.MIN_VALUE;
        marginLayoutParams.OooOOo = Integer.MIN_VALUE;
        marginLayoutParams.OooOOoo = Integer.MIN_VALUE;
        marginLayoutParams.OooOo00 = Integer.MIN_VALUE;
        marginLayoutParams.OooOo0 = 0;
        marginLayoutParams.OooOo0O = 0.5f;
        marginLayoutParams.OooOo0o = 0.5f;
        marginLayoutParams.OooOo = null;
        marginLayoutParams.OooOoO0 = -1.0f;
        marginLayoutParams.OooOoO = -1.0f;
        marginLayoutParams.OooOoOO = 0;
        marginLayoutParams.OooOoo0 = 0;
        marginLayoutParams.OooOoo = 0;
        marginLayoutParams.OooOooO = 0;
        marginLayoutParams.OooOooo = 0;
        marginLayoutParams.Oooo000 = 0;
        marginLayoutParams.Oooo00O = 0;
        marginLayoutParams.Oooo00o = 0;
        marginLayoutParams.Oooo0 = 1.0f;
        marginLayoutParams.Oooo0O0 = 1.0f;
        marginLayoutParams.Oooo0OO = -1;
        marginLayoutParams.Oooo0o0 = -1;
        marginLayoutParams.Oooo0o = -1;
        marginLayoutParams.Oooo0oO = false;
        marginLayoutParams.Oooo0oo = false;
        marginLayoutParams.Oooo = null;
        marginLayoutParams.OoooO00 = 0;
        marginLayoutParams.OoooO0 = true;
        marginLayoutParams.OoooO0O = true;
        marginLayoutParams.OoooO = false;
        marginLayoutParams.OoooOO0 = false;
        marginLayoutParams.o000oOoO = false;
        marginLayoutParams.OoooOOO = -1;
        marginLayoutParams.OoooOOo = -1;
        marginLayoutParams.OoooOo0 = -1;
        marginLayoutParams.OoooOoO = -1;
        marginLayoutParams.OoooOoo = Integer.MIN_VALUE;
        marginLayoutParams.Ooooo00 = Integer.MIN_VALUE;
        marginLayoutParams.Ooooo0o = 0.5f;
        marginLayoutParams.Oooooo0 = new R7N8DF4OVS();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams.rightMargin = marginLayoutParams2.rightMargin;
            marginLayoutParams.topMargin = marginLayoutParams2.topMargin;
            marginLayoutParams.bottomMargin = marginLayoutParams2.bottomMargin;
            marginLayoutParams.setMarginStart(marginLayoutParams2.getMarginStart());
            marginLayoutParams.setMarginEnd(marginLayoutParams2.getMarginEnd());
        }
        if (layoutParams instanceof oOOO0O0O.o000O.R7N8DF4OVS) {
            oOOO0O0O.o000O.R7N8DF4OVS r7n8df4ovs = (oOOO0O0O.o000O.R7N8DF4OVS) layoutParams;
            marginLayoutParams.HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7;
            marginLayoutParams.Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62;
            marginLayoutParams.eyd3OXAZgV = r7n8df4ovs.eyd3OXAZgV;
            marginLayoutParams.DxDJysLV5r = r7n8df4ovs.DxDJysLV5r;
            marginLayoutParams.BsUTWEAMAI = r7n8df4ovs.BsUTWEAMAI;
            marginLayoutParams.R7N8DF4OVS = r7n8df4ovs.R7N8DF4OVS;
            marginLayoutParams.cWbN6pumKk = r7n8df4ovs.cWbN6pumKk;
            marginLayoutParams.SJowARcXwM = r7n8df4ovs.SJowARcXwM;
            marginLayoutParams.OyIbF7L6XB = r7n8df4ovs.OyIbF7L6XB;
            marginLayoutParams.OooO00o = r7n8df4ovs.OooO00o;
            marginLayoutParams.OooO0O0 = r7n8df4ovs.OooO0O0;
            marginLayoutParams.OooO0OO = r7n8df4ovs.OooO0OO;
            marginLayoutParams.OooO0Oo = r7n8df4ovs.OooO0Oo;
            marginLayoutParams.OooO0o0 = r7n8df4ovs.OooO0o0;
            marginLayoutParams.OooO0o = r7n8df4ovs.OooO0o;
            marginLayoutParams.OooO0oO = r7n8df4ovs.OooO0oO;
            marginLayoutParams.OooO0oo = r7n8df4ovs.OooO0oo;
            marginLayoutParams.OooO = r7n8df4ovs.OooO;
            marginLayoutParams.OooOO0 = r7n8df4ovs.OooOO0;
            marginLayoutParams.OooOO0O = r7n8df4ovs.OooOO0O;
            marginLayoutParams.OooOO0o = r7n8df4ovs.OooOO0o;
            marginLayoutParams.OooOOO0 = r7n8df4ovs.OooOOO0;
            marginLayoutParams.OooOOO = r7n8df4ovs.OooOOO;
            marginLayoutParams.OooOOOO = r7n8df4ovs.OooOOOO;
            marginLayoutParams.OooOOOo = r7n8df4ovs.OooOOOo;
            marginLayoutParams.OooOOo0 = r7n8df4ovs.OooOOo0;
            marginLayoutParams.OooOOo = r7n8df4ovs.OooOOo;
            marginLayoutParams.OooOOoo = r7n8df4ovs.OooOOoo;
            marginLayoutParams.OooOo00 = r7n8df4ovs.OooOo00;
            marginLayoutParams.OooOo0 = r7n8df4ovs.OooOo0;
            marginLayoutParams.OooOo0O = r7n8df4ovs.OooOo0O;
            marginLayoutParams.OooOo0o = r7n8df4ovs.OooOo0o;
            marginLayoutParams.OooOo = r7n8df4ovs.OooOo;
            marginLayoutParams.OooOoO0 = r7n8df4ovs.OooOoO0;
            marginLayoutParams.OooOoO = r7n8df4ovs.OooOoO;
            marginLayoutParams.OooOoOO = r7n8df4ovs.OooOoOO;
            marginLayoutParams.OooOoo0 = r7n8df4ovs.OooOoo0;
            marginLayoutParams.Oooo0oO = r7n8df4ovs.Oooo0oO;
            marginLayoutParams.Oooo0oo = r7n8df4ovs.Oooo0oo;
            marginLayoutParams.OooOoo = r7n8df4ovs.OooOoo;
            marginLayoutParams.OooOooO = r7n8df4ovs.OooOooO;
            marginLayoutParams.OooOooo = r7n8df4ovs.OooOooo;
            marginLayoutParams.Oooo00O = r7n8df4ovs.Oooo00O;
            marginLayoutParams.Oooo000 = r7n8df4ovs.Oooo000;
            marginLayoutParams.Oooo00o = r7n8df4ovs.Oooo00o;
            marginLayoutParams.Oooo0 = r7n8df4ovs.Oooo0;
            marginLayoutParams.Oooo0O0 = r7n8df4ovs.Oooo0O0;
            marginLayoutParams.Oooo0OO = r7n8df4ovs.Oooo0OO;
            marginLayoutParams.Oooo0o0 = r7n8df4ovs.Oooo0o0;
            marginLayoutParams.Oooo0o = r7n8df4ovs.Oooo0o;
            marginLayoutParams.OoooO0 = r7n8df4ovs.OoooO0;
            marginLayoutParams.OoooO0O = r7n8df4ovs.OoooO0O;
            marginLayoutParams.OoooO = r7n8df4ovs.OoooO;
            marginLayoutParams.OoooOO0 = r7n8df4ovs.OoooOO0;
            marginLayoutParams.OoooOOO = r7n8df4ovs.OoooOOO;
            marginLayoutParams.OoooOOo = r7n8df4ovs.OoooOOo;
            marginLayoutParams.OoooOo0 = r7n8df4ovs.OoooOo0;
            marginLayoutParams.OoooOoO = r7n8df4ovs.OoooOoO;
            marginLayoutParams.OoooOoo = r7n8df4ovs.OoooOoo;
            marginLayoutParams.Ooooo00 = r7n8df4ovs.Ooooo00;
            marginLayoutParams.Ooooo0o = r7n8df4ovs.Ooooo0o;
            marginLayoutParams.Oooo = r7n8df4ovs.Oooo;
            marginLayoutParams.OoooO00 = r7n8df4ovs.OoooO00;
            marginLayoutParams.Oooooo0 = r7n8df4ovs.Oooooo0;
        }
        return marginLayoutParams;
    }
}
