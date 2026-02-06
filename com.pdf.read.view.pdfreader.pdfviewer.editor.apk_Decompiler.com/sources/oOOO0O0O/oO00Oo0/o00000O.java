package oOOO0O0O.oO00oO0;

import com.artifex.mupdf.fitz.PDFWidget;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class o00000O {
    @NotNull
    public static final o00000O0 Companion = new o00000O0((C8263OyIbF7L6XB) null);
    @Nullable
    private String amazonAdvertisingId;
    @Nullable
    private String appSetId;
    @Nullable
    private Integer appSetIdScope;
    private float batteryLevel;
    private int batterySaverEnabled;
    @Nullable
    private String batteryState;
    @Nullable
    private String connectionType;
    @Nullable
    private String connectionTypeDetail;
    @Nullable
    private String gaid;
    private boolean isGooglePlayServicesAvailable;
    private boolean isSideloadEnabled;
    private boolean isTv;
    @Nullable
    private String language;
    @Nullable
    private String locale;
    @Nullable
    private Long obt;
    @Nullable
    private Long oit;
    @Nullable
    private Long ort;
    private int sdCardAvailable;
    private int soundEnabled;
    @Nullable
    private String timeZone;
    private float volumeLevel;

    public o00000O() {
        this(false, (String) null, (Integer) null, 0.0f, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, false, 0, false, (String) null, (String) null, (Long) null, (Long) null, (Long) null, 2097151, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ o00000O copy$default(o00000O o00000o, boolean z, String str, Integer num, float f, String str2, int i, String str3, String str4, String str5, String str6, String str7, float f2, int i2, boolean z2, int i3, boolean z3, String str8, String str9, Long l, Long l2, Long l3, int i4, Object obj) {
        o00000O o00000o2 = o00000o;
        int i5 = i4;
        return o00000o.copy((i5 & 1) != 0 ? o00000o2.isGooglePlayServicesAvailable : z, (i5 & 2) != 0 ? o00000o2.appSetId : str, (i5 & 4) != 0 ? o00000o2.appSetIdScope : num, (i5 & 8) != 0 ? o00000o2.batteryLevel : f, (i5 & 16) != 0 ? o00000o2.batteryState : str2, (i5 & 32) != 0 ? o00000o2.batterySaverEnabled : i, (i5 & 64) != 0 ? o00000o2.connectionType : str3, (i5 & 128) != 0 ? o00000o2.connectionTypeDetail : str4, (i5 & 256) != 0 ? o00000o2.locale : str5, (i5 & 512) != 0 ? o00000o2.language : str6, (i5 & 1024) != 0 ? o00000o2.timeZone : str7, (i5 & 2048) != 0 ? o00000o2.volumeLevel : f2, (i5 & 4096) != 0 ? o00000o2.soundEnabled : i2, (i5 & 8192) != 0 ? o00000o2.isTv : z2, (i5 & 16384) != 0 ? o00000o2.sdCardAvailable : i3, (i5 & 32768) != 0 ? o00000o2.isSideloadEnabled : z3, (i5 & 65536) != 0 ? o00000o2.gaid : str8, (i5 & 131072) != 0 ? o00000o2.amazonAdvertisingId : str9, (i5 & 262144) != 0 ? o00000o2.oit : l, (i5 & PDFWidget.PDF_CH_FIELD_IS_SORT) != 0 ? o00000o2.ort : l2, (i5 & 1048576) != 0 ? o00000o2.obt : l3);
    }

    public static /* synthetic */ void getAmazonAdvertisingId$annotations() {
    }

    public static /* synthetic */ void getAppSetId$annotations() {
    }

    public static /* synthetic */ void getAppSetIdScope$annotations() {
    }

    public static /* synthetic */ void getBatteryLevel$annotations() {
    }

    public static /* synthetic */ void getBatterySaverEnabled$annotations() {
    }

    public static /* synthetic */ void getBatteryState$annotations() {
    }

    public static /* synthetic */ void getConnectionType$annotations() {
    }

    public static /* synthetic */ void getConnectionTypeDetail$annotations() {
    }

    public static /* synthetic */ void getGaid$annotations() {
    }

    public static /* synthetic */ void getLanguage$annotations() {
    }

    public static /* synthetic */ void getLocale$annotations() {
    }

    public static /* synthetic */ void getObt$annotations() {
    }

    public static /* synthetic */ void getOit$annotations() {
    }

    public static /* synthetic */ void getOrt$annotations() {
    }

    public static /* synthetic */ void getSdCardAvailable$annotations() {
    }

    public static /* synthetic */ void getSoundEnabled$annotations() {
    }

    public static /* synthetic */ void getTimeZone$annotations() {
    }

    public static /* synthetic */ void getVolumeLevel$annotations() {
    }

    public static /* synthetic */ void isGooglePlayServicesAvailable$annotations() {
    }

    public static /* synthetic */ void isSideloadEnabled$annotations() {
    }

    public static /* synthetic */ void isTv$annotations() {
    }

    public static final void write$Self(@NotNull o00000O o00000o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o00000o, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o00000o.isGooglePlayServicesAvailable) {
            wja3o2vx62.OooOOOo(serialDescriptor, 0, o00000o.isGooglePlayServicesAvailable);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.appSetId != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, o00000o.appSetId);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.appSetIdScope != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, Oooo000.HISPj7KHQ7, o00000o.appSetIdScope);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || !Float.valueOf(o00000o.batteryLevel).equals(Float.valueOf(0.0f))) {
            wja3o2vx62.OooOO0o(serialDescriptor, 3, o00000o.batteryLevel);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.batteryState != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, o00O0O.HISPj7KHQ7, o00000o.batteryState);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.batterySaverEnabled != 0) {
            wja3o2vx62.OooOOO0(5, o00000o.batterySaverEnabled, serialDescriptor);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.connectionType != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 6, o00O0O.HISPj7KHQ7, o00000o.connectionType);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.connectionTypeDetail != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 7, o00O0O.HISPj7KHQ7, o00000o.connectionTypeDetail);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.locale != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 8, o00O0O.HISPj7KHQ7, o00000o.locale);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.language != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 9, o00O0O.HISPj7KHQ7, o00000o.language);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.timeZone != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 10, o00O0O.HISPj7KHQ7, o00000o.timeZone);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || !Float.valueOf(o00000o.volumeLevel).equals(Float.valueOf(0.0f))) {
            wja3o2vx62.OooOO0o(serialDescriptor, 11, o00000o.volumeLevel);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.soundEnabled != 1) {
            wja3o2vx62.OooOOO0(12, o00000o.soundEnabled, serialDescriptor);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.isTv) {
            wja3o2vx62.OooOOOo(serialDescriptor, 13, o00000o.isTv);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.sdCardAvailable != 1) {
            wja3o2vx62.OooOOO0(14, o00000o.sdCardAvailable, serialDescriptor);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.isSideloadEnabled) {
            wja3o2vx62.OooOOOo(serialDescriptor, 15, o00000o.isSideloadEnabled);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.gaid != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 16, o00O0O.HISPj7KHQ7, o00000o.gaid);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.amazonAdvertisingId != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 17, o00O0O.HISPj7KHQ7, o00000o.amazonAdvertisingId);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.oit != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 18, C8681Oooo0oO.HISPj7KHQ7, o00000o.oit);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.ort != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 19, C8681Oooo0oO.HISPj7KHQ7, o00000o.ort);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000o.obt != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 20, C8681Oooo0oO.HISPj7KHQ7, o00000o.obt);
        }
    }

    public final boolean component1() {
        return this.isGooglePlayServicesAvailable;
    }

    @Nullable
    public final String component10() {
        return this.language;
    }

    @Nullable
    public final String component11() {
        return this.timeZone;
    }

    public final float component12() {
        return this.volumeLevel;
    }

    public final int component13() {
        return this.soundEnabled;
    }

    public final boolean component14() {
        return this.isTv;
    }

    public final int component15() {
        return this.sdCardAvailable;
    }

    public final boolean component16() {
        return this.isSideloadEnabled;
    }

    @Nullable
    public final String component17() {
        return this.gaid;
    }

    @Nullable
    public final String component18() {
        return this.amazonAdvertisingId;
    }

    @Nullable
    public final Long component19() {
        return this.oit;
    }

    @Nullable
    public final String component2() {
        return this.appSetId;
    }

    @Nullable
    public final Long component20() {
        return this.ort;
    }

    @Nullable
    public final Long component21() {
        return this.obt;
    }

    @Nullable
    public final Integer component3() {
        return this.appSetIdScope;
    }

    public final float component4() {
        return this.batteryLevel;
    }

    @Nullable
    public final String component5() {
        return this.batteryState;
    }

    public final int component6() {
        return this.batterySaverEnabled;
    }

    @Nullable
    public final String component7() {
        return this.connectionType;
    }

    @Nullable
    public final String component8() {
        return this.connectionTypeDetail;
    }

    @Nullable
    public final String component9() {
        return this.locale;
    }

    @NotNull
    public final o00000O copy(boolean z, @Nullable String str, @Nullable Integer num, float f, @Nullable String str2, int i, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, float f2, int i2, boolean z2, int i3, boolean z3, @Nullable String str8, @Nullable String str9, @Nullable Long l, @Nullable Long l2, @Nullable Long l3) {
        return new o00000O(z, str, num, f, str2, i, str3, str4, str5, str6, str7, f2, i2, z2, i3, z3, str8, str9, l, l2, l3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o00000O)) {
            return false;
        }
        o00000O o00000o = (o00000O) obj;
        return this.isGooglePlayServicesAvailable == o00000o.isGooglePlayServicesAvailable && C8255OooO0o0.OooO0o(this.appSetId, o00000o.appSetId) && C8255OooO0o0.OooO0o(this.appSetIdScope, o00000o.appSetIdScope) && Float.valueOf(this.batteryLevel).equals(Float.valueOf(o00000o.batteryLevel)) && C8255OooO0o0.OooO0o(this.batteryState, o00000o.batteryState) && this.batterySaverEnabled == o00000o.batterySaverEnabled && C8255OooO0o0.OooO0o(this.connectionType, o00000o.connectionType) && C8255OooO0o0.OooO0o(this.connectionTypeDetail, o00000o.connectionTypeDetail) && C8255OooO0o0.OooO0o(this.locale, o00000o.locale) && C8255OooO0o0.OooO0o(this.language, o00000o.language) && C8255OooO0o0.OooO0o(this.timeZone, o00000o.timeZone) && Float.valueOf(this.volumeLevel).equals(Float.valueOf(o00000o.volumeLevel)) && this.soundEnabled == o00000o.soundEnabled && this.isTv == o00000o.isTv && this.sdCardAvailable == o00000o.sdCardAvailable && this.isSideloadEnabled == o00000o.isSideloadEnabled && C8255OooO0o0.OooO0o(this.gaid, o00000o.gaid) && C8255OooO0o0.OooO0o(this.amazonAdvertisingId, o00000o.amazonAdvertisingId) && C8255OooO0o0.OooO0o(this.oit, o00000o.oit) && C8255OooO0o0.OooO0o(this.ort, o00000o.ort) && C8255OooO0o0.OooO0o(this.obt, o00000o.obt);
    }

    @Nullable
    public final String getAmazonAdvertisingId() {
        return this.amazonAdvertisingId;
    }

    @Nullable
    public final String getAppSetId() {
        return this.appSetId;
    }

    @Nullable
    public final Integer getAppSetIdScope() {
        return this.appSetIdScope;
    }

    public final float getBatteryLevel() {
        return this.batteryLevel;
    }

    public final int getBatterySaverEnabled() {
        return this.batterySaverEnabled;
    }

    @Nullable
    public final String getBatteryState() {
        return this.batteryState;
    }

    @Nullable
    public final String getConnectionType() {
        return this.connectionType;
    }

    @Nullable
    public final String getConnectionTypeDetail() {
        return this.connectionTypeDetail;
    }

    @Nullable
    public final String getGaid() {
        return this.gaid;
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final String getLocale() {
        return this.locale;
    }

    @Nullable
    public final Long getObt() {
        return this.obt;
    }

    @Nullable
    public final Long getOit() {
        return this.oit;
    }

    @Nullable
    public final Long getOrt() {
        return this.ort;
    }

    public final int getSdCardAvailable() {
        return this.sdCardAvailable;
    }

    public final int getSoundEnabled() {
        return this.soundEnabled;
    }

    @Nullable
    public final String getTimeZone() {
        return this.timeZone;
    }

    public final float getVolumeLevel() {
        return this.volumeLevel;
    }

    public int hashCode() {
        boolean z = this.isGooglePlayServicesAvailable;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (z ? 1 : 0) * true;
        String str = this.appSetId;
        int i2 = 0;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.appSetIdScope;
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.batteryLevel, (hashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str2 = this.batteryState;
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.batterySaverEnabled, (HISPj7KHQ7 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.connectionType;
        int hashCode2 = (Wja3o2vx62 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.connectionTypeDetail;
        int hashCode3 = (hashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.locale;
        int hashCode4 = (hashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.language;
        int hashCode5 = (hashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.timeZone;
        int Wja3o2vx622 = C0810OooO0o.Wja3o2vx62(this.soundEnabled, C0810OooO0o.HISPj7KHQ7(this.volumeLevel, (hashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31);
        boolean z3 = this.isTv;
        if (z3) {
            z3 = true;
        }
        int Wja3o2vx623 = C0810OooO0o.Wja3o2vx62(this.sdCardAvailable, (Wja3o2vx622 + (z3 ? 1 : 0)) * 31, 31);
        boolean z4 = this.isSideloadEnabled;
        if (!z4) {
            z2 = z4;
        }
        int i3 = (Wja3o2vx623 + (z2 ? 1 : 0)) * 31;
        String str8 = this.gaid;
        int hashCode6 = (i3 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.amazonAdvertisingId;
        int hashCode7 = (hashCode6 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l = this.oit;
        int hashCode8 = (hashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.ort;
        int hashCode9 = (hashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.obt;
        if (l3 != null) {
            i2 = l3.hashCode();
        }
        return hashCode9 + i2;
    }

    public final boolean isGooglePlayServicesAvailable() {
        return this.isGooglePlayServicesAvailable;
    }

    public final boolean isSideloadEnabled() {
        return this.isSideloadEnabled;
    }

    public final boolean isTv() {
        return this.isTv;
    }

    public final void setAmazonAdvertisingId(@Nullable String str) {
        this.amazonAdvertisingId = str;
    }

    public final void setAppSetId(@Nullable String str) {
        this.appSetId = str;
    }

    public final void setAppSetIdScope(@Nullable Integer num) {
        this.appSetIdScope = num;
    }

    public final void setBatteryLevel(float f) {
        this.batteryLevel = f;
    }

    public final void setBatterySaverEnabled(int i) {
        this.batterySaverEnabled = i;
    }

    public final void setBatteryState(@Nullable String str) {
        this.batteryState = str;
    }

    public final void setConnectionType(@Nullable String str) {
        this.connectionType = str;
    }

    public final void setConnectionTypeDetail(@Nullable String str) {
        this.connectionTypeDetail = str;
    }

    public final void setGaid(@Nullable String str) {
        this.gaid = str;
    }

    public final void setGooglePlayServicesAvailable(boolean z) {
        this.isGooglePlayServicesAvailable = z;
    }

    public final void setLanguage(@Nullable String str) {
        this.language = str;
    }

    public final void setLocale(@Nullable String str) {
        this.locale = str;
    }

    public final void setObt(@Nullable Long l) {
        this.obt = l;
    }

    public final void setOit(@Nullable Long l) {
        this.oit = l;
    }

    public final void setOrt(@Nullable Long l) {
        this.ort = l;
    }

    public final void setSdCardAvailable(int i) {
        this.sdCardAvailable = i;
    }

    public final void setSideloadEnabled(boolean z) {
        this.isSideloadEnabled = z;
    }

    public final void setSoundEnabled(int i) {
        this.soundEnabled = i;
    }

    public final void setTimeZone(@Nullable String str) {
        this.timeZone = str;
    }

    public final void setTv(boolean z) {
        this.isTv = z;
    }

    public final void setVolumeLevel(float f) {
        this.volumeLevel = f;
    }

    @NotNull
    public String toString() {
        return "VungleExt(isGooglePlayServicesAvailable=" + this.isGooglePlayServicesAvailable + ", appSetId=" + this.appSetId + ", appSetIdScope=" + this.appSetIdScope + ", batteryLevel=" + this.batteryLevel + ", batteryState=" + this.batteryState + ", batterySaverEnabled=" + this.batterySaverEnabled + ", connectionType=" + this.connectionType + ", connectionTypeDetail=" + this.connectionTypeDetail + ", locale=" + this.locale + ", language=" + this.language + ", timeZone=" + this.timeZone + ", volumeLevel=" + this.volumeLevel + ", soundEnabled=" + this.soundEnabled + ", isTv=" + this.isTv + ", sdCardAvailable=" + this.sdCardAvailable + ", isSideloadEnabled=" + this.isSideloadEnabled + ", gaid=" + this.gaid + ", amazonAdvertisingId=" + this.amazonAdvertisingId + ", oit=" + this.oit + ", ort=" + this.ort + ", obt=" + this.obt + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ o00000O(int i, boolean z, String str, Integer num, float f, String str2, int i2, String str3, String str4, String str5, String str6, String str7, float f2, int i3, boolean z2, int i4, boolean z3, String str8, String str9, Long l, Long l2, Long l3, C8698Oooooo oooooo) {
        int i5 = i;
        if ((i5 & 1) == 0) {
            this.isGooglePlayServicesAvailable = false;
        } else {
            this.isGooglePlayServicesAvailable = z;
        }
        if ((i5 & 2) == 0) {
            this.appSetId = null;
        } else {
            this.appSetId = str;
        }
        if ((i5 & 4) == 0) {
            this.appSetIdScope = null;
        } else {
            this.appSetIdScope = num;
        }
        if ((i5 & 8) == 0) {
            this.batteryLevel = 0.0f;
        } else {
            this.batteryLevel = f;
        }
        if ((i5 & 16) == 0) {
            this.batteryState = null;
        } else {
            this.batteryState = str2;
        }
        if ((i5 & 32) == 0) {
            this.batterySaverEnabled = 0;
        } else {
            this.batterySaverEnabled = i2;
        }
        if ((i5 & 64) == 0) {
            this.connectionType = null;
        } else {
            this.connectionType = str3;
        }
        if ((i5 & 128) == 0) {
            this.connectionTypeDetail = null;
        } else {
            this.connectionTypeDetail = str4;
        }
        if ((i5 & 256) == 0) {
            this.locale = null;
        } else {
            this.locale = str5;
        }
        if ((i5 & 512) == 0) {
            this.language = null;
        } else {
            this.language = str6;
        }
        if ((i5 & 1024) == 0) {
            this.timeZone = null;
        } else {
            this.timeZone = str7;
        }
        if ((i5 & 2048) == 0) {
            this.volumeLevel = 0.0f;
        } else {
            this.volumeLevel = f2;
        }
        if ((i5 & 4096) == 0) {
            this.soundEnabled = 1;
        } else {
            this.soundEnabled = i3;
        }
        if ((i5 & 8192) == 0) {
            this.isTv = false;
        } else {
            this.isTv = z2;
        }
        if ((i5 & 16384) == 0) {
            this.sdCardAvailable = 1;
        } else {
            this.sdCardAvailable = i4;
        }
        if ((32768 & i5) == 0) {
            this.isSideloadEnabled = false;
        } else {
            this.isSideloadEnabled = z3;
        }
        if ((65536 & i5) == 0) {
            this.gaid = null;
        } else {
            this.gaid = str8;
        }
        if ((131072 & i5) == 0) {
            this.amazonAdvertisingId = null;
        } else {
            this.amazonAdvertisingId = str9;
        }
        if ((262144 & i5) == 0) {
            this.oit = null;
        } else {
            this.oit = l;
        }
        if ((524288 & i5) == 0) {
            this.ort = null;
        } else {
            this.ort = l2;
        }
        if ((i5 & 1048576) == 0) {
            this.obt = null;
        } else {
            this.obt = l3;
        }
    }

    public o00000O(boolean z, @Nullable String str, @Nullable Integer num, float f, @Nullable String str2, int i, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, float f2, int i2, boolean z2, int i3, boolean z3, @Nullable String str8, @Nullable String str9, @Nullable Long l, @Nullable Long l2, @Nullable Long l3) {
        this.isGooglePlayServicesAvailable = z;
        this.appSetId = str;
        this.appSetIdScope = num;
        this.batteryLevel = f;
        this.batteryState = str2;
        this.batterySaverEnabled = i;
        this.connectionType = str3;
        this.connectionTypeDetail = str4;
        this.locale = str5;
        this.language = str6;
        this.timeZone = str7;
        this.volumeLevel = f2;
        this.soundEnabled = i2;
        this.isTv = z2;
        this.sdCardAvailable = i3;
        this.isSideloadEnabled = z3;
        this.gaid = str8;
        this.amazonAdvertisingId = str9;
        this.oit = l;
        this.ort = l2;
        this.obt = l3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ o00000O(boolean r23, java.lang.String r24, java.lang.Integer r25, float r26, java.lang.String r27, int r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, float r34, int r35, boolean r36, int r37, boolean r38, java.lang.String r39, java.lang.String r40, java.lang.Long r41, java.lang.Long r42, java.lang.Long r43, int r44, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r45) {
        /*
            r22 = this;
            r0 = r44
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r23
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r24
        L_0x0012:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x0018
            r5 = 0
            goto L_0x001a
        L_0x0018:
            r5 = r25
        L_0x001a:
            r6 = r0 & 8
            r7 = 0
            if (r6 == 0) goto L_0x0021
            r6 = r7
            goto L_0x0023
        L_0x0021:
            r6 = r26
        L_0x0023:
            r8 = r0 & 16
            if (r8 == 0) goto L_0x0029
            r8 = 0
            goto L_0x002b
        L_0x0029:
            r8 = r27
        L_0x002b:
            r9 = r0 & 32
            if (r9 == 0) goto L_0x0031
            r9 = 0
            goto L_0x0033
        L_0x0031:
            r9 = r28
        L_0x0033:
            r10 = r0 & 64
            if (r10 == 0) goto L_0x0039
            r10 = 0
            goto L_0x003b
        L_0x0039:
            r10 = r29
        L_0x003b:
            r11 = r0 & 128(0x80, float:1.794E-43)
            if (r11 == 0) goto L_0x0041
            r11 = 0
            goto L_0x0043
        L_0x0041:
            r11 = r30
        L_0x0043:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L_0x0049
            r12 = 0
            goto L_0x004b
        L_0x0049:
            r12 = r31
        L_0x004b:
            r13 = r0 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L_0x0051
            r13 = 0
            goto L_0x0053
        L_0x0051:
            r13 = r32
        L_0x0053:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L_0x0059
            r14 = 0
            goto L_0x005b
        L_0x0059:
            r14 = r33
        L_0x005b:
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r7 = r34
        L_0x0062:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            r16 = 1
            if (r15 == 0) goto L_0x006b
            r15 = r16
            goto L_0x006d
        L_0x006b:
            r15 = r35
        L_0x006d:
            r2 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r2 == 0) goto L_0x0073
            r2 = 0
            goto L_0x0075
        L_0x0073:
            r2 = r36
        L_0x0075:
            r4 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r16 = r37
        L_0x007c:
            r4 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r0
            if (r4 == 0) goto L_0x0084
            r4 = 0
            goto L_0x0086
        L_0x0084:
            r4 = r38
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r39
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r40
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r41
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b0
            r20 = 0
            goto L_0x00b2
        L_0x00b0:
            r20 = r42
        L_0x00b2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r21
            if (r0 == 0) goto L_0x00ba
            r0 = 0
            goto L_0x00bc
        L_0x00ba:
            r0 = r43
        L_0x00bc:
            r23 = r22
            r24 = r1
            r25 = r3
            r26 = r5
            r27 = r6
            r28 = r8
            r29 = r9
            r30 = r10
            r31 = r11
            r32 = r12
            r33 = r13
            r34 = r14
            r35 = r7
            r36 = r15
            r37 = r2
            r38 = r16
            r39 = r4
            r40 = r17
            r41 = r18
            r42 = r19
            r43 = r20
            r44 = r0
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.o00000O.<init>(boolean, java.lang.String, java.lang.Integer, float, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, float, int, boolean, int, boolean, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
