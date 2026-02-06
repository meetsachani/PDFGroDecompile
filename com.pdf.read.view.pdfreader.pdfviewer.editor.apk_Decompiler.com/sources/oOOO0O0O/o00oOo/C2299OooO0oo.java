package oOOO0O0O.o00OOO;

import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00O.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OOO.OooO0oo  reason: case insensitive filesystem */
public final class C2299OooO0oo {
    private static final int SLICE_TYPE_ALL_I = 7;
    private static final int SLICE_TYPE_I = 2;
    private boolean bottomFieldFlag;
    private boolean bottomFieldFlagPresent;
    private int deltaPicOrderCnt0;
    private int deltaPicOrderCnt1;
    private int deltaPicOrderCntBottom;
    private boolean fieldPicFlag;
    private int frameNum;
    private boolean hasSliceType;
    private boolean idrPicFlag;
    private int idrPicId;
    private boolean isComplete;
    private int nalRefIdc;
    private int picOrderCntLsb;
    private int picParameterSetId;
    private int sliceType;
    private eyd3OXAZgV spsData;

    public static boolean HISPj7KHQ7(C2299OooO0oo oooO0oo, C2299OooO0oo oooO0oo2) {
        int i;
        int i2;
        boolean z;
        if (!oooO0oo.isComplete) {
            return false;
        }
        if (oooO0oo2.isComplete) {
            eyd3OXAZgV eyd3oxazgv = oooO0oo.spsData;
            C8253OooO0Oo.OooOOOO(eyd3oxazgv);
            eyd3OXAZgV eyd3oxazgv2 = oooO0oo2.spsData;
            C8253OooO0Oo.OooOOOO(eyd3oxazgv2);
            if (oooO0oo.frameNum == oooO0oo2.frameNum && oooO0oo.picParameterSetId == oooO0oo2.picParameterSetId && oooO0oo.fieldPicFlag == oooO0oo2.fieldPicFlag && ((!oooO0oo.bottomFieldFlagPresent || !oooO0oo2.bottomFieldFlagPresent || oooO0oo.bottomFieldFlag == oooO0oo2.bottomFieldFlag) && ((i = oooO0oo.nalRefIdc) == (i2 = oooO0oo2.nalRefIdc) || !(i == 0 || i2 == 0)))) {
                int i3 = eyd3oxazgv2.OooO0Oo;
                int i4 = eyd3oxazgv.OooO0Oo;
                if (!(i4 == 0 && i3 == 0 && (oooO0oo.picOrderCntLsb != oooO0oo2.picOrderCntLsb || oooO0oo.deltaPicOrderCntBottom != oooO0oo2.deltaPicOrderCntBottom)) && (!(i4 == 1 && i3 == 1 && (oooO0oo.deltaPicOrderCnt0 != oooO0oo2.deltaPicOrderCnt0 || oooO0oo.deltaPicOrderCnt1 != oooO0oo2.deltaPicOrderCnt1)) && (z = oooO0oo.idrPicFlag) == oooO0oo2.idrPicFlag && (!z || oooO0oo.idrPicId == oooO0oo2.idrPicId))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void BsUTWEAMAI(int i) {
        this.sliceType = i;
        this.hasSliceType = true;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
        this.spsData = eyd3oxazgv;
        this.nalRefIdc = i;
        this.sliceType = i2;
        this.frameNum = i3;
        this.picParameterSetId = i4;
        this.fieldPicFlag = z;
        this.bottomFieldFlagPresent = z2;
        this.bottomFieldFlag = z3;
        this.idrPicFlag = z4;
        this.idrPicId = i5;
        this.picOrderCntLsb = i6;
        this.deltaPicOrderCntBottom = i7;
        this.deltaPicOrderCnt0 = i8;
        this.deltaPicOrderCnt1 = i9;
        this.isComplete = true;
        this.hasSliceType = true;
    }

    public final void Wja3o2vx62() {
        this.hasSliceType = false;
        this.isComplete = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r2.sliceType;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean eyd3OXAZgV() {
        /*
            r2 = this;
            boolean r0 = r2.hasSliceType
            if (r0 == 0) goto L_0x000e
            int r0 = r2.sliceType
            r1 = 7
            if (r0 == r1) goto L_0x000c
            r1 = 2
            if (r0 != r1) goto L_0x000e
        L_0x000c:
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.C2299OooO0oo.eyd3OXAZgV():boolean");
    }
}
