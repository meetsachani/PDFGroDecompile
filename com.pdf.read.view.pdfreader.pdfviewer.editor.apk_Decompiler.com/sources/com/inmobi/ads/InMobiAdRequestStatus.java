package com.inmobi.ads;

import com.inmobi.media.U4;
import java.util.Objects;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InMobiAdRequestStatus {
    @NotNull
    public static final String AD_ACTIVE_MESSAGE = "The Ad Request could not be submitted as the user is viewing another Ad.";
    @NotNull
    public static final U4 Companion = new U4();
    @NotNull
    public static final String DEVICE_AUDIO_LEVEL_LOW = "The Ad Request could not be processed as the device volume level is below threshold.";
    @NotNull
    public static final String FEATURE_DISABLED = "The Ad Request could not be submitted as the Feature is disabled";
    @NotNull
    public static final String REQUEST_INVALID_MESSAGE = "An invalid ad request was sent and was rejected by the Ad Network. Please validate the ad request and try again";
    public final StatusCode a;

    /* renamed from: b  reason: collision with root package name */
    public String f4315b;

    public enum StatusCode {
        NO_ERROR,
        NETWORK_UNREACHABLE,
        NO_FILL,
        REQUEST_INVALID,
        REQUEST_PENDING,
        REQUEST_TIMED_OUT,
        INTERNAL_ERROR,
        SERVER_ERROR,
        AD_ACTIVE,
        EARLY_REFRESH_REQUEST,
        AD_NO_LONGER_AVAILABLE,
        MISSING_REQUIRED_DEPENDENCIES,
        REPETITIVE_LOAD,
        GDPR_COMPLIANCE_ENFORCED,
        GET_SIGNALS_CALLED_WHILE_LOADING,
        LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING,
        INVALID_RESPONSE_IN_LOAD,
        MONETIZATION_DISABLED,
        CALLED_FROM_WRONG_THREAD,
        CONFIGURATION_ERROR,
        LOW_MEMORY,
        FEATURE_DISABLED,
        DEVICE_AUDIO_LEVEL_LOW;

        static {
            StatusCode[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public InMobiAdRequestStatus(@NotNull StatusCode statusCode) {
        C8255OooO0o0.OooOOO0(statusCode, "statusCode");
        this.a = statusCode;
        switch (c.a[statusCode.ordinal()]) {
            case 1:
                this.f4315b = "The InMobi SDK encountered an internal error.";
                return;
            case 2:
                this.f4315b = "The Internet is unreachable. Please check your Internet connection.";
                return;
            case 3:
                this.f4315b = REQUEST_INVALID_MESSAGE;
                return;
            case 4:
                this.f4315b = "The SDK is pending response to a previous ad request. Please wait for the previous ad request to complete before requesting for another ad.";
                return;
            case 5:
                this.f4315b = "The Ad Request timed out waiting for a response from the network. This can be caused due to a bad network connection. Please try again after a few minutes.";
                return;
            case 6:
                this.f4315b = "The Ad Server encountered an error when processing the ad request. This may be a transient issue. Please try again in a few minutes";
                return;
            case 7:
                this.f4315b = "Ad request successful but no ad served.";
                return;
            case 8:
                this.f4315b = AD_ACTIVE_MESSAGE;
                return;
            case 9:
                this.f4315b = "The Ad Request cannot be done so frequently. Please wait for some time before loading another ad.";
                return;
            case 10:
                this.f4315b = "An ad is no longer available. Please call load() to fetch a fresh ad.";
                return;
            case 11:
                this.f4315b = "The SDK rejected the ad request as one or more required dependencies could not be found. Please ensure you have included the required dependencies.";
                return;
            case 12:
                this.f4315b = "The SDK rejected the ad load request. Multiple load() call on the same object is not allowed if the previous ad request was successful.";
                return;
            case 13:
                this.f4315b = "Network Request dropped as current request is not GDPR compliant.";
                return;
            case 14:
                this.f4315b = "An ad load is already in progress, getSignals() call in this state is not allowed.";
                return;
            case 15:
                this.f4315b = "An ad load is already in progress, load(response) call in this state is not allowed.";
                return;
            case 16:
                this.f4315b = "Null or empty response as parameter is not allowed in load(response).";
                return;
            case 17:
                this.f4315b = "The Ad Request is terminated because monetization is disabled.";
                return;
            case 18:
                this.f4315b = "An API call is made from non-ui thread.";
                return;
            case 19:
                this.f4315b = "InMobi Ad Object is not configured properly Please check if setBannerSize(int widthInDp, int heightInDp) or setLayoutParams(<Layout_Params>) have been configured correctly";
                return;
            case 20:
                this.f4315b = "The app is running low on memory, hence resulting in failure";
                return;
            case 21:
                this.f4315b = FEATURE_DISABLED;
                return;
            case 22:
                this.f4315b = DEVICE_AUDIO_LEVEL_LOW;
                return;
            default:
                Objects.toString(statusCode);
                return;
        }
    }

    @Nullable
    public final String getMessage() {
        return this.f4315b;
    }

    @NotNull
    public final StatusCode getStatusCode() {
        return this.a;
    }

    @NotNull
    public final InMobiAdRequestStatus setCustomMessage(@Nullable String str) {
        if (str != null) {
            this.f4315b = str;
        }
        return this;
    }
}
