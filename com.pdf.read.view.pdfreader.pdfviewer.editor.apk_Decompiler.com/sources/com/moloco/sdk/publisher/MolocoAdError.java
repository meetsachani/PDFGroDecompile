package com.moloco.sdk.publisher;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.f9;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoAdError {
    public static final int $stable = 0;
    @NotNull
    private final String adUnitId;
    @NotNull
    private final String description;
    @NotNull
    private final ErrorType errorType;
    @NotNull
    private final String networkName;

    public enum AdCreateError {
        SDK_INIT_FAILED("Failed to create `ad` object due to SDK initialization failure.", 1011),
        SDK_INIT_WAS_NOT_COMPLETED("Failed to create `ad` object due to `Moloco.initialize()` not complete.", TTAdConstant.IMAGE_MODE_1012),
        UNABLE_TO_CREATE_AD("Failed to create `ad` object due to `Moloco.initialize()` not complete in time", f9.i);
        
        @NotNull
        private final String description;
        private final int errorCode;

        private AdCreateError(String str, int i) {
            this.description = str;
            this.errorCode = i;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }
    }

    public enum ErrorType {
        UNKNOWN("Generic failure error code", -1),
        SDK_INIT_ERROR("SDK initialization error", 1000),
        SDK_PERSISTENT_HTTP_REQUEST_FAILED_TO_INIT("WorkManager crash that prevents us from creating a persistent http request client", 1001),
        SDK_INVALID_CONFIGURATION("Ad object cannot be created, due to invalid configuration", 1002),
        AD_LOAD_FAILED("Ad is not loaded", 2000),
        AD_LOAD_FAILED_SDK_NOT_INIT("Ad load failed because SDK was not initialized", 2001),
        AD_LOAD_TIMEOUT_ERROR("Ad failed to load because the request timed out", 2003),
        AD_LOAD_LIMIT_REACHED("Ad load limit reached", 2004),
        AD_LOAD_BID_FAILED("Ad failed to load because bid request failed or no fill", 2005),
        AD_LOAD_WEBVIEW_FAILED("Ad failed to load because Webview was *not* available", 2006),
        AD_SHOW_ERROR("Ad show failed despite a successful ad load. Internal renderer error", IronSourceError.ERROR_CAPPING_VALIDATION_FAILED),
        AD_SHOW_ERROR_NOT_LOADED("Ad show failed because ad load was not called", 3001),
        AD_SHOW_ERROR_ALREADY_DISPLAYING("Ad show failed because show() was invoked multiple times when ad was already rendering", 3002),
        AD_BID_PARSE_ERROR("The bid response received was not parseable by the SDK", 4000),
        AD_SIGNAL_COLLECTION_FAILED("The bid token couldn’t be retrieved.", 5000);
        
        @NotNull
        private final String description;
        private final int errorCode;

        private ErrorType(String str, int i) {
            this.description = str;
            this.errorCode = i;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }
    }

    public MolocoAdError(@NotNull String str, @NotNull String str2, @NotNull ErrorType errorType2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "networkName");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(errorType2, "errorType");
        C8255OooO0o0.OooOOO0(str3, "description");
        this.networkName = str;
        this.adUnitId = str2;
        this.errorType = errorType2;
        this.description = str3;
    }

    public static /* synthetic */ MolocoAdError copy$default(MolocoAdError molocoAdError, String str, String str2, ErrorType errorType2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = molocoAdError.networkName;
        }
        if ((i & 2) != 0) {
            str2 = molocoAdError.adUnitId;
        }
        if ((i & 4) != 0) {
            errorType2 = molocoAdError.errorType;
        }
        if ((i & 8) != 0) {
            str3 = molocoAdError.description;
        }
        return molocoAdError.copy(str, str2, errorType2, str3);
    }

    @NotNull
    public final String component1() {
        return this.networkName;
    }

    @NotNull
    public final String component2() {
        return this.adUnitId;
    }

    @NotNull
    public final ErrorType component3() {
        return this.errorType;
    }

    @NotNull
    public final String component4() {
        return this.description;
    }

    @NotNull
    public final MolocoAdError copy(@NotNull String str, @NotNull String str2, @NotNull ErrorType errorType2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "networkName");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(errorType2, "errorType");
        C8255OooO0o0.OooOOO0(str3, "description");
        return new MolocoAdError(str, str2, errorType2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MolocoAdError)) {
            return false;
        }
        MolocoAdError molocoAdError = (MolocoAdError) obj;
        return C8255OooO0o0.OooO0o(this.networkName, molocoAdError.networkName) && C8255OooO0o0.OooO0o(this.adUnitId, molocoAdError.adUnitId) && this.errorType == molocoAdError.errorType && C8255OooO0o0.OooO0o(this.description, molocoAdError.description);
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final ErrorType getErrorType() {
        return this.errorType;
    }

    @NotNull
    public final String getNetworkName() {
        return this.networkName;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(this.networkName.hashCode() * 31, 31, this.adUnitId);
        return this.description.hashCode() + ((this.errorType.hashCode() + HISPj7KHQ7) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("MolocoAdError(networkName=");
        sb.append(this.networkName);
        sb.append(", adUnitId=");
        sb.append(this.adUnitId);
        sb.append(", errorType=");
        sb.append(this.errorType);
        sb.append(", description=");
        return OooOOO0.OooO0OO(sb, this.description, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MolocoAdError(String str, String str2, ErrorType errorType2, String str3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, errorType2, (i & 8) != 0 ? errorType2.getDescription() : str3);
    }
}
