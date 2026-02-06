package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences;

import android.content.Context;
import androidx.annotation.Keep;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class PreferenceHolder {
    @NotNull
    public static final PreferenceHolder INSTANCE = new PreferenceHolder();

    private PreferenceHolder() {
    }

    @NotNull
    public final String getAppInstallDate(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return (String) C7893HISPj7KHQ7.Wja3o2vx62("", C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_install_date, context));
    }

    public final int getAppOpenDayCount(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Number) C7893HISPj7KHQ7.Wja3o2vx62(1, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_open_day_count, context))).intValue();
    }

    public final int getCallerRedirectionCount(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Number) C7893HISPj7KHQ7.Wja3o2vx62(0, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_caller_redirection_count, context))).intValue();
    }

    @NotNull
    public final String getCountryCode(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return (String) C7893HISPj7KHQ7.Wja3o2vx62("", C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_country_code, context));
    }

    public final long getCurrentDateTime(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Number) C7893HISPj7KHQ7.Wja3o2vx62(0L, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_current_date_time, context))).longValue();
    }

    public final int getDeviceTotalRam(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Number) C7893HISPj7KHQ7.Wja3o2vx62(0, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_user_device_total_ram, context))).intValue();
    }

    @NotNull
    public final String getHltvUserSum() {
        return (String) C7893HISPj7KHQ7.Wja3o2vx62("0", "hltv_suer_sum");
    }

    public final boolean getIsRated(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_rated, context))).booleanValue();
    }

    @NotNull
    public final String getPreferenceFcmToken(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return (String) C7893HISPj7KHQ7.Wja3o2vx62("", C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_fcm_token, context));
    }

    @NotNull
    public final String getSelectedAppLanguageCode(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return (String) C7893HISPj7KHQ7.Wja3o2vx62("", C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_language_code, context));
    }

    @NotNull
    public final String getSelectedAppLanguageTranslatedName(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return (String) C7893HISPj7KHQ7.Wja3o2vx62(C3607eyd3OXAZgV.OooOo0o(R.string.default_app_language_name, context), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_language_translated_name, context));
    }

    public final long getSessionCount(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Number) C7893HISPj7KHQ7.Wja3o2vx62(1L, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_session_count, context))).longValue();
    }

    public final long getSessionCountAfterPermissionsGranted(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Number) C7893HISPj7KHQ7.Wja3o2vx62(0L, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_session_count_after_permissions, context))).longValue();
    }

    public final boolean isGdprProcessCompleted(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_gdpr_process_completed, context))).booleanValue();
    }

    public final boolean isOnboardingProcessDone(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_onboarding_process_done, context))).booleanValue();
    }

    public final boolean isPaywallMigrationEventTriggered(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_paywall_migration_event_triggered, context))).booleanValue();
    }

    public final boolean isSubscribed(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_subscribed, context))).booleanValue();
    }

    public final boolean isUserReachedAtHome(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return ((Boolean) C7893HISPj7KHQ7.Wja3o2vx62(Boolean.FALSE, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_user_reached_at_home, context))).booleanValue();
    }

    public final void setAppInstallDate(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(str, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_install_date, context));
    }

    public final void setAppOpenDayCount(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(i), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_open_day_count, context));
    }

    public final void setCallerRedirectionCount(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(i), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_caller_redirection_count, context));
    }

    public final void setCountryCode(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(str, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_country_code, context));
    }

    public final void setCurrentDateTime(@NotNull Context context, long j) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Long.valueOf(j), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_current_date_time, context));
    }

    public final void setDeviceTotalRam(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(i), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_user_device_total_ram, context));
    }

    public final void setGdprProcessCompleted(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(z), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_gdpr_process_completed, context));
    }

    public final void setHltvUserSum(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        C7893HISPj7KHQ7.eyd3OXAZgV(str, "hltv_suer_sum");
    }

    public final void setIsRated(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(z), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_rated, context));
    }

    public final void setOnboardingProcessDone(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(z), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_onboarding_process_done, context));
    }

    public final void setPaywallMigrationEventTriggered(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(z), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_paywall_migration_event_triggered, context));
    }

    public final void setPreferenceFcmToken(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(str, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_fcm_token, context));
    }

    public final void setSelectedAppLanguageCode(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(str, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_language_code, context));
    }

    public final void setSelectedAppLanguageTranslatedName(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(str, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_app_language_translated_name, context));
    }

    public final void setSessionCount(@NotNull Context context, long j) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Long.valueOf(j), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_session_count, context));
    }

    public final void setSessionCountAfterPermissionsGranted(@NotNull Context context, long j) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Long.valueOf(j), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_session_count_after_permissions, context));
    }

    public final void setSubscribed(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(z), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_subscribed, context));
    }

    public final void setUserReachedAtHome(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(z), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_user_reached_at_home, context));
    }
}
