package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.o00oO0o  reason: case insensitive filesystem */
public final class C7498o00oO0o {
    @NotNull
    public static final oo000o Companion = new oo000o((C8263OyIbF7L6XB) null);
    @Nullable
    private final String buttonAccept;
    @Nullable
    private final String buttonDeny;
    @Nullable
    private final String consentMessage;
    @Nullable
    private final String consentMessageVersion;
    @Nullable
    private final String consentTitle;
    @Nullable
    private final Boolean isCountryDataProtected;

    public C7498o00oO0o() {
        this((Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7498o00oO0o copy$default(C7498o00oO0o o00oo0o, Boolean bool, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = o00oo0o.isCountryDataProtected;
        }
        if ((i & 2) != 0) {
            str = o00oo0o.consentTitle;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = o00oo0o.consentMessage;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            str3 = o00oo0o.consentMessageVersion;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = o00oo0o.buttonAccept;
        }
        String str9 = str4;
        if ((i & 32) != 0) {
            str5 = o00oo0o.buttonDeny;
        }
        return o00oo0o.copy(bool, str6, str7, str8, str9, str5);
    }

    public static /* synthetic */ void getButtonAccept$annotations() {
    }

    public static /* synthetic */ void getButtonDeny$annotations() {
    }

    public static /* synthetic */ void getConsentMessage$annotations() {
    }

    public static /* synthetic */ void getConsentMessageVersion$annotations() {
    }

    public static /* synthetic */ void getConsentTitle$annotations() {
    }

    public static /* synthetic */ void isCountryDataProtected$annotations() {
    }

    public static final void write$Self(@NotNull C7498o00oO0o o00oo0o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o00oo0o, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o00oo0o.isCountryDataProtected != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C8706cWbN6pumKk.HISPj7KHQ7, o00oo0o.isCountryDataProtected);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00oo0o.consentTitle != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, o00oo0o.consentTitle);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00oo0o.consentMessage != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, o00O0O.HISPj7KHQ7, o00oo0o.consentMessage);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00oo0o.consentMessageVersion != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, o00O0O.HISPj7KHQ7, o00oo0o.consentMessageVersion);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00oo0o.buttonAccept != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, o00O0O.HISPj7KHQ7, o00oo0o.buttonAccept);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00oo0o.buttonDeny != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 5, o00O0O.HISPj7KHQ7, o00oo0o.buttonDeny);
        }
    }

    @Nullable
    public final Boolean component1() {
        return this.isCountryDataProtected;
    }

    @Nullable
    public final String component2() {
        return this.consentTitle;
    }

    @Nullable
    public final String component3() {
        return this.consentMessage;
    }

    @Nullable
    public final String component4() {
        return this.consentMessageVersion;
    }

    @Nullable
    public final String component5() {
        return this.buttonAccept;
    }

    @Nullable
    public final String component6() {
        return this.buttonDeny;
    }

    @NotNull
    public final C7498o00oO0o copy(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        return new C7498o00oO0o(bool, str, str2, str3, str4, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7498o00oO0o)) {
            return false;
        }
        C7498o00oO0o o00oo0o = (C7498o00oO0o) obj;
        return C8255OooO0o0.OooO0o(this.isCountryDataProtected, o00oo0o.isCountryDataProtected) && C8255OooO0o0.OooO0o(this.consentTitle, o00oo0o.consentTitle) && C8255OooO0o0.OooO0o(this.consentMessage, o00oo0o.consentMessage) && C8255OooO0o0.OooO0o(this.consentMessageVersion, o00oo0o.consentMessageVersion) && C8255OooO0o0.OooO0o(this.buttonAccept, o00oo0o.buttonAccept) && C8255OooO0o0.OooO0o(this.buttonDeny, o00oo0o.buttonDeny);
    }

    @Nullable
    public final String getButtonAccept() {
        return this.buttonAccept;
    }

    @Nullable
    public final String getButtonDeny() {
        return this.buttonDeny;
    }

    @Nullable
    public final String getConsentMessage() {
        return this.consentMessage;
    }

    @Nullable
    public final String getConsentMessageVersion() {
        return this.consentMessageVersion;
    }

    @Nullable
    public final String getConsentTitle() {
        return this.consentTitle;
    }

    public int hashCode() {
        Boolean bool = this.isCountryDataProtected;
        int i = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.consentTitle;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.consentMessage;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.consentMessageVersion;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonAccept;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.buttonDeny;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode5 + i;
    }

    @Nullable
    public final Boolean isCountryDataProtected() {
        return this.isCountryDataProtected;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("GDPRSettings(isCountryDataProtected=");
        sb.append(this.isCountryDataProtected);
        sb.append(", consentTitle=");
        sb.append(this.consentTitle);
        sb.append(", consentMessage=");
        sb.append(this.consentMessage);
        sb.append(", consentMessageVersion=");
        sb.append(this.consentMessageVersion);
        sb.append(", buttonAccept=");
        sb.append(this.buttonAccept);
        sb.append(", buttonDeny=");
        return OooOOO0.OooO0OO(sb, this.buttonDeny, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7498o00oO0o(int i, Boolean bool, String str, String str2, String str3, String str4, String str5, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.isCountryDataProtected = null;
        } else {
            this.isCountryDataProtected = bool;
        }
        if ((i & 2) == 0) {
            this.consentTitle = null;
        } else {
            this.consentTitle = str;
        }
        if ((i & 4) == 0) {
            this.consentMessage = null;
        } else {
            this.consentMessage = str2;
        }
        if ((i & 8) == 0) {
            this.consentMessageVersion = null;
        } else {
            this.consentMessageVersion = str3;
        }
        if ((i & 16) == 0) {
            this.buttonAccept = null;
        } else {
            this.buttonAccept = str4;
        }
        if ((i & 32) == 0) {
            this.buttonDeny = null;
        } else {
            this.buttonDeny = str5;
        }
    }

    public C7498o00oO0o(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.isCountryDataProtected = bool;
        this.consentTitle = str;
        this.consentMessage = str2;
        this.consentMessageVersion = str3;
        this.buttonAccept = str4;
        this.buttonDeny = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ C7498o00oO0o(java.lang.Boolean r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r13) {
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7498o00oO0o.<init>(java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
