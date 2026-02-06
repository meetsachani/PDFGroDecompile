package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.PDFWidget;
import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oOOooo.C6337eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class DeviceInfo {
    @NotNull
    public static final String BUILD_TYPE_DEBUG = "production Debug";
    @NotNull
    public static final String BUILD_TYPE_RELEASE = "Release";
    @NotNull
    public static final C6337eyd3OXAZgV Companion = new Object();
    @NotNull
    public static final String NETWORK_TYPE_MOBILE = "Mobile";
    @NotNull
    public static final String NETWORK_TYPE_NONE = "None";
    @NotNull
    public static final String NETWORK_TYPE_UNKNOWN = "Unknown";
    @NotNull
    public static final String NETWORK_TYPE_WIFI = "WiFi";
    @NotNull
    private final String androidVersion;
    private final int apiLevel;
    @NotNull
    private final String appName;
    @NotNull
    private final String appVersion;
    private final long appVersionCode;
    private final long availableMemory;
    private final int batteryLevel;
    @NotNull
    private final String buildType;
    @NotNull
    private final String deviceBrand;
    @NotNull
    private final String deviceId;
    @NotNull
    private final String deviceManufacturer;
    @NotNull
    private final String deviceModel;
    private final long firstInstallTime;
    @Nullable
    private final String installSource;
    private final boolean isEmulator;
    private final long lastUpdateTime;
    @NotNull
    private final String locale;
    @NotNull
    private final String networkType;
    @NotNull
    private final String packageName;
    private final float screenDensity;
    @NotNull
    private final String timezone;
    private final long totalMemory;

    public DeviceInfo() {
        this((String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, 0.0f, 0, 0, 0, (String) null, false, (String) null, (String) null, (String) null, (String) null, 0, 0, 4194303, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, long j, String str3, String str4, String str5, String str6, int i, String str7, String str8, float f, long j2, long j3, int i2, String str9, boolean z, String str10, String str11, String str12, String str13, long j4, long j5, int i3, Object obj) {
        DeviceInfo deviceInfo2 = deviceInfo;
        int i4 = i3;
        return deviceInfo.copy((i4 & 1) != 0 ? deviceInfo2.appName : str, (i4 & 2) != 0 ? deviceInfo2.appVersion : str2, (i4 & 4) != 0 ? deviceInfo2.appVersionCode : j, (i4 & 8) != 0 ? deviceInfo2.buildType : str3, (i4 & 16) != 0 ? deviceInfo2.packageName : str4, (i4 & 32) != 0 ? deviceInfo2.deviceModel : str5, (i4 & 64) != 0 ? deviceInfo2.androidVersion : str6, (i4 & 128) != 0 ? deviceInfo2.apiLevel : i, (i4 & 256) != 0 ? deviceInfo2.deviceManufacturer : str7, (i4 & 512) != 0 ? deviceInfo2.deviceBrand : str8, (i4 & 1024) != 0 ? deviceInfo2.screenDensity : f, (i4 & 2048) != 0 ? deviceInfo2.availableMemory : j2, (i4 & 4096) != 0 ? deviceInfo2.totalMemory : j3, (i4 & 8192) != 0 ? deviceInfo2.batteryLevel : i2, (i4 & 16384) != 0 ? deviceInfo2.networkType : str9, (i4 & 32768) != 0 ? deviceInfo2.isEmulator : z, (i4 & 65536) != 0 ? deviceInfo2.deviceId : str10, (i4 & 131072) != 0 ? deviceInfo2.locale : str11, (i4 & 262144) != 0 ? deviceInfo2.timezone : str12, (i4 & PDFWidget.PDF_CH_FIELD_IS_SORT) != 0 ? deviceInfo2.installSource : str13, (i4 & 1048576) != 0 ? deviceInfo2.firstInstallTime : j4, (i4 & 2097152) != 0 ? deviceInfo2.lastUpdateTime : j5);
    }

    @NotNull
    public final String component1() {
        return this.appName;
    }

    @NotNull
    public final String component10() {
        return this.deviceBrand;
    }

    public final float component11() {
        return this.screenDensity;
    }

    public final long component12() {
        return this.availableMemory;
    }

    public final long component13() {
        return this.totalMemory;
    }

    public final int component14() {
        return this.batteryLevel;
    }

    @NotNull
    public final String component15() {
        return this.networkType;
    }

    public final boolean component16() {
        return this.isEmulator;
    }

    @NotNull
    public final String component17() {
        return this.deviceId;
    }

    @NotNull
    public final String component18() {
        return this.locale;
    }

    @NotNull
    public final String component19() {
        return this.timezone;
    }

    @NotNull
    public final String component2() {
        return this.appVersion;
    }

    @Nullable
    public final String component20() {
        return this.installSource;
    }

    public final long component21() {
        return this.firstInstallTime;
    }

    public final long component22() {
        return this.lastUpdateTime;
    }

    public final long component3() {
        return this.appVersionCode;
    }

    @NotNull
    public final String component4() {
        return this.buildType;
    }

    @NotNull
    public final String component5() {
        return this.packageName;
    }

    @NotNull
    public final String component6() {
        return this.deviceModel;
    }

    @NotNull
    public final String component7() {
        return this.androidVersion;
    }

    public final int component8() {
        return this.apiLevel;
    }

    @NotNull
    public final String component9() {
        return this.deviceManufacturer;
    }

    @NotNull
    public final DeviceInfo copy(@NotNull String str, @NotNull String str2, long j, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i, @NotNull String str7, @NotNull String str8, float f, long j2, long j3, int i2, @NotNull String str9, boolean z, @NotNull String str10, @NotNull String str11, @NotNull String str12, @Nullable String str13, long j4, long j5) {
        String str14 = str;
        C8255OooO0o0.OooOOO0(str14, "appName");
        C8255OooO0o0.OooOOO0(str2, "appVersion");
        C8255OooO0o0.OooOOO0(str3, "buildType");
        C8255OooO0o0.OooOOO0(str4, "packageName");
        C8255OooO0o0.OooOOO0(str5, d9.i.l);
        C8255OooO0o0.OooOOO0(str6, "androidVersion");
        C8255OooO0o0.OooOOO0(str7, "deviceManufacturer");
        C8255OooO0o0.OooOOO0(str8, "deviceBrand");
        C8255OooO0o0.OooOOO0(str9, "networkType");
        C8255OooO0o0.OooOOO0(str10, "deviceId");
        C8255OooO0o0.OooOOO0(str11, "locale");
        C8255OooO0o0.OooOOO0(str12, "timezone");
        return new DeviceInfo(str14, str2, j, str3, str4, str5, str6, i, str7, str8, f, j2, j3, i2, str9, z, str10, str11, str12, str13, j4, j5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return C8255OooO0o0.OooO0o(this.appName, deviceInfo.appName) && C8255OooO0o0.OooO0o(this.appVersion, deviceInfo.appVersion) && this.appVersionCode == deviceInfo.appVersionCode && C8255OooO0o0.OooO0o(this.buildType, deviceInfo.buildType) && C8255OooO0o0.OooO0o(this.packageName, deviceInfo.packageName) && C8255OooO0o0.OooO0o(this.deviceModel, deviceInfo.deviceModel) && C8255OooO0o0.OooO0o(this.androidVersion, deviceInfo.androidVersion) && this.apiLevel == deviceInfo.apiLevel && C8255OooO0o0.OooO0o(this.deviceManufacturer, deviceInfo.deviceManufacturer) && C8255OooO0o0.OooO0o(this.deviceBrand, deviceInfo.deviceBrand) && Float.compare(this.screenDensity, deviceInfo.screenDensity) == 0 && this.availableMemory == deviceInfo.availableMemory && this.totalMemory == deviceInfo.totalMemory && this.batteryLevel == deviceInfo.batteryLevel && C8255OooO0o0.OooO0o(this.networkType, deviceInfo.networkType) && this.isEmulator == deviceInfo.isEmulator && C8255OooO0o0.OooO0o(this.deviceId, deviceInfo.deviceId) && C8255OooO0o0.OooO0o(this.locale, deviceInfo.locale) && C8255OooO0o0.OooO0o(this.timezone, deviceInfo.timezone) && C8255OooO0o0.OooO0o(this.installSource, deviceInfo.installSource) && this.firstInstallTime == deviceInfo.firstInstallTime && this.lastUpdateTime == deviceInfo.lastUpdateTime;
    }

    @NotNull
    public final String getAndroidVersion() {
        return this.androidVersion;
    }

    public final int getApiLevel() {
        return this.apiLevel;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    public final long getAppVersionCode() {
        return this.appVersionCode;
    }

    public final long getAvailableMemory() {
        return this.availableMemory;
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    @NotNull
    public final String getBuildType() {
        return this.buildType;
    }

    @NotNull
    public final String getDeviceBrand() {
        return this.deviceBrand;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    @Nullable
    public final String getInstallSource() {
        return this.installSource;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    public final String getNetworkType() {
        return this.networkType;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final float getScreenDensity() {
        return this.screenDensity;
    }

    @NotNull
    public final String getTimezone() {
        return this.timezone;
    }

    public final long getTotalMemory() {
        return this.totalMemory;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.R7N8DF4OVS(OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.batteryLevel, C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.HISPj7KHQ7(this.screenDensity, OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.apiLevel, OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(this.appName.hashCode() * 31, 31, this.appVersion), 31, this.appVersionCode), 31, this.buildType), 31, this.packageName), 31, this.deviceModel), 31, this.androidVersion), 31), 31, this.deviceManufacturer), 31, this.deviceBrand), 31), 31, this.availableMemory), 31, this.totalMemory), 31), 31, this.networkType), 31, this.isEmulator), 31, this.deviceId), 31, this.locale), 31, this.timezone);
        String str = this.installSource;
        return Long.hashCode(this.lastUpdateTime) + C0810OooO0o.DxDJysLV5r((HISPj7KHQ7 + (str == null ? 0 : str.hashCode())) * 31, 31, this.firstInstallTime);
    }

    public final boolean isEmulator() {
        return this.isEmulator;
    }

    @NotNull
    public String toString() {
        String str = this.appName;
        String str2 = this.appVersion;
        long j = this.appVersionCode;
        String str3 = this.buildType;
        String str4 = this.packageName;
        String str5 = this.deviceModel;
        String str6 = this.androidVersion;
        int i = this.apiLevel;
        String str7 = this.deviceManufacturer;
        String str8 = this.deviceBrand;
        float f = this.screenDensity;
        long j2 = this.availableMemory;
        long j3 = this.totalMemory;
        long j4 = j2;
        int i2 = this.batteryLevel;
        String str9 = this.networkType;
        boolean z = this.isEmulator;
        String str10 = this.deviceId;
        String str11 = this.locale;
        String str12 = this.timezone;
        String str13 = this.installSource;
        long j5 = this.firstInstallTime;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("DeviceInfo(appName=", str, ", appVersion=", str2, ", appVersionCode=");
        OooO0oo.append(j);
        OooO0oo.append(", buildType=");
        OooO0oo.append(str3);
        C0810OooO0o.OooOo00(OooO0oo, ", packageName=", str4, ", deviceModel=", str5);
        OooO0oo.append(", androidVersion=");
        OooO0oo.append(str6);
        OooO0oo.append(", apiLevel=");
        OooO0oo.append(i);
        C0810OooO0o.OooOo00(OooO0oo, ", deviceManufacturer=", str7, ", deviceBrand=", str8);
        OooO0oo.append(", screenDensity=");
        OooO0oo.append(f);
        OooO0oo.append(", availableMemory=");
        OooO0oo.append(j4);
        OooOOO0.OooOOo(OooO0oo, ", totalMemory=", j3, ", batteryLevel=");
        OooOOO0.OooOOo0(OooO0oo, i2, ", networkType=", str9, ", isEmulator=");
        OooO0oo.append(z);
        OooO0oo.append(", deviceId=");
        OooO0oo.append(str10);
        OooO0oo.append(", locale=");
        C0810OooO0o.OooOo00(OooO0oo, str11, ", timezone=", str12, ", installSource=");
        OooO0oo.append(str13);
        OooO0oo.append(", firstInstallTime=");
        OooO0oo.append(j5);
        OooO0oo.append(", lastUpdateTime=");
        OooO0oo.append(this.lastUpdateTime);
        OooO0oo.append(")");
        return OooO0oo.toString();
    }

    public DeviceInfo(@NotNull String str, @NotNull String str2, long j, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i, @NotNull String str7, @NotNull String str8, float f, long j2, long j3, int i2, @NotNull String str9, boolean z, @NotNull String str10, @NotNull String str11, @NotNull String str12, @Nullable String str13, long j4, long j5) {
        String str14 = str2;
        String str15 = str3;
        String str16 = str4;
        String str17 = str5;
        String str18 = str6;
        String str19 = str7;
        String str20 = str8;
        String str21 = str9;
        String str22 = str10;
        String str23 = str11;
        String str24 = str12;
        C8255OooO0o0.OooOOO0(str, "appName");
        C8255OooO0o0.OooOOO0(str14, "appVersion");
        C8255OooO0o0.OooOOO0(str15, "buildType");
        C8255OooO0o0.OooOOO0(str16, "packageName");
        C8255OooO0o0.OooOOO0(str17, d9.i.l);
        C8255OooO0o0.OooOOO0(str18, "androidVersion");
        C8255OooO0o0.OooOOO0(str19, "deviceManufacturer");
        C8255OooO0o0.OooOOO0(str20, "deviceBrand");
        C8255OooO0o0.OooOOO0(str21, "networkType");
        C8255OooO0o0.OooOOO0(str22, "deviceId");
        C8255OooO0o0.OooOOO0(str23, "locale");
        C8255OooO0o0.OooOOO0(str24, "timezone");
        this.appName = str;
        this.appVersion = str14;
        this.appVersionCode = j;
        this.buildType = str15;
        this.packageName = str16;
        this.deviceModel = str17;
        this.androidVersion = str18;
        this.apiLevel = i;
        this.deviceManufacturer = str19;
        this.deviceBrand = str20;
        this.screenDensity = f;
        this.availableMemory = j2;
        this.totalMemory = j3;
        this.batteryLevel = i2;
        this.networkType = str21;
        this.isEmulator = z;
        this.deviceId = str22;
        this.locale = str23;
        this.timezone = str24;
        this.installSource = str13;
        this.firstInstallTime = j4;
        this.lastUpdateTime = j5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DeviceInfo(java.lang.String r29, java.lang.String r30, long r31, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, java.lang.String r38, java.lang.String r39, float r40, long r41, long r43, int r45, java.lang.String r46, boolean r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, long r52, long r54, int r56, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r57) {
        /*
            r28 = this;
            r0 = r56
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r29
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r30
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x001b
            r7 = 0
            goto L_0x001d
        L_0x001b:
            r7 = r31
        L_0x001d:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0023
            r4 = r2
            goto L_0x0025
        L_0x0023:
            r4 = r33
        L_0x0025:
            r9 = r0 & 16
            if (r9 == 0) goto L_0x002b
            r9 = r2
            goto L_0x002d
        L_0x002b:
            r9 = r34
        L_0x002d:
            r10 = r0 & 32
            if (r10 == 0) goto L_0x0033
            r10 = r2
            goto L_0x0035
        L_0x0033:
            r10 = r35
        L_0x0035:
            r11 = r0 & 64
            if (r11 == 0) goto L_0x003b
            r11 = r2
            goto L_0x003d
        L_0x003b:
            r11 = r36
        L_0x003d:
            r12 = r0 & 128(0x80, float:1.794E-43)
            if (r12 == 0) goto L_0x0043
            r12 = 0
            goto L_0x0045
        L_0x0043:
            r12 = r37
        L_0x0045:
            r14 = r0 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L_0x004b
            r14 = r2
            goto L_0x004d
        L_0x004b:
            r14 = r38
        L_0x004d:
            r15 = r0 & 512(0x200, float:7.175E-43)
            if (r15 == 0) goto L_0x0053
            r15 = r2
            goto L_0x0055
        L_0x0053:
            r15 = r39
        L_0x0055:
            r5 = r0 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L_0x005b
            r5 = 0
            goto L_0x005d
        L_0x005b:
            r5 = r40
        L_0x005d:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L_0x0064
            r16 = 0
            goto L_0x0066
        L_0x0064:
            r16 = r41
        L_0x0066:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L_0x006d
            r18 = 0
            goto L_0x006f
        L_0x006d:
            r18 = r43
        L_0x006f:
            r6 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r6 == 0) goto L_0x0075
            r6 = -1
            goto L_0x0077
        L_0x0075:
            r6 = r45
        L_0x0077:
            r13 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r13 == 0) goto L_0x007d
            r13 = r2
            goto L_0x007f
        L_0x007d:
            r13 = r46
        L_0x007f:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x0089
            r20 = 0
            goto L_0x008b
        L_0x0089:
            r20 = r47
        L_0x008b:
            r21 = 65536(0x10000, float:9.18355E-41)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x0094
            r21 = r2
            goto L_0x0096
        L_0x0094:
            r21 = r48
        L_0x0096:
            r22 = 131072(0x20000, float:1.83671E-40)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x009f
            r22 = r2
            goto L_0x00a1
        L_0x009f:
            r22 = r49
        L_0x00a1:
            r23 = 262144(0x40000, float:3.67342E-40)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00a8
            goto L_0x00aa
        L_0x00a8:
            r2 = r50
        L_0x00aa:
            r23 = 524288(0x80000, float:7.34684E-40)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00b3
            r23 = 0
            goto L_0x00b5
        L_0x00b3:
            r23 = r51
        L_0x00b5:
            r24 = 1048576(0x100000, float:1.469368E-39)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00be
            r24 = 0
            goto L_0x00c0
        L_0x00be:
            r24 = r52
        L_0x00c0:
            r26 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r26
            if (r0 == 0) goto L_0x00c9
            r26 = 0
            goto L_0x00cb
        L_0x00c9:
            r26 = r54
        L_0x00cb:
            r29 = r28
            r30 = r1
            r31 = r3
            r32 = r7
            r34 = r4
            r35 = r9
            r36 = r10
            r37 = r11
            r38 = r12
            r39 = r14
            r40 = r15
            r41 = r5
            r42 = r16
            r44 = r18
            r46 = r6
            r47 = r13
            r48 = r20
            r49 = r21
            r50 = r22
            r51 = r2
            r52 = r23
            r53 = r24
            r55 = r26
            r29.<init>(r30, r31, r32, r34, r35, r36, r37, r38, r39, r40, r41, r42, r44, r46, r47, r48, r49, r50, r51, r52, r53, r55)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.DeviceInfo.<init>(java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, float, long, long, int, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
