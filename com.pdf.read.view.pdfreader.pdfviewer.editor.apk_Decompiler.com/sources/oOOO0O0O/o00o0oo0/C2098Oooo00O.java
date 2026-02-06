package oOOO0O0O.o00O0OO0;

import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.C4924OoooOoO;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00o0.C1964OooOO0o;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;
import oOOO0O0O.o00O00o0.o00Ooo;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OO0.Oooo00O  reason: case insensitive filesystem */
public final class C2098Oooo00O implements C2089OooOo0o, C2088OooOo0O {
    private C2088OooOo0O callback;
    private final HashMap<o000oOoO, o000oOoO> childTrackGroupByMergedTrackGroup = new HashMap<>();
    private final ArrayList<C2089OooOo0o> childrenPendingPreparation = new ArrayList<>();
    private C2118OooooO0 compositeSequenceableLoader;
    private final C2078OooO0Oo compositeSequenceableLoaderFactory;
    private C2089OooOo0o[] enabledPeriods;
    private final C2089OooOo0o[] periods;
    private final IdentityHashMap<C2117Ooooo0o, Integer> streamPeriodIndices;
    private C2126o00ooo trackGroups;

    public C2098Oooo00O(C2078OooO0Oo oooO0Oo, long[] jArr, C2089OooOo0o... oooOo0oArr) {
        this.compositeSequenceableLoaderFactory = oooO0Oo;
        this.periods = oooOo0oArr;
        ((C1303OooOO0o) oooO0Oo).getClass();
        this.compositeSequenceableLoader = new OooO0OO(ImmutableList.of(), ImmutableList.of());
        this.streamPeriodIndices = new IdentityHashMap<>();
        this.enabledPeriods = new C2089OooOo0o[0];
        for (int i = 0; i < oooOo0oArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.periods[i] = new o00Ooo(oooOo0oArr[i], j);
            }
        }
    }

    public final long BsUTWEAMAI(C2135OooOO0o[] oooOO0oArr, boolean[] zArr, C2117Ooooo0o[] ooooo0oArr, boolean[] zArr2, long j) {
        Integer num;
        C2135OooOO0o[] oooOO0oArr2 = oooOO0oArr;
        C2117Ooooo0o[] ooooo0oArr2 = ooooo0oArr;
        int[] iArr = new int[oooOO0oArr2.length];
        int[] iArr2 = new int[oooOO0oArr2.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            num = 0;
            if (i2 >= oooOO0oArr2.length) {
                break;
            }
            C2117Ooooo0o ooooo0o = ooooo0oArr2[i2];
            if (ooooo0o != null) {
                num = this.streamPeriodIndices.get(ooooo0o);
            }
            iArr[i2] = num == null ? -1 : num.intValue();
            C2135OooOO0o oooOO0o = oooOO0oArr2[i2];
            if (oooOO0o != null) {
                String str = oooOO0o.getTrackGroup().Wja3o2vx62;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        this.streamPeriodIndices.clear();
        int length = oooOO0oArr2.length;
        C2117Ooooo0o[] ooooo0oArr3 = new C2117Ooooo0o[length];
        C2117Ooooo0o[] ooooo0oArr4 = new C2117Ooooo0o[oooOO0oArr2.length];
        C2135OooOO0o[] oooOO0oArr3 = new C2135OooOO0o[oooOO0oArr2.length];
        ArrayList arrayList = new ArrayList(this.periods.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.periods.length) {
            for (int i4 = i; i4 < oooOO0oArr2.length; i4++) {
                ooooo0oArr4[i4] = iArr[i4] == i3 ? ooooo0oArr2[i4] : num;
                if (iArr2[i4] == i3) {
                    C2135OooOO0o oooOO0o2 = oooOO0oArr2[i4];
                    oooOO0o2.getClass();
                    o000oOoO o000oooo = this.childTrackGroupByMergedTrackGroup.get(oooOO0o2.getTrackGroup());
                    o000oooo.getClass();
                    oooOO0oArr3[i4] = new Oooo000(oooOO0o2, o000oooo);
                } else {
                    oooOO0oArr3[i4] = num;
                }
            }
            int i5 = i3;
            ArrayList arrayList2 = arrayList;
            C2135OooOO0o[] oooOO0oArr4 = oooOO0oArr3;
            long BsUTWEAMAI = this.periods[i3].BsUTWEAMAI(oooOO0oArr3, zArr, ooooo0oArr4, zArr2, j2);
            if (i5 == 0) {
                j2 = BsUTWEAMAI;
            } else if (BsUTWEAMAI != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < oooOO0oArr2.length; i6++) {
                boolean z2 = true;
                if (iArr2[i6] == i5) {
                    C2117Ooooo0o ooooo0o2 = ooooo0oArr4[i6];
                    ooooo0o2.getClass();
                    ooooo0oArr3[i6] = ooooo0oArr4[i6];
                    this.streamPeriodIndices.put(ooooo0o2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    if (ooooo0oArr4[i6] != null) {
                        z2 = false;
                    }
                    C8253OooO0Oo.OooOOO0(z2);
                }
            }
            if (z) {
                arrayList2.add(this.periods[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            oooOO0oArr3 = oooOO0oArr4;
            i = 0;
            num = null;
        }
        int i7 = i;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(ooooo0oArr3, i7, ooooo0oArr2, i7, length);
        this.enabledPeriods = (C2089OooOo0o[]) arrayList3.toArray(new C2089OooOo0o[i7]);
        C2078OooO0Oo oooO0Oo = this.compositeSequenceableLoaderFactory;
        AbstractList OooOo0 = C4924OoooOoO.OooOo0(arrayList3, new C1964OooOO0o(2));
        ((C1303OooOO0o) oooO0Oo).getClass();
        this.compositeSequenceableLoader = new OooO0OO(arrayList3, OooOo0);
        return j2;
    }

    public final void DxDJysLV5r(C2118OooooO0 oooooO0) {
        C2089OooOo0o oooOo0o = (C2089OooOo0o) oooooO0;
        C2088OooOo0O oooOo0O = this.callback;
        oooOo0O.getClass();
        oooOo0O.DxDJysLV5r(this);
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
        if (this.childrenPendingPreparation.isEmpty()) {
            return this.compositeSequenceableLoader.HISPj7KHQ7(oooo0oO);
        }
        int size = this.childrenPendingPreparation.size();
        for (int i = 0; i < size; i++) {
            this.childrenPendingPreparation.get(i).HISPj7KHQ7(oooo0oO);
        }
        return false;
    }

    public final long R7N8DF4OVS(long j, o00Ooo o00ooo) {
        C2089OooOo0o[] oooOo0oArr = this.enabledPeriods;
        return (oooOo0oArr.length > 0 ? oooOo0oArr[0] : this.periods[0]).R7N8DF4OVS(j, o00ooo);
    }

    public final void Wja3o2vx62(C2088OooOo0O oooOo0O, long j) {
        this.callback = oooOo0O;
        Collections.addAll(this.childrenPendingPreparation, this.periods);
        for (C2089OooOo0o Wja3o2vx62 : this.periods) {
            Wja3o2vx62.Wja3o2vx62(this, j);
        }
    }

    public final C2089OooOo0o cWbN6pumKk(int i) {
        C2089OooOo0o oooOo0o = this.periods[i];
        return oooOo0o instanceof o00Ooo ? ((o00Ooo) oooOo0o).cWbN6pumKk() : oooOo0o;
    }

    public final void discardBuffer(long j, boolean z) {
        for (C2089OooOo0o discardBuffer : this.enabledPeriods) {
            discardBuffer.discardBuffer(j, z);
        }
    }

    public final void eyd3OXAZgV(C2089OooOo0o oooOo0o) {
        this.childrenPendingPreparation.remove(oooOo0o);
        if (this.childrenPendingPreparation.isEmpty()) {
            int i = 0;
            for (C2089OooOo0o trackGroups2 : this.periods) {
                i += trackGroups2.getTrackGroups().HISPj7KHQ7;
            }
            o000oOoO[] o000ooooArr = new o000oOoO[i];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                C2089OooOo0o[] oooOo0oArr = this.periods;
                if (i2 < oooOo0oArr.length) {
                    C2126o00ooo trackGroups3 = oooOo0oArr[i2].getTrackGroups();
                    int i4 = trackGroups3.HISPj7KHQ7;
                    int i5 = 0;
                    while (i5 < i4) {
                        o000oOoO HISPj7KHQ7 = trackGroups3.HISPj7KHQ7(i5);
                        Wja3o2vx62[] wja3o2vx62Arr = new Wja3o2vx62[HISPj7KHQ7.HISPj7KHQ7];
                        for (int i6 = 0; i6 < HISPj7KHQ7.HISPj7KHQ7; i6++) {
                            Wja3o2vx62 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(i6);
                            HISPj7KHQ72.getClass();
                            OooOO0O oooOO0O = new OooOO0O(HISPj7KHQ72);
                            StringBuilder sb = new StringBuilder();
                            sb.append(i2);
                            sb.append(":");
                            String str = HISPj7KHQ72.HISPj7KHQ7;
                            if (str == null) {
                                str = "";
                            }
                            sb.append(str);
                            oooOO0O.OoooO0(sb.toString());
                            wja3o2vx62Arr[i6] = new Wja3o2vx62(oooOO0O);
                        }
                        o000oOoO o000oooo = new o000oOoO(i2 + ":" + HISPj7KHQ7.Wja3o2vx62, wja3o2vx62Arr);
                        this.childTrackGroupByMergedTrackGroup.put(o000oooo, HISPj7KHQ7);
                        o000ooooArr[i3] = o000oooo;
                        i5++;
                        i3++;
                    }
                    i2++;
                } else {
                    this.trackGroups = new C2126o00ooo(o000ooooArr);
                    C2088OooOo0O oooOo0O = this.callback;
                    oooOo0O.getClass();
                    oooOo0O.eyd3OXAZgV(this);
                    return;
                }
            }
        }
    }

    public final long getBufferedPositionUs() {
        return this.compositeSequenceableLoader.getBufferedPositionUs();
    }

    public final long getNextLoadPositionUs() {
        return this.compositeSequenceableLoader.getNextLoadPositionUs();
    }

    public final C2126o00ooo getTrackGroups() {
        C2126o00ooo o00ooo = this.trackGroups;
        o00ooo.getClass();
        return o00ooo;
    }

    public final boolean isLoading() {
        return this.compositeSequenceableLoader.isLoading();
    }

    public final void maybeThrowPrepareError() {
        for (C2089OooOo0o maybeThrowPrepareError : this.periods) {
            maybeThrowPrepareError.maybeThrowPrepareError();
        }
    }

    public final long readDiscontinuity() {
        long j = -9223372036854775807L;
        for (C2089OooOo0o oooOo0o : this.enabledPeriods) {
            long readDiscontinuity = oooOo0o.readDiscontinuity();
            if (readDiscontinuity != C.TIME_UNSET) {
                if (j == C.TIME_UNSET) {
                    C2089OooOo0o[] oooOo0oArr = this.enabledPeriods;
                    int length = oooOo0oArr.length;
                    int i = 0;
                    while (i < length) {
                        C2089OooOo0o oooOo0o2 = oooOo0oArr[i];
                        if (oooOo0o2 == oooOo0o) {
                            break;
                        } else if (oooOo0o2.seekToUs(readDiscontinuity) == readDiscontinuity) {
                            i++;
                        } else {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j = readDiscontinuity;
                } else if (readDiscontinuity != j) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (!(j == C.TIME_UNSET || oooOo0o.seekToUs(j) == j)) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j;
    }

    public final void reevaluateBuffer(long j) {
        this.compositeSequenceableLoader.reevaluateBuffer(j);
    }

    public final long seekToUs(long j) {
        long seekToUs = this.enabledPeriods[0].seekToUs(j);
        int i = 1;
        while (true) {
            C2089OooOo0o[] oooOo0oArr = this.enabledPeriods;
            if (i >= oooOo0oArr.length) {
                return seekToUs;
            }
            if (oooOo0oArr[i].seekToUs(seekToUs) == seekToUs) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }
}
