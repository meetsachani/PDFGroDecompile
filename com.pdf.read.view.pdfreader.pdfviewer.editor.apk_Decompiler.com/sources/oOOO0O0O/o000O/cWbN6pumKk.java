package oOOO0O0O.o000O;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.ConstraintLayout;
import oOOO0O0O.o000O0o0.C1408OooO0Oo;
import oOOO0O0O.o000O0o0.C1409OooO0o0;
import oOOO0O0O.o000O0o0.DxDJysLV5r;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;
import oOOO0O0O.o000O0oO.Wja3o2vx62;
import oOOO0O0O.o000O0oO.eyd3OXAZgV;

public final class cWbN6pumKk implements eyd3OXAZgV {
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public final ConstraintLayout HISPj7KHQ7;
    public int R7N8DF4OVS;
    public final /* synthetic */ ConstraintLayout SJowARcXwM;
    public int Wja3o2vx62;
    public int cWbN6pumKk;
    public int eyd3OXAZgV;

    public cWbN6pumKk(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.SJowARcXwM = constraintLayout;
        this.HISPj7KHQ7 = constraintLayout2;
    }

    public static boolean HISPj7KHQ7(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        return View.MeasureSpec.getMode(i2) == 1073741824 && (mode == Integer.MIN_VALUE || mode == 0) && i3 == View.MeasureSpec.getSize(i2);
    }

    public final void Wja3o2vx62(R7N8DF4OVS r7n8df4ovs, Wja3o2vx62 wja3o2vx62) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int childMeasureSpec;
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        if (r7n8df4ovs2 != null) {
            if (r7n8df4ovs.OooOOO() == 8 && !r7n8df4ovs.OooOoOO()) {
                wja3o2vx622.BsUTWEAMAI = 0;
                wja3o2vx622.R7N8DF4OVS = 0;
                wja3o2vx622.cWbN6pumKk = 0;
            } else if (r7n8df4ovs2.OooOo != null) {
                int i9 = ConstraintLayout.o0000Oo;
                ConstraintLayout constraintLayout = this.SJowARcXwM;
                constraintLayout.getClass();
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = wja3o2vx622.HISPj7KHQ7;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = wja3o2vx622.Wja3o2vx62;
                int i10 = wja3o2vx622.eyd3OXAZgV;
                int i11 = wja3o2vx622.DxDJysLV5r;
                int i12 = this.Wja3o2vx62 + this.eyd3OXAZgV;
                int i13 = this.DxDJysLV5r;
                View view = (View) r7n8df4ovs.OooO00o();
                int[] iArr = DxDJysLV5r.HISPj7KHQ7;
                int i14 = iArr[constraintWidget$DimensionBehaviour.ordinal()];
                DxDJysLV5r dxDJysLV5r = r7n8df4ovs2.OooOOOO;
                DxDJysLV5r dxDJysLV5r2 = r7n8df4ovs2.OooOOO0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour;
                if (i14 != 1) {
                    if (i14 == 2) {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.R7N8DF4OVS, i13, -2);
                    } else if (i14 == 3) {
                        int i15 = this.R7N8DF4OVS;
                        int i16 = dxDJysLV5r2 != null ? dxDJysLV5r2.DxDJysLV5r : 0;
                        if (dxDJysLV5r != null) {
                            i16 += dxDJysLV5r.DxDJysLV5r;
                        }
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(i15, i13 + i16, -1);
                    } else if (i14 != 4) {
                        i = 0;
                    } else {
                        i = ViewGroup.getChildMeasureSpec(this.R7N8DF4OVS, i13, -2);
                        boolean z = r7n8df4ovs2.OooO00o == 1;
                        int i17 = wja3o2vx622.OooO00o;
                        if (i17 == 1 || i17 == 2) {
                            boolean z2 = view.getMeasuredHeight() == r7n8df4ovs.OooO0Oo();
                            if (wja3o2vx622.OooO00o == 2 || !z || ((z && z2) || r7n8df4ovs.OooOooo())) {
                                childMeasureSpec = View.MeasureSpec.makeMeasureSpec(r7n8df4ovs.OooOOOO(), 1073741824);
                            }
                        }
                    }
                    i = childMeasureSpec;
                } else {
                    i = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                }
                int i18 = iArr[constraintWidget$DimensionBehaviour2.ordinal()];
                if (i18 == 1) {
                    i2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                } else if (i18 == 2) {
                    i2 = ViewGroup.getChildMeasureSpec(this.cWbN6pumKk, i12, -2);
                } else if (i18 == 3) {
                    int i19 = this.cWbN6pumKk;
                    int i20 = dxDJysLV5r2 != null ? r7n8df4ovs2.OooOOO.DxDJysLV5r : 0;
                    if (dxDJysLV5r != null) {
                        i20 += r7n8df4ovs2.OooOOOo.DxDJysLV5r;
                    }
                    i2 = ViewGroup.getChildMeasureSpec(i19, i12 + i20, -1);
                } else if (i18 != 4) {
                    i2 = 0;
                } else {
                    i2 = ViewGroup.getChildMeasureSpec(this.cWbN6pumKk, i12, -2);
                    boolean z3 = r7n8df4ovs2.OooO0O0 == 1;
                    int i21 = wja3o2vx622.OooO00o;
                    if (i21 == 1 || i21 == 2) {
                        boolean z4 = view.getMeasuredWidth() == r7n8df4ovs.OooOOOO();
                        if (wja3o2vx622.OooO00o == 2 || !z3 || ((z3 && z4) || r7n8df4ovs.Oooo000())) {
                            i2 = View.MeasureSpec.makeMeasureSpec(r7n8df4ovs.OooO0Oo(), 1073741824);
                        }
                    }
                }
                oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk = (oOOO0O0O.o000O0o0.cWbN6pumKk) r7n8df4ovs2.OooOo;
                if (cwbn6pumkk == null || !C1408OooO0Oo.Wja3o2vx62(constraintLayout.mOptimizationLevel, 256) || view.getMeasuredWidth() != r7n8df4ovs.OooOOOO() || view.getMeasuredWidth() >= cwbn6pumkk.OooOOOO() || view.getMeasuredHeight() != r7n8df4ovs.OooO0Oo() || view.getMeasuredHeight() >= cwbn6pumkk.OooO0Oo() || view.getBaseline() != r7n8df4ovs2.OooOooo || r7n8df4ovs.OooOooO() || !HISPj7KHQ7(r7n8df4ovs.OooO0o0(), i, r7n8df4ovs.OooOOOO()) || !HISPj7KHQ7(r7n8df4ovs.OooO0o(), i2, r7n8df4ovs.OooO0Oo())) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour3;
                    boolean z5 = constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour4;
                    boolean z6 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    boolean z7 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour6 || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED;
                    boolean z8 = constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6 || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED;
                    boolean z9 = z5 && r7n8df4ovs2.OooOoOO > 0.0f;
                    boolean z10 = z6 && r7n8df4ovs2.OooOoOO > 0.0f;
                    if (view != null) {
                        R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) view.getLayoutParams();
                        int i22 = wja3o2vx622.OooO00o;
                        if (i22 == 1 || i22 == 2 || !z5 || r7n8df4ovs2.OooO00o != 0 || !z6 || r7n8df4ovs2.OooO0O0 != 0) {
                            if (!(view instanceof OooOOO0) || !(r7n8df4ovs2 instanceof C1409OooO0o0)) {
                                view.measure(i, i2);
                            } else {
                                ((OooOOO0) view).OooO0OO((C1409OooO0o0) r7n8df4ovs2, i, i2);
                            }
                            r7n8df4ovs2.OoooOoo(i, i2);
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            i5 = view.getBaseline();
                            int i23 = r7n8df4ovs2.OooO0Oo;
                            i4 = i23 > 0 ? Math.max(i23, measuredWidth) : measuredWidth;
                            int i24 = r7n8df4ovs2.OooO0o0;
                            if (i24 > 0) {
                                i4 = Math.min(i24, i4);
                            }
                            int i25 = r7n8df4ovs2.OooO0oO;
                            if (i25 > 0) {
                                i3 = Math.max(i25, measuredHeight);
                                i7 = i2;
                            } else {
                                i7 = i2;
                                i3 = measuredHeight;
                            }
                            int i26 = r7n8df4ovs2.OooO0oo;
                            if (i26 > 0) {
                                i3 = Math.min(i26, i3);
                            }
                            if (!C1408OooO0Oo.Wja3o2vx62(constraintLayout.mOptimizationLevel, 1)) {
                                if (z9 && z7) {
                                    i4 = (int) ((((float) i3) * r7n8df4ovs2.OooOoOO) + 0.5f);
                                } else if (z10 && z8) {
                                    i3 = (int) ((((float) i4) / r7n8df4ovs2.OooOoOO) + 0.5f);
                                }
                            }
                            if (!(measuredWidth == i4 && measuredHeight == i3)) {
                                if (measuredWidth != i4) {
                                    i8 = 1073741824;
                                    i = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                                } else {
                                    i8 = 1073741824;
                                }
                                int makeMeasureSpec = measuredHeight != i3 ? View.MeasureSpec.makeMeasureSpec(i3, i8) : i7;
                                view.measure(i, makeMeasureSpec);
                                r7n8df4ovs2.OoooOoo(i, makeMeasureSpec);
                                i4 = view.getMeasuredWidth();
                                i3 = view.getMeasuredHeight();
                                i5 = view.getBaseline();
                            }
                            i6 = -1;
                        } else {
                            i6 = -1;
                            i5 = 0;
                            i4 = 0;
                            i3 = 0;
                        }
                        boolean z11 = i5 != i6;
                        wja3o2vx622.OyIbF7L6XB = (i4 == wja3o2vx622.eyd3OXAZgV && i3 == wja3o2vx622.DxDJysLV5r) ? false : true;
                        if (r7n8df4ovs3.OoooO) {
                            z11 = true;
                        }
                        if (!(!z11 || i5 == -1 || r7n8df4ovs2.OooOooo == i5)) {
                            wja3o2vx622.OyIbF7L6XB = true;
                        }
                        wja3o2vx622.BsUTWEAMAI = i4;
                        wja3o2vx622.R7N8DF4OVS = i3;
                        wja3o2vx622.SJowARcXwM = z11;
                        wja3o2vx622.cWbN6pumKk = i5;
                        return;
                    }
                    return;
                }
                wja3o2vx622.BsUTWEAMAI = r7n8df4ovs.OooOOOO();
                wja3o2vx622.R7N8DF4OVS = r7n8df4ovs.OooO0Oo();
                wja3o2vx622.cWbN6pumKk = r7n8df4ovs2.OooOooo;
            }
        }
    }
}
