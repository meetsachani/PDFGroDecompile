package com.bytedance.adsdk.ugeno.eV;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.bTR.bTR;
import com.bytedance.adsdk.ugeno.eV.EM;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.List;

public class eV extends ViewGroup implements Is {
    private SparseIntArray Bm;
    private Drawable Da;
    private int EM;
    private int Eq;
    private EM.Is ID = new EM.Is();
    private int Is;
    private int PLq;
    private int VH;
    private List<Eq> YWK = new ArrayList();
    private Drawable bTR;
    private int eAq;
    private int eV;
    private int nO;
    private int rJU = -1;
    private EM sWS = new EM(this);
    private com.bytedance.adsdk.ugeno.EM uQ;
    private int vDE;
    private int[] vZ;

    public static class Is extends ViewGroup.MarginLayoutParams implements vDE {
        public static final Parcelable.Creator<Is> CREATOR = new Parcelable.Creator<Is>() {
            /* renamed from: Is */
            public Is createFromParcel(Parcel parcel) {
                return new Is(parcel);
            }

            /* renamed from: Is */
            public Is[] newArray(int i) {
                return new Is[i];
            }
        };
        private int Da = 16777215;
        private int EM = -1;
        private float Eq = 0.0f;
        private int Is = 1;
        private int VH = 16777215;
        private int bTR = -1;
        private float eV = -1.0f;
        private boolean nO;
        private int rJU = -1;
        private float vDE = 0.0f;

        public Is(Is is) {
            super(is);
            this.Is = is.Is;
            this.vDE = is.vDE;
            this.Eq = is.Eq;
            this.EM = is.EM;
            this.eV = is.eV;
            this.rJU = is.rJU;
            this.bTR = is.bTR;
            this.Da = is.Da;
            this.VH = is.VH;
            this.nO = is.nO;
        }

        public int Bm() {
            return this.topMargin;
        }

        public int Da() {
            return this.bTR;
        }

        public float EM() {
            return this.vDE;
        }

        public int Eq() {
            return this.Is;
        }

        public int Is() {
            return this.width;
        }

        public boolean PLq() {
            return this.nO;
        }

        public int VH() {
            return this.Da;
        }

        public int YWK() {
            return this.bottomMargin;
        }

        public int bTR() {
            return this.rJU;
        }

        public int describeContents() {
            return 0;
        }

        public float eAq() {
            return this.eV;
        }

        public float eV() {
            return this.Eq;
        }

        public int nO() {
            return this.VH;
        }

        public int rJU() {
            return this.EM;
        }

        public int sWS() {
            return this.rightMargin;
        }

        public int vDE() {
            return this.height;
        }

        public int vZ() {
            return this.leftMargin;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.Is);
            parcel.writeFloat(this.vDE);
            parcel.writeFloat(this.Eq);
            parcel.writeInt(this.EM);
            parcel.writeFloat(this.eV);
            parcel.writeInt(this.rJU);
            parcel.writeInt(this.bTR);
            parcel.writeInt(this.Da);
            parcel.writeInt(this.VH);
            parcel.writeByte(this.nO ? (byte) 1 : 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        public void EM(int i) {
            this.EM = i;
        }

        public void Eq(int i) {
            this.Is = i;
        }

        public void Is(float f) {
            this.vDE = f;
        }

        public void vDE(float f) {
            this.Eq = f;
        }

        public void Eq(float f) {
            this.eV = f;
        }

        public void Is(int i) {
            this.rJU = i;
        }

        public void vDE(int i) {
            this.bTR = i;
        }

        public Is(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public Is(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
        }

        public Is(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public Is(Parcel parcel) {
            super(0, 0);
            boolean z = false;
            this.Is = parcel.readInt();
            this.vDE = parcel.readFloat();
            this.Eq = parcel.readFloat();
            this.EM = parcel.readInt();
            this.eV = parcel.readFloat();
            this.rJU = parcel.readInt();
            this.bTR = parcel.readInt();
            this.Da = parcel.readInt();
            this.VH = parcel.readInt();
            this.nO = parcel.readByte() != 0 ? true : z;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }

    public eV(Context context) {
        super(context, (AttributeSet) null);
    }

    private boolean EM(int i, int i2) {
        return eV(i, i2) ? Is() ? (this.nO & 1) != 0 : (this.VH & 1) != 0 : Is() ? (this.nO & 2) != 0 : (this.VH & 2) != 0;
    }

    private boolean eV(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View Eq2 = Eq(i - i3);
            if (Eq2 != null && Eq2.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private boolean rJU(int i) {
        if (i >= 0 && i < this.YWK.size()) {
            for (int i2 = i + 1; i2 < this.YWK.size(); i2++) {
                if (this.YWK.get(i2).vDE() > 0) {
                    return false;
                }
            }
            if (Is()) {
                return (this.VH & 4) != 0;
            }
            if ((this.nO & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    public View Eq(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.vZ;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    public int Is(View view) {
        return 0;
    }

    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.Bm == null) {
            this.Bm = new SparseIntArray(getChildCount());
        }
        this.vZ = this.sWS.Is(view, i, layoutParams, this.Bm);
        super.addView(view, i, layoutParams);
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Is;
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Is ? new Is((Is) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new Is((ViewGroup.MarginLayoutParams) layoutParams) : new Is(layoutParams);
    }

    public int getAlignContent() {
        return this.eV;
    }

    public int getAlignItems() {
        return this.EM;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.bTR;
    }

    public Drawable getDividerDrawableVertical() {
        return this.Da;
    }

    public int getFlexDirection() {
        return this.Is;
    }

    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<Eq> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.YWK.size());
        for (Eq next : this.YWK) {
            if (next.vDE() != 0) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<Eq> getFlexLinesInternal() {
        return this.YWK;
    }

    public int getFlexWrap() {
        return this.vDE;
    }

    public int getJustifyContent() {
        return this.Eq;
    }

    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (Eq eq : this.YWK) {
            i = Math.max(i, eq.eV);
        }
        return i;
    }

    public int getMaxLine() {
        return this.rJU;
    }

    public int getShowDividerHorizontal() {
        return this.VH;
    }

    public int getShowDividerVertical() {
        return this.nO;
    }

    public int getSumOfCrossSize() {
        int size = this.YWK.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Eq eq = this.YWK.get(i2);
            if (EM(i2)) {
                i += Is() ? this.PLq : this.eAq;
            }
            if (rJU(i2)) {
                i += Is() ? this.PLq : this.eAq;
            }
            i += eq.bTR;
        }
        return i;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.EM em = this.uQ;
        if (em != null) {
            em.bTR();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.EM em = this.uQ;
        if (em != null) {
            em.Da();
        }
    }

    public void onDraw(Canvas canvas) {
        if (this.Da != null || this.bTR != null) {
            if (this.VH != 0 || this.nO != 0) {
                int Is2 = bTR.Is(this);
                int i = this.Is;
                boolean z = false;
                boolean z2 = true;
                if (i == 0) {
                    boolean z3 = Is2 == 1;
                    if (this.vDE == 2) {
                        z = true;
                    }
                    Is(canvas, z3, z);
                } else if (i == 1) {
                    boolean z4 = Is2 != 1;
                    if (this.vDE == 2) {
                        z = true;
                    }
                    Is(canvas, z4, z);
                } else if (i == 2) {
                    if (Is2 != 1) {
                        z2 = false;
                    }
                    if (this.vDE == 2) {
                        z2 = !z2;
                    }
                    vDE(canvas, z2, false);
                } else if (i == 3) {
                    if (Is2 == 1) {
                        z = true;
                    }
                    if (this.vDE == 2) {
                        z = !z;
                    }
                    vDE(canvas, z, true);
                }
            }
        }
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.EM em = this.uQ;
        if (em != null) {
            em.rJU();
        }
        int Is2 = bTR.Is(this);
        int i5 = this.Is;
        boolean z2 = false;
        if (i5 == 0) {
            Is(Is2 == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            Is(Is2 != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            if (Is2 == 1) {
                z2 = true;
            }
            Is(this.vDE == 2 ? !z2 : z2, false, i, i2, i3, i4);
        } else if (i5 == 3) {
            if (Is2 == 1) {
                z2 = true;
            }
            Is(this.vDE == 2 ? !z2 : z2, true, i, i2, i3, i4);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.Is);
        }
        com.bytedance.adsdk.ugeno.EM em2 = this.uQ;
        if (em2 != null) {
            em2.Is(i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.EM em = this.uQ;
        if (em != null) {
            int[] Is2 = em.Is(i, i2);
            Is(Is2[0], Is2[1]);
        } else {
            Is(i, i2);
        }
        com.bytedance.adsdk.ugeno.EM em2 = this.uQ;
        if (em2 != null) {
            em2.eV();
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.EM em = this.uQ;
        if (em != null) {
            em.vDE(i, i2, i3, i4);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setAlignContent(int i) {
        if (this.eV != i) {
            this.eV = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.EM != i) {
            this.EM = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable != this.bTR) {
            this.bTR = drawable;
            if (drawable != null) {
                this.PLq = drawable.getIntrinsicHeight();
            } else {
                this.PLq = 0;
            }
            vDE();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable != this.Da) {
            this.Da = drawable;
            if (drawable != null) {
                this.eAq = drawable.getIntrinsicWidth();
            } else {
                this.eAq = 0;
            }
            vDE();
            requestLayout();
        }
    }

    public void setFlexDirection(int i) {
        if (this.Is != i) {
            this.Is = i;
            requestLayout();
        }
    }

    public void setFlexLines(List<Eq> list) {
        this.YWK = list;
    }

    public void setFlexWrap(int i) {
        if (this.vDE != i) {
            this.vDE = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.Eq != i) {
            this.Eq = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.rJU != i) {
            this.rJU = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.VH) {
            this.VH = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.nO) {
            this.nO = i;
            requestLayout();
        }
    }

    public View vDE(int i) {
        return Eq(i);
    }

    private void Is(int i, int i2) {
        if (this.Bm == null) {
            this.Bm = new SparseIntArray(getChildCount());
        }
        if (this.sWS.vDE(this.Bm)) {
            this.vZ = this.sWS.Is(this.Bm);
        }
        int i3 = this.Is;
        if (i3 == 0 || i3 == 1) {
            vDE(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            Eq(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.Is);
        }
    }

    private void vDE(int i, int i2) {
        this.YWK.clear();
        this.ID.Is();
        this.sWS.Is(this.ID, i, i2);
        this.YWK = this.ID.Is;
        this.sWS.Is(i, i2);
        if (this.EM == 3) {
            for (Eq next : this.YWK) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < next.Da; i4++) {
                    View Eq2 = Eq(next.sWS + i4);
                    if (!(Eq2 == null || Eq2.getVisibility() == 8)) {
                        Is is = (Is) Eq2.getLayoutParams();
                        if (this.vDE != 2) {
                            i3 = Math.max(i3, Eq2.getMeasuredHeight() + Math.max(next.eAq - Eq2.getBaseline(), is.topMargin) + is.bottomMargin);
                        } else {
                            i3 = Math.max(i3, Eq2.getMeasuredHeight() + is.topMargin + Math.max(Eq2.getBaseline() + (next.eAq - Eq2.getMeasuredHeight()), is.bottomMargin));
                        }
                    }
                }
                next.bTR = i3;
            }
        }
        this.sWS.vDE(i, i2, getPaddingBottom() + getPaddingTop());
        this.sWS.Is();
        Is(this.Is, i, i2, this.ID.vDE);
    }

    private void Eq(int i, int i2) {
        this.YWK.clear();
        this.ID.Is();
        this.sWS.vDE(this.ID, i, i2);
        this.YWK = this.ID.Is;
        this.sWS.Is(i, i2);
        this.sWS.vDE(i, i2, getPaddingRight() + getPaddingLeft());
        this.sWS.Is();
        Is(this.Is, i, i2, this.ID.vDE);
    }

    private boolean eV(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.YWK.get(i2).vDE() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean EM(int i) {
        if (i >= 0 && i < this.YWK.size()) {
            if (eV(i)) {
                if (Is()) {
                    if ((this.VH & 1) != 0) {
                        return true;
                    }
                    return false;
                } else if ((this.nO & 1) != 0) {
                    return true;
                } else {
                    return false;
                }
            } else if (Is()) {
                if ((this.VH & 2) != 0) {
                    return true;
                }
                return false;
            } else if ((this.nO & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    public View Is(int i) {
        return getChildAt(i);
    }

    private void Is(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            i5 = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            i6 = getLargestMainSize();
        } else if (i == 2 || i == 3) {
            i5 = getLargestMainSize();
            i6 = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < i6) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = i6;
            }
            i7 = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            i7 = View.resolveSizeAndState(i6, i2, i4);
        } else if (mode == 1073741824) {
            if (size < i6) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            i7 = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < i5) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = i5;
            }
            i8 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            i8 = View.resolveSizeAndState(i5, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < i5) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            i8 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(i7, i8);
    }

    private void vDE(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.YWK.size();
        for (int i5 = 0; i5 < size; i5++) {
            Eq eq = this.YWK.get(i5);
            for (int i6 = 0; i6 < eq.Da; i6++) {
                int i7 = eq.sWS + i6;
                View Eq2 = Eq(i7);
                if (!(Eq2 == null || Eq2.getVisibility() == 8)) {
                    Is is = (Is) Eq2.getLayoutParams();
                    if (EM(i7, i6)) {
                        if (z2) {
                            i4 = Eq2.getBottom() + is.bottomMargin;
                        } else {
                            i4 = (Eq2.getTop() - is.topMargin) - this.PLq;
                        }
                        vDE(canvas, eq.Is, i4, eq.bTR);
                    }
                    if (i6 == eq.Da - 1 && (this.VH & 4) > 0) {
                        if (z2) {
                            i3 = (Eq2.getTop() - is.topMargin) - this.PLq;
                        } else {
                            i3 = Eq2.getBottom() + is.bottomMargin;
                        }
                        vDE(canvas, eq.Is, i3, eq.bTR);
                    }
                }
            }
            if (EM(i5)) {
                if (z) {
                    i2 = eq.Eq;
                } else {
                    i2 = eq.Is - this.eAq;
                }
                Is(canvas, i2, paddingTop, max);
            }
            if (rJU(i5) && (this.nO & 4) > 0) {
                if (z) {
                    i = eq.Is - this.eAq;
                } else {
                    i = eq.Eq;
                }
                Is(canvas, i, paddingTop, max);
            }
        }
    }

    public boolean Is() {
        int i = this.Is;
        return i == 0 || i == 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01e4  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            r28 = this;
            r0 = r28
            int r1 = r28.getPaddingLeft()
            int r2 = r28.getPaddingRight()
            int r3 = r33 - r31
            int r4 = r32 - r30
            int r5 = r28.getPaddingBottom()
            int r3 = r3 - r5
            int r5 = r28.getPaddingTop()
            java.util.List<com.bytedance.adsdk.ugeno.eV.Eq> r6 = r0.YWK
            int r6 = r6.size()
            r8 = 0
        L_0x001e:
            if (r8 >= r6) goto L_0x022b
            java.util.List<com.bytedance.adsdk.ugeno.eV.Eq> r9 = r0.YWK
            java.lang.Object r9 = r9.get(r8)
            com.bytedance.adsdk.ugeno.eV.Eq r9 = (com.bytedance.adsdk.ugeno.eV.Eq) r9
            boolean r10 = r0.EM(r8)
            if (r10 == 0) goto L_0x0032
            int r10 = r0.PLq
            int r3 = r3 - r10
            int r5 = r5 + r10
        L_0x0032:
            int r10 = r0.Eq
            r15 = 4
            r14 = 2
            r11 = 0
            r13 = 1
            if (r10 == 0) goto L_0x00c5
            if (r10 == r13) goto L_0x00bb
            r12 = 1073741824(0x40000000, float:2.0)
            if (r10 == r14) goto L_0x00a8
            r7 = 3
            if (r10 == r7) goto L_0x0090
            if (r10 == r15) goto L_0x0077
            r7 = 5
            if (r10 != r7) goto L_0x0061
            int r7 = r9.vDE()
            if (r7 == 0) goto L_0x0058
            int r10 = r9.eV
            int r10 = r4 - r10
            float r10 = (float) r10
            int r7 = r7 + 1
            float r7 = (float) r7
            float r10 = r10 / r7
            goto L_0x0059
        L_0x0058:
            r10 = r11
        L_0x0059:
            float r7 = (float) r1
            float r7 = r7 + r10
            int r12 = r4 - r2
            float r12 = (float) r12
            float r12 = r12 - r10
            goto L_0x00ca
        L_0x0061:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.<init>(r3)
            int r3 = r0.Eq
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0077:
            int r7 = r9.vDE()
            if (r7 == 0) goto L_0x0085
            int r10 = r9.eV
            int r10 = r4 - r10
            float r10 = (float) r10
            float r7 = (float) r7
            float r10 = r10 / r7
            goto L_0x0086
        L_0x0085:
            r10 = r11
        L_0x0086:
            float r7 = (float) r1
            float r12 = r10 / r12
            float r7 = r7 + r12
            int r14 = r4 - r2
            float r14 = (float) r14
            float r12 = r14 - r12
            goto L_0x00ca
        L_0x0090:
            float r7 = (float) r1
            int r10 = r9.vDE()
            if (r10 == r13) goto L_0x009b
            int r10 = r10 + -1
            float r10 = (float) r10
            goto L_0x009d
        L_0x009b:
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x009d:
            int r12 = r9.eV
            int r12 = r4 - r12
            float r12 = (float) r12
            float r10 = r12 / r10
            int r12 = r4 - r2
            float r12 = (float) r12
            goto L_0x00ca
        L_0x00a8:
            float r7 = (float) r1
            int r10 = r9.eV
            int r14 = r4 - r10
            float r14 = (float) r14
            float r14 = r14 / r12
            float r7 = r7 + r14
            int r14 = r4 - r2
            float r14 = (float) r14
            int r10 = r4 - r10
            float r10 = (float) r10
            float r10 = r10 / r12
            float r12 = r14 - r10
        L_0x00b9:
            r10 = r11
            goto L_0x00ca
        L_0x00bb:
            int r7 = r9.eV
            int r10 = r4 - r7
            int r10 = r10 + r2
            float r10 = (float) r10
            int r7 = r7 - r1
            float r12 = (float) r7
            r7 = r10
            goto L_0x00b9
        L_0x00c5:
            float r7 = (float) r1
            int r10 = r4 - r2
            float r12 = (float) r10
            goto L_0x00b9
        L_0x00ca:
            float r17 = java.lang.Math.max(r10, r11)
            r14 = 0
        L_0x00cf:
            int r10 = r9.Da
            if (r14 >= r10) goto L_0x021f
            int r10 = r9.sWS
            int r10 = r10 + r14
            android.view.View r18 = r0.Eq(r10)
            if (r18 == 0) goto L_0x020b
            int r11 = r18.getVisibility()
            r15 = 8
            if (r11 == r15) goto L_0x0200
            android.view.ViewGroup$LayoutParams r11 = r18.getLayoutParams()
            r15 = r11
            com.bytedance.adsdk.ugeno.eV.eV$Is r15 = (com.bytedance.adsdk.ugeno.eV.eV.Is) r15
            int r11 = r15.leftMargin
            float r11 = (float) r11
            float r7 = r7 + r11
            int r11 = r15.rightMargin
            float r11 = (float) r11
            float r12 = r12 - r11
            boolean r10 = r0.EM(r10, r14)
            if (r10 == 0) goto L_0x0103
            int r10 = r0.eAq
            float r11 = (float) r10
            float r7 = r7 + r11
            float r12 = r12 - r11
            r20 = r10
            r19 = r12
            goto L_0x0107
        L_0x0103:
            r19 = r12
            r20 = 0
        L_0x0107:
            int r10 = r9.Da
            int r10 = r10 - r13
            if (r14 != r10) goto L_0x0119
            int r10 = r0.nO
            r16 = 4
            r10 = r10 & 4
            if (r10 <= 0) goto L_0x011b
            int r10 = r0.eAq
            r21 = r10
            goto L_0x011d
        L_0x0119:
            r16 = 4
        L_0x011b:
            r21 = 0
        L_0x011d:
            int r10 = r0.vDE
            r12 = 2
            if (r10 != r12) goto L_0x0181
            if (r29 == 0) goto L_0x0157
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r11 = java.lang.Math.round(r19)
            int r22 = r18.getMeasuredWidth()
            int r22 = r11 - r22
            int r11 = r18.getMeasuredHeight()
            int r23 = r3 - r11
            int r24 = java.lang.Math.round(r19)
            r11 = r18
            r25 = r12
            r12 = r9
            r26 = r13
            r13 = r22
            r22 = r25
            r25 = r14
            r14 = r23
            r27 = r1
            r1 = r15
            r23 = r16
            r15 = r24
            r16 = r3
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (int) r13, (int) r14, (int) r15, (int) r16)
            goto L_0x01c9
        L_0x0157:
            r27 = r1
            r22 = r12
            r26 = r13
            r25 = r14
            r1 = r15
            r23 = r16
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r13 = java.lang.Math.round(r7)
            int r11 = r18.getMeasuredHeight()
            int r14 = r3 - r11
            int r11 = java.lang.Math.round(r7)
            int r12 = r18.getMeasuredWidth()
            int r15 = r12 + r11
            r11 = r18
            r12 = r9
            r16 = r3
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (int) r13, (int) r14, (int) r15, (int) r16)
            goto L_0x01c9
        L_0x0181:
            r27 = r1
            r22 = r12
            r26 = r13
            r25 = r14
            r1 = r15
            r23 = r16
            if (r29 == 0) goto L_0x01ac
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r11 = java.lang.Math.round(r19)
            int r12 = r18.getMeasuredWidth()
            int r13 = r11 - r12
            int r15 = java.lang.Math.round(r19)
            int r11 = r18.getMeasuredHeight()
            int r16 = r11 + r5
            r11 = r18
            r12 = r9
            r14 = r5
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (int) r13, (int) r14, (int) r15, (int) r16)
            goto L_0x01c9
        L_0x01ac:
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r13 = java.lang.Math.round(r7)
            int r11 = java.lang.Math.round(r7)
            int r12 = r18.getMeasuredWidth()
            int r15 = r12 + r11
            int r11 = r18.getMeasuredHeight()
            int r16 = r11 + r5
            r11 = r18
            r12 = r9
            r14 = r5
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (int) r13, (int) r14, (int) r15, (int) r16)
        L_0x01c9:
            int r10 = r18.getMeasuredWidth()
            float r10 = (float) r10
            float r10 = r10 + r17
            int r11 = r1.rightMargin
            float r11 = (float) r11
            float r10 = r10 + r11
            float r7 = r7 + r10
            int r10 = r18.getMeasuredWidth()
            float r10 = (float) r10
            float r10 = r10 + r17
            int r1 = r1.leftMargin
            float r1 = (float) r1
            float r10 = r10 + r1
            float r19 = r19 - r10
            if (r29 == 0) goto L_0x01f1
            r13 = 0
            r15 = 0
            r10 = r9
            r11 = r18
            r12 = r21
            r14 = r20
            r10.Is(r11, r12, r13, r14, r15)
            goto L_0x01fd
        L_0x01f1:
            r13 = 0
            r15 = 0
            r10 = r9
            r11 = r18
            r12 = r20
            r14 = r21
            r10.Is(r11, r12, r13, r14, r15)
        L_0x01fd:
            r12 = r19
            goto L_0x0215
        L_0x0200:
            r27 = r1
            r26 = r13
            r25 = r14
            r22 = 2
            r23 = 4
            goto L_0x0215
        L_0x020b:
            r27 = r1
            r26 = r13
            r25 = r14
            r23 = r15
            r22 = 2
        L_0x0215:
            int r14 = r25 + 1
            r15 = r23
            r13 = r26
            r1 = r27
            goto L_0x00cf
        L_0x021f:
            r27 = r1
            int r1 = r9.bTR
            int r5 = r5 + r1
            int r3 = r3 - r1
            int r8 = r8 + 1
            r1 = r27
            goto L_0x001e
        L_0x022b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.eV.eV.Is(boolean, int, int, int, int):void");
    }

    private void vDE(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.bTR;
        if (drawable != null) {
            drawable.setBounds(i, i2, i3 + i, this.PLq + i2);
            this.bTR.draw(canvas);
        }
    }

    public int vDE(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void vDE() {
        if (this.bTR == null && this.Da == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01eb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            r29 = this;
            r0 = r29
            int r1 = r29.getPaddingTop()
            int r2 = r29.getPaddingBottom()
            int r3 = r29.getPaddingRight()
            int r4 = r29.getPaddingLeft()
            int r5 = r34 - r32
            int r6 = r35 - r33
            int r5 = r5 - r3
            java.util.List<com.bytedance.adsdk.ugeno.eV.Eq> r3 = r0.YWK
            int r3 = r3.size()
            r8 = 0
        L_0x001e:
            if (r8 >= r3) goto L_0x0219
            java.util.List<com.bytedance.adsdk.ugeno.eV.Eq> r9 = r0.YWK
            java.lang.Object r9 = r9.get(r8)
            com.bytedance.adsdk.ugeno.eV.Eq r9 = (com.bytedance.adsdk.ugeno.eV.Eq) r9
            boolean r10 = r0.EM(r8)
            if (r10 == 0) goto L_0x0032
            int r10 = r0.eAq
            int r4 = r4 + r10
            int r5 = r5 - r10
        L_0x0032:
            int r10 = r0.Eq
            r15 = 4
            r11 = 0
            r14 = 1
            if (r10 == 0) goto L_0x00c4
            if (r10 == r14) goto L_0x00bb
            r12 = 2
            r13 = 1073741824(0x40000000, float:2.0)
            if (r10 == r12) goto L_0x00a7
            r12 = 3
            if (r10 == r12) goto L_0x0090
            if (r10 == r15) goto L_0x0077
            r12 = 5
            if (r10 != r12) goto L_0x0061
            int r10 = r9.vDE()
            if (r10 == 0) goto L_0x0058
            int r12 = r9.eV
            int r12 = r6 - r12
            float r12 = (float) r12
            int r10 = r10 + 1
            float r10 = (float) r10
            float r12 = r12 / r10
            goto L_0x0059
        L_0x0058:
            r12 = r11
        L_0x0059:
            float r10 = (float) r1
            float r10 = r10 + r12
            int r13 = r6 - r2
            float r13 = (float) r13
            float r13 = r13 - r12
            goto L_0x00c8
        L_0x0061:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.<init>(r3)
            int r3 = r0.Eq
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0077:
            int r10 = r9.vDE()
            if (r10 == 0) goto L_0x0085
            int r12 = r9.eV
            int r12 = r6 - r12
            float r12 = (float) r12
            float r10 = (float) r10
            float r12 = r12 / r10
            goto L_0x0086
        L_0x0085:
            r12 = r11
        L_0x0086:
            float r10 = (float) r1
            float r13 = r12 / r13
            float r10 = r10 + r13
            int r7 = r6 - r2
            float r7 = (float) r7
            float r13 = r7 - r13
            goto L_0x00c8
        L_0x0090:
            float r10 = (float) r1
            int r7 = r9.vDE()
            if (r7 == r14) goto L_0x009b
            int r7 = r7 + -1
            float r7 = (float) r7
            goto L_0x009d
        L_0x009b:
            r7 = 1065353216(0x3f800000, float:1.0)
        L_0x009d:
            int r12 = r9.eV
            int r12 = r6 - r12
            float r12 = (float) r12
            float r12 = r12 / r7
            int r7 = r6 - r2
            float r13 = (float) r7
            goto L_0x00c8
        L_0x00a7:
            float r7 = (float) r1
            int r10 = r9.eV
            int r12 = r6 - r10
            float r12 = (float) r12
            float r12 = r12 / r13
            float r7 = r7 + r12
            int r12 = r6 - r2
            float r12 = (float) r12
            int r10 = r6 - r10
            float r10 = (float) r10
            float r10 = r10 / r13
            float r13 = r12 - r10
            r10 = r7
        L_0x00b9:
            r12 = r11
            goto L_0x00c8
        L_0x00bb:
            int r7 = r9.eV
            int r10 = r6 - r7
            int r10 = r10 + r2
            float r10 = (float) r10
            int r7 = r7 - r1
        L_0x00c2:
            float r13 = (float) r7
            goto L_0x00b9
        L_0x00c4:
            float r10 = (float) r1
            int r7 = r6 - r2
            goto L_0x00c2
        L_0x00c8:
            float r7 = java.lang.Math.max(r12, r11)
            r12 = 0
        L_0x00cd:
            int r11 = r9.Da
            if (r12 >= r11) goto L_0x0211
            int r11 = r9.sWS
            int r11 = r11 + r12
            android.view.View r18 = r0.Eq(r11)
            if (r18 == 0) goto L_0x0203
            int r15 = r18.getVisibility()
            r14 = 8
            if (r15 == r14) goto L_0x01fc
            android.view.ViewGroup$LayoutParams r14 = r18.getLayoutParams()
            r15 = r14
            com.bytedance.adsdk.ugeno.eV.eV$Is r15 = (com.bytedance.adsdk.ugeno.eV.eV.Is) r15
            int r14 = r15.topMargin
            float r14 = (float) r14
            float r10 = r10 + r14
            int r14 = r15.bottomMargin
            float r14 = (float) r14
            float r13 = r13 - r14
            boolean r11 = r0.EM(r11, r12)
            if (r11 == 0) goto L_0x0103
            int r11 = r0.PLq
            float r14 = (float) r11
            float r10 = r10 + r14
            float r13 = r13 - r14
            r19 = r10
            r21 = r11
            r20 = r13
            goto L_0x0109
        L_0x0103:
            r19 = r10
            r20 = r13
            r21 = 0
        L_0x0109:
            int r10 = r9.Da
            r14 = 1
            int r10 = r10 - r14
            if (r12 != r10) goto L_0x011c
            int r10 = r0.VH
            r16 = 4
            r10 = r10 & 4
            if (r10 <= 0) goto L_0x011e
            int r10 = r0.PLq
            r22 = r10
            goto L_0x0120
        L_0x011c:
            r16 = 4
        L_0x011e:
            r22 = 0
        L_0x0120:
            if (r30 == 0) goto L_0x017b
            if (r31 == 0) goto L_0x0153
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r11 = r18.getMeasuredWidth()
            int r17 = r5 - r11
            int r11 = java.lang.Math.round(r20)
            int r13 = r18.getMeasuredHeight()
            int r23 = r11 - r13
            int r24 = java.lang.Math.round(r20)
            r13 = 1
            r11 = r18
            r25 = r12
            r12 = r9
            r26 = r14
            r14 = r17
            r28 = r15
            r27 = r16
            r15 = r23
            r16 = r5
            r17 = r24
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (boolean) r13, (int) r14, (int) r15, (int) r16, (int) r17)
            goto L_0x01c2
        L_0x0153:
            r25 = r12
            r26 = r14
            r28 = r15
            r27 = r16
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r11 = r18.getMeasuredWidth()
            int r14 = r5 - r11
            int r15 = java.lang.Math.round(r19)
            int r11 = java.lang.Math.round(r19)
            int r12 = r18.getMeasuredHeight()
            int r17 = r12 + r11
            r13 = 1
            r11 = r18
            r12 = r9
            r16 = r5
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (boolean) r13, (int) r14, (int) r15, (int) r16, (int) r17)
            goto L_0x01c2
        L_0x017b:
            r25 = r12
            r26 = r14
            r28 = r15
            r27 = r16
            if (r31 == 0) goto L_0x01a4
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r11 = java.lang.Math.round(r20)
            int r12 = r18.getMeasuredHeight()
            int r15 = r11 - r12
            int r11 = r18.getMeasuredWidth()
            int r16 = r11 + r4
            int r17 = java.lang.Math.round(r20)
            r13 = 0
            r11 = r18
            r12 = r9
            r14 = r4
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (boolean) r13, (int) r14, (int) r15, (int) r16, (int) r17)
            goto L_0x01c2
        L_0x01a4:
            com.bytedance.adsdk.ugeno.eV.EM r10 = r0.sWS
            int r15 = java.lang.Math.round(r19)
            int r11 = r18.getMeasuredWidth()
            int r16 = r11 + r4
            int r11 = java.lang.Math.round(r19)
            int r12 = r18.getMeasuredHeight()
            int r17 = r12 + r11
            r13 = 0
            r11 = r18
            r12 = r9
            r14 = r4
            r10.Is((android.view.View) r11, (com.bytedance.adsdk.ugeno.eV.Eq) r12, (boolean) r13, (int) r14, (int) r15, (int) r16, (int) r17)
        L_0x01c2:
            int r10 = r18.getMeasuredHeight()
            float r10 = (float) r10
            float r10 = r10 + r7
            r14 = r28
            int r11 = r14.bottomMargin
            float r11 = (float) r11
            float r10 = r10 + r11
            float r16 = r10 + r19
            int r10 = r18.getMeasuredHeight()
            float r10 = (float) r10
            float r10 = r10 + r7
            int r11 = r14.topMargin
            float r11 = (float) r11
            float r10 = r10 + r11
            float r20 = r20 - r10
            if (r31 == 0) goto L_0x01eb
            r12 = 0
            r14 = 0
            r10 = r9
            r11 = r18
            r13 = r22
            r15 = r21
            r10.Is(r11, r12, r13, r14, r15)
            goto L_0x01f7
        L_0x01eb:
            r12 = 0
            r14 = 0
            r10 = r9
            r11 = r18
            r13 = r21
            r15 = r22
            r10.Is(r11, r12, r13, r14, r15)
        L_0x01f7:
            r10 = r16
            r13 = r20
            goto L_0x0209
        L_0x01fc:
            r25 = r12
            r26 = 1
            r27 = 4
            goto L_0x0209
        L_0x0203:
            r25 = r12
            r26 = r14
            r27 = r15
        L_0x0209:
            int r12 = r25 + 1
            r14 = r26
            r15 = r27
            goto L_0x00cd
        L_0x0211:
            int r7 = r9.bTR
            int r4 = r4 + r7
            int r5 = r5 - r7
            int r8 = r8 + 1
            goto L_0x001e
        L_0x0219:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.eV.eV.Is(boolean, boolean, int, int, int, int):void");
    }

    private void Is(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.YWK.size();
        for (int i5 = 0; i5 < size; i5++) {
            Eq eq = this.YWK.get(i5);
            for (int i6 = 0; i6 < eq.Da; i6++) {
                int i7 = eq.sWS + i6;
                View Eq2 = Eq(i7);
                if (!(Eq2 == null || Eq2.getVisibility() == 8)) {
                    Is is = (Is) Eq2.getLayoutParams();
                    if (EM(i7, i6)) {
                        if (z) {
                            i4 = Eq2.getRight() + is.rightMargin;
                        } else {
                            i4 = (Eq2.getLeft() - is.leftMargin) - this.eAq;
                        }
                        Is(canvas, i4, eq.vDE, eq.bTR);
                    }
                    if (i6 == eq.Da - 1 && (this.nO & 4) > 0) {
                        if (z) {
                            i3 = (Eq2.getLeft() - is.leftMargin) - this.eAq;
                        } else {
                            i3 = Eq2.getRight() + is.rightMargin;
                        }
                        Is(canvas, i3, eq.vDE, eq.bTR);
                    }
                }
            }
            if (EM(i5)) {
                if (z2) {
                    i2 = eq.EM;
                } else {
                    i2 = eq.vDE - this.PLq;
                }
                vDE(canvas, paddingLeft, i2, max);
            }
            if (rJU(i5) && (this.VH & 4) > 0) {
                if (z2) {
                    i = eq.vDE - this.PLq;
                } else {
                    i = eq.EM;
                }
                vDE(canvas, paddingLeft, i, max);
            }
        }
    }

    private void Is(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.Da;
        if (drawable != null) {
            drawable.setBounds(i, i2, this.eAq + i, i3 + i2);
            this.Da.draw(canvas);
        }
    }

    public int Is(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (Is()) {
            if (EM(i, i2)) {
                i4 = this.eAq;
            }
            if ((this.nO & 4) <= 0) {
                return i4;
            }
            i3 = this.eAq;
        } else {
            if (EM(i, i2)) {
                i4 = this.PLq;
            }
            if ((this.VH & 4) <= 0) {
                return i4;
            }
            i3 = this.PLq;
        }
        return i4 + i3;
    }

    public void Is(Eq eq) {
        if (Is()) {
            if ((this.nO & 4) > 0) {
                int i = eq.eV;
                int i2 = this.eAq;
                eq.eV = i + i2;
                eq.rJU += i2;
            }
        } else if ((this.VH & 4) > 0) {
            int i3 = eq.eV;
            int i4 = this.PLq;
            eq.eV = i3 + i4;
            eq.rJU += i4;
        }
    }

    public int Is(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    public void Is(View view, int i, int i2, Eq eq) {
        if (!EM(i, i2)) {
            return;
        }
        if (Is()) {
            int i3 = eq.eV;
            int i4 = this.eAq;
            eq.eV = i3 + i4;
            eq.rJU += i4;
            return;
        }
        int i5 = eq.eV;
        int i6 = this.PLq;
        eq.eV = i5 + i6;
        eq.rJU += i6;
    }

    public void Is(Eq eq) {
        this.uQ = eq;
    }
}
