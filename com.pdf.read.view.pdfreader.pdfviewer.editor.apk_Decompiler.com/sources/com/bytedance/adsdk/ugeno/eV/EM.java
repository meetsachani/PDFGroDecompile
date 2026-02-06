package com.bytedance.adsdk.ugeno.eV;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.bytedance.adsdk.ugeno.bTR.eV;
import com.bytedance.adsdk.ugeno.bTR.rJU;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

class EM {
    static final /* synthetic */ boolean Eq = true;
    private final Is EM;
    int[] Is;
    private boolean[] eV;
    private long[] rJU;
    long[] vDE;

    public static class Is {
        List<Eq> Is;
        int vDE;

        public void Is() {
            this.Is = null;
            this.vDE = 0;
        }
    }

    public static class vDE implements Comparable<vDE> {
        int Is;
        int vDE;

        private vDE() {
        }

        /* renamed from: Is */
        public int compareTo(vDE vde) {
            int i = this.vDE;
            int i2 = vde.vDE;
            return i != i2 ? i - i2 : this.Is - vde.Is;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Order{order=");
            sb.append(this.vDE);
            sb.append(", index=");
            return C2371HISPj7KHQ7.OooO0Oo(sb, this.Is, '}');
        }
    }

    public EM(Is is) {
        this.EM = is;
    }

    private int EM(boolean z) {
        if (z) {
            return this.EM.getPaddingBottom();
        }
        return this.EM.getPaddingEnd();
    }

    private int Eq(boolean z) {
        if (z) {
            return this.EM.getPaddingTop();
        }
        return this.EM.getPaddingStart();
    }

    private int eV(vDE vde, boolean z) {
        return z ? vde.Bm() : vde.vZ();
    }

    private int rJU(vDE vde, boolean z) {
        return z ? vde.YWK() : vde.sWS();
    }

    public int Is(long j) {
        return (int) j;
    }

    public int vDE(long j) {
        return (int) (j >> 32);
    }

    public int[] Is(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.EM.getFlexItemCount();
        List<vDE> vDE2 = vDE(flexItemCount);
        vDE vde = new vDE();
        if (view == null || !(layoutParams instanceof vDE)) {
            vde.vDE = 1;
        } else {
            vde.vDE = ((vDE) layoutParams).Eq();
        }
        if (i == -1 || i == flexItemCount) {
            vde.Is = flexItemCount;
        } else if (i < this.EM.getFlexItemCount()) {
            vde.Is = i;
            while (i < flexItemCount) {
                vDE2.get(i).Is++;
                i++;
            }
        } else {
            vde.Is = flexItemCount;
        }
        vDE2.add(vde);
        return Is(flexItemCount + 1, vDE2, sparseIntArray);
    }

    public long vDE(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    private int EM(vDE vde, boolean z) {
        if (z) {
            return vde.sWS();
        }
        return vde.YWK();
    }

    private int Eq(vDE vde, boolean z) {
        if (z) {
            return vde.vZ();
        }
        return vde.Bm();
    }

    private List<vDE> vDE(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            vDE vde = new vDE();
            vde.vDE = ((vDE) this.EM.Is(i2).getLayoutParams()).Eq();
            vde.Is = i2;
            arrayList.add(vde);
        }
        return arrayList;
    }

    private void Eq(int i) {
        boolean[] zArr = this.eV;
        if (zArr == null) {
            this.eV = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.eV = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean vDE(SparseIntArray sparseIntArray) {
        int flexItemCount = this.EM.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View Is2 = this.EM.Is(i);
            if (Is2 != null && ((vDE) Is2.getLayoutParams()).Eq() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    public void vDE(Is is, int i, int i2) {
        Is(is, i2, i, Integer.MAX_VALUE, 0, -1, (List<Eq>) null);
    }

    private int vDE(boolean z) {
        if (z) {
            return this.EM.getPaddingEnd();
        }
        return this.EM.getPaddingBottom();
    }

    public int[] Is(SparseIntArray sparseIntArray) {
        int flexItemCount = this.EM.getFlexItemCount();
        return Is(flexItemCount, vDE(flexItemCount), sparseIntArray);
    }

    private int vDE(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] Is(int i, List<vDE> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (vDE next : list) {
            int i3 = next.Is;
            iArr[i2] = i3;
            sparseIntArray.append(i3, next.vDE);
            i2++;
        }
        return iArr;
    }

    private int vDE(vDE vde, boolean z) {
        if (z) {
            return vde.vDE();
        }
        return vde.Is();
    }

    private void vDE(int i, int i2, Eq eq, int i3, int i4, boolean z) {
        float f;
        int i5;
        float f2;
        int i6;
        int i7;
        Eq eq2 = eq;
        int i8 = i3;
        int i9 = eq2.eV;
        float f3 = eq2.PLq;
        float f4 = 0.0f;
        if (f3 > 0.0f && i8 <= i9) {
            float f5 = ((float) (i9 - i8)) / f3;
            eq2.eV = i4 + eq2.rJU;
            if (!z) {
                eq2.bTR = Integer.MIN_VALUE;
            }
            int i10 = 0;
            boolean z2 = false;
            int i11 = 0;
            float f6 = 0.0f;
            while (i10 < eq2.Da) {
                int i12 = eq2.sWS + i10;
                View vDE2 = this.EM.vDE(i12);
                if (vDE2 == null || vDE2.getVisibility() == 8) {
                    int i13 = i2;
                    i5 = i10;
                    f = f4;
                    f2 = f5;
                    int i14 = i;
                    i6 = i9;
                } else {
                    vDE vde = (vDE) vDE2.getLayoutParams();
                    int flexDirection = this.EM.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i6 = i9;
                        i5 = i10;
                        int i15 = i;
                        int measuredWidth = vDE2.getMeasuredWidth();
                        long[] jArr = this.rJU;
                        if (jArr != null) {
                            measuredWidth = Is(jArr[i12]);
                        }
                        int measuredHeight = vDE2.getMeasuredHeight();
                        long[] jArr2 = this.rJU;
                        if (jArr2 != null) {
                            measuredHeight = vDE(jArr2[i12]);
                        }
                        if (!this.eV[i12]) {
                            f = 0.0f;
                            if (vde.eV() > 0.0f) {
                                float eV2 = ((float) measuredWidth) - (vde.eV() * f5);
                                if (i5 == eq2.Da - 1) {
                                    eV2 += f6;
                                    f6 = 0.0f;
                                }
                                int round = Math.round(eV2);
                                if (round < vde.bTR()) {
                                    round = vde.bTR();
                                    z2 = true;
                                    this.eV[i12] = true;
                                    eq2.PLq -= vde.eV();
                                    f2 = f5;
                                } else {
                                    float f7 = (eV2 - ((float) round)) + f6;
                                    f2 = f5;
                                    double d = (double) f7;
                                    if (d > 1.0d) {
                                        round++;
                                        f7 -= 1.0f;
                                    } else if (d < -1.0d) {
                                        round--;
                                        f7 += 1.0f;
                                    }
                                    f6 = f7;
                                }
                                int vDE3 = vDE(i2, vde, eq2.vZ);
                                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                                vDE2.measure(makeMeasureSpec, vDE3);
                                int measuredWidth2 = vDE2.getMeasuredWidth();
                                int measuredHeight2 = vDE2.getMeasuredHeight();
                                Is(i12, makeMeasureSpec, vDE3, vDE2);
                                measuredWidth = measuredWidth2;
                                measuredHeight = measuredHeight2;
                            } else {
                                int i16 = i2;
                                f2 = f5;
                            }
                        } else {
                            int i17 = i2;
                            f2 = f5;
                            f = 0.0f;
                        }
                        int max = Math.max(i11, vde.YWK() + vde.Bm() + measuredHeight + this.EM.Is(vDE2));
                        eq2.eV = vde.sWS() + vde.vZ() + measuredWidth + eq2.eV;
                        i7 = max;
                    } else {
                        int measuredHeight3 = vDE2.getMeasuredHeight();
                        long[] jArr3 = this.rJU;
                        if (jArr3 != null) {
                            measuredHeight3 = vDE(jArr3[i12]);
                        }
                        int measuredWidth3 = vDE2.getMeasuredWidth();
                        long[] jArr4 = this.rJU;
                        if (jArr4 != null) {
                            measuredWidth3 = Is(jArr4[i12]);
                        }
                        if (this.eV[i12] || vde.eV() <= f4) {
                            i6 = i9;
                            i5 = i10;
                            int i18 = i;
                        } else {
                            float eV3 = ((float) measuredHeight3) - (vde.eV() * f5);
                            if (i10 == eq2.Da - 1) {
                                eV3 += f6;
                                f6 = f4;
                            }
                            int round2 = Math.round(eV3);
                            if (round2 < vde.Da()) {
                                round2 = vde.Da();
                                this.eV[i12] = true;
                                eq2.PLq -= vde.eV();
                                i6 = i9;
                                i5 = i10;
                                z2 = true;
                            } else {
                                float f8 = (eV3 - ((float) round2)) + f6;
                                i6 = i9;
                                i5 = i10;
                                double d2 = (double) f8;
                                if (d2 > 1.0d) {
                                    round2++;
                                    f8 -= 1.0f;
                                } else if (d2 < -1.0d) {
                                    round2--;
                                    f8 += 1.0f;
                                }
                                f6 = f8;
                            }
                            int Is2 = Is(i, vde, eq2.vZ);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            vDE2.measure(Is2, makeMeasureSpec2);
                            measuredWidth3 = vDE2.getMeasuredWidth();
                            int measuredHeight4 = vDE2.getMeasuredHeight();
                            Is(i12, Is2, makeMeasureSpec2, vDE2);
                            measuredHeight3 = measuredHeight4;
                        }
                        i7 = Math.max(i11, vde.sWS() + vde.vZ() + measuredWidth3 + this.EM.Is(vDE2));
                        eq2.eV = vde.YWK() + vde.Bm() + measuredHeight3 + eq2.eV;
                        int i19 = i2;
                        f2 = f5;
                        f = 0.0f;
                    }
                    eq2.bTR = Math.max(eq2.bTR, i7);
                    i11 = i7;
                }
                int i20 = i3;
                i10 = i5 + 1;
                i9 = i6;
                f5 = f2;
                f4 = f;
            }
            int i21 = i;
            int i22 = i2;
            int i23 = i9;
            if (z2 && i23 != eq2.eV) {
                vDE(i, i2, eq, i3, i4, true);
            }
        }
    }

    public void Is(Is is, int i, int i2) {
        Is(is, i, i2, Integer.MAX_VALUE, 0, -1, (List<Eq>) null);
    }

    public void Is(Is is, int i, int i2, int i3, int i4, int i5, List<Eq> list) {
        int i6;
        int i7;
        Is is2;
        int i8;
        int i9;
        List<Eq> list2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        View view;
        boolean z;
        int i18;
        Is is3 = is;
        int i19 = i;
        int i20 = i2;
        int i21 = i5;
        boolean Is2 = this.EM.Is();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        is3.Is = arrayList;
        boolean z2 = i21 == -1;
        int Is3 = Is(Is2);
        int vDE2 = vDE(Is2);
        int Eq2 = Eq(Is2);
        int EM2 = EM(Is2);
        Eq eq = new Eq();
        int i22 = i4;
        eq.sWS = i22;
        int i23 = vDE2 + Is3;
        eq.eV = i23;
        int flexItemCount = this.EM.getFlexItemCount();
        boolean z3 = z2;
        int i24 = Integer.MIN_VALUE;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            if (i6 >= flexItemCount) {
                i7 = i26;
                is2 = is;
                break;
            }
            View vDE3 = this.EM.vDE(i6);
            if (vDE3 != null) {
                if (vDE3.getVisibility() != 8) {
                    if (vDE3 instanceof CompoundButton) {
                        Is((CompoundButton) vDE3);
                    }
                    vDE vde = (vDE) vDE3.getLayoutParams();
                    int i28 = flexItemCount;
                    if (vde.rJU() == 4) {
                        eq.Bm.add(Integer.valueOf(i6));
                    }
                    int Is4 = Is(vde, Is2);
                    if (vde.eAq() != -1.0f && mode == 1073741824) {
                        Is4 = Math.round(vde.eAq() * ((float) size));
                    }
                    if (Is2) {
                        int Is5 = this.EM.Is(i19, i23 + Eq(vde, true) + EM(vde, true), Is4);
                        i9 = size;
                        i8 = mode;
                        int vDE4 = this.EM.vDE(i20, Eq2 + EM2 + eV(vde, true) + rJU(vde, true) + i25, vDE(vde, true));
                        vDE3.measure(Is5, vDE4);
                        Is(i6, Is5, vDE4, vDE3);
                        i14 = Is5;
                    } else {
                        i9 = size;
                        i8 = mode;
                        int Is6 = this.EM.Is(i20, Eq2 + EM2 + eV(vde, false) + rJU(vde, false) + i25, vDE(vde, false));
                        int vDE5 = this.EM.vDE(i19, Eq(vde, false) + i23 + EM(vde, false), Is4);
                        vDE3.measure(Is6, vDE5);
                        Is(i6, Is6, vDE5, vDE3);
                        i14 = vDE5;
                    }
                    Is(vDE3, i6);
                    i26 = View.combineMeasuredStates(i26, vDE3.getMeasuredState());
                    int i29 = i25;
                    int i30 = i28;
                    Eq eq2 = eq;
                    int i31 = i23;
                    int i32 = i6;
                    View view2 = vDE3;
                    list2 = arrayList;
                    int i33 = i14;
                    if (Is(vDE3, i8, i9, eq.eV, EM(vde, Is2) + Is(vDE3, Is2) + Eq(vde, Is2), vde, i32, i27, arrayList.size())) {
                        i6 = i32;
                        if (eq2.vDE() > 0) {
                            Eq eq3 = eq2;
                            Is(list2, eq3, i6 > 0 ? i6 - 1 : 0, i29);
                            i25 = eq3.bTR + i29;
                        } else {
                            i25 = i29;
                        }
                        if (!Is2) {
                            i12 = i2;
                            view = view2;
                            i16 = -1;
                            int i34 = i33;
                            if (vde.Is() == -1) {
                                Is is4 = this.EM;
                                view.measure(is4.Is(i12, vde.sWS() + vde.vZ() + is4.getPaddingLeft() + this.EM.getPaddingRight() + i25, vde.Is()), i34);
                                Is(view, i6);
                            }
                        } else if (vde.vDE() == -1) {
                            Is is5 = this.EM;
                            i12 = i2;
                            i16 = -1;
                            view = view2;
                            view.measure(i33, is5.vDE(i12, vde.YWK() + vde.Bm() + is5.getPaddingTop() + this.EM.getPaddingBottom() + i25, vde.vDE()));
                            Is(view, i6);
                        } else {
                            i12 = i2;
                            view = view2;
                            i16 = -1;
                        }
                        eq = new Eq();
                        z = true;
                        eq.Da = 1;
                        i11 = i31;
                        eq.eV = i11;
                        eq.sWS = i6;
                        i15 = Integer.MIN_VALUE;
                        i17 = 0;
                    } else {
                        i12 = i2;
                        i6 = i32;
                        view = view2;
                        i16 = -1;
                        eq = eq2;
                        i11 = i31;
                        z = true;
                        eq.Da++;
                        i17 = i27 + 1;
                        i25 = i29;
                        i15 = i24;
                    }
                    eq.uQ |= vde.EM() != 0.0f ? z : false;
                    eq.ID |= vde.eV() != 0.0f ? z : false;
                    int[] iArr = this.Is;
                    if (iArr != null) {
                        iArr[i6] = list2.size();
                    }
                    eq.eV = Is(view, Is2) + Eq(vde, Is2) + EM(vde, Is2) + eq.eV;
                    eq.nO = vde.EM() + eq.nO;
                    eq.PLq = vde.eV() + eq.PLq;
                    this.EM.Is(view, i6, i17, eq);
                    int max = Math.max(i15, vDE(view, Is2) + eV(vde, Is2) + rJU(vde, Is2) + this.EM.Is(view));
                    eq.bTR = Math.max(eq.bTR, max);
                    if (Is2) {
                        if (this.EM.getFlexWrap() != 2) {
                            eq.eAq = Math.max(eq.eAq, vde.Bm() + view.getBaseline());
                        } else {
                            eq.eAq = Math.max(eq.eAq, vde.YWK() + (view.getMeasuredHeight() - view.getBaseline()));
                        }
                    }
                    i13 = i28;
                    if (Is(i6, i13, eq)) {
                        Is(list2, eq, i6, i25);
                        i25 += eq.bTR;
                    }
                    i10 = i5;
                    if (i10 == i16 || list2.size() <= 0 || ((Eq) C3038OoooO.OooO00o(z ? 1 : 0, list2)).YWK < i10 || i6 < i10 || z3) {
                        i18 = i3;
                    } else {
                        i25 = -eq.Is();
                        i18 = i3;
                        z3 = z;
                    }
                    if (i25 > i18 && z3) {
                        is2 = is;
                        i7 = i26;
                        break;
                    }
                    i27 = i17;
                    i24 = max;
                    i22 = i6 + 1;
                    i19 = i;
                    flexItemCount = i13;
                    i20 = i12;
                    i23 = i11;
                    arrayList = list2;
                    size = i9;
                    mode = i8;
                    i21 = i10;
                    Is is6 = is;
                } else {
                    eq.VH++;
                    eq.Da++;
                    if (Is(i6, flexItemCount, eq)) {
                        Is(arrayList, eq, i6, i25);
                    }
                }
            } else if (Is(i6, flexItemCount, eq)) {
                Is(arrayList, eq, i6, i25);
            }
            int i35 = i3;
            i9 = size;
            i8 = mode;
            i12 = i20;
            i10 = i21;
            i11 = i23;
            list2 = arrayList;
            i13 = flexItemCount;
            i22 = i6 + 1;
            i19 = i;
            flexItemCount = i13;
            i20 = i12;
            i23 = i11;
            arrayList = list2;
            size = i9;
            mode = i8;
            i21 = i10;
            Is is62 = is;
        }
        is2.vDE = i7;
    }

    private int vDE(int i, vDE vde, int i2) {
        Is is = this.EM;
        int vDE2 = is.vDE(i, vde.YWK() + vde.Bm() + is.getPaddingTop() + this.EM.getPaddingBottom() + i2, vde.vDE());
        int size = View.MeasureSpec.getSize(vDE2);
        if (size > vde.nO()) {
            return View.MeasureSpec.makeMeasureSpec(vde.nO(), View.MeasureSpec.getMode(vDE2));
        }
        return size < vde.Da() ? View.MeasureSpec.makeMeasureSpec(vde.Da(), View.MeasureSpec.getMode(vDE2)) : vDE2;
    }

    public void vDE(int i, int i2, int i3) {
        int i4;
        int i5;
        int flexDirection = this.EM.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            i4 = mode;
            i5 = size;
        } else if (flexDirection == 2 || flexDirection == 3) {
            i4 = View.MeasureSpec.getMode(i);
            i5 = View.MeasureSpec.getSize(i);
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        }
        List<Eq> flexLinesInternal = this.EM.getFlexLinesInternal();
        if (i4 == 1073741824) {
            int sumOfCrossSize = this.EM.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).bTR = i5 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.EM.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i5 - sumOfCrossSize;
                    Eq eq = new Eq();
                    eq.bTR = i7;
                    flexLinesInternal.add(0, eq);
                } else if (alignContent == 2) {
                    this.EM.setFlexLines(Is(flexLinesInternal, i5, sumOfCrossSize));
                } else if (alignContent != 3) {
                    if (alignContent != 4) {
                        if (alignContent == 5 && sumOfCrossSize < i5) {
                            float size2 = ((float) (i5 - sumOfCrossSize)) / ((float) flexLinesInternal.size());
                            int size3 = flexLinesInternal.size();
                            float f = 0.0f;
                            while (i6 < size3) {
                                Eq eq2 = flexLinesInternal.get(i6);
                                float f2 = ((float) eq2.bTR) + size2;
                                if (i6 == flexLinesInternal.size() - 1) {
                                    f2 += f;
                                    f = 0.0f;
                                }
                                int round = Math.round(f2);
                                float f3 = (f2 - ((float) round)) + f;
                                if (f3 > 1.0f) {
                                    round++;
                                    f3 -= 1.0f;
                                } else if (f3 < -1.0f) {
                                    round--;
                                    f3 += 1.0f;
                                }
                                f = f3;
                                eq2.bTR = round;
                                i6++;
                            }
                        }
                    } else if (sumOfCrossSize >= i5) {
                        this.EM.setFlexLines(Is(flexLinesInternal, i5, sumOfCrossSize));
                    } else {
                        int size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        ArrayList arrayList = new ArrayList();
                        Eq eq3 = new Eq();
                        eq3.bTR = size4;
                        for (Eq add : flexLinesInternal) {
                            arrayList.add(eq3);
                            arrayList.add(add);
                            arrayList.add(eq3);
                        }
                        this.EM.setFlexLines(arrayList);
                    }
                } else if (sumOfCrossSize < i5) {
                    float size5 = ((float) (i5 - sumOfCrossSize)) / ((float) (flexLinesInternal.size() - 1));
                    ArrayList arrayList2 = new ArrayList();
                    int size6 = flexLinesInternal.size();
                    float f4 = 0.0f;
                    while (i6 < size6) {
                        arrayList2.add(flexLinesInternal.get(i6));
                        if (i6 != flexLinesInternal.size() - 1) {
                            Eq eq4 = new Eq();
                            if (i6 == flexLinesInternal.size() - 2) {
                                eq4.bTR = Math.round(f4 + size5);
                                f4 = 0.0f;
                            } else {
                                eq4.bTR = Math.round(size5);
                            }
                            int i8 = eq4.bTR;
                            float f5 = (size5 - ((float) i8)) + f4;
                            if (f5 > 1.0f) {
                                eq4.bTR = i8 + 1;
                                f5 -= 1.0f;
                            } else if (f5 < -1.0f) {
                                eq4.bTR = i8 - 1;
                                f5 += 1.0f;
                            }
                            f4 = f5;
                            arrayList2.add(eq4);
                        }
                        i6++;
                    }
                    this.EM.setFlexLines(arrayList2);
                }
            }
        }
    }

    private void Is(CompoundButton compoundButton) {
        int i;
        vDE vde = (vDE) compoundButton.getLayoutParams();
        int bTR = vde.bTR();
        int Da = vde.Da();
        Drawable Is2 = eV.Is(compoundButton);
        int i2 = 0;
        if (Is2 == null) {
            i = 0;
        } else {
            i = Is2.getMinimumWidth();
        }
        if (Is2 != null) {
            i2 = Is2.getMinimumHeight();
        }
        if (bTR == -1) {
            bTR = i;
        }
        vde.Is(bTR);
        if (Da == -1) {
            Da = i2;
        }
        vde.vDE(Da);
    }

    private int Is(boolean z) {
        if (z) {
            return this.EM.getPaddingStart();
        }
        return this.EM.getPaddingTop();
    }

    private void vDE(View view, int i, int i2) {
        int i3;
        vDE vde = (vDE) view.getLayoutParams();
        int min = Math.min(Math.max(((i - vde.vZ()) - vde.sWS()) - this.EM.Is(view), vde.bTR()), vde.VH());
        long[] jArr = this.rJU;
        if (jArr != null) {
            i3 = vDE(jArr[i2]);
        } else {
            i3 = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        Is(i2, makeMeasureSpec2, makeMeasureSpec, view);
    }

    private int Is(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private int Is(vDE vde, boolean z) {
        if (z) {
            return vde.Is();
        }
        return vde.vDE();
    }

    private boolean Is(View view, int i, int i2, int i3, int i4, vDE vde, int i5, int i6, int i7) {
        if (this.EM.getFlexWrap() == 0) {
            return false;
        }
        if (vde.PLq()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.EM.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int Is2 = this.EM.Is(view, i5, i6);
        if (Is2 > 0) {
            i4 += Is2;
        }
        if (i2 < i3 + i4) {
            return true;
        }
        return false;
    }

    private boolean Is(int i, int i2, Eq eq) {
        return i == i2 - 1 && eq.vDE() != 0;
    }

    private void Is(List<Eq> list, Eq eq, int i, int i2) {
        eq.vZ = i2;
        this.EM.Is(eq);
        eq.YWK = i;
        list.add(eq);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.eV.vDE r0 = (com.bytedance.adsdk.ugeno.eV.vDE) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.bTR()
            r4 = 1
            if (r1 >= r3) goto L_0x001b
            int r1 = r0.bTR()
        L_0x0019:
            r3 = r4
            goto L_0x0027
        L_0x001b:
            int r3 = r0.VH()
            if (r1 <= r3) goto L_0x0026
            int r1 = r0.VH()
            goto L_0x0019
        L_0x0026:
            r3 = 0
        L_0x0027:
            int r5 = r0.Da()
            if (r2 >= r5) goto L_0x0032
            int r2 = r0.Da()
            goto L_0x003e
        L_0x0032:
            int r5 = r0.nO()
            if (r2 <= r5) goto L_0x003d
            int r2 = r0.nO()
            goto L_0x003e
        L_0x003d:
            r4 = r3
        L_0x003e:
            if (r4 == 0) goto L_0x0050
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.Is((int) r8, (int) r1, (int) r0, (android.view.View) r7)
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.eV.EM.Is(android.view.View, int):void");
    }

    public void Is(int i, int i2) {
        Is(i, i2, 0);
    }

    public void Is(int i, int i2, int i3) {
        int i4;
        int paddingLeft;
        int paddingRight;
        Eq(this.EM.getFlexItemCount());
        if (i3 < this.EM.getFlexItemCount()) {
            int flexDirection = this.EM.getFlexDirection();
            int flexDirection2 = this.EM.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                int mode = View.MeasureSpec.getMode(i);
                int size = View.MeasureSpec.getSize(i);
                int largestMainSize = this.EM.getLargestMainSize();
                if (mode != 1073741824) {
                    size = Math.min(largestMainSize, size);
                }
                paddingLeft = this.EM.getPaddingLeft();
                paddingRight = this.EM.getPaddingRight();
            } else if (flexDirection2 == 2 || flexDirection2 == 3) {
                int mode2 = View.MeasureSpec.getMode(i2);
                i4 = View.MeasureSpec.getSize(i2);
                if (mode2 != 1073741824) {
                    i4 = this.EM.getLargestMainSize();
                }
                paddingLeft = this.EM.getPaddingTop();
                paddingRight = this.EM.getPaddingBottom();
            } else {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int i5 = paddingLeft + paddingRight;
            int[] iArr = this.Is;
            List<Eq> flexLinesInternal = this.EM.getFlexLinesInternal();
            int size2 = flexLinesInternal.size();
            for (int i6 = iArr != null ? iArr[i3] : 0; i6 < size2; i6++) {
                Eq eq = flexLinesInternal.get(i6);
                int i7 = eq.eV;
                if (i7 < i4 && eq.uQ) {
                    Is(i, i2, eq, i4, i5, false);
                } else if (i7 > i4 && eq.ID) {
                    vDE(i, i2, eq, i4, i5, false);
                }
            }
        }
    }

    private void Is(int i, int i2, Eq eq, int i3, int i4, boolean z) {
        int i5;
        float f;
        int i6;
        float f2;
        int i7;
        float f3;
        double d;
        double d2;
        Eq eq2 = eq;
        int i8 = i3;
        float f4 = eq2.nO;
        float f5 = 0.0f;
        if (f4 > 0.0f && i8 >= (i5 = eq2.eV)) {
            float f6 = ((float) (i8 - i5)) / f4;
            eq2.eV = i4 + eq2.rJU;
            if (!z) {
                eq2.bTR = Integer.MIN_VALUE;
            }
            int i9 = 0;
            boolean z2 = false;
            int i10 = 0;
            float f7 = 0.0f;
            while (i9 < eq2.Da) {
                int i11 = eq2.sWS + i9;
                View vDE2 = this.EM.vDE(i11);
                if (vDE2 == null || vDE2.getVisibility() == 8) {
                    f = f5;
                    i6 = i5;
                    f2 = f6;
                    int i12 = i;
                    int i13 = i2;
                } else {
                    vDE vde = (vDE) vDE2.getLayoutParams();
                    int flexDirection = this.EM.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i6 = i5;
                        int i14 = i;
                        int measuredWidth = vDE2.getMeasuredWidth();
                        long[] jArr = this.rJU;
                        if (jArr != null) {
                            measuredWidth = Is(jArr[i11]);
                        }
                        int measuredHeight = vDE2.getMeasuredHeight();
                        long[] jArr2 = this.rJU;
                        if (jArr2 != null) {
                            measuredHeight = vDE(jArr2[i11]);
                        }
                        if (!this.eV[i11]) {
                            f = 0.0f;
                            if (vde.EM() > 0.0f) {
                                float EM2 = (vde.EM() * f6) + ((float) measuredWidth);
                                if (i9 == eq2.Da - 1) {
                                    EM2 += f7;
                                    f7 = 0.0f;
                                }
                                int round = Math.round(EM2);
                                if (round > vde.VH()) {
                                    round = vde.VH();
                                    this.eV[i11] = true;
                                    eq2.nO -= vde.EM();
                                    f2 = f6;
                                    z2 = true;
                                } else {
                                    float f8 = (EM2 - ((float) round)) + f7;
                                    f2 = f6;
                                    double d3 = (double) f8;
                                    if (d3 > 1.0d) {
                                        round++;
                                        d = d3 - 1.0d;
                                    } else if (d3 < -1.0d) {
                                        round--;
                                        d = d3 + 1.0d;
                                    } else {
                                        f7 = f8;
                                    }
                                    f7 = (float) d;
                                }
                                int vDE3 = vDE(i2, vde, eq2.vZ);
                                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                                vDE2.measure(makeMeasureSpec, vDE3);
                                int measuredWidth2 = vDE2.getMeasuredWidth();
                                int measuredHeight2 = vDE2.getMeasuredHeight();
                                Is(i11, makeMeasureSpec, vDE3, vDE2);
                                measuredWidth = measuredWidth2;
                                measuredHeight = measuredHeight2;
                                int max = Math.max(i10, vde.YWK() + vde.Bm() + measuredHeight + this.EM.Is(vDE2));
                                eq2.eV = vde.sWS() + vde.vZ() + measuredWidth + eq2.eV;
                                i7 = max;
                            } else {
                                f3 = f6;
                            }
                        } else {
                            f3 = f6;
                            f = 0.0f;
                        }
                        int i15 = i2;
                        int max2 = Math.max(i10, vde.YWK() + vde.Bm() + measuredHeight + this.EM.Is(vDE2));
                        eq2.eV = vde.sWS() + vde.vZ() + measuredWidth + eq2.eV;
                        i7 = max2;
                    } else {
                        int measuredHeight3 = vDE2.getMeasuredHeight();
                        long[] jArr3 = this.rJU;
                        if (jArr3 != null) {
                            measuredHeight3 = vDE(jArr3[i11]);
                        }
                        int measuredWidth3 = vDE2.getMeasuredWidth();
                        long[] jArr4 = this.rJU;
                        if (jArr4 != null) {
                            measuredWidth3 = Is(jArr4[i11]);
                        }
                        if (this.eV[i11] || vde.EM() <= f5) {
                            i6 = i5;
                            int i16 = i;
                        } else {
                            float EM3 = (vde.EM() * f6) + ((float) measuredHeight3);
                            if (i9 == eq2.Da - 1) {
                                EM3 += f7;
                                f7 = f5;
                            }
                            int round2 = Math.round(EM3);
                            if (round2 > vde.nO()) {
                                round2 = vde.nO();
                                this.eV[i11] = true;
                                eq2.nO -= vde.EM();
                                i6 = i5;
                                z2 = true;
                            } else {
                                float f9 = (EM3 - ((float) round2)) + f7;
                                i6 = i5;
                                double d4 = (double) f9;
                                if (d4 > 1.0d) {
                                    round2++;
                                    d2 = d4 - 1.0d;
                                } else if (d4 < -1.0d) {
                                    round2--;
                                    d2 = d4 + 1.0d;
                                } else {
                                    f7 = f9;
                                }
                                f7 = (float) d2;
                            }
                            int Is2 = Is(i, vde, eq2.vZ);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            vDE2.measure(Is2, makeMeasureSpec2);
                            measuredWidth3 = vDE2.getMeasuredWidth();
                            int measuredHeight4 = vDE2.getMeasuredHeight();
                            Is(i11, Is2, makeMeasureSpec2, vDE2);
                            measuredHeight3 = measuredHeight4;
                        }
                        i7 = Math.max(i10, vde.sWS() + vde.vZ() + measuredWidth3 + this.EM.Is(vDE2));
                        eq2.eV = vde.YWK() + vde.Bm() + measuredHeight3 + eq2.eV;
                        f2 = f6;
                        f = 0.0f;
                        int i17 = i2;
                    }
                    eq2.bTR = Math.max(eq2.bTR, i7);
                    i10 = i7;
                }
                i9++;
                int i18 = i3;
                f6 = f2;
                i5 = i6;
                f5 = f;
            }
            int i19 = i2;
            int i20 = i5;
            int i21 = i;
            if (z2 && i20 != eq2.eV) {
                Is(i, i2, eq, i3, i4, true);
            }
        }
    }

    private int Is(int i, vDE vde, int i2) {
        Is is = this.EM;
        int Is2 = is.Is(i, vde.sWS() + vde.vZ() + is.getPaddingLeft() + this.EM.getPaddingRight() + i2, vde.Is());
        int size = View.MeasureSpec.getSize(Is2);
        if (size > vde.VH()) {
            return View.MeasureSpec.makeMeasureSpec(vde.VH(), View.MeasureSpec.getMode(Is2));
        }
        return size < vde.bTR() ? View.MeasureSpec.makeMeasureSpec(vde.bTR(), View.MeasureSpec.getMode(Is2)) : Is2;
    }

    private List<Eq> Is(List<Eq> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        Eq eq = new Eq();
        eq.bTR = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(eq);
            }
            arrayList.add(list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(eq);
            }
        }
        return arrayList;
    }

    public void Is() {
        Is(0);
    }

    public void Is(int i) {
        View vDE2;
        int i2 = i;
        if (i2 < this.EM.getFlexItemCount()) {
            int flexDirection = this.EM.getFlexDirection();
            if (this.EM.getAlignItems() == 4) {
                int[] iArr = this.Is;
                List<Eq> flexLinesInternal = this.EM.getFlexLinesInternal();
                int size = flexLinesInternal.size();
                for (int i3 = iArr != null ? iArr[i2] : 0; i3 < size; i3++) {
                    Eq eq = flexLinesInternal.get(i3);
                    int i4 = eq.Da;
                    for (int i5 = 0; i5 < i4; i5++) {
                        int i6 = eq.sWS + i5;
                        if (!(i5 >= this.EM.getFlexItemCount() || (vDE2 = this.EM.vDE(i6)) == null || vDE2.getVisibility() == 8)) {
                            vDE vde = (vDE) vDE2.getLayoutParams();
                            if (vde.rJU() == -1 || vde.rJU() == 4) {
                                if (flexDirection == 0 || flexDirection == 1) {
                                    Is(vDE2, eq.bTR, i6);
                                } else if (flexDirection == 2 || flexDirection == 3) {
                                    vDE(vDE2, eq.bTR, i6);
                                } else {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                            }
                        }
                    }
                }
                return;
            }
            for (Eq next : this.EM.getFlexLinesInternal()) {
                Iterator<Integer> it2 = next.Bm.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Integer next2 = it2.next();
                        View vDE3 = this.EM.vDE(next2.intValue());
                        if (flexDirection == 0 || flexDirection == 1) {
                            Is(vDE3, next.bTR, next2.intValue());
                        } else if (flexDirection == 2 || flexDirection == 3) {
                            vDE(vDE3, next.bTR, next2.intValue());
                        } else {
                            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                        }
                    }
                }
            }
        }
    }

    private void Is(View view, int i, int i2) {
        int i3;
        vDE vde = (vDE) view.getLayoutParams();
        int min = Math.min(Math.max(((i - vde.Bm()) - vde.YWK()) - this.EM.Is(view), vde.Da()), vde.nO());
        long[] jArr = this.rJU;
        if (jArr != null) {
            i3 = Is(jArr[i2]);
        } else {
            i3 = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        Is(i2, makeMeasureSpec, makeMeasureSpec2, view);
    }

    public void Is(View view, Eq eq, int i, int i2, int i3, int i4) {
        vDE vde = (vDE) view.getLayoutParams();
        int alignItems = this.EM.getAlignItems();
        if (vde.rJU() != -1) {
            alignItems = vde.rJU();
        }
        int i5 = eq.bTR;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    int Bm = ((vde.Bm() + (i5 - view.getMeasuredHeight())) - vde.YWK()) / 2;
                    if (this.EM.getFlexWrap() != 2) {
                        int i6 = i2 + Bm;
                        view.layout(i, i6, i3, view.getMeasuredHeight() + i6);
                        return;
                    }
                    int i7 = i2 - Bm;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else if (alignItems != 3) {
                    if (alignItems != 4) {
                        return;
                    }
                } else if (this.EM.getFlexWrap() != 2) {
                    int max = Math.max(eq.eAq - view.getBaseline(), vde.Bm());
                    view.layout(i, i2 + max, i3, i4 + max);
                    return;
                } else {
                    int max2 = Math.max(view.getBaseline() + (eq.eAq - view.getMeasuredHeight()), vde.YWK());
                    view.layout(i, i2 - max2, i3, i4 - max2);
                    return;
                }
            } else if (this.EM.getFlexWrap() != 2) {
                int i8 = i2 + i5;
                view.layout(i, (i8 - view.getMeasuredHeight()) - vde.YWK(), i3, i8 - vde.YWK());
                return;
            } else {
                view.layout(i, vde.Bm() + view.getMeasuredHeight() + (i2 - i5), i3, vde.Bm() + view.getMeasuredHeight() + (i4 - i5));
                return;
            }
        }
        if (this.EM.getFlexWrap() != 2) {
            view.layout(i, vde.Bm() + i2, i3, vde.Bm() + i4);
        } else {
            view.layout(i, i2 - vde.YWK(), i3, i4 - vde.YWK());
        }
    }

    public void Is(View view, Eq eq, boolean z, int i, int i2, int i3, int i4) {
        vDE vde = (vDE) view.getLayoutParams();
        int alignItems = this.EM.getAlignItems();
        if (vde.rJU() != -1) {
            alignItems = vde.rJU();
        }
        int i5 = eq.bTR;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int Is2 = ((rJU.Is(marginLayoutParams) + (i5 - view.getMeasuredWidth())) - rJU.vDE(marginLayoutParams)) / 2;
                    if (!z) {
                        view.layout(i + Is2, i2, i3 + Is2, i4);
                        return;
                    } else {
                        view.layout(i - Is2, i2, i3 - Is2, i4);
                        return;
                    }
                } else if (!(alignItems == 3 || alignItems == 4)) {
                    return;
                }
            } else if (!z) {
                view.layout(((i + i5) - view.getMeasuredWidth()) - vde.sWS(), i2, ((i3 + i5) - view.getMeasuredWidth()) - vde.sWS(), i4);
                return;
            } else {
                int vZ = vde.vZ();
                view.layout(vde.vZ() + view.getMeasuredWidth() + (i - i5), i2, vZ + view.getMeasuredWidth() + (i3 - i5), i4);
                return;
            }
        }
        if (!z) {
            view.layout(vde.vZ() + i, i2, vde.vZ() + i3, i4);
        } else {
            view.layout(i - vde.sWS(), i2, i3 - vde.sWS(), i4);
        }
    }

    private void Is(int i, int i2, int i3, View view) {
        long[] jArr = this.vDE;
        if (jArr != null) {
            jArr[i] = vDE(i2, i3);
        }
        long[] jArr2 = this.rJU;
        if (jArr2 != null) {
            jArr2[i] = vDE(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
