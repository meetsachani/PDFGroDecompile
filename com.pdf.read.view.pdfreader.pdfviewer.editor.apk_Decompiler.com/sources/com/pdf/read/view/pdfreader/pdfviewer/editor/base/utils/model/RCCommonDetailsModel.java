package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class RCCommonDetailsModel {
    @SerializedName("base_url")
    @NotNull
    private String base_url;
    @SerializedName("gamezone_url")
    @NotNull
    private String gamezone_url;
    @SerializedName("home_overly")
    @NotNull
    private final ArrayList<Integer> homeOverly;
    @SerializedName("internet_open_per_day")
    private final int internetOpenPerDay;
    @SerializedName("is_app_monitor_service_enable")
    private final boolean isAppMonitorServiceEnable;
    @SerializedName("more_app")
    @NotNull
    private String more_app;
    @SerializedName("ob_full_ad_auto_skip_timer")
    private final int obFullAdAutoSkipTimer;
    @SerializedName("ob_paywall_skip_btn_timer")
    private final int obPaywallSkipBtnTimer;
    @SerializedName("privacy_policy_url")
    @NotNull
    private String privacy_policy_url;
    @SerializedName("session2_caller_permission_enabled")
    private final boolean session2CallerPermissionEnabled;
    @SerializedName("set_default_dialog_counter")
    private int set_default_dialog_counter;
    @SerializedName("success_rates")
    private final boolean successRates;
    @SerializedName("terms_condition_url")
    @NotNull
    private String terms_condition_url;
    @SerializedName("want_to_show_app_scanning_screen")
    private final boolean wantToShowAppScanningScreen;

    public RCCommonDetailsModel() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 0, false, false, 0, 0, 0, (ArrayList) null, false, false, 16383, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ RCCommonDetailsModel copy$default(RCCommonDetailsModel rCCommonDetailsModel, String str, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2, int i2, int i3, int i4, ArrayList arrayList, boolean z3, boolean z4, int i5, Object obj) {
        RCCommonDetailsModel rCCommonDetailsModel2 = rCCommonDetailsModel;
        int i6 = i5;
        return rCCommonDetailsModel.copy((i6 & 1) != 0 ? rCCommonDetailsModel2.base_url : str, (i6 & 2) != 0 ? rCCommonDetailsModel2.privacy_policy_url : str2, (i6 & 4) != 0 ? rCCommonDetailsModel2.terms_condition_url : str3, (i6 & 8) != 0 ? rCCommonDetailsModel2.more_app : str4, (i6 & 16) != 0 ? rCCommonDetailsModel2.gamezone_url : str5, (i6 & 32) != 0 ? rCCommonDetailsModel2.set_default_dialog_counter : i, (i6 & 64) != 0 ? rCCommonDetailsModel2.isAppMonitorServiceEnable : z, (i6 & 128) != 0 ? rCCommonDetailsModel2.wantToShowAppScanningScreen : z2, (i6 & 256) != 0 ? rCCommonDetailsModel2.obPaywallSkipBtnTimer : i2, (i6 & 512) != 0 ? rCCommonDetailsModel2.obFullAdAutoSkipTimer : i3, (i6 & 1024) != 0 ? rCCommonDetailsModel2.internetOpenPerDay : i4, (i6 & 2048) != 0 ? rCCommonDetailsModel2.homeOverly : arrayList, (i6 & 4096) != 0 ? rCCommonDetailsModel2.successRates : z3, (i6 & 8192) != 0 ? rCCommonDetailsModel2.session2CallerPermissionEnabled : z4);
    }

    @NotNull
    public final String component1() {
        return this.base_url;
    }

    public final int component10() {
        return this.obFullAdAutoSkipTimer;
    }

    public final int component11() {
        return this.internetOpenPerDay;
    }

    @NotNull
    public final ArrayList<Integer> component12() {
        return this.homeOverly;
    }

    public final boolean component13() {
        return this.successRates;
    }

    public final boolean component14() {
        return this.session2CallerPermissionEnabled;
    }

    @NotNull
    public final String component2() {
        return this.privacy_policy_url;
    }

    @NotNull
    public final String component3() {
        return this.terms_condition_url;
    }

    @NotNull
    public final String component4() {
        return this.more_app;
    }

    @NotNull
    public final String component5() {
        return this.gamezone_url;
    }

    public final int component6() {
        return this.set_default_dialog_counter;
    }

    public final boolean component7() {
        return this.isAppMonitorServiceEnable;
    }

    public final boolean component8() {
        return this.wantToShowAppScanningScreen;
    }

    public final int component9() {
        return this.obPaywallSkipBtnTimer;
    }

    @NotNull
    public final RCCommonDetailsModel copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, boolean z, boolean z2, int i2, int i3, int i4, @NotNull ArrayList<Integer> arrayList, boolean z3, boolean z4) {
        String str6 = str;
        C8255OooO0o0.OooOOO0(str6, "base_url");
        String str7 = str2;
        C8255OooO0o0.OooOOO0(str7, "privacy_policy_url");
        String str8 = str3;
        C8255OooO0o0.OooOOO0(str8, "terms_condition_url");
        String str9 = str4;
        C8255OooO0o0.OooOOO0(str9, "more_app");
        String str10 = str5;
        C8255OooO0o0.OooOOO0(str10, "gamezone_url");
        ArrayList<Integer> arrayList2 = arrayList;
        C8255OooO0o0.OooOOO0(arrayList2, "homeOverly");
        return new RCCommonDetailsModel(str6, str7, str8, str9, str10, i, z, z2, i2, i3, i4, arrayList2, z3, z4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RCCommonDetailsModel)) {
            return false;
        }
        RCCommonDetailsModel rCCommonDetailsModel = (RCCommonDetailsModel) obj;
        return C8255OooO0o0.OooO0o(this.base_url, rCCommonDetailsModel.base_url) && C8255OooO0o0.OooO0o(this.privacy_policy_url, rCCommonDetailsModel.privacy_policy_url) && C8255OooO0o0.OooO0o(this.terms_condition_url, rCCommonDetailsModel.terms_condition_url) && C8255OooO0o0.OooO0o(this.more_app, rCCommonDetailsModel.more_app) && C8255OooO0o0.OooO0o(this.gamezone_url, rCCommonDetailsModel.gamezone_url) && this.set_default_dialog_counter == rCCommonDetailsModel.set_default_dialog_counter && this.isAppMonitorServiceEnable == rCCommonDetailsModel.isAppMonitorServiceEnable && this.wantToShowAppScanningScreen == rCCommonDetailsModel.wantToShowAppScanningScreen && this.obPaywallSkipBtnTimer == rCCommonDetailsModel.obPaywallSkipBtnTimer && this.obFullAdAutoSkipTimer == rCCommonDetailsModel.obFullAdAutoSkipTimer && this.internetOpenPerDay == rCCommonDetailsModel.internetOpenPerDay && C8255OooO0o0.OooO0o(this.homeOverly, rCCommonDetailsModel.homeOverly) && this.successRates == rCCommonDetailsModel.successRates && this.session2CallerPermissionEnabled == rCCommonDetailsModel.session2CallerPermissionEnabled;
    }

    @NotNull
    public final String getBase_url() {
        return this.base_url;
    }

    @NotNull
    public final String getGamezone_url() {
        return this.gamezone_url;
    }

    @NotNull
    public final ArrayList<Integer> getHomeOverly() {
        return this.homeOverly;
    }

    public final int getInternetOpenPerDay() {
        return this.internetOpenPerDay;
    }

    @NotNull
    public final String getMore_app() {
        return this.more_app;
    }

    public final int getObFullAdAutoSkipTimer() {
        return this.obFullAdAutoSkipTimer;
    }

    public final int getObPaywallSkipBtnTimer() {
        return this.obPaywallSkipBtnTimer;
    }

    @NotNull
    public final String getPrivacy_policy_url() {
        return this.privacy_policy_url;
    }

    public final boolean getSession2CallerPermissionEnabled() {
        return this.session2CallerPermissionEnabled;
    }

    public final int getSet_default_dialog_counter() {
        return this.set_default_dialog_counter;
    }

    public final boolean getSuccessRates() {
        return this.successRates;
    }

    @NotNull
    public final String getTerms_condition_url() {
        return this.terms_condition_url;
    }

    public final boolean getWantToShowAppScanningScreen() {
        return this.wantToShowAppScanningScreen;
    }

    public int hashCode() {
        return Boolean.hashCode(this.session2CallerPermissionEnabled) + C0810OooO0o.R7N8DF4OVS((this.homeOverly.hashCode() + C0810OooO0o.Wja3o2vx62(this.internetOpenPerDay, C0810OooO0o.Wja3o2vx62(this.obFullAdAutoSkipTimer, C0810OooO0o.Wja3o2vx62(this.obPaywallSkipBtnTimer, C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.Wja3o2vx62(this.set_default_dialog_counter, OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.base_url.hashCode() * 31, 31, this.privacy_policy_url), 31, this.terms_condition_url), 31, this.more_app), 31, this.gamezone_url), 31), 31, this.isAppMonitorServiceEnable), 31, this.wantToShowAppScanningScreen), 31), 31), 31)) * 31, 31, this.successRates);
    }

    public final boolean isAppMonitorServiceEnable() {
        return this.isAppMonitorServiceEnable;
    }

    public final void setBase_url(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.base_url = str;
    }

    public final void setGamezone_url(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.gamezone_url = str;
    }

    public final void setMore_app(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.more_app = str;
    }

    public final void setPrivacy_policy_url(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.privacy_policy_url = str;
    }

    public final void setSet_default_dialog_counter(int i) {
        this.set_default_dialog_counter = i;
    }

    public final void setTerms_condition_url(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.terms_condition_url = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RCCommonDetailsModel(base_url=");
        sb.append(this.base_url);
        sb.append(", privacy_policy_url=");
        sb.append(this.privacy_policy_url);
        sb.append(", terms_condition_url=");
        sb.append(this.terms_condition_url);
        sb.append(", more_app=");
        sb.append(this.more_app);
        sb.append(", gamezone_url=");
        sb.append(this.gamezone_url);
        sb.append(", set_default_dialog_counter=");
        sb.append(this.set_default_dialog_counter);
        sb.append(", isAppMonitorServiceEnable=");
        sb.append(this.isAppMonitorServiceEnable);
        sb.append(", wantToShowAppScanningScreen=");
        sb.append(this.wantToShowAppScanningScreen);
        sb.append(", obPaywallSkipBtnTimer=");
        sb.append(this.obPaywallSkipBtnTimer);
        sb.append(", obFullAdAutoSkipTimer=");
        sb.append(this.obFullAdAutoSkipTimer);
        sb.append(", internetOpenPerDay=");
        sb.append(this.internetOpenPerDay);
        sb.append(", homeOverly=");
        sb.append(this.homeOverly);
        sb.append(", successRates=");
        sb.append(this.successRates);
        sb.append(", session2CallerPermissionEnabled=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.session2CallerPermissionEnabled, ')');
    }

    public RCCommonDetailsModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, boolean z, boolean z2, int i2, int i3, int i4, @NotNull ArrayList<Integer> arrayList, boolean z3, boolean z4) {
        C8255OooO0o0.OooOOO0(str, "base_url");
        C8255OooO0o0.OooOOO0(str2, "privacy_policy_url");
        C8255OooO0o0.OooOOO0(str3, "terms_condition_url");
        C8255OooO0o0.OooOOO0(str4, "more_app");
        C8255OooO0o0.OooOOO0(str5, "gamezone_url");
        C8255OooO0o0.OooOOO0(arrayList, "homeOverly");
        this.base_url = str;
        this.privacy_policy_url = str2;
        this.terms_condition_url = str3;
        this.more_app = str4;
        this.gamezone_url = str5;
        this.set_default_dialog_counter = i;
        this.isAppMonitorServiceEnable = z;
        this.wantToShowAppScanningScreen = z2;
        this.obPaywallSkipBtnTimer = i2;
        this.obFullAdAutoSkipTimer = i3;
        this.internetOpenPerDay = i4;
        this.homeOverly = arrayList;
        this.successRates = z3;
        this.session2CallerPermissionEnabled = z4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RCCommonDetailsModel(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, boolean r23, boolean r24, int r25, int r26, int r27, java.util.ArrayList r28, boolean r29, boolean r30, int r31, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r32) {
        /*
            r16 = this;
            r0 = r31
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r17
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r18
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x001a
            r4 = r2
            goto L_0x001c
        L_0x001a:
            r4 = r19
        L_0x001c:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0022
            r5 = r2
            goto L_0x0024
        L_0x0022:
            r5 = r20
        L_0x0024:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r2 = r21
        L_0x002b:
            r6 = r0 & 32
            r7 = 3
            if (r6 == 0) goto L_0x0032
            r6 = r7
            goto L_0x0034
        L_0x0032:
            r6 = r22
        L_0x0034:
            r8 = r0 & 64
            r9 = 1
            if (r8 == 0) goto L_0x003b
            r8 = r9
            goto L_0x003d
        L_0x003b:
            r8 = r23
        L_0x003d:
            r10 = r0 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L_0x0043
            r10 = r9
            goto L_0x0045
        L_0x0043:
            r10 = r24
        L_0x0045:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x004b
            r11 = r9
            goto L_0x004d
        L_0x004b:
            r11 = r25
        L_0x004d:
            r12 = r0 & 512(0x200, float:7.175E-43)
            if (r12 == 0) goto L_0x0053
            r12 = 5
            goto L_0x0055
        L_0x0053:
            r12 = r26
        L_0x0055:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            r14 = 2
            if (r13 == 0) goto L_0x005c
            r13 = r14
            goto L_0x005e
        L_0x005c:
            r13 = r27
        L_0x005e:
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L_0x0077
            java.lang.Integer r15 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer[] r7 = new java.lang.Integer[]{r15, r14, r7}
            java.util.ArrayList r7 = oOOO0O0O.oO0oO0.OooOO0O.ooOO(r7)
            goto L_0x0079
        L_0x0077:
            r7 = r28
        L_0x0079:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x007f
            r14 = 0
            goto L_0x0081
        L_0x007f:
            r14 = r29
        L_0x0081:
            r0 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L_0x0086
            goto L_0x0088
        L_0x0086:
            r9 = r30
        L_0x0088:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r2
            r23 = r6
            r24 = r8
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r7
            r30 = r14
            r31 = r9
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, boolean, boolean, int, int, int, java.util.ArrayList, boolean, boolean, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
