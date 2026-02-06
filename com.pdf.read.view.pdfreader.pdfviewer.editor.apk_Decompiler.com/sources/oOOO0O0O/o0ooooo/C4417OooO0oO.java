package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4638OooOo0o;

/* renamed from: oOOO0O0O.o0OOoOo.OooO0oO  reason: case insensitive filesystem */
public final class C4417OooO0oO {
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
    @Nullable
    private C4638OooOo0o spsData;

    public static boolean HISPj7KHQ7(C4417OooO0oO oooO0oO, C4417OooO0oO oooO0oO2) {
        int i;
        int i2;
        boolean z;
        if (!oooO0oO.isComplete) {
            return false;
        }
        if (oooO0oO2.isComplete) {
            C4638OooOo0o oooOo0o = oooO0oO.spsData;
            C3607eyd3OXAZgV.OooO0o0(oooOo0o);
            C4638OooOo0o oooOo0o2 = oooO0oO2.spsData;
            C3607eyd3OXAZgV.OooO0o0(oooOo0o2);
            if (oooO0oO.frameNum == oooO0oO2.frameNum && oooO0oO.picParameterSetId == oooO0oO2.picParameterSetId && oooO0oO.fieldPicFlag == oooO0oO2.fieldPicFlag && ((!oooO0oO.bottomFieldFlagPresent || !oooO0oO2.bottomFieldFlagPresent || oooO0oO.bottomFieldFlag == oooO0oO2.bottomFieldFlag) && ((i = oooO0oO.nalRefIdc) == (i2 = oooO0oO2.nalRefIdc) || !(i == 0 || i2 == 0)))) {
                int i3 = oooOo0o2.OooO0O0;
                int i4 = oooOo0o.OooO0O0;
                if (!(i4 == 0 && i3 == 0 && (oooO0oO.picOrderCntLsb != oooO0oO2.picOrderCntLsb || oooO0oO.deltaPicOrderCntBottom != oooO0oO2.deltaPicOrderCntBottom)) && (!(i4 == 1 && i3 == 1 && (oooO0oO.deltaPicOrderCnt0 != oooO0oO2.deltaPicOrderCnt0 || oooO0oO.deltaPicOrderCnt1 != oooO0oO2.deltaPicOrderCnt1)) && (z = oooO0oO.idrPicFlag) == oooO0oO2.idrPicFlag && (!z || oooO0oO.idrPicId == oooO0oO2.idrPicId))) {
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

    public final void DxDJysLV5r(C4638OooOo0o oooOo0o, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
        this.spsData = oooOo0o;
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4417OooO0oO.eyd3OXAZgV():boolean");
    }
}
