package oOOO0O0O.oO00oO0;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OoooOOo  reason: case insensitive filesystem */
public final class C7474OoooOOo {
    @NotNull
    public static final C7473OoooOOO Companion = new C7473OoooOOO((C8263OyIbF7L6XB) null);
    @Nullable
    private C7458OooOooo adSize;
    @Nullable
    private final Long adStartTime;
    @Nullable
    private final String advAppId;
    @Nullable
    private final String placementReferenceId;
    @Nullable
    private final List<String> placements;
    @Nullable
    private final String user;

    public C7474OoooOOo() {
        this((List) null, (C7458OooOooo) null, (Long) null, (String) null, (String) null, (String) null, 63, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7474OoooOOo copy$default(C7474OoooOOo ooooOOo, List<String> list, C7458OooOooo oooOooo, Long l, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = ooooOOo.placements;
        }
        if ((i & 2) != 0) {
            oooOooo = ooooOOo.adSize;
        }
        C7458OooOooo oooOooo2 = oooOooo;
        if ((i & 4) != 0) {
            l = ooooOOo.adStartTime;
        }
        Long l2 = l;
        if ((i & 8) != 0) {
            str = ooooOOo.advAppId;
        }
        String str4 = str;
        if ((i & 16) != 0) {
            str2 = ooooOOo.placementReferenceId;
        }
        String str5 = str2;
        if ((i & 32) != 0) {
            str3 = ooooOOo.user;
        }
        return ooooOOo.copy(list, oooOooo2, l2, str4, str5, str3);
    }

    public static /* synthetic */ void getAdSize$annotations() {
    }

    public static /* synthetic */ void getAdStartTime$annotations() {
    }

    public static /* synthetic */ void getAdvAppId$annotations() {
    }

    public static /* synthetic */ void getPlacementReferenceId$annotations() {
    }

    public static final void write$Self(@NotNull C7474OoooOOo ooooOOo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(ooooOOo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || ooooOOo.placements != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, new C8643DxDJysLV5r(o00O0O.HISPj7KHQ7), ooooOOo.placements);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOOo.adSize != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C7455OooOoo.INSTANCE, ooooOOo.adSize);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOOo.adStartTime != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, C8681Oooo0oO.HISPj7KHQ7, ooooOOo.adStartTime);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOOo.advAppId != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, o00O0O.HISPj7KHQ7, ooooOOo.advAppId);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOOo.placementReferenceId != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, o00O0O.HISPj7KHQ7, ooooOOo.placementReferenceId);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOOo.user != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 5, o00O0O.HISPj7KHQ7, ooooOOo.user);
        }
    }

    @Nullable
    public final List<String> component1() {
        return this.placements;
    }

    @Nullable
    public final C7458OooOooo component2() {
        return this.adSize;
    }

    @Nullable
    public final Long component3() {
        return this.adStartTime;
    }

    @Nullable
    public final String component4() {
        return this.advAppId;
    }

    @Nullable
    public final String component5() {
        return this.placementReferenceId;
    }

    @Nullable
    public final String component6() {
        return this.user;
    }

    @NotNull
    public final C7474OoooOOo copy(@Nullable List<String> list, @Nullable C7458OooOooo oooOooo, @Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new C7474OoooOOo(list, oooOooo, l, str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7474OoooOOo)) {
            return false;
        }
        C7474OoooOOo ooooOOo = (C7474OoooOOo) obj;
        return C8255OooO0o0.OooO0o(this.placements, ooooOOo.placements) && C8255OooO0o0.OooO0o(this.adSize, ooooOOo.adSize) && C8255OooO0o0.OooO0o(this.adStartTime, ooooOOo.adStartTime) && C8255OooO0o0.OooO0o(this.advAppId, ooooOOo.advAppId) && C8255OooO0o0.OooO0o(this.placementReferenceId, ooooOOo.placementReferenceId) && C8255OooO0o0.OooO0o(this.user, ooooOOo.user);
    }

    @Nullable
    public final C7458OooOooo getAdSize() {
        return this.adSize;
    }

    @Nullable
    public final Long getAdStartTime() {
        return this.adStartTime;
    }

    @Nullable
    public final String getAdvAppId() {
        return this.advAppId;
    }

    @Nullable
    public final String getPlacementReferenceId() {
        return this.placementReferenceId;
    }

    @Nullable
    public final List<String> getPlacements() {
        return this.placements;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        List<String> list = this.placements;
        int i = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        C7458OooOooo oooOooo = this.adSize;
        int hashCode2 = (hashCode + (oooOooo == null ? 0 : oooOooo.hashCode())) * 31;
        Long l = this.adStartTime;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.advAppId;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placementReferenceId;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.user;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode5 + i;
    }

    public final void setAdSize(@Nullable C7458OooOooo oooOooo) {
        this.adSize = oooOooo;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RequestParam(placements=");
        sb.append(this.placements);
        sb.append(", adSize=");
        sb.append(this.adSize);
        sb.append(", adStartTime=");
        sb.append(this.adStartTime);
        sb.append(", advAppId=");
        sb.append(this.advAppId);
        sb.append(", placementReferenceId=");
        sb.append(this.placementReferenceId);
        sb.append(", user=");
        return OooOOO0.OooO0OO(sb, this.user, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7474OoooOOo(int i, List list, C7458OooOooo oooOooo, Long l, String str, String str2, String str3, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.placements = null;
        } else {
            this.placements = list;
        }
        if ((i & 2) == 0) {
            this.adSize = null;
        } else {
            this.adSize = oooOooo;
        }
        if ((i & 4) == 0) {
            this.adStartTime = null;
        } else {
            this.adStartTime = l;
        }
        if ((i & 8) == 0) {
            this.advAppId = null;
        } else {
            this.advAppId = str;
        }
        if ((i & 16) == 0) {
            this.placementReferenceId = null;
        } else {
            this.placementReferenceId = str2;
        }
        if ((i & 32) == 0) {
            this.user = null;
        } else {
            this.user = str3;
        }
    }

    public C7474OoooOOo(@Nullable List<String> list, @Nullable C7458OooOooo oooOooo, @Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.placements = list;
        this.adSize = oooOooo;
        this.adStartTime = l;
        this.advAppId = str;
        this.placementReferenceId = str2;
        this.user = str3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ C7474OoooOOo(java.util.List r6, oOOO0O0O.oO00oO0.C7458OooOooo r7, java.lang.Long r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7474OoooOOo.<init>(java.util.List, oOOO0O0O.oO00oO0.OooOooo, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
