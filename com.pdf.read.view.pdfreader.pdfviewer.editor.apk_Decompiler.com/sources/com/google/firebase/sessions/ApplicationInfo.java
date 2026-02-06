package com.google.firebase.sessions;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.d9;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ApplicationInfo {
    @NotNull
    private final AndroidApplicationInfo androidAppInfo;
    @NotNull
    private final String appId;
    @NotNull
    private final String deviceModel;
    @NotNull
    private final LogEnvironment logEnvironment;
    @NotNull
    private final String osVersion;
    @NotNull
    private final String sessionSdkVersion;

    public ApplicationInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull LogEnvironment logEnvironment2, @NotNull AndroidApplicationInfo androidApplicationInfo) {
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        C8255OooO0o0.OooOOO0(str2, d9.i.l);
        C8255OooO0o0.OooOOO0(str3, "sessionSdkVersion");
        C8255OooO0o0.OooOOO0(str4, "osVersion");
        C8255OooO0o0.OooOOO0(logEnvironment2, "logEnvironment");
        C8255OooO0o0.OooOOO0(androidApplicationInfo, "androidAppInfo");
        this.appId = str;
        this.deviceModel = str2;
        this.sessionSdkVersion = str3;
        this.osVersion = str4;
        this.logEnvironment = logEnvironment2;
        this.androidAppInfo = androidApplicationInfo;
    }

    public static /* synthetic */ ApplicationInfo copy$default(ApplicationInfo applicationInfo, String str, String str2, String str3, String str4, LogEnvironment logEnvironment2, AndroidApplicationInfo androidApplicationInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applicationInfo.appId;
        }
        if ((i & 2) != 0) {
            str2 = applicationInfo.deviceModel;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = applicationInfo.sessionSdkVersion;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = applicationInfo.osVersion;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            logEnvironment2 = applicationInfo.logEnvironment;
        }
        LogEnvironment logEnvironment3 = logEnvironment2;
        if ((i & 32) != 0) {
            androidApplicationInfo = applicationInfo.androidAppInfo;
        }
        return applicationInfo.copy(str, str5, str6, str7, logEnvironment3, androidApplicationInfo);
    }

    @NotNull
    public final String component1() {
        return this.appId;
    }

    @NotNull
    public final String component2() {
        return this.deviceModel;
    }

    @NotNull
    public final String component3() {
        return this.sessionSdkVersion;
    }

    @NotNull
    public final String component4() {
        return this.osVersion;
    }

    @NotNull
    public final LogEnvironment component5() {
        return this.logEnvironment;
    }

    @NotNull
    public final AndroidApplicationInfo component6() {
        return this.androidAppInfo;
    }

    @NotNull
    public final ApplicationInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull LogEnvironment logEnvironment2, @NotNull AndroidApplicationInfo androidApplicationInfo) {
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        C8255OooO0o0.OooOOO0(str2, d9.i.l);
        C8255OooO0o0.OooOOO0(str3, "sessionSdkVersion");
        C8255OooO0o0.OooOOO0(str4, "osVersion");
        C8255OooO0o0.OooOOO0(logEnvironment2, "logEnvironment");
        C8255OooO0o0.OooOOO0(androidApplicationInfo, "androidAppInfo");
        return new ApplicationInfo(str, str2, str3, str4, logEnvironment2, androidApplicationInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApplicationInfo)) {
            return false;
        }
        ApplicationInfo applicationInfo = (ApplicationInfo) obj;
        return C8255OooO0o0.OooO0o(this.appId, applicationInfo.appId) && C8255OooO0o0.OooO0o(this.deviceModel, applicationInfo.deviceModel) && C8255OooO0o0.OooO0o(this.sessionSdkVersion, applicationInfo.sessionSdkVersion) && C8255OooO0o0.OooO0o(this.osVersion, applicationInfo.osVersion) && this.logEnvironment == applicationInfo.logEnvironment && C8255OooO0o0.OooO0o(this.androidAppInfo, applicationInfo.androidAppInfo);
    }

    @NotNull
    public final AndroidApplicationInfo getAndroidAppInfo() {
        return this.androidAppInfo;
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    public final LogEnvironment getLogEnvironment() {
        return this.logEnvironment;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    public final String getSessionSdkVersion() {
        return this.sessionSdkVersion;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.appId.hashCode() * 31, 31, this.deviceModel), 31, this.sessionSdkVersion), 31, this.osVersion);
        return this.androidAppInfo.hashCode() + ((this.logEnvironment.hashCode() + HISPj7KHQ7) * 31);
    }

    @NotNull
    public String toString() {
        return "ApplicationInfo(appId=" + this.appId + ", deviceModel=" + this.deviceModel + ", sessionSdkVersion=" + this.sessionSdkVersion + ", osVersion=" + this.osVersion + ", logEnvironment=" + this.logEnvironment + ", androidAppInfo=" + this.androidAppInfo + ')';
    }
}
