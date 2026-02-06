package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException;
import com.google.common.collect.C4942o00oO0o;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0OOo0O.C4173Oooo0o0;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class Oooo000 extends OooO00o {
    private static final C4184OoooOoO EMPTY_MEDIA_ITEM;
    private static final int PERIOD_COUNT_UNSET = -1;
    private final boolean adjustPeriodTimeOffsets = false;
    private final boolean clipDurations = false;
    private final Map<Object, Long> clippedDurationsUs;
    private final o000OO0O clippedMediaPeriods;
    private final OooO0O0 compositeSequenceableLoaderFactory;
    private final C4516OooOo0O[] mediaSources;
    @Nullable
    private MergingMediaSource$IllegalMergeException mergeError;
    private final ArrayList<C4516OooOo0O> pendingTimelineSources;
    private int periodCount;
    private long[][] periodTimeOffsetsUs;
    private final C4204o00000oO[] timelines;

    static {
        C4173Oooo0o0 oooo0o0 = new C4173Oooo0o0();
        oooo0o0.DxDJysLV5r("MergingMediaSource");
        EMPTY_MEDIA_ITEM = oooo0o0.HISPj7KHQ7();
    }

    public Oooo000(C4516OooOo0O... oooOo0OArr) {
        C4456OooO0O0 oooO0O0 = new C4456OooO0O0(4);
        this.mediaSources = oooOo0OArr;
        this.compositeSequenceableLoaderFactory = oooO0O0;
        this.pendingTimelineSources = new ArrayList<>(Arrays.asList(oooOo0OArr));
        this.periodCount = -1;
        this.timelines = new C4204o00000oO[oooOo0OArr.length];
        this.periodTimeOffsetsUs = new long[0][];
        this.clippedDurationsUs = new HashMap();
        C8275HISPj7KHQ7.OooO(8, "expectedKeys");
        this.clippedMediaPeriods = new C4942o00oO0o(0).HISPj7KHQ7().Wja3o2vx62();
    }

    public final C4513OooOOo0 BsUTWEAMAI(OooOo00 oooOo00, C4678Wja3o2vx62 wja3o2vx62, long j) {
        int length = this.mediaSources.length;
        C4513OooOOo0[] oooOOo0Arr = new C4513OooOOo0[length];
        C4204o00000oO o00000oo = this.timelines[0];
        Object obj = oooOo00.HISPj7KHQ7;
        int Wja3o2vx62 = o00000oo.Wja3o2vx62(obj);
        for (int i = 0; i < length; i++) {
            oooOOo0Arr[i] = this.mediaSources[i].BsUTWEAMAI(oooOo00.Wja3o2vx62(this.timelines[i].OooO0Oo(Wja3o2vx62)), wja3o2vx62, j - this.periodTimeOffsetsUs[Wja3o2vx62][i]);
        }
        C4523OooOooO oooOooO = new C4523OooOooO(this.compositeSequenceableLoaderFactory, this.periodTimeOffsetsUs[Wja3o2vx62], oooOOo0Arr);
        if (!this.clipDurations) {
            return oooOooO;
        }
        Long l = this.clippedDurationsUs.get(obj);
        l.getClass();
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(oooOooO, true, 0, l.longValue());
        this.clippedMediaPeriods.put(obj, dxDJysLV5r);
        return dxDJysLV5r;
    }

    public final void DxDJysLV5r(C4513OooOOo0 oooOOo0) {
        if (this.clipDurations) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) oooOOo0;
            Iterator it2 = this.clippedMediaPeriods.entries().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (((DxDJysLV5r) entry.getValue()).equals(dxDJysLV5r)) {
                    this.clippedMediaPeriods.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            oooOOo0 = dxDJysLV5r.o0000OO0;
        }
        C4523OooOooO oooOooO = (C4523OooOooO) oooOOo0;
        int i = 0;
        while (true) {
            C4516OooOo0O[] oooOo0OArr = this.mediaSources;
            if (i < oooOo0OArr.length) {
                oooOo0OArr[i].DxDJysLV5r(oooOooO.BsUTWEAMAI(i));
                i++;
            } else {
                return;
            }
        }
    }

    public final C4184OoooOoO HISPj7KHQ7() {
        C4516OooOo0O[] oooOo0OArr = this.mediaSources;
        return oooOo0OArr.length > 0 ? oooOo0OArr[0].HISPj7KHQ7() : EMPTY_MEDIA_ITEM;
    }

    public final void OooOO0(C4676Oooo00o oooo00o) {
        super.OooOO0(oooo00o);
        for (int i = 0; i < this.mediaSources.length; i++) {
            OooOo00(Integer.valueOf(i), this.mediaSources[i]);
        }
    }

    public final void OooOOO0() {
        super.OooOOO0();
        Arrays.fill(this.timelines, (Object) null);
        this.periodCount = -1;
        this.mergeError = null;
        this.pendingTimelineSources.clear();
        Collections.addAll(this.pendingTimelineSources, this.mediaSources);
    }

    public final OooOo00 OooOOOo(Object obj, OooOo00 oooOo00) {
        if (((Integer) obj).intValue() == 0) {
            return oooOo00;
        }
        return null;
    }

    public final void OooOOoo(Object obj, C4516OooOo0O oooOo0O, C4204o00000oO o00000oo) {
        C4204o00000oO[] o00000ooArr;
        Integer num = (Integer) obj;
        if (this.mergeError == null) {
            if (this.periodCount == -1) {
                this.periodCount = o00000oo.OyIbF7L6XB();
            } else if (o00000oo.OyIbF7L6XB() != this.periodCount) {
                this.mergeError = new MergingMediaSource$IllegalMergeException(0);
                return;
            }
            if (this.periodTimeOffsetsUs.length == 0) {
                int i = this.periodCount;
                int[] iArr = new int[2];
                iArr[1] = this.timelines.length;
                iArr[0] = i;
                this.periodTimeOffsetsUs = (long[][]) Array.newInstance(Long.TYPE, iArr);
            }
            this.pendingTimelineSources.remove(oooOo0O);
            this.timelines[num.intValue()] = o00000oo;
            if (this.pendingTimelineSources.isEmpty()) {
                if (this.adjustPeriodTimeOffsets) {
                    C4203o00000o0 o00000o0 = new C4203o00000o0();
                    for (int i2 = 0; i2 < this.periodCount; i2++) {
                        long j = -this.timelines[0].cWbN6pumKk(i2, o00000o0, false).o0000Oo0;
                        int i3 = 1;
                        while (true) {
                            C4204o00000oO[] o00000ooArr2 = this.timelines;
                            if (i3 >= o00000ooArr2.length) {
                                break;
                            }
                            this.periodTimeOffsetsUs[i2][i3] = j - (-o00000ooArr2[i3].cWbN6pumKk(i2, o00000o0, false).o0000Oo0);
                            i3++;
                        }
                    }
                }
                C4524OooOooo oooOooo = this.timelines[0];
                if (this.clipDurations) {
                    C4203o00000o0 o00000o02 = new C4203o00000o0();
                    for (int i4 = 0; i4 < this.periodCount; i4++) {
                        long j2 = Long.MIN_VALUE;
                        int i5 = 0;
                        while (true) {
                            o00000ooArr = this.timelines;
                            if (i5 >= o00000ooArr.length) {
                                break;
                            }
                            long j3 = o00000ooArr[i5].cWbN6pumKk(i4, o00000o02, false).o0000OOo;
                            if (j3 != C.TIME_UNSET) {
                                long j4 = j3 + this.periodTimeOffsetsUs[i4][i5];
                                if (j2 == Long.MIN_VALUE || j4 < j2) {
                                    j2 = j4;
                                }
                            }
                            i5++;
                        }
                        Object OooO0Oo = o00000ooArr[0].OooO0Oo(i4);
                        this.clippedDurationsUs.put(OooO0Oo, Long.valueOf(j2));
                        for (DxDJysLV5r dxDJysLV5r : this.clippedMediaPeriods.get(OooO0Oo)) {
                            dxDJysLV5r.o0000OO = 0;
                            dxDJysLV5r.o0000OOO = j2;
                        }
                    }
                    oooOooo = new C4524OooOooo(oooOooo, this.clippedDurationsUs);
                }
                OooOO0O(oooOooo);
            }
        }
    }

    public final void maybeThrowSourceInfoRefreshError() {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.mergeError;
        if (mergingMediaSource$IllegalMergeException == null) {
            super.maybeThrowSourceInfoRefreshError();
            return;
        }
        throw mergingMediaSource$IllegalMergeException;
    }
}
