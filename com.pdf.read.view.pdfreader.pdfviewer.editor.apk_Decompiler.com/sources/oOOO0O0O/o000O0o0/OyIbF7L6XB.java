package oOOO0O0O.o000O0o0;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import oOOO0O0O.o000O0.DxDJysLV5r;

public final class OyIbF7L6XB extends C1409OooO0o0 {
    private R7N8DF4OVS[] mAlignedBiggestElementsInCols = null;
    private R7N8DF4OVS[] mAlignedBiggestElementsInRows = null;
    private int[] mAlignedDimensions = null;
    private ArrayList<SJowARcXwM> mChainList = new ArrayList<>();
    /* access modifiers changed from: private */
    public R7N8DF4OVS[] mDisplayedWidgets;
    /* access modifiers changed from: private */
    public int mDisplayedWidgetsCount = 0;
    /* access modifiers changed from: private */
    public float mFirstHorizontalBias = 0.5f;
    /* access modifiers changed from: private */
    public int mFirstHorizontalStyle = -1;
    /* access modifiers changed from: private */
    public float mFirstVerticalBias = 0.5f;
    /* access modifiers changed from: private */
    public int mFirstVerticalStyle = -1;
    /* access modifiers changed from: private */
    public int mHorizontalAlign = 2;
    /* access modifiers changed from: private */
    public float mHorizontalBias = 0.5f;
    /* access modifiers changed from: private */
    public int mHorizontalGap = 0;
    /* access modifiers changed from: private */
    public int mHorizontalStyle = -1;
    /* access modifiers changed from: private */
    public float mLastHorizontalBias = 0.5f;
    /* access modifiers changed from: private */
    public int mLastHorizontalStyle = -1;
    /* access modifiers changed from: private */
    public float mLastVerticalBias = 0.5f;
    /* access modifiers changed from: private */
    public int mLastVerticalStyle = -1;
    private int mMaxElementsWrap = -1;
    private int mOrientation = 0;
    /* access modifiers changed from: private */
    public int mVerticalAlign = 2;
    /* access modifiers changed from: private */
    public float mVerticalBias = 0.5f;
    /* access modifiers changed from: private */
    public int mVerticalGap = 0;
    /* access modifiers changed from: private */
    public int mVerticalStyle = -1;
    private int mWrapMode = 0;

    public final void Wja3o2vx62(DxDJysLV5r dxDJysLV5r, boolean z) {
        R7N8DF4OVS r7n8df4ovs;
        float f;
        int i;
        super.Wja3o2vx62(dxDJysLV5r, z);
        R7N8DF4OVS r7n8df4ovs2 = this.OooOo;
        boolean z2 = r7n8df4ovs2 != null && ((cWbN6pumKk) r7n8df4ovs2).o00oO0o();
        int i2 = this.mWrapMode;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = this.mChainList.size();
                int i3 = 0;
                while (i3 < size) {
                    this.mChainList.get(i3).DxDJysLV5r(i3, z2, i3 == size + -1);
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = this.mChainList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        this.mChainList.get(i4).DxDJysLV5r(i4, z2, i4 == size2 + -1);
                        i4++;
                    }
                }
            } else if (!(this.mAlignedDimensions == null || this.mAlignedBiggestElementsInCols == null || this.mAlignedBiggestElementsInRows == null)) {
                for (int i5 = 0; i5 < this.mDisplayedWidgetsCount; i5++) {
                    this.mDisplayedWidgets[i5].Oooo0OO();
                }
                int[] iArr = this.mAlignedDimensions;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.mHorizontalBias;
                R7N8DF4OVS r7n8df4ovs3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.mHorizontalBias;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    R7N8DF4OVS r7n8df4ovs4 = this.mAlignedBiggestElementsInCols[i];
                    if (!(r7n8df4ovs4 == null || r7n8df4ovs4.OooOOO() == 8)) {
                        DxDJysLV5r dxDJysLV5r2 = r7n8df4ovs4.OooOOO0;
                        if (i8 == 0) {
                            r7n8df4ovs4.R7N8DF4OVS(dxDJysLV5r2, this.OooOOO0, o00ooo());
                            r7n8df4ovs4.Oooo0O0 = this.mHorizontalStyle;
                            r7n8df4ovs4.Oooo00o = f;
                        }
                        if (i8 == i6 - 1) {
                            r7n8df4ovs4.R7N8DF4OVS(r7n8df4ovs4.OooOOOO, this.OooOOOO, oo000o());
                        }
                        if (i8 > 0 && r7n8df4ovs3 != null) {
                            int i9 = this.mHorizontalGap;
                            DxDJysLV5r dxDJysLV5r3 = r7n8df4ovs3.OooOOOO;
                            r7n8df4ovs4.R7N8DF4OVS(dxDJysLV5r2, dxDJysLV5r3, i9);
                            r7n8df4ovs3.R7N8DF4OVS(dxDJysLV5r3, dxDJysLV5r2, 0);
                        }
                        r7n8df4ovs3 = r7n8df4ovs4;
                    }
                    i8++;
                    f2 = f;
                }
                for (int i10 = 0; i10 < i7; i10++) {
                    R7N8DF4OVS r7n8df4ovs5 = this.mAlignedBiggestElementsInRows[i10];
                    if (!(r7n8df4ovs5 == null || r7n8df4ovs5.OooOOO() == 8)) {
                        DxDJysLV5r dxDJysLV5r4 = r7n8df4ovs5.OooOOO;
                        if (i10 == 0) {
                            r7n8df4ovs5.R7N8DF4OVS(dxDJysLV5r4, this.OooOOO, o00oO0o());
                            r7n8df4ovs5.Oooo0OO = this.mVerticalStyle;
                            r7n8df4ovs5.Oooo0 = this.mVerticalBias;
                        }
                        if (i10 == i7 - 1) {
                            r7n8df4ovs5.R7N8DF4OVS(r7n8df4ovs5.OooOOOo, this.OooOOOo, o00o0O());
                        }
                        if (i10 > 0 && r7n8df4ovs3 != null) {
                            int i11 = this.mVerticalGap;
                            DxDJysLV5r dxDJysLV5r5 = r7n8df4ovs3.OooOOOo;
                            r7n8df4ovs5.R7N8DF4OVS(dxDJysLV5r4, dxDJysLV5r5, i11);
                            r7n8df4ovs3.R7N8DF4OVS(dxDJysLV5r5, dxDJysLV5r4, 0);
                        }
                        r7n8df4ovs3 = r7n8df4ovs5;
                    }
                }
                for (int i12 = 0; i12 < i6; i12++) {
                    for (int i13 = 0; i13 < i7; i13++) {
                        int i14 = (i13 * i6) + i12;
                        if (this.mOrientation == 1) {
                            i14 = (i12 * i7) + i13;
                        }
                        R7N8DF4OVS[] r7n8df4ovsArr = this.mDisplayedWidgets;
                        if (!(i14 >= r7n8df4ovsArr.length || (r7n8df4ovs = r7n8df4ovsArr[i14]) == null || r7n8df4ovs.OooOOO() == 8)) {
                            R7N8DF4OVS r7n8df4ovs6 = this.mAlignedBiggestElementsInCols[i12];
                            R7N8DF4OVS r7n8df4ovs7 = this.mAlignedBiggestElementsInRows[i13];
                            if (r7n8df4ovs != r7n8df4ovs6) {
                                r7n8df4ovs.R7N8DF4OVS(r7n8df4ovs.OooOOO0, r7n8df4ovs6.OooOOO0, 0);
                                r7n8df4ovs.R7N8DF4OVS(r7n8df4ovs.OooOOOO, r7n8df4ovs6.OooOOOO, 0);
                            }
                            if (r7n8df4ovs != r7n8df4ovs7) {
                                r7n8df4ovs.R7N8DF4OVS(r7n8df4ovs.OooOOO, r7n8df4ovs7.OooOOO, 0);
                                r7n8df4ovs.R7N8DF4OVS(r7n8df4ovs.OooOOOo, r7n8df4ovs7.OooOOOo, 0);
                            }
                        }
                    }
                }
            }
        } else if (this.mChainList.size() > 0) {
            this.mChainList.get(0).DxDJysLV5r(0, z2, true);
        }
        o0ooOoO(false);
    }

    public final void o000(int i) {
        this.mVerticalAlign = i;
    }

    public final int o0000OO(R7N8DF4OVS r7n8df4ovs, int i) {
        if (r7n8df4ovs == null) {
            return 0;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
        if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = r7n8df4ovs.OooO00o;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (r7n8df4ovs.OooO0o * ((float) i));
                if (i3 != r7n8df4ovs.OooOOOO()) {
                    r7n8df4ovs.OooooO0();
                    o0ooOO0(r7n8df4ovs, ConstraintWidget$DimensionBehaviour.FIXED, i3, constraintWidget$DimensionBehaviourArr[1], r7n8df4ovs.OooO0Oo());
                }
                return i3;
            } else if (i2 == 1) {
                return r7n8df4ovs.OooOOOO();
            } else {
                if (i2 == 3) {
                    return (int) ((((float) r7n8df4ovs.OooO0Oo()) * r7n8df4ovs.OooOoOO) + 0.5f);
                }
            }
        }
        return r7n8df4ovs.OooOOOO();
    }

    public final int o0000OO0(R7N8DF4OVS r7n8df4ovs, int i) {
        if (r7n8df4ovs == null) {
            return 0;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
        if (constraintWidget$DimensionBehaviourArr[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = r7n8df4ovs.OooO0O0;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (r7n8df4ovs.OooO * ((float) i));
                if (i3 != r7n8df4ovs.OooO0Oo()) {
                    r7n8df4ovs.OooooO0();
                    o0ooOO0(r7n8df4ovs, constraintWidget$DimensionBehaviourArr[0], r7n8df4ovs.OooOOOO(), ConstraintWidget$DimensionBehaviour.FIXED, i3);
                }
                return i3;
            } else if (i2 == 1) {
                return r7n8df4ovs.OooO0Oo();
            } else {
                if (i2 == 3) {
                    return (int) ((((float) r7n8df4ovs.OooOOOO()) * r7n8df4ovs.OooOoOO) + 0.5f);
                }
            }
        }
        return r7n8df4ovs.OooO0Oo();
    }

    public final void o0000OOO(float f) {
        this.mFirstHorizontalBias = f;
    }

    public final void o0000OOo(int i) {
        this.mFirstHorizontalStyle = i;
    }

    public final void o0000Oo(int i) {
        this.mFirstVerticalStyle = i;
    }

    public final void o0000Oo0(float f) {
        this.mFirstVerticalBias = f;
    }

    public final void o0000OoO(int i) {
        this.mHorizontalAlign = i;
    }

    public final void o0000o(float f) {
        this.mLastHorizontalBias = f;
    }

    public final void o0000o0(float f) {
        this.mHorizontalBias = f;
    }

    public final void o0000o0O(int i) {
        this.mHorizontalGap = i;
    }

    public final void o0000o0o(int i) {
        this.mHorizontalStyle = i;
    }

    public final void o0000oO0(int i) {
        this.mLastHorizontalStyle = i;
    }

    public final void o0000oOO(float f) {
        this.mLastVerticalBias = f;
    }

    public final void o0000oOo(int i) {
        this.mLastVerticalStyle = i;
    }

    public final void o0000oo0(int i) {
        this.mMaxElementsWrap = i;
    }

    public final void o0000ooO(int i) {
        this.mOrientation = i;
    }

    public final void o000O000(float f) {
        this.mVerticalBias = f;
    }

    public final void o000O0o(int i) {
        this.mVerticalStyle = i;
    }

    public final void o000OoO(int i) {
        this.mVerticalGap = i;
    }

    public final void o000Ooo(int i) {
        this.mWrapMode = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v2, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v3, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v6, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v7, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v8, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x0773  */
    /* JADX WARNING: Removed duplicated region for block: B:382:0x0778  */
    /* JADX WARNING: Removed duplicated region for block: B:387:0x0789  */
    /* JADX WARNING: Removed duplicated region for block: B:388:0x078c  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x07a6  */
    /* JADX WARNING: Removed duplicated region for block: B:395:0x07a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o00oO0O(int r36, int r37, int r38, int r39) {
        /*
            r35 = this;
            r8 = r35
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            int r0 = r8.OoooO0
            r13 = 0
            r14 = 1
            if (r0 <= 0) goto L_0x007d
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r8.OooOo
            if (r0 == 0) goto L_0x0019
            oOOO0O0O.o000O0o0.cWbN6pumKk r0 = (oOOO0O0O.o000O0o0.cWbN6pumKk) r0
            oOOO0O0O.o000O0oO.eyd3OXAZgV r0 = r0.OoooO
            goto L_0x001a
        L_0x0019:
            r0 = 0
        L_0x001a:
            if (r0 != 0) goto L_0x0023
            r8.o0OOO0o(r13, r13)
            r8.o0ooOoO(r13)
            return
        L_0x0023:
            r2 = r13
        L_0x0024:
            int r3 = r8.OoooO0
            if (r2 >= r3) goto L_0x007d
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r3 = r8.OoooO00
            r3 = r3[r2]
            if (r3 != 0) goto L_0x002f
            goto L_0x007a
        L_0x002f:
            boolean r4 = r3 instanceof oOOO0O0O.o000O0o0.OooO0O0
            if (r4 == 0) goto L_0x0034
            goto L_0x007a
        L_0x0034:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = r3.OooO0OO(r13)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = r3.OooO0OO(r14)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r4 != r6) goto L_0x004b
            int r7 = r3.OooO00o
            if (r7 == r14) goto L_0x004b
            if (r5 != r6) goto L_0x004b
            int r7 = r3.OooO0O0
            if (r7 == r14) goto L_0x004b
            goto L_0x007a
        L_0x004b:
            if (r4 != r6) goto L_0x004f
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
        L_0x004f:
            if (r5 != r6) goto L_0x0053
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
        L_0x0053:
            oOOO0O0O.o000O0oO.Wja3o2vx62 r6 = r8.OoooO0O
            r6.HISPj7KHQ7 = r4
            r6.Wja3o2vx62 = r5
            int r4 = r3.OooOOOO()
            r6.eyd3OXAZgV = r4
            int r4 = r3.OooO0Oo()
            r6.DxDJysLV5r = r4
            r4 = r0
            oOOO0O0O.o000O.cWbN6pumKk r4 = (oOOO0O0O.o000O.cWbN6pumKk) r4
            r4.Wja3o2vx62(r3, r6)
            int r4 = r6.BsUTWEAMAI
            r3.Oooooo0(r4)
            int r4 = r6.R7N8DF4OVS
            r3.OoooOOO(r4)
            int r4 = r6.cWbN6pumKk
            r3.Oooo(r4)
        L_0x007a:
            int r2 = r2 + 1
            goto L_0x0024
        L_0x007d:
            int r15 = r35.o00ooo()
            int r16 = r35.oo000o()
            int r17 = r35.o00oO0o()
            int r18 = r35.o00o0O()
            r0 = 2
            int[] r7 = new int[r0]
            int r2 = r10 - r15
            int r2 = r2 - r16
            int r3 = r8.mOrientation
            if (r3 != r14) goto L_0x009c
            int r2 = r12 - r17
            int r2 = r2 - r18
        L_0x009c:
            r6 = r2
            r2 = -1
            if (r3 != 0) goto L_0x00ad
            int r3 = r8.mHorizontalStyle
            if (r3 != r2) goto L_0x00a6
            r8.mHorizontalStyle = r13
        L_0x00a6:
            int r3 = r8.mVerticalStyle
            if (r3 != r2) goto L_0x00b9
            r8.mVerticalStyle = r13
            goto L_0x00b9
        L_0x00ad:
            int r3 = r8.mHorizontalStyle
            if (r3 != r2) goto L_0x00b3
            r8.mHorizontalStyle = r13
        L_0x00b3:
            int r3 = r8.mVerticalStyle
            if (r3 != r2) goto L_0x00b9
            r8.mVerticalStyle = r13
        L_0x00b9:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r2 = r8.OoooO00
            r3 = r13
            r4 = r3
        L_0x00bd:
            int r5 = r8.OoooO0
            r1 = 8
            if (r3 >= r5) goto L_0x00d2
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r5 = r8.OoooO00
            r5 = r5[r3]
            int r5 = r5.OooOOO()
            if (r5 != r1) goto L_0x00cf
            int r4 = r4 + 1
        L_0x00cf:
            int r3 = r3 + 1
            goto L_0x00bd
        L_0x00d2:
            if (r4 <= 0) goto L_0x00ef
            int r5 = r5 - r4
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r2 = new oOOO0O0O.o000O0o0.R7N8DF4OVS[r5]
            r3 = r13
            r5 = r3
        L_0x00d9:
            int r4 = r8.OoooO0
            if (r3 >= r4) goto L_0x00ef
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r4 = r8.OoooO00
            r4 = r4[r3]
            int r13 = r4.OooOOO()
            if (r13 == r1) goto L_0x00eb
            r2[r5] = r4
            int r5 = r5 + 1
        L_0x00eb:
            int r3 = r3 + 1
            r13 = 0
            goto L_0x00d9
        L_0x00ef:
            r13 = r2
            r8.mDisplayedWidgets = r13
            r8.mDisplayedWidgetsCount = r5
            int r1 = r8.mWrapMode
            if (r1 == 0) goto L_0x06e4
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r8.OooOOOo
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r12 = r8.OooOo0o
            if (r1 == r14) goto L_0x04b8
            r14 = 2
            if (r1 == r14) goto L_0x0373
            r14 = 3
            if (r1 == r14) goto L_0x0112
        L_0x010a:
            r33 = r7
            r34 = r15
        L_0x010e:
            r1 = 0
            r2 = 1
            goto L_0x075f
        L_0x0112:
            int r14 = r8.mOrientation
            if (r5 != 0) goto L_0x0117
            goto L_0x010a
        L_0x0117:
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r1 = r8.mChainList
            r1.clear()
            oOOO0O0O.o000O0o0.SJowARcXwM r1 = new oOOO0O0O.o000O0o0.SJowARcXwM
            r21 = r3
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            r22 = r4
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            r23 = r5
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r8.OooOOOO
            r24 = r6
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r8.OooOOOo
            r30 = r0
            r0 = r1
            r11 = r1
            r1 = r35
            r31 = r2
            r2 = r14
            r19 = r21
            r20 = r22
            r10 = r23
            r32 = r24
            r33 = r7
            r7 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.add(r11)
            if (r14 != 0) goto L_0x01db
            r1 = r11
            r0 = 0
            r2 = 0
            r3 = 0
            r11 = 0
        L_0x0152:
            if (r11 >= r10) goto L_0x01d5
            r4 = 1
            int r0 = r0 + r4
            r7 = r13[r11]
            r6 = r32
            int r21 = r8.o0000OO(r7, r6)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r7.OooOo0o
            r5 = 0
            r4 = r4[r5]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r4 != r5) goto L_0x0169
            int r2 = r2 + 1
        L_0x0169:
            r22 = r2
            if (r3 == r6) goto L_0x0174
            int r2 = r8.mHorizontalGap
            int r2 = r2 + r3
            int r2 = r2 + r21
            if (r2 <= r6) goto L_0x017c
        L_0x0174:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r1.mBiggest
            if (r2 == 0) goto L_0x017c
            r2 = 1
            goto L_0x017d
        L_0x017c:
            r2 = 0
        L_0x017d:
            if (r2 != 0) goto L_0x0188
            if (r11 <= 0) goto L_0x0188
            int r4 = r8.mMaxElementsWrap
            if (r4 <= 0) goto L_0x0188
            if (r0 <= r4) goto L_0x0188
            r2 = 1
        L_0x0188:
            if (r2 == 0) goto L_0x01b8
            oOOO0O0O.o000O0o0.SJowARcXwM r5 = new oOOO0O0O.o000O0o0.SJowARcXwM
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r1 = r8.OooOOOo
            r0 = r5
            r23 = r1
            r1 = r35
            r24 = r2
            r2 = r14
            r9 = r5
            r5 = r24
            r32 = r6
            r6 = r23
            r34 = r15
            r15 = r7
            r7 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.SJowARcXwM(r11)
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.add(r9)
            r1 = r9
            r3 = r21
            r0 = 1
            goto L_0x01c8
        L_0x01b8:
            r32 = r6
            r34 = r15
            r15 = r7
            if (r11 <= 0) goto L_0x01c6
            int r2 = r8.mHorizontalGap
            int r2 = r2 + r21
            int r2 = r2 + r3
            r3 = r2
            goto L_0x01c8
        L_0x01c6:
            r3 = r21
        L_0x01c8:
            r1.Wja3o2vx62(r15)
            int r11 = r11 + 1
            r9 = r36
            r2 = r22
            r15 = r34
            goto L_0x0152
        L_0x01d5:
            r34 = r15
        L_0x01d7:
            r15 = r32
            goto L_0x0254
        L_0x01db:
            r34 = r15
            r1 = r11
            r0 = 0
            r2 = 0
            r3 = 0
            r9 = 0
        L_0x01e2:
            if (r9 >= r10) goto L_0x01d7
            r4 = 1
            int r0 = r0 + r4
            r11 = r13[r9]
            r15 = r32
            int r21 = r8.o0000OO0(r11, r15)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r5 = r11.OooOo0o
            r5 = r5[r4]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 != r4) goto L_0x01f8
            int r2 = r2 + 1
        L_0x01f8:
            r22 = r2
            if (r3 == r15) goto L_0x0203
            int r2 = r8.mVerticalGap
            int r2 = r2 + r3
            int r2 = r2 + r21
            if (r2 <= r15) goto L_0x020b
        L_0x0203:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r1.mBiggest
            if (r2 == 0) goto L_0x020b
            r2 = 1
            goto L_0x020c
        L_0x020b:
            r2 = 0
        L_0x020c:
            if (r2 != 0) goto L_0x0217
            if (r9 <= 0) goto L_0x0217
            int r4 = r8.mMaxElementsWrap
            if (r4 <= 0) goto L_0x0217
            if (r0 <= r4) goto L_0x0217
            r2 = 1
        L_0x0217:
            if (r2 == 0) goto L_0x023b
            oOOO0O0O.o000O0o0.SJowARcXwM r7 = new oOOO0O0O.o000O0o0.SJowARcXwM
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r8.OooOOOo
            r0 = r7
            r1 = r35
            r2 = r14
            r32 = r13
            r13 = r7
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13.SJowARcXwM(r9)
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.add(r13)
            r1 = r13
            r3 = r21
            r0 = 1
            goto L_0x0248
        L_0x023b:
            r32 = r13
            if (r9 <= 0) goto L_0x0246
            int r2 = r8.mVerticalGap
            int r2 = r2 + r21
            int r2 = r2 + r3
            r3 = r2
            goto L_0x0248
        L_0x0246:
            r3 = r21
        L_0x0248:
            r1.Wja3o2vx62(r11)
            int r9 = r9 + 1
            r2 = r22
            r13 = r32
            r32 = r15
            goto L_0x01e2
        L_0x0254:
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            int r0 = r0.size()
            int r1 = r35.o00ooo()
            int r3 = r35.o00oO0o()
            int r4 = r35.oo000o()
            int r5 = r35.o00o0O()
            r6 = 0
            r7 = r12[r6]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r7 == r6) goto L_0x0279
            r7 = 1
            r9 = r12[r7]
            if (r9 != r6) goto L_0x0277
            goto L_0x0279
        L_0x0277:
            r6 = 0
            goto L_0x027a
        L_0x0279:
            r6 = 1
        L_0x027a:
            if (r2 <= 0) goto L_0x02a1
            if (r6 == 0) goto L_0x02a1
            r2 = 0
        L_0x027f:
            if (r2 >= r0) goto L_0x02a1
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r6 = r8.mChainList
            java.lang.Object r6 = r6.get(r2)
            oOOO0O0O.o000O0o0.SJowARcXwM r6 = (oOOO0O0O.o000O0o0.SJowARcXwM) r6
            if (r14 != 0) goto L_0x0295
            int r7 = r6.R7N8DF4OVS()
            int r7 = r15 - r7
            r6.cWbN6pumKk(r7)
            goto L_0x029e
        L_0x0295:
            int r7 = r6.BsUTWEAMAI()
            int r7 = r15 - r7
            r6.cWbN6pumKk(r7)
        L_0x029e:
            int r2 = r2 + 1
            goto L_0x027f
        L_0x02a1:
            r7 = r1
            r9 = r3
            r3 = r19
            r6 = r20
            r1 = r30
            r2 = r31
            r10 = 0
            r11 = 0
            r12 = 0
        L_0x02ae:
            if (r10 >= r0) goto L_0x036b
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r13 = r8.mChainList
            java.lang.Object r13 = r13.get(r10)
            oOOO0O0O.o000O0o0.SJowARcXwM r13 = (oOOO0O0O.o000O0o0.SJowARcXwM) r13
            if (r14 != 0) goto L_0x0311
            int r1 = r0 + -1
            if (r10 >= r1) goto L_0x02d2
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r1 = r8.mChainList
            int r5 = r10 + 1
            java.lang.Object r1 = r1.get(r5)
            oOOO0O0O.o000O0o0.SJowARcXwM r1 = (oOOO0O0O.o000O0o0.SJowARcXwM) r1
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r1.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r1 = r1.OooOOO
            r32 = r0
            r5 = 0
            goto L_0x02db
        L_0x02d2:
            int r1 = r35.o00o0O()
            r32 = r0
            r5 = r1
            r1 = r30
        L_0x02db:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r13.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r0.OooOOOo
            r19 = r13
            r20 = r14
            r21 = r3
            r22 = r6
            r23 = r2
            r24 = r1
            r25 = r7
            r26 = r9
            r27 = r4
            r28 = r5
            r29 = r15
            r19.OyIbF7L6XB(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            int r6 = r13.R7N8DF4OVS()
            int r6 = java.lang.Math.max(r11, r6)
            int r9 = r13.BsUTWEAMAI()
            int r9 = r9 + r12
            if (r10 <= 0) goto L_0x030c
            int r11 = r8.mVerticalGap
            int r9 = r9 + r11
        L_0x030c:
            r11 = r6
            r12 = r9
            r9 = 0
            r6 = r0
            goto L_0x0365
        L_0x0311:
            r32 = r0
            int r0 = r32 + -1
            if (r10 >= r0) goto L_0x0329
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            int r2 = r10 + 1
            java.lang.Object r0 = r0.get(r2)
            oOOO0O0O.o000O0o0.SJowARcXwM r0 = (oOOO0O0O.o000O0o0.SJowARcXwM) r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r0.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r0.OooOOO0
            r0 = 0
            goto L_0x032f
        L_0x0329:
            int r0 = r35.oo000o()
            r2 = r31
        L_0x032f:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r13.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r4.OooOOOO
            r19 = r13
            r20 = r14
            r21 = r3
            r22 = r6
            r23 = r2
            r24 = r1
            r25 = r7
            r26 = r9
            r27 = r0
            r28 = r5
            r29 = r15
            r19.OyIbF7L6XB(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            int r3 = r13.R7N8DF4OVS()
            int r3 = r3 + r11
            int r7 = r13.BsUTWEAMAI()
            int r7 = java.lang.Math.max(r12, r7)
            if (r10 <= 0) goto L_0x0360
            int r11 = r8.mHorizontalGap
            int r3 = r3 + r11
        L_0x0360:
            r11 = r3
            r3 = r4
            r12 = r7
            r7 = 0
            r4 = r0
        L_0x0365:
            int r10 = r10 + 1
            r0 = r32
            goto L_0x02ae
        L_0x036b:
            r0 = 0
            r33[r0] = r11
            r0 = 1
            r33[r0] = r12
            goto L_0x010e
        L_0x0373:
            r10 = r5
            r33 = r7
            r32 = r13
            r34 = r15
            r15 = r6
            int r0 = r8.mOrientation
            if (r0 != 0) goto L_0x03a4
            int r1 = r8.mMaxElementsWrap
            if (r1 > 0) goto L_0x03a2
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x0386:
            if (r1 >= r10) goto L_0x03a0
            if (r1 <= 0) goto L_0x038d
            int r4 = r8.mHorizontalGap
            int r2 = r2 + r4
        L_0x038d:
            r4 = r32[r1]
            if (r4 != 0) goto L_0x0392
            goto L_0x039d
        L_0x0392:
            int r4 = r8.o0000OO(r4, r15)
            int r4 = r4 + r2
            if (r4 <= r15) goto L_0x039a
            goto L_0x03a0
        L_0x039a:
            int r3 = r3 + 1
            r2 = r4
        L_0x039d:
            int r1 = r1 + 1
            goto L_0x0386
        L_0x03a0:
            r1 = 0
            goto L_0x03c7
        L_0x03a2:
            r3 = r1
            goto L_0x03a0
        L_0x03a4:
            int r1 = r8.mMaxElementsWrap
            if (r1 > 0) goto L_0x03c6
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x03ab:
            if (r1 >= r10) goto L_0x03c5
            if (r1 <= 0) goto L_0x03b2
            int r4 = r8.mVerticalGap
            int r2 = r2 + r4
        L_0x03b2:
            r4 = r32[r1]
            if (r4 != 0) goto L_0x03b7
            goto L_0x03c2
        L_0x03b7:
            int r4 = r8.o0000OO0(r4, r15)
            int r4 = r4 + r2
            if (r4 <= r15) goto L_0x03bf
            goto L_0x03c5
        L_0x03bf:
            int r3 = r3 + 1
            r2 = r4
        L_0x03c2:
            int r1 = r1 + 1
            goto L_0x03ab
        L_0x03c5:
            r1 = r3
        L_0x03c6:
            r3 = 0
        L_0x03c7:
            int[] r2 = r8.mAlignedDimensions
            if (r2 != 0) goto L_0x03d0
            r2 = 2
            int[] r2 = new int[r2]
            r8.mAlignedDimensions = r2
        L_0x03d0:
            if (r1 != 0) goto L_0x03d5
            r2 = 1
            if (r0 == r2) goto L_0x03d9
        L_0x03d5:
            if (r3 != 0) goto L_0x03db
            if (r0 != 0) goto L_0x03db
        L_0x03d9:
            r2 = 1
            goto L_0x03dc
        L_0x03db:
            r2 = 0
        L_0x03dc:
            if (r2 != 0) goto L_0x04ae
            if (r0 != 0) goto L_0x03ea
            float r1 = (float) r10
            float r4 = (float) r3
            float r1 = r1 / r4
            double r4 = (double) r1
            double r4 = java.lang.Math.ceil(r4)
            int r1 = (int) r4
            goto L_0x03f3
        L_0x03ea:
            float r3 = (float) r10
            float r4 = (float) r1
            float r3 = r3 / r4
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            int r3 = (int) r3
        L_0x03f3:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r4 = r8.mAlignedBiggestElementsInCols
            if (r4 == 0) goto L_0x03fa
            int r5 = r4.length
            if (r5 >= r3) goto L_0x03fc
        L_0x03fa:
            r5 = 0
            goto L_0x0401
        L_0x03fc:
            r5 = 0
            java.util.Arrays.fill(r4, r5)
            goto L_0x0405
        L_0x0401:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r4 = new oOOO0O0O.o000O0o0.R7N8DF4OVS[r3]
            r8.mAlignedBiggestElementsInCols = r4
        L_0x0405:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r4 = r8.mAlignedBiggestElementsInRows
            if (r4 == 0) goto L_0x0411
            int r6 = r4.length
            if (r6 >= r1) goto L_0x040d
            goto L_0x0411
        L_0x040d:
            java.util.Arrays.fill(r4, r5)
            goto L_0x0415
        L_0x0411:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r4 = new oOOO0O0O.o000O0o0.R7N8DF4OVS[r1]
            r8.mAlignedBiggestElementsInRows = r4
        L_0x0415:
            r4 = 0
        L_0x0416:
            if (r4 >= r3) goto L_0x0461
            r6 = 0
        L_0x0419:
            if (r6 >= r1) goto L_0x045c
            int r7 = r6 * r3
            int r7 = r7 + r4
            r9 = 1
            if (r0 != r9) goto L_0x0424
            int r7 = r4 * r1
            int r7 = r7 + r6
        L_0x0424:
            r9 = r32
            int r11 = r9.length
            if (r7 < r11) goto L_0x042a
            goto L_0x0457
        L_0x042a:
            r7 = r9[r7]
            if (r7 != 0) goto L_0x042f
            goto L_0x0457
        L_0x042f:
            int r11 = r8.o0000OO(r7, r15)
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r12 = r8.mAlignedBiggestElementsInCols
            r12 = r12[r4]
            if (r12 == 0) goto L_0x043f
            int r12 = r12.OooOOOO()
            if (r12 >= r11) goto L_0x0443
        L_0x043f:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r11 = r8.mAlignedBiggestElementsInCols
            r11[r4] = r7
        L_0x0443:
            int r11 = r8.o0000OO0(r7, r15)
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r12 = r8.mAlignedBiggestElementsInRows
            r12 = r12[r6]
            if (r12 == 0) goto L_0x0453
            int r12 = r12.OooO0Oo()
            if (r12 >= r11) goto L_0x0457
        L_0x0453:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r11 = r8.mAlignedBiggestElementsInRows
            r11[r6] = r7
        L_0x0457:
            int r6 = r6 + 1
            r32 = r9
            goto L_0x0419
        L_0x045c:
            r9 = r32
            int r4 = r4 + 1
            goto L_0x0416
        L_0x0461:
            r9 = r32
            r4 = 0
            r6 = 0
        L_0x0465:
            if (r4 >= r3) goto L_0x047b
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r7 = r8.mAlignedBiggestElementsInCols
            r7 = r7[r4]
            if (r7 == 0) goto L_0x0478
            if (r4 <= 0) goto L_0x0472
            int r11 = r8.mHorizontalGap
            int r6 = r6 + r11
        L_0x0472:
            int r7 = r8.o0000OO(r7, r15)
            int r7 = r7 + r6
            r6 = r7
        L_0x0478:
            int r4 = r4 + 1
            goto L_0x0465
        L_0x047b:
            r4 = 0
            r7 = 0
        L_0x047d:
            if (r4 >= r1) goto L_0x0493
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r11 = r8.mAlignedBiggestElementsInRows
            r11 = r11[r4]
            if (r11 == 0) goto L_0x0490
            if (r4 <= 0) goto L_0x048a
            int r12 = r8.mVerticalGap
            int r7 = r7 + r12
        L_0x048a:
            int r11 = r8.o0000OO0(r11, r15)
            int r11 = r11 + r7
            r7 = r11
        L_0x0490:
            int r4 = r4 + 1
            goto L_0x047d
        L_0x0493:
            r4 = 0
            r33[r4] = r6
            r4 = 1
            r33[r4] = r7
            if (r0 != 0) goto L_0x04a4
            if (r6 <= r15) goto L_0x04a2
            if (r3 <= r4) goto L_0x04a2
            int r3 = r3 + -1
            goto L_0x04aa
        L_0x04a2:
            r2 = r4
            goto L_0x04aa
        L_0x04a4:
            if (r7 <= r15) goto L_0x04a2
            if (r1 <= r4) goto L_0x04a2
            int r1 = r1 + -1
        L_0x04aa:
            r32 = r9
            goto L_0x03dc
        L_0x04ae:
            r4 = 1
            int[] r0 = r8.mAlignedDimensions
            r2 = 0
            r0[r2] = r3
            r0[r4] = r1
            goto L_0x010e
        L_0x04b8:
            r30 = r0
            r31 = r2
            r19 = r3
            r20 = r4
            r10 = r5
            r33 = r7
            r9 = r13
            r34 = r15
            r15 = r6
            int r11 = r8.mOrientation
            if (r10 != 0) goto L_0x04cd
            goto L_0x010e
        L_0x04cd:
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.clear()
            oOOO0O0O.o000O0o0.SJowARcXwM r13 = new oOOO0O0O.o000O0o0.SJowARcXwM
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r8.OooOOOo
            r0 = r13
            r1 = r35
            r2 = r11
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.add(r13)
            if (r11 != 0) goto L_0x055d
            r0 = 0
            r1 = 0
            r14 = 0
        L_0x04ee:
            if (r14 >= r10) goto L_0x0559
            r7 = r9[r14]
            int r21 = r8.o0000OO(r7, r15)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r2 = r7.OooOo0o
            r3 = 0
            r2 = r2[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r2 != r3) goto L_0x0501
            int r0 = r0 + 1
        L_0x0501:
            r22 = r0
            if (r1 == r15) goto L_0x050c
            int r0 = r8.mHorizontalGap
            int r0 = r0 + r1
            int r0 = r0 + r21
            if (r0 <= r15) goto L_0x0514
        L_0x050c:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r13.mBiggest
            if (r0 == 0) goto L_0x0514
            r0 = 1
            goto L_0x0515
        L_0x0514:
            r0 = 0
        L_0x0515:
            if (r0 != 0) goto L_0x0522
            if (r14 <= 0) goto L_0x0522
            int r2 = r8.mMaxElementsWrap
            if (r2 <= 0) goto L_0x0522
            int r2 = r14 % r2
            if (r2 != 0) goto L_0x0522
            r0 = 1
        L_0x0522:
            if (r0 == 0) goto L_0x0544
            oOOO0O0O.o000O0o0.SJowARcXwM r13 = new oOOO0O0O.o000O0o0.SJowARcXwM
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r8.OooOOOo
            r0 = r13
            r1 = r35
            r2 = r11
            r23 = r12
            r12 = r7
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13.SJowARcXwM(r14)
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.add(r13)
        L_0x0541:
            r1 = r21
            goto L_0x054f
        L_0x0544:
            r23 = r12
            r12 = r7
            if (r14 <= 0) goto L_0x0541
            int r0 = r8.mHorizontalGap
            int r0 = r0 + r21
            int r0 = r0 + r1
            r1 = r0
        L_0x054f:
            r13.Wja3o2vx62(r12)
            int r14 = r14 + 1
            r0 = r22
            r12 = r23
            goto L_0x04ee
        L_0x0559:
            r23 = r12
            goto L_0x05c5
        L_0x055d:
            r23 = r12
            r0 = 0
            r1 = 0
            r12 = 0
        L_0x0562:
            if (r12 >= r10) goto L_0x05c5
            r14 = r9[r12]
            int r21 = r8.o0000OO0(r14, r15)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r2 = r14.OooOo0o
            r3 = 1
            r2 = r2[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r2 != r3) goto L_0x0575
            int r0 = r0 + 1
        L_0x0575:
            r22 = r0
            if (r1 == r15) goto L_0x0580
            int r0 = r8.mVerticalGap
            int r0 = r0 + r1
            int r0 = r0 + r21
            if (r0 <= r15) goto L_0x0588
        L_0x0580:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r13.mBiggest
            if (r0 == 0) goto L_0x0588
            r0 = 1
            goto L_0x0589
        L_0x0588:
            r0 = 0
        L_0x0589:
            if (r0 != 0) goto L_0x0596
            if (r12 <= 0) goto L_0x0596
            int r2 = r8.mMaxElementsWrap
            if (r2 <= 0) goto L_0x0596
            int r2 = r12 % r2
            if (r2 != 0) goto L_0x0596
            r0 = 1
        L_0x0596:
            if (r0 == 0) goto L_0x05b5
            oOOO0O0O.o000O0o0.SJowARcXwM r13 = new oOOO0O0O.o000O0o0.SJowARcXwM
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r8.OooOOOo
            r0 = r13
            r1 = r35
            r2 = r11
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13.SJowARcXwM(r12)
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.add(r13)
        L_0x05b2:
            r1 = r21
            goto L_0x05bd
        L_0x05b5:
            if (r12 <= 0) goto L_0x05b2
            int r0 = r8.mVerticalGap
            int r0 = r0 + r21
            int r0 = r0 + r1
            r1 = r0
        L_0x05bd:
            r13.Wja3o2vx62(r14)
            int r12 = r12 + 1
            r0 = r22
            goto L_0x0562
        L_0x05c5:
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r1 = r8.mChainList
            int r1 = r1.size()
            int r2 = r35.o00ooo()
            int r3 = r35.o00oO0o()
            int r4 = r35.oo000o()
            int r5 = r35.o00o0O()
            r6 = 0
            r7 = r23[r6]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r7 == r6) goto L_0x05ea
            r7 = 1
            r9 = r23[r7]
            if (r9 != r6) goto L_0x05e8
            goto L_0x05ea
        L_0x05e8:
            r6 = 0
            goto L_0x05eb
        L_0x05ea:
            r6 = 1
        L_0x05eb:
            if (r0 <= 0) goto L_0x0612
            if (r6 == 0) goto L_0x0612
            r0 = 0
        L_0x05f0:
            if (r0 >= r1) goto L_0x0612
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r6 = r8.mChainList
            java.lang.Object r6 = r6.get(r0)
            oOOO0O0O.o000O0o0.SJowARcXwM r6 = (oOOO0O0O.o000O0o0.SJowARcXwM) r6
            if (r11 != 0) goto L_0x0606
            int r7 = r6.R7N8DF4OVS()
            int r7 = r15 - r7
            r6.cWbN6pumKk(r7)
            goto L_0x060f
        L_0x0606:
            int r7 = r6.BsUTWEAMAI()
            int r7 = r15 - r7
            r6.cWbN6pumKk(r7)
        L_0x060f:
            int r0 = r0 + 1
            goto L_0x05f0
        L_0x0612:
            r7 = r2
            r9 = r3
            r3 = r19
            r6 = r20
            r0 = r30
            r2 = r31
            r10 = 0
            r12 = 0
            r13 = 0
        L_0x061f:
            if (r10 >= r1) goto L_0x06dc
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r14 = r8.mChainList
            java.lang.Object r14 = r14.get(r10)
            oOOO0O0O.o000O0o0.SJowARcXwM r14 = (oOOO0O0O.o000O0o0.SJowARcXwM) r14
            if (r11 != 0) goto L_0x0682
            int r0 = r1 + -1
            if (r10 >= r0) goto L_0x0643
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            int r5 = r10 + 1
            java.lang.Object r0 = r0.get(r5)
            oOOO0O0O.o000O0o0.SJowARcXwM r0 = (oOOO0O0O.o000O0o0.SJowARcXwM) r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r0.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r0.OooOOO
            r32 = r1
            r5 = 0
            goto L_0x064c
        L_0x0643:
            int r0 = r35.o00o0O()
            r5 = r0
            r32 = r1
            r0 = r30
        L_0x064c:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r14.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r1 = r1.OooOOOo
            r19 = r14
            r20 = r11
            r21 = r3
            r22 = r6
            r23 = r2
            r24 = r0
            r25 = r7
            r26 = r9
            r27 = r4
            r28 = r5
            r29 = r15
            r19.OyIbF7L6XB(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            int r6 = r14.R7N8DF4OVS()
            int r6 = java.lang.Math.max(r12, r6)
            int r9 = r14.BsUTWEAMAI()
            int r9 = r9 + r13
            if (r10 <= 0) goto L_0x067d
            int r12 = r8.mVerticalGap
            int r9 = r9 + r12
        L_0x067d:
            r12 = r6
            r13 = r9
            r9 = 0
            r6 = r1
            goto L_0x06d6
        L_0x0682:
            r32 = r1
            int r1 = r32 + -1
            if (r10 >= r1) goto L_0x069a
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r1 = r8.mChainList
            int r2 = r10 + 1
            java.lang.Object r1 = r1.get(r2)
            oOOO0O0O.o000O0o0.SJowARcXwM r1 = (oOOO0O0O.o000O0o0.SJowARcXwM) r1
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r1.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OooOOO0
            r1 = 0
            goto L_0x06a0
        L_0x069a:
            int r1 = r35.oo000o()
            r2 = r31
        L_0x06a0:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r14.mBiggest
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r4.OooOOOO
            r19 = r14
            r20 = r11
            r21 = r3
            r22 = r6
            r23 = r2
            r24 = r0
            r25 = r7
            r26 = r9
            r27 = r1
            r28 = r5
            r29 = r15
            r19.OyIbF7L6XB(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            int r3 = r14.R7N8DF4OVS()
            int r3 = r3 + r12
            int r7 = r14.BsUTWEAMAI()
            int r7 = java.lang.Math.max(r13, r7)
            if (r10 <= 0) goto L_0x06d1
            int r12 = r8.mHorizontalGap
            int r3 = r3 + r12
        L_0x06d1:
            r12 = r3
            r3 = r4
            r13 = r7
            r7 = 0
            r4 = r1
        L_0x06d6:
            int r10 = r10 + 1
            r1 = r32
            goto L_0x061f
        L_0x06dc:
            r0 = 0
            r33[r0] = r12
            r0 = 1
            r33[r0] = r13
            goto L_0x010e
        L_0x06e4:
            r10 = r5
            r33 = r7
            r9 = r13
            r34 = r15
            r15 = r6
            int r2 = r8.mOrientation
            if (r10 != 0) goto L_0x06f1
            goto L_0x010e
        L_0x06f1:
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            int r0 = r0.size()
            if (r0 != 0) goto L_0x0710
            oOOO0O0O.o000O0o0.SJowARcXwM r11 = new oOOO0O0O.o000O0o0.SJowARcXwM
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r8.OooOOOo
            r0 = r11
            r1 = r35
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r0.add(r11)
            goto L_0x0746
        L_0x0710:
            java.util.ArrayList<oOOO0O0O.o000O0o0.SJowARcXwM> r0 = r8.mChainList
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            r11 = r0
            oOOO0O0O.o000O0o0.SJowARcXwM r11 = (oOOO0O0O.o000O0o0.SJowARcXwM) r11
            r11.eyd3OXAZgV()
            int r25 = r35.o00ooo()
            int r26 = r35.o00oO0o()
            int r27 = r35.oo000o()
            int r28 = r35.o00o0O()
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r8.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r1 = r8.OooOOOo
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r8.OooOOO
            r19 = r11
            r20 = r2
            r21 = r3
            r22 = r4
            r23 = r0
            r24 = r1
            r29 = r15
            r19.OyIbF7L6XB(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
        L_0x0746:
            r5 = 0
        L_0x0747:
            if (r5 >= r10) goto L_0x0751
            r0 = r9[r5]
            r11.Wja3o2vx62(r0)
            int r5 = r5 + 1
            goto L_0x0747
        L_0x0751:
            int r0 = r11.R7N8DF4OVS()
            r1 = 0
            r33[r1] = r0
            int r0 = r11.BsUTWEAMAI()
            r2 = 1
            r33[r2] = r0
        L_0x075f:
            r0 = r33[r1]
            int r0 = r0 + r34
            int r0 = r0 + r16
            r3 = r33[r2]
            int r3 = r3 + r17
            int r3 = r3 + r18
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = r36
            if (r6 != r5) goto L_0x0778
            r0 = r37
        L_0x0775:
            r6 = r38
            goto L_0x0787
        L_0x0778:
            if (r6 != r4) goto L_0x0781
            r7 = r37
            int r0 = java.lang.Math.min(r0, r7)
            goto L_0x0775
        L_0x0781:
            if (r6 != 0) goto L_0x0784
            goto L_0x0775
        L_0x0784:
            r6 = r38
            r0 = r1
        L_0x0787:
            if (r6 != r5) goto L_0x078c
            r3 = r39
            goto L_0x0799
        L_0x078c:
            if (r6 != r4) goto L_0x0795
            r4 = r39
            int r3 = java.lang.Math.min(r3, r4)
            goto L_0x0799
        L_0x0795:
            if (r6 != 0) goto L_0x0798
            goto L_0x0799
        L_0x0798:
            r3 = r1
        L_0x0799:
            r8.o0OOO0o(r0, r3)
            r8.Oooooo0(r0)
            r8.OoooOOO(r3)
            int r0 = r8.OoooO0
            if (r0 <= 0) goto L_0x07a8
            r13 = r2
            goto L_0x07a9
        L_0x07a8:
            r13 = r1
        L_0x07a9:
            r8.o0ooOoO(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0o0.OyIbF7L6XB.o00oO0O(int, int, int, int):void");
    }
}
