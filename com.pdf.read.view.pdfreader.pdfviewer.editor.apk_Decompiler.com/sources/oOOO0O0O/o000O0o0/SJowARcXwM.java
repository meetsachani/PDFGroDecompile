package oOOO0O0O.o000O0o0;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

public final class SJowARcXwM {
    public int HISPj7KHQ7 = 0;
    public final /* synthetic */ OyIbF7L6XB Wja3o2vx62;
    /* access modifiers changed from: private */
    public R7N8DF4OVS mBiggest = null;
    private DxDJysLV5r mBottom;
    private int mCount = 0;
    private int mHeight = 0;
    private DxDJysLV5r mLeft;
    private int mMax = 0;
    private int mNbMatchConstraintsWidgets = 0;
    private int mOrientation;
    private int mPaddingBottom = 0;
    private int mPaddingLeft = 0;
    private int mPaddingRight = 0;
    private int mPaddingTop = 0;
    private DxDJysLV5r mRight;
    private int mStartIndex = 0;
    private DxDJysLV5r mTop;
    private int mWidth = 0;

    public SJowARcXwM(OyIbF7L6XB oyIbF7L6XB, int i, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, DxDJysLV5r dxDJysLV5r3, DxDJysLV5r dxDJysLV5r4, int i2) {
        this.Wja3o2vx62 = oyIbF7L6XB;
        this.mOrientation = i;
        this.mLeft = dxDJysLV5r;
        this.mTop = dxDJysLV5r2;
        this.mRight = dxDJysLV5r3;
        this.mBottom = dxDJysLV5r4;
        this.mPaddingLeft = oyIbF7L6XB.o00ooo();
        this.mPaddingTop = oyIbF7L6XB.o00oO0o();
        this.mPaddingRight = oyIbF7L6XB.oo000o();
        this.mPaddingBottom = oyIbF7L6XB.o00o0O();
        this.mMax = i2;
    }

    public final int BsUTWEAMAI() {
        return this.mOrientation == 1 ? this.mHeight - this.Wja3o2vx62.mVerticalGap : this.mHeight;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0125, code lost:
        if (r20 != false) goto L_0x0127;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0140, code lost:
        if (r20 != false) goto L_0x0127;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0143  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(int r19, boolean r20, boolean r21) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r0.mCount
            r2 = 0
            r3 = r2
        L_0x0006:
            oOOO0O0O.o000O0o0.OyIbF7L6XB r4 = r0.Wja3o2vx62
            if (r3 >= r1) goto L_0x0025
            int r5 = r0.mStartIndex
            int r5 = r5 + r3
            int r6 = r4.mDisplayedWidgetsCount
            if (r5 < r6) goto L_0x0014
            goto L_0x0025
        L_0x0014:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r4 = r4.mDisplayedWidgets
            int r5 = r0.mStartIndex
            int r5 = r5 + r3
            r4 = r4[r5]
            if (r4 == 0) goto L_0x0022
            r4.Oooo0OO()
        L_0x0022:
            int r3 = r3 + 1
            goto L_0x0006
        L_0x0025:
            if (r1 == 0) goto L_0x0328
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r0.mBiggest
            if (r3 != 0) goto L_0x002d
            goto L_0x0328
        L_0x002d:
            if (r21 == 0) goto L_0x0033
            if (r19 != 0) goto L_0x0033
            r5 = 1
            goto L_0x0034
        L_0x0033:
            r5 = r2
        L_0x0034:
            r6 = -1
            r7 = r2
            r8 = r6
            r9 = r8
        L_0x0038:
            if (r7 >= r1) goto L_0x0063
            if (r20 == 0) goto L_0x0040
            int r10 = r1 + -1
            int r10 = r10 - r7
            goto L_0x0041
        L_0x0040:
            r10 = r7
        L_0x0041:
            int r11 = r0.mStartIndex
            int r11 = r11 + r10
            int r12 = r4.mDisplayedWidgetsCount
            if (r11 < r12) goto L_0x004b
            goto L_0x0063
        L_0x004b:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r11 = r4.mDisplayedWidgets
            int r12 = r0.mStartIndex
            int r12 = r12 + r10
            r10 = r11[r12]
            if (r10 == 0) goto L_0x0060
            int r10 = r10.OooOOO()
            if (r10 != 0) goto L_0x0060
            if (r8 != r6) goto L_0x005f
            r8 = r7
        L_0x005f:
            r9 = r7
        L_0x0060:
            int r7 = r7 + 1
            goto L_0x0038
        L_0x0063:
            int r7 = r0.mOrientation
            if (r7 != 0) goto L_0x01e3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r7 = r0.mBiggest
            int r11 = r4.mVerticalStyle
            r7.Oooo0OO = r11
            int r11 = r0.mPaddingTop
            if (r19 <= 0) goto L_0x0078
            int r12 = r4.mVerticalGap
            int r11 = r11 + r12
        L_0x0078:
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r0.mTop
            oOOO0O0O.o000O0o0.DxDJysLV5r r13 = r7.OooOOO
            r13.HISPj7KHQ7(r12, r11)
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r7.OooOOOo
            if (r21 == 0) goto L_0x008a
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r0.mBottom
            int r14 = r0.mPaddingBottom
            r11.HISPj7KHQ7(r12, r14)
        L_0x008a:
            if (r19 <= 0) goto L_0x0095
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r0.mTop
            oOOO0O0O.o000O0o0.R7N8DF4OVS r12 = r12.HISPj7KHQ7
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r12.OooOOOo
            r12.HISPj7KHQ7(r13, r2)
        L_0x0095:
            int r12 = r4.mVerticalAlign
            r14 = 3
            if (r12 != r14) goto L_0x00ca
            boolean r12 = r7.OooOOo()
            if (r12 != 0) goto L_0x00ca
            r12 = r2
        L_0x00a3:
            if (r12 >= r1) goto L_0x00ca
            if (r20 == 0) goto L_0x00ab
            int r15 = r1 + -1
            int r15 = r15 - r12
            goto L_0x00ac
        L_0x00ab:
            r15 = r12
        L_0x00ac:
            int r10 = r0.mStartIndex
            int r10 = r10 + r15
            int r14 = r4.mDisplayedWidgetsCount
            if (r10 < r14) goto L_0x00b6
            goto L_0x00ca
        L_0x00b6:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r10 = r4.mDisplayedWidgets
            int r14 = r0.mStartIndex
            int r14 = r14 + r15
            r10 = r10[r14]
            boolean r14 = r10.OooOOo()
            if (r14 == 0) goto L_0x00c6
            goto L_0x00cb
        L_0x00c6:
            int r12 = r12 + 1
            r14 = 3
            goto L_0x00a3
        L_0x00ca:
            r10 = r7
        L_0x00cb:
            r14 = r2
            r12 = 0
        L_0x00cd:
            if (r14 >= r1) goto L_0x0328
            if (r20 == 0) goto L_0x00d5
            int r15 = r1 + -1
            int r15 = r15 - r14
            goto L_0x00d6
        L_0x00d5:
            r15 = r14
        L_0x00d6:
            int r3 = r0.mStartIndex
            int r3 = r3 + r15
            int r2 = r4.mDisplayedWidgetsCount
            if (r3 < r2) goto L_0x00e1
            goto L_0x0328
        L_0x00e1:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r2 = r4.mDisplayedWidgets
            int r3 = r0.mStartIndex
            int r3 = r3 + r15
            r2 = r2[r3]
            if (r2 != 0) goto L_0x00f0
            r15 = r11
            r6 = 3
            goto L_0x01dc
        L_0x00f0:
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r2.OooOOO0
            if (r14 != 0) goto L_0x00fe
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r0.mLeft
            r16 = r11
            int r11 = r0.mPaddingLeft
            r2.R7N8DF4OVS(r3, r6, r11)
            goto L_0x0100
        L_0x00fe:
            r16 = r11
        L_0x0100:
            if (r15 != 0) goto L_0x0149
            int r6 = r4.mHorizontalStyle
            r11 = 1065353216(0x3f800000, float:1.0)
            float r15 = r4.mHorizontalBias
            if (r20 == 0) goto L_0x0110
            float r15 = r11 - r15
        L_0x0110:
            int r11 = r0.mStartIndex
            if (r11 != 0) goto L_0x012d
            int r11 = r4.mFirstHorizontalStyle
            r17 = r6
            r6 = -1
            if (r11 == r6) goto L_0x012f
            int r6 = r4.mFirstHorizontalStyle
            float r11 = r4.mFirstHorizontalBias
            if (r20 == 0) goto L_0x012b
        L_0x0127:
            r15 = 1065353216(0x3f800000, float:1.0)
            float r11 = r15 - r11
        L_0x012b:
            r15 = r11
            goto L_0x0145
        L_0x012d:
            r17 = r6
        L_0x012f:
            if (r21 == 0) goto L_0x0143
            int r6 = r4.mLastHorizontalStyle
            r11 = -1
            if (r6 == r11) goto L_0x0143
            int r6 = r4.mLastHorizontalStyle
            float r11 = r4.mLastHorizontalBias
            if (r20 == 0) goto L_0x012b
            goto L_0x0127
        L_0x0143:
            r6 = r17
        L_0x0145:
            r2.Oooo0O0 = r6
            r2.Oooo00o = r15
        L_0x0149:
            int r6 = r1 + -1
            if (r14 != r6) goto L_0x0156
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r0.mRight
            int r11 = r0.mPaddingRight
            oOOO0O0O.o000O0o0.DxDJysLV5r r15 = r2.OooOOOO
            r2.R7N8DF4OVS(r15, r6, r11)
        L_0x0156:
            if (r12 == 0) goto L_0x0180
            int r6 = r4.mHorizontalGap
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r12.OooOOOO
            r3.HISPj7KHQ7(r11, r6)
            if (r14 != r8) goto L_0x016d
            int r6 = r0.mPaddingLeft
            boolean r12 = r3.OooO0O0()
            if (r12 == 0) goto L_0x016d
            r3.BsUTWEAMAI = r6
        L_0x016d:
            r6 = 0
            r11.HISPj7KHQ7(r3, r6)
            r3 = 1
            int r6 = r9 + 1
            if (r14 != r6) goto L_0x0180
            int r3 = r0.mPaddingRight
            boolean r6 = r11.OooO0O0()
            if (r6 == 0) goto L_0x0180
            r11.BsUTWEAMAI = r3
        L_0x0180:
            if (r2 == r7) goto L_0x01d8
            int r3 = r4.mVerticalAlign
            r6 = 3
            if (r3 != r6) goto L_0x01a2
            boolean r3 = r10.OooOOo()
            if (r3 == 0) goto L_0x01a2
            if (r2 == r10) goto L_0x01a2
            boolean r3 = r2.OooOOo()
            if (r3 == 0) goto L_0x01a2
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r2.OooOOo0
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r10.OooOOo0
            r12 = 0
            r3.HISPj7KHQ7(r11, r12)
        L_0x019f:
            r15 = r16
            goto L_0x01db
        L_0x01a2:
            int r3 = r4.mVerticalAlign
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r2.OooOOO
            if (r3 == 0) goto L_0x01d1
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r2.OooOOOo
            r15 = 1
            if (r3 == r15) goto L_0x01ca
            if (r5 == 0) goto L_0x01c0
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r0.mTop
            int r15 = r0.mPaddingTop
            r11.HISPj7KHQ7(r3, r15)
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r0.mBottom
            int r11 = r0.mPaddingBottom
            r12.HISPj7KHQ7(r3, r11)
            goto L_0x019f
        L_0x01c0:
            r3 = 0
            r11.HISPj7KHQ7(r13, r3)
            r15 = r16
            r12.HISPj7KHQ7(r15, r3)
            goto L_0x01db
        L_0x01ca:
            r15 = r16
            r3 = 0
            r12.HISPj7KHQ7(r15, r3)
            goto L_0x01db
        L_0x01d1:
            r15 = r16
            r3 = 0
            r11.HISPj7KHQ7(r13, r3)
            goto L_0x01db
        L_0x01d8:
            r15 = r16
            r6 = 3
        L_0x01db:
            r12 = r2
        L_0x01dc:
            int r14 = r14 + 1
            r11 = r15
            r2 = 0
            r6 = -1
            goto L_0x00cd
        L_0x01e3:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r0.mBiggest
            int r3 = r4.mHorizontalStyle
            r2.Oooo0O0 = r3
            int r3 = r0.mPaddingLeft
            if (r19 <= 0) goto L_0x01f4
            int r6 = r4.mHorizontalGap
            int r3 = r3 + r6
        L_0x01f4:
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r2.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r7 = r2.OooOOOO
            if (r20 == 0) goto L_0x0215
            oOOO0O0O.o000O0o0.DxDJysLV5r r10 = r0.mRight
            r7.HISPj7KHQ7(r10, r3)
            if (r21 == 0) goto L_0x0208
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r0.mLeft
            int r10 = r0.mPaddingRight
            r6.HISPj7KHQ7(r3, r10)
        L_0x0208:
            if (r19 <= 0) goto L_0x022f
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r0.mRight
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r3.OooOOO0
            r10 = 0
            r3.HISPj7KHQ7(r7, r10)
            goto L_0x022f
        L_0x0215:
            oOOO0O0O.o000O0o0.DxDJysLV5r r10 = r0.mLeft
            r6.HISPj7KHQ7(r10, r3)
            if (r21 == 0) goto L_0x0223
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r0.mRight
            int r10 = r0.mPaddingRight
            r7.HISPj7KHQ7(r3, r10)
        L_0x0223:
            if (r19 <= 0) goto L_0x022f
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r0.mLeft
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r3.OooOOOO
            r10 = 0
            r3.HISPj7KHQ7(r6, r10)
        L_0x022f:
            r3 = 0
            r10 = 0
        L_0x0231:
            if (r3 >= r1) goto L_0x0328
            int r11 = r0.mStartIndex
            int r11 = r11 + r3
            int r12 = r4.mDisplayedWidgetsCount
            if (r11 < r12) goto L_0x023e
            goto L_0x0328
        L_0x023e:
            oOOO0O0O.o000O0o0.R7N8DF4OVS[] r11 = r4.mDisplayedWidgets
            int r12 = r0.mStartIndex
            int r12 = r12 + r3
            r11 = r11[r12]
            if (r11 != 0) goto L_0x024d
            r13 = 0
            r15 = 1
            goto L_0x0324
        L_0x024d:
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r11.OooOOO
            if (r3 != 0) goto L_0x0292
            oOOO0O0O.o000O0o0.DxDJysLV5r r13 = r0.mTop
            int r14 = r0.mPaddingTop
            r11.R7N8DF4OVS(r12, r13, r14)
            int r13 = r4.mVerticalStyle
            float r14 = r4.mVerticalBias
            int r15 = r0.mStartIndex
            if (r15 != 0) goto L_0x0276
            int r15 = r4.mFirstVerticalStyle
            r19 = r13
            r13 = -1
            if (r15 == r13) goto L_0x0279
            int r14 = r4.mFirstVerticalStyle
            float r15 = r4.mFirstVerticalBias
            goto L_0x028d
        L_0x0276:
            r19 = r13
            r13 = -1
        L_0x0279:
            if (r21 == 0) goto L_0x028a
            int r15 = r4.mLastVerticalStyle
            if (r15 == r13) goto L_0x028a
            int r14 = r4.mLastVerticalStyle
            float r15 = r4.mLastVerticalBias
            goto L_0x028d
        L_0x028a:
            r15 = r14
            r14 = r19
        L_0x028d:
            r11.Oooo0OO = r14
            r11.Oooo0 = r15
            goto L_0x0293
        L_0x0292:
            r13 = -1
        L_0x0293:
            int r14 = r1 + -1
            if (r3 != r14) goto L_0x02a0
            oOOO0O0O.o000O0o0.DxDJysLV5r r14 = r0.mBottom
            int r15 = r0.mPaddingBottom
            oOOO0O0O.o000O0o0.DxDJysLV5r r13 = r11.OooOOOo
            r11.R7N8DF4OVS(r13, r14, r15)
        L_0x02a0:
            if (r10 == 0) goto L_0x02ca
            int r13 = r4.mVerticalGap
            oOOO0O0O.o000O0o0.DxDJysLV5r r10 = r10.OooOOOo
            r12.HISPj7KHQ7(r10, r13)
            if (r3 != r8) goto L_0x02b7
            int r13 = r0.mPaddingTop
            boolean r14 = r12.OooO0O0()
            if (r14 == 0) goto L_0x02b7
            r12.BsUTWEAMAI = r13
        L_0x02b7:
            r13 = 0
            r10.HISPj7KHQ7(r12, r13)
            r12 = 1
            int r13 = r9 + 1
            if (r3 != r13) goto L_0x02ca
            int r12 = r0.mPaddingBottom
            boolean r13 = r10.OooO0O0()
            if (r13 == 0) goto L_0x02ca
            r10.BsUTWEAMAI = r12
        L_0x02ca:
            if (r11 == r2) goto L_0x02f0
            oOOO0O0O.o000O0o0.DxDJysLV5r r10 = r11.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r11.OooOOO0
            r13 = 2
            if (r20 == 0) goto L_0x02f3
            int r14 = r4.mHorizontalAlign
            if (r14 == 0) goto L_0x02ec
            r15 = 1
            if (r14 == r15) goto L_0x02e7
            if (r14 == r13) goto L_0x02df
            goto L_0x02f0
        L_0x02df:
            r13 = 0
            r12.HISPj7KHQ7(r6, r13)
            r10.HISPj7KHQ7(r7, r13)
            goto L_0x02f0
        L_0x02e7:
            r13 = 0
            r12.HISPj7KHQ7(r6, r13)
            goto L_0x02f0
        L_0x02ec:
            r13 = 0
            r10.HISPj7KHQ7(r7, r13)
        L_0x02f0:
            r13 = 0
            r15 = 1
            goto L_0x0323
        L_0x02f3:
            int r14 = r4.mHorizontalAlign
            if (r14 == 0) goto L_0x031e
            r15 = 1
            if (r14 == r15) goto L_0x0319
            if (r14 == r13) goto L_0x0300
        L_0x02fe:
            r13 = 0
            goto L_0x0323
        L_0x0300:
            if (r5 == 0) goto L_0x0311
            oOOO0O0O.o000O0o0.DxDJysLV5r r13 = r0.mLeft
            int r14 = r0.mPaddingLeft
            r12.HISPj7KHQ7(r13, r14)
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r0.mRight
            int r13 = r0.mPaddingRight
            r10.HISPj7KHQ7(r12, r13)
            goto L_0x02fe
        L_0x0311:
            r13 = 0
            r12.HISPj7KHQ7(r6, r13)
            r10.HISPj7KHQ7(r7, r13)
            goto L_0x0323
        L_0x0319:
            r13 = 0
            r10.HISPj7KHQ7(r7, r13)
            goto L_0x0323
        L_0x031e:
            r13 = 0
            r15 = 1
            r12.HISPj7KHQ7(r6, r13)
        L_0x0323:
            r10 = r11
        L_0x0324:
            int r3 = r3 + 1
            goto L_0x0231
        L_0x0328:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0o0.SJowARcXwM.DxDJysLV5r(int, boolean, boolean):void");
    }

    public final void OyIbF7L6XB(int i, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, DxDJysLV5r dxDJysLV5r3, DxDJysLV5r dxDJysLV5r4, int i2, int i3, int i4, int i5, int i6) {
        this.mOrientation = i;
        this.mLeft = dxDJysLV5r;
        this.mTop = dxDJysLV5r2;
        this.mRight = dxDJysLV5r3;
        this.mBottom = dxDJysLV5r4;
        this.mPaddingLeft = i2;
        this.mPaddingTop = i3;
        this.mPaddingRight = i4;
        this.mPaddingBottom = i5;
        this.mMax = i6;
    }

    public final int R7N8DF4OVS() {
        return this.mOrientation == 0 ? this.mWidth - this.Wja3o2vx62.mHorizontalGap : this.mWidth;
    }

    public final void SJowARcXwM(int i) {
        this.mStartIndex = i;
    }

    public final void Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        int i = this.mOrientation;
        int i2 = 0;
        OyIbF7L6XB oyIbF7L6XB = this.Wja3o2vx62;
        if (i == 0) {
            int o0000OO = oyIbF7L6XB.o0000OO(r7n8df4ovs, this.mMax);
            if (r7n8df4ovs.OooOo0o[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.mNbMatchConstraintsWidgets++;
                o0000OO = 0;
            }
            int o000000o = oyIbF7L6XB.mHorizontalGap;
            if (r7n8df4ovs.OooOOO() != 8) {
                i2 = o000000o;
            }
            this.mWidth = o0000OO + i2 + this.mWidth;
            int o0000OO0 = oyIbF7L6XB.o0000OO0(r7n8df4ovs, this.mMax);
            if (this.mBiggest == null || this.HISPj7KHQ7 < o0000OO0) {
                this.mBiggest = r7n8df4ovs;
                this.HISPj7KHQ7 = o0000OO0;
                this.mHeight = o0000OO0;
            }
        } else {
            int o0000OO2 = oyIbF7L6XB.o0000OO(r7n8df4ovs, this.mMax);
            int o0000OO02 = oyIbF7L6XB.o0000OO0(r7n8df4ovs, this.mMax);
            if (r7n8df4ovs.OooOo0o[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.mNbMatchConstraintsWidgets++;
                o0000OO02 = 0;
            }
            int o00000 = oyIbF7L6XB.mVerticalGap;
            if (r7n8df4ovs.OooOOO() != 8) {
                i2 = o00000;
            }
            this.mHeight = o0000OO02 + i2 + this.mHeight;
            if (this.mBiggest == null || this.HISPj7KHQ7 < o0000OO2) {
                this.mBiggest = r7n8df4ovs;
                this.HISPj7KHQ7 = o0000OO2;
                this.mWidth = o0000OO2;
            }
        }
        this.mCount++;
    }

    public final void cWbN6pumKk(int i) {
        OyIbF7L6XB oyIbF7L6XB;
        int i2 = this.mNbMatchConstraintsWidgets;
        if (i2 != 0) {
            int i3 = this.mCount;
            int i4 = i / i2;
            int i5 = 0;
            while (true) {
                oyIbF7L6XB = this.Wja3o2vx62;
                if (i5 >= i3 || this.mStartIndex + i5 >= oyIbF7L6XB.mDisplayedWidgetsCount) {
                    this.mWidth = 0;
                    this.mHeight = 0;
                    this.mBiggest = null;
                    this.HISPj7KHQ7 = 0;
                    int i6 = this.mCount;
                    int i7 = 0;
                } else {
                    R7N8DF4OVS r7n8df4ovs = oyIbF7L6XB.mDisplayedWidgets[this.mStartIndex + i5];
                    if (this.mOrientation == 0) {
                        if (r7n8df4ovs != null) {
                            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
                            if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && r7n8df4ovs.OooO00o == 0) {
                                this.Wja3o2vx62.o0ooOO0(r7n8df4ovs, ConstraintWidget$DimensionBehaviour.FIXED, i4, constraintWidget$DimensionBehaviourArr[1], r7n8df4ovs.OooO0Oo());
                            }
                        }
                    } else if (r7n8df4ovs != null) {
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = r7n8df4ovs.OooOo0o;
                        if (constraintWidget$DimensionBehaviourArr2[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && r7n8df4ovs.OooO0O0 == 0) {
                            this.Wja3o2vx62.o0ooOO0(r7n8df4ovs, constraintWidget$DimensionBehaviourArr2[0], r7n8df4ovs.OooOOOO(), ConstraintWidget$DimensionBehaviour.FIXED, i4);
                        }
                    }
                    i5++;
                }
            }
            this.mWidth = 0;
            this.mHeight = 0;
            this.mBiggest = null;
            this.HISPj7KHQ7 = 0;
            int i62 = this.mCount;
            int i72 = 0;
            while (i72 < i62 && this.mStartIndex + i72 < oyIbF7L6XB.mDisplayedWidgetsCount) {
                R7N8DF4OVS r7n8df4ovs2 = oyIbF7L6XB.mDisplayedWidgets[this.mStartIndex + i72];
                if (this.mOrientation == 0) {
                    int OooOOOO = r7n8df4ovs2.OooOOOO();
                    int o000000o = oyIbF7L6XB.mHorizontalGap;
                    if (r7n8df4ovs2.OooOOO() == 8) {
                        o000000o = 0;
                    }
                    this.mWidth = OooOOOO + o000000o + this.mWidth;
                    int o0000OO0 = oyIbF7L6XB.o0000OO0(r7n8df4ovs2, this.mMax);
                    if (this.mBiggest == null || this.HISPj7KHQ7 < o0000OO0) {
                        this.mBiggest = r7n8df4ovs2;
                        this.HISPj7KHQ7 = o0000OO0;
                        this.mHeight = o0000OO0;
                    }
                } else {
                    int o0000OO = oyIbF7L6XB.o0000OO(r7n8df4ovs2, this.mMax);
                    int o0000OO02 = oyIbF7L6XB.o0000OO0(r7n8df4ovs2, this.mMax);
                    int o00000 = oyIbF7L6XB.mVerticalGap;
                    if (r7n8df4ovs2.OooOOO() == 8) {
                        o00000 = 0;
                    }
                    this.mHeight = o0000OO02 + o00000 + this.mHeight;
                    if (this.mBiggest == null || this.HISPj7KHQ7 < o0000OO) {
                        this.mBiggest = r7n8df4ovs2;
                        this.HISPj7KHQ7 = o0000OO;
                        this.mWidth = o0000OO;
                    }
                }
                i72++;
            }
        }
    }

    public final void eyd3OXAZgV() {
        this.HISPj7KHQ7 = 0;
        this.mBiggest = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mStartIndex = 0;
        this.mCount = 0;
        this.mNbMatchConstraintsWidgets = 0;
    }
}
