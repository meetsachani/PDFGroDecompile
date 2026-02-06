package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class ErrorBuilder {
    private static IronSourceError a() {
        return buildGenericError("Mediation - wrong configuration");
    }

    public static IronSourceError adContainerIsNull(String str) {
        return new IronSourceError(IronSourceError.ERROR_BN_BANNER_CONTAINER_IS_NULL, C2371HISPj7KHQ7.OyIbF7L6XB(str, " banner container is null"));
    }

    public static IronSourceError buildCappedPerPlacementError(String str) {
        return new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, str);
    }

    public static IronSourceError buildCappedPerSessionError(String str) {
        return new IronSourceError(IronSourceError.ERROR_CAPPED_PER_SESSION, C2371HISPj7KHQ7.OyIbF7L6XB(str, " Show Fail - Networks have reached their cap per session"));
    }

    public static IronSourceError buildGenericError(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "An error occurred";
        }
        return new IronSourceError(510, str);
    }

    public static IronSourceError buildInitFailedError(String str) {
        StringBuilder sb = new StringBuilder("Init failed - ");
        if (TextUtils.isEmpty(str)) {
            str = "unknown error";
        }
        sb.append(str);
        return new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, sb.toString());
    }

    public static IronSourceError buildInvalidConfigurationError(String str) {
        return new IronSourceError(501, OooOOO0.OooO00o("", str, " Init Fail - Configurations from the server are not valid"));
    }

    public static IronSourceError buildInvalidCredentialsError(String str, String str2, String str3) {
        StringBuilder OooO0oo = OooOOO0.OooO0oo("Init Fail - ", str, " value ", str2, " is not valid");
        OooO0oo.append(!TextUtils.isEmpty(str3) ? C0810OooO0o.OooO0o(" - ", str3) : "");
        return new IronSourceError(506, OooO0oo.toString());
    }

    public static IronSourceError buildInvalidKeyValueError(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return a();
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Mediation - ", str, " value is not valid ");
        OooOOO0.append(!TextUtils.isEmpty(str2) ? C0810OooO0o.OooO0o(" - ", str2) : "");
        return new IronSourceError(506, OooOOO0.toString());
    }

    public static IronSourceError buildKeyNotSetError(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return a();
        }
        return new IronSourceError(505, str3 + " Mediation - " + str + " is not set for " + str2);
    }

    public static IronSourceError buildLoadFailedError(String str) {
        return new IronSourceError(510, TextUtils.isEmpty(str) ? "Load failed due to an unknown error" : C0810OooO0o.OooO0o("Load failed - ", str));
    }

    public static IronSourceError buildNoAdsToShowError(String str) {
        return new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, C2371HISPj7KHQ7.OyIbF7L6XB(str, " Show Fail - No ads to show"));
    }

    public static IronSourceError buildNoConfigurationAvailableError(String str) {
        return new IronSourceError(501, OooOOO0.OooO00o("", str, " Init Fail - Unable to retrieve configurations from the server"));
    }

    public static IronSourceError buildNoInternetConnectionInitFailError(String str) {
        return new IronSourceError(IronSourceError.ERROR_NO_INTERNET_CONNECTION, OooOOO0.OooO00o("", str, " Init Fail - No Internet connection"));
    }

    public static IronSourceError buildNoInternetConnectionLoadFailError(String str) {
        return new IronSourceError(IronSourceError.ERROR_NO_INTERNET_CONNECTION, OooOOO0.OooO00o("", str, " Load Fail - No Internet connection"));
    }

    public static IronSourceError buildNoInternetConnectionShowFailError(String str) {
        return new IronSourceError(IronSourceError.ERROR_NO_INTERNET_CONNECTION, OooOOO0.OooO00o("", str, " Show Fail - No Internet connection"));
    }

    public static IronSourceError buildNonExistentInstanceError(String str) {
        return new IronSourceError(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, C2371HISPj7KHQ7.OyIbF7L6XB(str, " The requested instance does not exist"));
    }

    public static IronSourceError buildShowFailedError(String str, String str2) {
        return new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, C0810OooO0o.OooO0oo(str, " Show Fail - ", str2));
    }

    public static IronSourceError buildUsingCachedConfigurationError(String str, String str2) {
        return new IronSourceError(502, OooOOO0.OooO0O0("Mediation - Unable to retrieve configurations from IronSource server, using cached configurations with appKey:", str, " and userId:", str2));
    }

    public static IronSourceError unsupportedBannerSize(String str) {
        return new IronSourceError(IronSourceError.ERROR_BN_UNSUPPORTED_SIZE, C2371HISPj7KHQ7.OyIbF7L6XB(str, " unsupported banner size"));
    }

    public static IronSourceError buildInitFailedError(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            str3 = C2371HISPj7KHQ7.OyIbF7L6XB(str2, " init failed due to an unknown error");
        } else {
            str3 = C0810OooO0o.OooO0oo(str2, " - ", str);
        }
        return new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, str3);
    }

    public static IronSourceError buildLoadFailedError(String str, String str2, String str3) {
        String str4 = "";
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0(str4, str, " Load Fail");
        if (!TextUtils.isEmpty(str2)) {
            str4 = C0810OooO0o.OooO0o(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, str2);
        }
        String OooO0oO = C2371HISPj7KHQ7.OooO0oO(OooOOO0, str4, " - ");
        if (TextUtils.isEmpty(str3)) {
            str3 = "unknown error";
        }
        return new IronSourceError(510, C2371HISPj7KHQ7.OyIbF7L6XB(OooO0oO, str3));
    }
}
