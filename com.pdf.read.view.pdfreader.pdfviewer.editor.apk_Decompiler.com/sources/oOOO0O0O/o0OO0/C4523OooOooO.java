package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0O.o000000O;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOoo00.OooO;

/* renamed from: oOOO0O0O.o0Oo0.OooOooO  reason: case insensitive filesystem */
public final class C4523OooOooO implements C4513OooOOo0, C4511OooOOOo {
    @Nullable
    private C4511OooOOOo callback;
    private final HashMap<C4552Ooooooo, C4552Ooooooo> childTrackGroupByMergedTrackGroup = new HashMap<>();
    private final ArrayList<C4513OooOOo0> childrenPendingPreparation = new ArrayList<>();
    private C4542OoooOoO compositeSequenceableLoader;
    private final OooO0O0 compositeSequenceableLoaderFactory;
    private C4513OooOOo0[] enabledPeriods;
    private final C4513OooOOo0[] periods;
    private final IdentityHashMap<C4541OoooOo0, Integer> streamPeriodIndices;
    @Nullable
    private o0OoOo0 trackGroups;

    public C4523OooOooO(OooO0O0 oooO0O0, long[] jArr, C4513OooOOo0... oooOOo0Arr) {
        this.compositeSequenceableLoaderFactory = oooO0O0;
        this.periods = oooOOo0Arr;
        ((C4456OooO0O0) oooO0O0).getClass();
        this.compositeSequenceableLoader = new SJowARcXwM(new C4542OoooOoO[0], 13);
        this.streamPeriodIndices = new IdentityHashMap<>();
        this.enabledPeriods = new C4513OooOOo0[0];
        for (int i = 0; i < oooOOo0Arr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.periods[i] = new C4522OooOoo0(oooOOo0Arr[i], j);
            }
        }
    }

    public final C4513OooOOo0 BsUTWEAMAI(int i) {
        C4513OooOOo0 oooOOo0 = this.periods[i];
        return oooOOo0 instanceof C4522OooOoo0 ? ((C4522OooOoo0) oooOOo0).mediaPeriod : oooOOo0;
    }

    public final void DxDJysLV5r(C4511OooOOOo oooOOOo, long j) {
        this.callback = oooOOOo;
        Collections.addAll(this.childrenPendingPreparation, this.periods);
        for (C4513OooOOo0 DxDJysLV5r : this.periods) {
            DxDJysLV5r.DxDJysLV5r(this, j);
        }
    }

    public final void HISPj7KHQ7(C4542OoooOoO ooooOoO) {
        C4513OooOOo0 oooOOo0 = (C4513OooOOo0) ooooOoO;
        C4511OooOOOo oooOOOo = this.callback;
        oooOOOo.getClass();
        oooOOOo.HISPj7KHQ7(this);
    }

    public final void Wja3o2vx62(C4513OooOOo0 oooOOo0) {
        this.childrenPendingPreparation.remove(oooOOo0);
        if (this.childrenPendingPreparation.isEmpty()) {
            int i = 0;
            for (C4513OooOOo0 trackGroups2 : this.periods) {
                i += trackGroups2.getTrackGroups().o0000OO0;
            }
            C4552Ooooooo[] oooooooArr = new C4552Ooooooo[i];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                C4513OooOOo0[] oooOOo0Arr = this.periods;
                if (i2 < oooOOo0Arr.length) {
                    o0OoOo0 trackGroups3 = oooOOo0Arr[i2].getTrackGroups();
                    int i4 = trackGroups3.o0000OO0;
                    int i5 = 0;
                    while (i5 < i4) {
                        C4552Ooooooo HISPj7KHQ7 = trackGroups3.HISPj7KHQ7(i5);
                        C4552Ooooooo HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(i2 + ":" + HISPj7KHQ7.o0000OO);
                        this.childTrackGroupByMergedTrackGroup.put(HISPj7KHQ72, HISPj7KHQ7);
                        oooooooArr[i3] = HISPj7KHQ72;
                        i5++;
                        i3++;
                    }
                    i2++;
                } else {
                    this.trackGroups = new o0OoOo0(oooooooArr);
                    C4511OooOOOo oooOOOo = this.callback;
                    oooOOOo.getClass();
                    oooOOOo.Wja3o2vx62(this);
                    return;
                }
            }
        }
    }

    public final long cWbN6pumKk(long j, o000000O o000000o) {
        C4513OooOOo0[] oooOOo0Arr = this.enabledPeriods;
        return (oooOOo0Arr.length > 0 ? oooOOo0Arr[0] : this.periods[0]).cWbN6pumKk(j, o000000o);
    }

    public final boolean continueLoading(long j) {
        if (this.childrenPendingPreparation.isEmpty()) {
            return this.compositeSequenceableLoader.continueLoading(j);
        }
        int size = this.childrenPendingPreparation.size();
        for (int i = 0; i < size; i++) {
            this.childrenPendingPreparation.get(i).continueLoading(j);
        }
        return false;
    }

    public final void discardBuffer(long j, boolean z) {
        for (C4513OooOOo0 discardBuffer : this.enabledPeriods) {
            discardBuffer.discardBuffer(j, z);
        }
    }

    public final long eyd3OXAZgV(OooO[] oooOArr, boolean[] zArr, C4541OoooOo0[] ooooOo0Arr, boolean[] zArr2, long j) {
        Integer num;
        OooO[] oooOArr2 = oooOArr;
        C4541OoooOo0[] ooooOo0Arr2 = ooooOo0Arr;
        int[] iArr = new int[oooOArr2.length];
        int[] iArr2 = new int[oooOArr2.length];
        int i = 0;
        while (true) {
            num = 0;
            if (i >= oooOArr2.length) {
                break;
            }
            C4541OoooOo0 ooooOo0 = ooooOo0Arr2[i];
            if (ooooOo0 != null) {
                num = this.streamPeriodIndices.get(ooooOo0);
            }
            iArr[i] = num == null ? -1 : num.intValue();
            iArr2[i] = -1;
            OooO oooO = oooOArr2[i];
            if (oooO != null) {
                C4552Ooooooo ooooooo = this.childTrackGroupByMergedTrackGroup.get(oooO.getTrackGroup());
                ooooooo.getClass();
                int i2 = 0;
                while (true) {
                    C4513OooOOo0[] oooOOo0Arr = this.periods;
                    if (i2 >= oooOOo0Arr.length) {
                        break;
                    } else if (oooOOo0Arr[i2].getTrackGroups().Wja3o2vx62(ooooooo) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            i++;
        }
        this.streamPeriodIndices.clear();
        int length = oooOArr2.length;
        C4541OoooOo0[] ooooOo0Arr3 = new C4541OoooOo0[length];
        C4541OoooOo0[] ooooOo0Arr4 = new C4541OoooOo0[oooOArr2.length];
        OooO[] oooOArr3 = new OooO[oooOArr2.length];
        ArrayList arrayList = new ArrayList(this.periods.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.periods.length) {
            for (int i4 = 0; i4 < oooOArr2.length; i4++) {
                ooooOo0Arr4[i4] = iArr[i4] == i3 ? ooooOo0Arr2[i4] : num;
                if (iArr2[i4] == i3) {
                    OooO oooO2 = oooOArr2[i4];
                    oooO2.getClass();
                    C4552Ooooooo ooooooo2 = this.childTrackGroupByMergedTrackGroup.get(oooO2.getTrackGroup());
                    ooooooo2.getClass();
                    oooOArr3[i4] = new C4520OooOoOO(oooO2, ooooooo2);
                } else {
                    oooOArr3[i4] = num;
                }
            }
            int i5 = i3;
            ArrayList arrayList2 = arrayList;
            OooO[] oooOArr4 = oooOArr3;
            long eyd3OXAZgV = this.periods[i3].eyd3OXAZgV(oooOArr3, zArr, ooooOo0Arr4, zArr2, j2);
            if (i5 == 0) {
                j2 = eyd3OXAZgV;
            } else if (eyd3OXAZgV != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < oooOArr2.length; i6++) {
                boolean z2 = true;
                if (iArr2[i6] == i5) {
                    C4541OoooOo0 ooooOo02 = ooooOo0Arr4[i6];
                    ooooOo02.getClass();
                    ooooOo0Arr3[i6] = ooooOo0Arr4[i6];
                    this.streamPeriodIndices.put(ooooOo02, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    if (ooooOo0Arr4[i6] != null) {
                        z2 = false;
                    }
                    C3607eyd3OXAZgV.OooO0Oo(z2);
                }
            }
            if (z) {
                arrayList2.add(this.periods[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            oooOArr3 = oooOArr4;
            num = null;
        }
        System.arraycopy(ooooOo0Arr3, 0, ooooOo0Arr2, 0, length);
        C4513OooOOo0[] oooOOo0Arr2 = (C4513OooOOo0[]) arrayList.toArray(new C4513OooOOo0[0]);
        this.enabledPeriods = oooOOo0Arr2;
        ((C4456OooO0O0) this.compositeSequenceableLoaderFactory).getClass();
        this.compositeSequenceableLoader = new SJowARcXwM(oooOOo0Arr2, 13);
        return j2;
    }

    public final long getBufferedPositionUs() {
        return this.compositeSequenceableLoader.getBufferedPositionUs();
    }

    public final long getNextLoadPositionUs() {
        return this.compositeSequenceableLoader.getNextLoadPositionUs();
    }

    public final o0OoOo0 getTrackGroups() {
        o0OoOo0 o0oooo0 = this.trackGroups;
        o0oooo0.getClass();
        return o0oooo0;
    }

    public final boolean isLoading() {
        return this.compositeSequenceableLoader.isLoading();
    }

    public final void maybeThrowPrepareError() {
        for (C4513OooOOo0 maybeThrowPrepareError : this.periods) {
            maybeThrowPrepareError.maybeThrowPrepareError();
        }
    }

    public final long readDiscontinuity() {
        long j = -9223372036854775807L;
        for (C4513OooOOo0 oooOOo0 : this.enabledPeriods) {
            long readDiscontinuity = oooOOo0.readDiscontinuity();
            if (readDiscontinuity != C.TIME_UNSET) {
                if (j == C.TIME_UNSET) {
                    C4513OooOOo0[] oooOOo0Arr = this.enabledPeriods;
                    int length = oooOOo0Arr.length;
                    int i = 0;
                    while (i < length) {
                        C4513OooOOo0 oooOOo02 = oooOOo0Arr[i];
                        if (oooOOo02 == oooOOo0) {
                            break;
                        } else if (oooOOo02.seekToUs(readDiscontinuity) == readDiscontinuity) {
                            i++;
                        } else {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j = readDiscontinuity;
                } else if (readDiscontinuity != j) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (!(j == C.TIME_UNSET || oooOOo0.seekToUs(j) == j)) {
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
            C4513OooOOo0[] oooOOo0Arr = this.enabledPeriods;
            if (i >= oooOOo0Arr.length) {
                return seekToUs;
            }
            if (oooOOo0Arr[i].seekToUs(seekToUs) == seekToUs) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }
}
