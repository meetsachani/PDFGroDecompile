package com.inmobi.sdk;

import android.content.Context;
import android.location.Location;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.C5740aa;
import com.inmobi.media.C5765c5;
import com.inmobi.media.C5770ca;
import com.inmobi.media.C5781d6;
import com.inmobi.media.C5796e6;
import com.inmobi.media.C5817fc;
import com.inmobi.media.C5857i7;
import com.inmobi.media.C5862ic;
import com.inmobi.media.C5871j6;
import com.inmobi.media.C5922mc;
import com.inmobi.media.C5930n5;
import com.inmobi.media.C5945o5;
import com.inmobi.media.C6015t4;
import com.inmobi.media.C6058w5;
import com.inmobi.media.E3;
import com.inmobi.media.Fc;
import com.inmobi.media.I2;
import com.inmobi.media.I6;
import com.inmobi.media.J2;
import com.inmobi.media.Jc;
import com.inmobi.media.K2;
import com.inmobi.media.Kb;
import com.inmobi.media.P9;
import com.inmobi.media.Tc;
import com.inmobi.media.Zb;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import com.inmobi.unifiedId.InMobiUserDataModel;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOo.C6575HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class InMobiSdk {
    @NotNull
    public static final String IM_GDPR_CONSENT_AVAILABLE = "gdpr_consent_available";
    @NotNull
    public static final String IM_GDPR_CONSENT_GDPR_APPLIES = "gdpr";
    @NotNull
    public static final String IM_GDPR_CONSENT_IAB = "gdpr_consent";
    @NotNull
    public static final InMobiSdk INSTANCE = new InMobiSdk();

    public enum AgeGroup {
        BELOW_18("below18"),
        BETWEEN_18_AND_24("between18and24"),
        BETWEEN_25_AND_29("between25and29"),
        BETWEEN_30_AND_34("between30and34"),
        BETWEEN_35_AND_44("between35and44"),
        BETWEEN_45_AND_54("between45and54"),
        BETWEEN_55_AND_65("between55and65"),
        ABOVE_65("above65");
        
        @NotNull
        private final String value;

        static {
            AgeGroup[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        private AgeGroup(String str) {
            this.value = str;
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public String toString() {
            return this.value;
        }
    }

    public enum Education {
        HIGH_SCHOOL_OR_LESS("highschoolorless"),
        COLLEGE_OR_GRADUATE("collegeorgraduate"),
        POST_GRADUATE_OR_ABOVE("postgraduateorabove");
        
        @NotNull
        private final String value;

        static {
            Education[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        private Education(String str) {
            this.value = str;
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public String toString() {
            return this.value;
        }
    }

    public enum Gender {
        FEMALE("f"),
        MALE("m");
        
        @NotNull
        private final String value;

        static {
            Gender[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        private Gender(String str) {
            this.value = str;
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public String toString() {
            return this.value;
        }
    }

    public enum LogLevel {
        NONE,
        ERROR,
        DEBUG;

        static {
            LogLevel[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public static final class PublisherSignals {
        @NotNull
        public static final PublisherSignals INSTANCE = new PublisherSignals();

        @Nullable
        public final Map<String, Object> getPublisherSignals() {
            if (InMobiSdk.isSDKInitialized()) {
                C5740aa aaVar = C5740aa.a;
                aaVar.getClass();
                try {
                    LinkedHashMap linkedHashMap = K2.a;
                    Config a = I2.a("signals", Kb.b(), (J2) null);
                    C8255OooO0o0.OooOO0O(a, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
                    SignalsConfig.PublisherConfig publisherConfig = ((SignalsConfig) a).getPublisherConfig();
                    if (!publisherConfig.getEnableMCO()) {
                        if (!publisherConfig.getEnableAB()) {
                            return kotlin.collections.HISPj7KHQ7.BsUTWEAMAI();
                        }
                    }
                    return aaVar.a();
                } catch (Exception e) {
                    C6058w5 w5Var = C6058w5.a;
                    C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
                    I6.a((byte) 1, "PubSignalsStore", "Publisher signals could not be retrieved.");
                    return kotlin.collections.HISPj7KHQ7.BsUTWEAMAI();
                }
            } else {
                String access$getTAG$p = InMobiSdk.access$getTAG$p();
                C8255OooO0o0.OooOO0o(access$getTAG$p, "access$getTAG$p(...)");
                I6.a((byte) 1, access$getTAG$p, "SDK not initialized. Cannot get publisher signals.");
                return null;
            }
        }

        public final void putPublisherSignals(@Nullable Map<String, ? extends Object> map) {
            if (!InMobiSdk.isSDKInitialized()) {
                String access$getTAG$p = InMobiSdk.access$getTAG$p();
                C8255OooO0o0.OooOO0o(access$getTAG$p, "access$getTAG$p(...)");
                I6.a((byte) 1, access$getTAG$p, "SDK not initialized. Cannot set publisher signals.");
            } else if (map != null) {
                C5740aa aaVar = C5740aa.a;
                aaVar.getClass();
                try {
                    LinkedHashMap linkedHashMap = K2.a;
                    Config a = I2.a("signals", Kb.b(), (J2) null);
                    C8255OooO0o0.OooOO0O(a, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
                    SignalsConfig.PublisherConfig publisherConfig = ((SignalsConfig) a).getPublisherConfig();
                    if (!publisherConfig.getEnableMCO()) {
                        if (!publisherConfig.getEnableAB()) {
                            I6.a((byte) 1, "PubSignalsStore", "Publisher signals are disabled from InMobi");
                            return;
                        }
                    }
                    LinkedHashMap a2 = aaVar.a();
                    C8255OooO0o0.OooOOO0(a2, "<this>");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(a2);
                    linkedHashMap2.putAll(map);
                    JSONObject a3 = C5740aa.a(C5740aa.a(C5740aa.a(linkedHashMap2, publisherConfig)), publisherConfig);
                    if (a3 != null) {
                        C5740aa.a(a3);
                    }
                } catch (Exception e) {
                    C6058w5 w5Var = C6058w5.a;
                    C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
                    I6.a((byte) 1, "PubSignalsStore", "Publisher signals could not be saved.");
                }
            }
        }

        public final void resetPublisherSignals() {
            if (InMobiSdk.isSDKInitialized()) {
                C5740aa.a.getClass();
                C5740aa.b();
                return;
            }
            String access$getTAG$p = InMobiSdk.access$getTAG$p();
            C8255OooO0o0.OooOO0o(access$getTAG$p, "access$getTAG$p(...)");
            I6.a((byte) 1, access$getTAG$p, "SDK not initialized. Cannot reset publisher signals.");
        }
    }

    public static void a(Context context, String str, JSONObject jSONObject, SdkInitializationListener sdkInitializationListener) {
        C5817fc.a(new C3377HISPj7KHQ7(26, context, sdkInitializationListener, str, jSONObject, false));
    }

    public static final /* synthetic */ String access$getTAG$p() {
        return "InMobiSdk";
    }

    public static void b(SdkInitializationListener sdkInitializationListener, String str) {
        if (sdkInitializationListener != null) {
            C5817fc.a(new C6530OooOO0o(19, (Object) sdkInitializationListener, (Object) str));
        }
        if (str == null) {
            StringBuilder a = C5871j6.a("InMobiSdk", "TAG", "InMobi SDK initialized with account id: ");
            a.append(Kb.b());
            I6.a((byte) 2, "InMobiSdk", a.toString());
            return;
        }
        I6.a((byte) 1, "InMobiSdk", str);
    }

    public static final void c(SdkInitializationListener sdkInitializationListener, String str) {
        INSTANCE.a(sdkInitializationListener, str);
    }

    @Nullable
    public static final String getToken() {
        return getToken((Map<String, String>) null, (String) null);
    }

    @NotNull
    public static final String getVersion() {
        return "10.8.3";
    }

    public static final void init(@Nullable Context context, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable SdkInitializationListener sdkInitializationListener) {
        InMobiSdk inMobiSdk = INSTANCE;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        inMobiSdk.getClass();
        a(applicationContext, str, jSONObject, sdkInitializationListener);
    }

    public static final boolean isSDKInitialized() {
        return Kb.q();
    }

    public static final void setAge(int i) {
        Context d = Kb.d();
        if (i != Integer.MIN_VALUE) {
            C5770ca.a = i;
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d, "user_info_store"), "user_age", i, false, 4, (Object) null);
            }
        }
    }

    public static final void setAgeGroup(@NotNull AgeGroup ageGroup) {
        C8255OooO0o0.OooOOO0(ageGroup, "group");
        String ageGroup2 = ageGroup.toString();
        Locale locale = Locale.ENGLISH;
        String OooO0o = OooOOO0.OooO0o(locale, ViewHierarchyConstants.ENGLISH, ageGroup2, locale, "this as java.lang.String).toLowerCase(locale)");
        Context d = Kb.d();
        C5770ca.c = OooO0o;
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6.a(C5781d6.a(d, "user_info_store"), "user_age_group", OooO0o, false, 4, (Object) null);
        }
    }

    public static final void setApplicationMuted(boolean z) {
        Kb.b(z);
    }

    public static final void setAreaCode(@Nullable String str) {
        Context d = Kb.d();
        C5770ca.d = str;
        if (d != null && str != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6.a(C5781d6.a(d, "user_info_store"), "user_area_code", str, false, 4, (Object) null);
        }
    }

    public static final void setEducation(@NotNull Education education) {
        C8255OooO0o0.OooOOO0(education, "education");
        String education2 = education.toString();
        Locale locale = Locale.ENGLISH;
        String OooO0o = OooOOO0.OooO0o(locale, ViewHierarchyConstants.ENGLISH, education2, locale, "this as java.lang.String).toLowerCase(locale)");
        Context d = Kb.d();
        C5770ca.k = OooO0o;
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6.a(C5781d6.a(d, "user_info_store"), "user_education", OooO0o, false, 4, (Object) null);
        }
    }

    public static final void setGender(@NotNull Gender gender) {
        C8255OooO0o0.OooOOO0(gender, "gender");
        String gender2 = gender.toString();
        Locale locale = Locale.ENGLISH;
        String OooO0o = OooOOO0.OooO0o(locale, ViewHierarchyConstants.ENGLISH, gender2, locale, "this as java.lang.String).toLowerCase(locale)");
        Context d = Kb.d();
        C5770ca.j = OooO0o;
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6.a(C5781d6.a(d, "user_info_store"), AuthenticationTokenClaims.JSON_KEY_USER_GENDER, OooO0o, false, 4, (Object) null);
        }
    }

    public static final void setInterests(@Nullable String str) {
        Context d = Kb.d();
        if (str != null) {
            C5770ca.m = str;
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d, "user_info_store"), "user_interest", str, false, 4, (Object) null);
            }
        }
    }

    public static final void setIsAgeRestricted(boolean z) {
        C5770ca.a(z);
        Jc.a.a(z);
        if (z) {
            InMobiUnifiedIdService.reset();
            C5930n5.a();
        }
    }

    public static final void setLanguage(@Nullable String str) {
        Context d = Kb.d();
        if (str != null) {
            C5770ca.l = str;
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d, "user_info_store"), "user_language", str, false, 4, (Object) null);
            }
        }
    }

    public static final void setLocation(@Nullable Location location) {
        Context d = Kb.d();
        if (location != null) {
            C5770ca.n = location;
            if (d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(location.getLatitude());
                sb.append(',');
                sb.append(location.getLongitude());
                sb.append(',');
                sb.append((int) location.getAccuracy());
                sb.append(',');
                sb.append(location.getTime());
                String sb2 = sb.toString();
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d, "user_info_store"), AuthenticationTokenClaims.JSON_KEY_USER_LOCATION, sb2, false, 4, (Object) null);
            }
        }
    }

    public static final void setLocationWithCityStateCountry(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        Context d = Kb.d();
        if (str != null) {
            C5770ca.f = str;
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d, "user_info_store"), "user_city_code", str, false, 4, (Object) null);
            }
        }
        Context d2 = Kb.d();
        if (str2 != null) {
            C5770ca.g = str2;
            if (d2 != null) {
                ConcurrentHashMap concurrentHashMap2 = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d2, "user_info_store"), "user_state_code", str2, false, 4, (Object) null);
            }
        }
        Context d3 = Kb.d();
        if (str3 != null) {
            C5770ca.h = str3;
            if (d3 != null) {
                ConcurrentHashMap concurrentHashMap3 = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d3, "user_info_store"), "user_country_code", str3, false, 4, (Object) null);
            }
        }
    }

    public static final void setLogLevel(@Nullable LogLevel logLevel) {
        int i = logLevel == null ? -1 : a.a[logLevel.ordinal()];
        if (i == 1) {
            I6.a((byte) 0);
        } else if (i == 2) {
            I6.a((byte) 1);
        } else if (i != 3) {
            I6.a((byte) 2);
        } else {
            I6.a((byte) 2);
        }
    }

    public static final void setPartnerGDPRConsent(@Nullable JSONObject jSONObject) {
        C6015t4.c(jSONObject);
    }

    public static final void setPostalCode(@Nullable String str) {
        Context d = Kb.d();
        if (str != null) {
            C5770ca.e = str;
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d, "user_info_store"), "user_post_code", str, false, 4, (Object) null);
            }
        }
    }

    public static final void setPublisherProvidedUnifiedId(@Nullable JSONObject jSONObject) {
        Objects.toString(jSONObject);
        Kb.a((Runnable) new C5945o5(jSONObject));
    }

    public static final void setYearOfBirth(int i) {
        Context d = Kb.d();
        if (i != Integer.MIN_VALUE) {
            C5770ca.i = i;
            if (d != null) {
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d, "user_info_store"), "user_yob", i, false, 4, (Object) null);
            }
        }
    }

    public static final void updateGDPRConsent(@Nullable JSONObject jSONObject) {
        C6015t4.b(jSONObject);
    }

    public static final void a(Context context, SdkInitializationListener sdkInitializationListener, String str, JSONObject jSONObject) {
        if (context == null) {
            INSTANCE.getClass();
            b(sdkInitializationListener, SdkInitializationListener.MISSING_CONTEXT);
        } else if (str == null) {
            INSTANCE.getClass();
            b(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Zb.a.a();
            if (Tc.a.c()) {
                INSTANCE.getClass();
                b(sdkInitializationListener, "SDK could not be initialized; Required dependency could not be found. Please check out documentation and include the required dependency.");
                return;
            }
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            String a = C5857i7.a(length, 1, str, i);
            try {
                C6015t4.b(jSONObject);
                if (a.length() == 0) {
                    INSTANCE.getClass();
                    b(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
                    return;
                }
                if (!P9.a(context, "android.permission.ACCESS_COARSE_LOCATION") && !P9.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                    I6.a((byte) 1, "InMobiSdk", "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");
                }
                if (Kb.q()) {
                    INSTANCE.getClass();
                    b(sdkInitializationListener, (String) null);
                    return;
                }
                Kb kb = Kb.a;
                if (kb.i() != 1) {
                    if (!Kb.b(context, a)) {
                        kb.s();
                        INSTANCE.getClass();
                        b(sdkInitializationListener, SdkInitializationListener.MISSING_WEBVIEW_DEPENDENCY);
                        return;
                    }
                    Tc.a.e(context);
                    INSTANCE.getClass();
                    a();
                    Kb.a((Runnable) new C6575HISPj7KHQ7(context, a, sdkInitializationListener, elapsedRealtime));
                }
            } catch (Exception unused) {
                Kb.a.s();
                INSTANCE.getClass();
                b(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
            }
        }
    }

    @Nullable
    public static final String getToken(@Nullable Map<String, String> map, @Nullable String str) {
        return Fc.a((Map) map, str);
    }

    public static final void b() {
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE"};
        StringBuilder sb = new StringBuilder("Permissions granted to SDK are :\nandroid.permission.INTERNET\nandroid.permission.ACCESS_NETWORK_STATE");
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (P9.a(Kb.d(), str)) {
                sb.append("\n");
                sb.append(str);
            }
        }
        I6.a((byte) 2, "InMobiSdk", sb.toString());
    }

    public static final void a(Context context, String str, SdkInitializationListener sdkInitializationListener, long j) {
        try {
            Tc tc = Tc.a;
            tc.a(context);
            Kb kb = Kb.a;
            kb.a();
            kb.b(str);
            tc.c(context);
            kb.t();
            INSTANCE.getClass();
            b(sdkInitializationListener, (String) null);
            LinkedHashMap a = a(j);
            C5862ic icVar = C5862ic.a;
            C5862ic.b("SdkInitialized", a, C5922mc.SDK);
            InMobiUnifiedIdService.push((InMobiUserDataModel) null);
        } catch (Exception unused) {
            Kb.a.s();
            INSTANCE.getClass();
            b(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
        }
    }

    public final void a(SdkInitializationListener sdkInitializationListener, String str) {
        sdkInitializationListener.onInitializationComplete(str == null ? null : new Error(str));
    }

    public static LinkedHashMap a(long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        Objects.toString(linkedHashMap.get("latency"));
        linkedHashMap.put("networkType", E3.q());
        linkedHashMap.put("integrationType", "InMobi");
        return linkedHashMap;
    }

    public static void a() {
        Kb.a((Runnable) new C6520OooO00o(5));
    }
}
