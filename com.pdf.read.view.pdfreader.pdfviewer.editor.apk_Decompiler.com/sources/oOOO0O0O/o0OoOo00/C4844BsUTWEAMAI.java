package oOOO0O0O.o0oOoo00;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import oOOO0O0O.o00O0OOo.C2139R7N8DF4OVS;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o000OOo;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

/* renamed from: oOOO0O0O.o0oOoo00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4844BsUTWEAMAI extends C4848OooO0Oo implements Comparable {
    private final int bitrate;
    private final int channelCount;
    private final boolean hasMainOrNoRoleFlag;
    private final boolean isDefaultSelectionFlag;
    private final boolean isWithinConstraints;
    private final boolean isWithinRendererCapabilities;
    @Nullable
    private final String language = OooO0o.OooO0oo(this.o0000OOo.o0000OOO);
    private final int localeLanguageMatchIndex;
    private final int localeLanguageScore;
    private final C4858SJowARcXwM parameters;
    private final int preferredLanguageIndex;
    private final int preferredLanguageScore;
    private final int preferredMimeTypeMatchIndex;
    private final int preferredRoleFlagsScore;
    private final int sampleRate;
    private final int selectionEligibility;
    private final boolean usesHardwareAcceleration;
    private final boolean usesPrimaryDecoder;

    public C4844BsUTWEAMAI(int i, C4552Ooooooo ooooooo, int i2, C4858SJowARcXwM sJowARcXwM, int i3, boolean z, C2139R7N8DF4OVS r7n8df4ovs) {
        super(i, i2, ooooooo);
        int i4;
        int i5;
        int i6;
        this.parameters = sJowARcXwM;
        int i7 = 0;
        this.isWithinRendererCapabilities = OooO0o.OooO0o(i3, false);
        int i8 = 0;
        while (true) {
            i4 = Integer.MAX_VALUE;
            if (i8 >= sJowARcXwM.o0000oOo.size()) {
                i5 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            }
            i5 = OooO0o.OooO0Oo(this.o0000OOo, (String) sJowARcXwM.o0000oOo.get(i8), false);
            if (i5 > 0) {
                break;
            }
            i8++;
        }
        this.preferredLanguageIndex = i8;
        this.preferredLanguageScore = i5;
        this.preferredRoleFlagsScore = OooO0o.OyIbF7L6XB(this.o0000OOo.o0000Oo0, sJowARcXwM.o0000oo0);
        Oooo000 oooo000 = this.o0000OOo;
        int i9 = oooo000.o0000Oo0;
        this.hasMainOrNoRoleFlag = i9 == 0 || (i9 & 1) != 0;
        this.isDefaultSelectionFlag = (oooo000.o0000OOo & 1) != 0;
        int i10 = oooo000.o000O00O;
        this.channelCount = i10;
        this.sampleRate = oooo000.o000O0;
        int i11 = oooo000.o0000o0;
        this.bitrate = i11;
        this.isWithinConstraints = (i11 == -1 || i11 <= sJowARcXwM.o000) && (i10 == -1 || i10 <= sJowARcXwM.o0000ooO) && r7n8df4ovs.apply(oooo000);
        String[] OooOOO0 = C4650Oooo0o0.OooOOO0();
        int i12 = 0;
        while (true) {
            if (i12 >= OooOOO0.length) {
                i6 = 0;
                i12 = Integer.MAX_VALUE;
                break;
            }
            i6 = OooO0o.OooO0Oo(this.o0000OOo, OooOOO0[i12], false);
            if (i6 > 0) {
                break;
            }
            i12++;
        }
        this.localeLanguageMatchIndex = i12;
        this.localeLanguageScore = i6;
        int i13 = 0;
        while (true) {
            ImmutableList immutableList = sJowARcXwM.o000O000;
            if (i13 < immutableList.size()) {
                String str = this.o0000OOo.o0000oO0;
                if (str != null && str.equals(immutableList.get(i13))) {
                    i4 = i13;
                    break;
                }
                i13++;
            } else {
                break;
            }
        }
        this.preferredMimeTypeMatchIndex = i4;
        this.usesPrimaryDecoder = o000OOo.HISPj7KHQ7(i3) == 128;
        this.usesHardwareAcceleration = o000OOo.R7N8DF4OVS(i3) == 64;
        if (OooO0o.OooO0o(i3, this.parameters.o000OOO) && (this.isWithinConstraints || this.parameters.o000O0oO)) {
            if (OooO0o.OooO0o(i3, false) && this.isWithinConstraints && this.o0000OOo.o0000o0 != -1) {
                C4858SJowARcXwM sJowARcXwM2 = this.parameters;
                if (!sJowARcXwM2.o000O00 && !sJowARcXwM2.o000Oo0 && (sJowARcXwM2.o000OOoO || !z)) {
                    i7 = 2;
                }
            }
            i7 = 1;
        }
        this.selectionEligibility = i7;
    }

    public final int HISPj7KHQ7() {
        return this.selectionEligibility;
    }

    public final boolean Wja3o2vx62(C4848OooO0Oo oooO0Oo) {
        int i;
        String str;
        int i2;
        C4844BsUTWEAMAI bsUTWEAMAI = (C4844BsUTWEAMAI) oooO0Oo;
        C4858SJowARcXwM sJowARcXwM = this.parameters;
        boolean z = sJowARcXwM.o000OO00;
        Oooo000 oooo000 = bsUTWEAMAI.o0000OOo;
        Oooo000 oooo0002 = this.o0000OOo;
        if ((z || ((i2 = oooo0002.o000O00O) != -1 && i2 == oooo000.o000O00O)) && (sJowARcXwM.o000O0oo || ((str = oooo0002.o0000oO0) != null && TextUtils.equals(str, oooo000.o0000oO0)))) {
            C4858SJowARcXwM sJowARcXwM2 = this.parameters;
            if ((sJowARcXwM2.o000O || ((i = oooo0002.o000O0) != -1 && i == oooo000.o000O0)) && (sJowARcXwM2.o0OoO0o || (this.usesPrimaryDecoder == bsUTWEAMAI.usesPrimaryDecoder && this.usesHardwareAcceleration == bsUTWEAMAI.usesHardwareAcceleration))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: eyd3OXAZgV */
    public final int compareTo(C4844BsUTWEAMAI bsUTWEAMAI) {
        o0Oo0oo reverse = (!this.isWithinConstraints || !this.isWithinRendererCapabilities) ? OooO0o.FORMAT_VALUE_ORDERING.reverse() : OooO0o.FORMAT_VALUE_ORDERING;
        C5193Oooo00o R7N8DF4OVS = C5193Oooo00o.OooO00o().cWbN6pumKk(this.isWithinRendererCapabilities, bsUTWEAMAI.isWithinRendererCapabilities).R7N8DF4OVS(Integer.valueOf(this.preferredLanguageIndex), Integer.valueOf(bsUTWEAMAI.preferredLanguageIndex), o0Oo0oo.natural().reverse()).DxDJysLV5r(this.preferredLanguageScore, bsUTWEAMAI.preferredLanguageScore).DxDJysLV5r(this.preferredRoleFlagsScore, bsUTWEAMAI.preferredRoleFlagsScore).cWbN6pumKk(this.isDefaultSelectionFlag, bsUTWEAMAI.isDefaultSelectionFlag).cWbN6pumKk(this.hasMainOrNoRoleFlag, bsUTWEAMAI.hasMainOrNoRoleFlag).R7N8DF4OVS(Integer.valueOf(this.localeLanguageMatchIndex), Integer.valueOf(bsUTWEAMAI.localeLanguageMatchIndex), o0Oo0oo.natural().reverse()).DxDJysLV5r(this.localeLanguageScore, bsUTWEAMAI.localeLanguageScore).cWbN6pumKk(this.isWithinConstraints, bsUTWEAMAI.isWithinConstraints).R7N8DF4OVS(Integer.valueOf(this.preferredMimeTypeMatchIndex), Integer.valueOf(bsUTWEAMAI.preferredMimeTypeMatchIndex), o0Oo0oo.natural().reverse()).R7N8DF4OVS(Integer.valueOf(this.bitrate), Integer.valueOf(bsUTWEAMAI.bitrate), this.parameters.o000Oo0 ? OooO0o.FORMAT_VALUE_ORDERING.reverse() : OooO0o.NO_ORDER).cWbN6pumKk(this.usesPrimaryDecoder, bsUTWEAMAI.usesPrimaryDecoder).cWbN6pumKk(this.usesHardwareAcceleration, bsUTWEAMAI.usesHardwareAcceleration).R7N8DF4OVS(Integer.valueOf(this.channelCount), Integer.valueOf(bsUTWEAMAI.channelCount), reverse).R7N8DF4OVS(Integer.valueOf(this.sampleRate), Integer.valueOf(bsUTWEAMAI.sampleRate), reverse);
        Integer valueOf = Integer.valueOf(this.bitrate);
        Integer valueOf2 = Integer.valueOf(bsUTWEAMAI.bitrate);
        if (!C4650Oooo0o0.HISPj7KHQ7(this.language, bsUTWEAMAI.language)) {
            reverse = OooO0o.NO_ORDER;
        }
        return R7N8DF4OVS.R7N8DF4OVS(valueOf, valueOf2, reverse).OyIbF7L6XB();
    }
}
