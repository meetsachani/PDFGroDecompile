package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class CustomApplicationInfo {
    @NotNull
    private final String activityName;
    @Nullable
    private final Drawable appIcon;
    @NotNull
    private final String appName;
    @NotNull
    private final String appVersionName;
    @NotNull
    private final String packageName;

    public CustomApplicationInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Drawable drawable) {
        C8255OooO0o0.OooOOO0(str, "packageName");
        C8255OooO0o0.OooOOO0(str2, "appName");
        C8255OooO0o0.OooOOO0(str3, "activityName");
        C8255OooO0o0.OooOOO0(str4, "appVersionName");
        this.packageName = str;
        this.appName = str2;
        this.activityName = str3;
        this.appVersionName = str4;
        this.appIcon = drawable;
    }

    public static /* synthetic */ CustomApplicationInfo copy$default(CustomApplicationInfo customApplicationInfo, String str, String str2, String str3, String str4, Drawable drawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customApplicationInfo.packageName;
        }
        if ((i & 2) != 0) {
            str2 = customApplicationInfo.appName;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = customApplicationInfo.activityName;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = customApplicationInfo.appVersionName;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            drawable = customApplicationInfo.appIcon;
        }
        return customApplicationInfo.copy(str, str5, str6, str7, drawable);
    }

    @NotNull
    public final String component1() {
        return this.packageName;
    }

    @NotNull
    public final String component2() {
        return this.appName;
    }

    @NotNull
    public final String component3() {
        return this.activityName;
    }

    @NotNull
    public final String component4() {
        return this.appVersionName;
    }

    @Nullable
    public final Drawable component5() {
        return this.appIcon;
    }

    @NotNull
    public final CustomApplicationInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Drawable drawable) {
        C8255OooO0o0.OooOOO0(str, "packageName");
        C8255OooO0o0.OooOOO0(str2, "appName");
        C8255OooO0o0.OooOOO0(str3, "activityName");
        C8255OooO0o0.OooOOO0(str4, "appVersionName");
        return new CustomApplicationInfo(str, str2, str3, str4, drawable);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomApplicationInfo)) {
            return false;
        }
        CustomApplicationInfo customApplicationInfo = (CustomApplicationInfo) obj;
        return C8255OooO0o0.OooO0o(this.packageName, customApplicationInfo.packageName) && C8255OooO0o0.OooO0o(this.appName, customApplicationInfo.appName) && C8255OooO0o0.OooO0o(this.activityName, customApplicationInfo.activityName) && C8255OooO0o0.OooO0o(this.appVersionName, customApplicationInfo.appVersionName) && C8255OooO0o0.OooO0o(this.appIcon, customApplicationInfo.appIcon);
    }

    @NotNull
    public final String getActivityName() {
        return this.activityName;
    }

    @Nullable
    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getAppVersionName() {
        return this.appVersionName;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.packageName.hashCode() * 31, 31, this.appName), 31, this.activityName), 31, this.appVersionName);
        Drawable drawable = this.appIcon;
        return HISPj7KHQ7 + (drawable == null ? 0 : drawable.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.packageName;
        String str2 = this.appName;
        String str3 = this.activityName;
        String str4 = this.appVersionName;
        Drawable drawable = this.appIcon;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("CustomApplicationInfo(packageName=", str, ", appName=", str2, ", activityName=");
        C0810OooO0o.OooOo00(OooO0oo, str3, ", appVersionName=", str4, ", appIcon=");
        OooO0oo.append(drawable);
        OooO0oo.append(")");
        return OooO0oo.toString();
    }
}
