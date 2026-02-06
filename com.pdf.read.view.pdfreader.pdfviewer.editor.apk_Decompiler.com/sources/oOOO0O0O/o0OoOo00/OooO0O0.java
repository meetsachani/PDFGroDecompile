package oOOO0O0O.o0oOoo00;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

public final class OooO0O0 extends C4848OooO0Oo implements Comparable {
    private final boolean hasCaptionRoleFlags;
    private final boolean isDefault;
    private final boolean isForced;
    private final boolean isWithinRendererCapabilities;
    private final int preferredLanguageIndex;
    private final int preferredLanguageScore;
    private final int preferredRoleFlagsScore;
    private final int selectedAudioLanguageScore;
    private final int selectionEligibility;

    public OooO0O0(int i, C4552Ooooooo ooooooo, int i2, C4858SJowARcXwM sJowARcXwM, int i3, String str) {
        super(i, i2, ooooooo);
        int i4;
        int i5 = 0;
        this.isWithinRendererCapabilities = OooO0o.OooO0o(i3, false);
        int i6 = this.o0000OOo.o0000OOo & (~sJowARcXwM.o000Ooo);
        this.isDefault = (i6 & 1) != 0;
        this.isForced = (i6 & 2) != 0;
        ImmutableList immutableList = sJowARcXwM.o000OoO;
        ImmutableList of = immutableList.isEmpty() ? ImmutableList.of("") : immutableList;
        int i7 = 0;
        while (true) {
            if (i7 >= of.size()) {
                i7 = Integer.MAX_VALUE;
                i4 = 0;
                break;
            }
            i4 = OooO0o.OooO0Oo(this.o0000OOo, (String) of.get(i7), sJowARcXwM.o000O0O);
            if (i4 > 0) {
                break;
            }
            i7++;
        }
        this.preferredLanguageIndex = i7;
        this.preferredLanguageScore = i4;
        int OyIbF7L6XB = OooO0o.OyIbF7L6XB(this.o0000OOo.o0000Oo0, sJowARcXwM.o000O0o);
        this.preferredRoleFlagsScore = OyIbF7L6XB;
        this.hasCaptionRoleFlags = (this.o0000OOo.o0000Oo0 & 1088) != 0;
        int OooO0Oo = OooO0o.OooO0Oo(this.o0000OOo, str, OooO0o.OooO0oo(str) == null);
        this.selectedAudioLanguageScore = OooO0Oo;
        boolean z = i4 > 0 || (immutableList.isEmpty() && OyIbF7L6XB > 0) || this.isDefault || (this.isForced && OooO0Oo > 0);
        if (OooO0o.OooO0o(i3, sJowARcXwM.o000OOO) && z) {
            i5 = 1;
        }
        this.selectionEligibility = i5;
    }

    public final int HISPj7KHQ7() {
        return this.selectionEligibility;
    }

    public final /* bridge */ /* synthetic */ boolean Wja3o2vx62(C4848OooO0Oo oooO0Oo) {
        OooO0O0 oooO0O0 = (OooO0O0) oooO0Oo;
        return false;
    }

    /* renamed from: eyd3OXAZgV */
    public final int compareTo(OooO0O0 oooO0O0) {
        C5193Oooo00o DxDJysLV5r = C5193Oooo00o.OooO00o().cWbN6pumKk(this.isWithinRendererCapabilities, oooO0O0.isWithinRendererCapabilities).R7N8DF4OVS(Integer.valueOf(this.preferredLanguageIndex), Integer.valueOf(oooO0O0.preferredLanguageIndex), o0Oo0oo.natural().reverse()).DxDJysLV5r(this.preferredLanguageScore, oooO0O0.preferredLanguageScore).DxDJysLV5r(this.preferredRoleFlagsScore, oooO0O0.preferredRoleFlagsScore).cWbN6pumKk(this.isDefault, oooO0O0.isDefault).R7N8DF4OVS(Boolean.valueOf(this.isForced), Boolean.valueOf(oooO0O0.isForced), this.preferredLanguageScore == 0 ? o0Oo0oo.natural() : o0Oo0oo.natural().reverse()).DxDJysLV5r(this.selectedAudioLanguageScore, oooO0O0.selectedAudioLanguageScore);
        if (this.preferredRoleFlagsScore == 0) {
            DxDJysLV5r = DxDJysLV5r.SJowARcXwM(this.hasCaptionRoleFlags, oooO0O0.hasCaptionRoleFlags);
        }
        return DxDJysLV5r.OyIbF7L6XB();
    }
}
