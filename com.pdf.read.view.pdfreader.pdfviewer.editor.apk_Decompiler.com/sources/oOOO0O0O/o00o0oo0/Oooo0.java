package oOOO0O0O.o00O0OO0;

import androidx.media3.exoplayer.source.MergingMediaSource$IllegalMergeException;
import com.google.common.collect.C4942o00oO0o;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.OooOOOO;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class Oooo0 extends OooO00o {
    private static final int PERIOD_COUNT_UNSET = -1;
    private static final C1881OooOoo PLACEHOLDER_MEDIA_ITEM;
    private final boolean adjustPeriodTimeOffsets = false;
    private final boolean clipDurations = false;
    private final Map<Object, Long> clippedDurationsUs;
    private final o000OO0O clippedMediaPeriods;
    private final C2078OooO0Oo compositeSequenceableLoaderFactory;
    private final C2092OooOoOO[] mediaSources;
    private MergingMediaSource$IllegalMergeException mergeError;
    private final ArrayList<C2092OooOoOO> pendingTimelineSources;
    private int periodCount;
    private long[][] periodTimeOffsetsUs;
    private final C1898OoooOO0[] timelines;

    static {
        OooOOOO oooOOOO = new OooOOOO();
        oooOOOO.eyd3OXAZgV("MergingMediaSource");
        PLACEHOLDER_MEDIA_ITEM = oooOOOO.HISPj7KHQ7();
    }

    public Oooo0(C2092OooOoOO... oooOoOOArr) {
        C1303OooOO0o oooOO0o = new C1303OooOO0o(24);
        this.mediaSources = oooOoOOArr;
        this.compositeSequenceableLoaderFactory = oooOO0o;
        this.pendingTimelineSources = new ArrayList<>(Arrays.asList(oooOoOOArr));
        this.periodCount = -1;
        this.timelines = new C1898OoooOO0[oooOoOOArr.length];
        this.periodTimeOffsetsUs = new long[0][];
        this.clippedDurationsUs = new HashMap();
        C8275HISPj7KHQ7.OooO(8, "expectedKeys");
        this.clippedMediaPeriods = new C4942o00oO0o(0).HISPj7KHQ7().Wja3o2vx62();
    }

    public final C2089OooOo0o BsUTWEAMAI(C2091OooOoO0 oooOoO0, C2164Wja3o2vx62 wja3o2vx62, long j) {
        int length = this.mediaSources.length;
        C2089OooOo0o[] oooOo0oArr = new C2089OooOo0o[length];
        C1898OoooOO0 ooooOO0 = this.timelines[0];
        Object obj = oooOoO0.HISPj7KHQ7;
        int Wja3o2vx62 = ooooOO0.Wja3o2vx62(obj);
        for (int i = 0; i < length; i++) {
            oooOo0oArr[i] = this.mediaSources[i].BsUTWEAMAI(oooOoO0.HISPj7KHQ7(this.timelines[i].OooO0Oo(Wja3o2vx62)), wja3o2vx62, j - this.periodTimeOffsetsUs[Wja3o2vx62][i]);
        }
        C2098Oooo00O oooo00O = new C2098Oooo00O(this.compositeSequenceableLoaderFactory, this.periodTimeOffsetsUs[Wja3o2vx62], oooOo0oArr);
        if (!this.clipDurations) {
            return oooo00O;
        }
        Long l = this.clippedDurationsUs.get(obj);
        l.getClass();
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(oooo00O, true, 0, l.longValue());
        this.clippedMediaPeriods.put(obj, dxDJysLV5r);
        return dxDJysLV5r;
    }

    public final void DxDJysLV5r(C2089OooOo0o oooOo0o) {
        if (this.clipDurations) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) oooOo0o;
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
            oooOo0o = dxDJysLV5r.o0000OO0;
        }
        C2098Oooo00O oooo00O = (C2098Oooo00O) oooOo0o;
        int i = 0;
        while (true) {
            C2092OooOoOO[] oooOoOOArr = this.mediaSources;
            if (i < oooOoOOArr.length) {
                oooOoOOArr[i].DxDJysLV5r(oooo00O.cWbN6pumKk(i));
                i++;
            } else {
                return;
            }
        }
    }

    public final C1881OooOoo HISPj7KHQ7() {
        C2092OooOoOO[] oooOoOOArr = this.mediaSources;
        return oooOoOOArr.length > 0 ? oooOoOOArr[0].HISPj7KHQ7() : PLACEHOLDER_MEDIA_ITEM;
    }

    public final void OooOO0O(OooOOO0 oooOOO0) {
        super.OooOO0O(oooOOO0);
        for (int i = 0; i < this.mediaSources.length; i++) {
            OooOo0(Integer.valueOf(i), this.mediaSources[i]);
        }
    }

    public final void OooOOO() {
        super.OooOOO();
        Arrays.fill(this.timelines, (Object) null);
        this.periodCount = -1;
        this.mergeError = null;
        this.pendingTimelineSources.clear();
        Collections.addAll(this.pendingTimelineSources, this.mediaSources);
    }

    public final C2091OooOoO0 OooOOo0(Object obj, C2091OooOoO0 oooOoO0) {
        if (((Integer) obj).intValue() == 0) {
            return oooOoO0;
        }
        return null;
    }

    public final void OooOo00(Object obj, C2092OooOoOO oooOoOO, C1898OoooOO0 ooooOO0) {
        C1898OoooOO0[] ooooOO0Arr;
        Integer num = (Integer) obj;
        if (this.mergeError == null) {
            if (this.periodCount == -1) {
                this.periodCount = ooooOO0.OyIbF7L6XB();
            } else if (ooooOO0.OyIbF7L6XB() != this.periodCount) {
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
            this.pendingTimelineSources.remove(oooOoOO);
            this.timelines[num.intValue()] = ooooOO0;
            if (this.pendingTimelineSources.isEmpty()) {
                if (this.adjustPeriodTimeOffsets) {
                    C1897OoooO0O ooooO0O = new C1897OoooO0O();
                    for (int i2 = 0; i2 < this.periodCount; i2++) {
                        long j = -this.timelines[0].cWbN6pumKk(i2, ooooO0O, false).BsUTWEAMAI;
                        int i3 = 1;
                        while (true) {
                            C1898OoooOO0[] ooooOO0Arr2 = this.timelines;
                            if (i3 >= ooooOO0Arr2.length) {
                                break;
                            }
                            this.periodTimeOffsetsUs[i2][i3] = j - (-ooooOO0Arr2[i3].cWbN6pumKk(i2, ooooO0O, false).BsUTWEAMAI);
                            i3++;
                        }
                    }
                }
                C2099Oooo00o oooo00o = this.timelines[0];
                if (this.clipDurations) {
                    C1897OoooO0O ooooO0O2 = new C1897OoooO0O();
                    for (int i4 = 0; i4 < this.periodCount; i4++) {
                        long j2 = Long.MIN_VALUE;
                        int i5 = 0;
                        while (true) {
                            ooooOO0Arr = this.timelines;
                            if (i5 >= ooooOO0Arr.length) {
                                break;
                            }
                            long j3 = ooooOO0Arr[i5].cWbN6pumKk(i4, ooooO0O2, false).DxDJysLV5r;
                            if (j3 != C.TIME_UNSET) {
                                long j4 = j3 + this.periodTimeOffsetsUs[i4][i5];
                                if (j2 == Long.MIN_VALUE || j4 < j2) {
                                    j2 = j4;
                                }
                            }
                            i5++;
                        }
                        Object OooO0Oo = ooooOO0Arr[0].OooO0Oo(i4);
                        this.clippedDurationsUs.put(OooO0Oo, Long.valueOf(j2));
                        for (DxDJysLV5r dxDJysLV5r : this.clippedMediaPeriods.get(OooO0Oo)) {
                            dxDJysLV5r.o0000OO = 0;
                            dxDJysLV5r.o0000OOO = j2;
                        }
                    }
                    oooo00o = new C2099Oooo00o(oooo00o, this.clippedDurationsUs);
                }
                OooOO0o(oooo00o);
            }
        }
    }

    public final void R7N8DF4OVS(C1881OooOoo oooOoo) {
        this.mediaSources[0].R7N8DF4OVS(oooOoo);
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
