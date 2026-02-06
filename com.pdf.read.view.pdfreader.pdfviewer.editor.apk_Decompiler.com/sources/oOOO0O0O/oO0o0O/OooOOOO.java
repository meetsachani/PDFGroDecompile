package oOOO0O0O.oO0O0O;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.logging.type.LogSeverity;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooOOOO implements Comparable {
    @NotNull
    private static final OooOOOO Accepted;
    @NotNull
    private static final OooOOOO BadGateway;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO BadRequest;
    @NotNull
    private static final OooOOOO Conflict;
    @NotNull
    private static final OooOOOO Continue;
    @NotNull
    private static final OooOOOO Created;
    @NotNull
    private static final OooOOOO ExpectationFailed;
    @NotNull
    private static final OooOOOO FailedDependency;
    @NotNull
    private static final OooOOOO Forbidden;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO Found;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO GatewayTimeout;
    @NotNull
    private static final OooOOOO Gone;
    @NotNull
    private static final OooOOOO InsufficientStorage;
    @NotNull
    private static final OooOOOO InternalServerError;
    @NotNull
    private static final OooOOOO LengthRequired;
    @NotNull
    private static final OooOOOO Locked;
    @NotNull
    private static final OooOOOO MethodNotAllowed;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO MovedPermanently;
    @NotNull
    private static final OooOOOO MultiStatus;
    @NotNull
    private static final OooOOOO MultipleChoices;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO NoContent;
    @NotNull
    private static final OooOOOO NonAuthoritativeInformation;
    @NotNull
    private static final OooOOOO NotAcceptable;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO NotFound;
    @NotNull
    private static final OooOOOO NotImplemented;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO NotModified;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO OK;
    @NotNull
    private static final OooOOOO PartialContent;
    @NotNull
    private static final OooOOOO PayloadTooLarge;
    @NotNull
    private static final OooOOOO PaymentRequired;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO PermanentRedirect;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO PreconditionFailed;
    @NotNull
    private static final OooOOOO Processing;
    @NotNull
    private static final OooOOOO ProxyAuthenticationRequired;
    @NotNull
    private static final OooOOOO RequestHeaderFieldTooLarge;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO RequestTimeout;
    @NotNull
    private static final OooOOOO RequestURITooLong;
    @NotNull
    private static final OooOOOO RequestedRangeNotSatisfiable;
    @NotNull
    private static final OooOOOO ResetContent;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO SeeOther;
    @NotNull
    private static final OooOOOO ServiceUnavailable;
    @NotNull
    private static final OooOOOO SwitchProxy;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO SwitchingProtocols;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO TemporaryRedirect;
    @NotNull
    private static final OooOOOO TooEarly;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOOO TooManyRequests;
    @NotNull
    private static final OooOOOO Unauthorized;
    @NotNull
    private static final OooOOOO UnprocessableEntity;
    @NotNull
    private static final OooOOOO UnsupportedMediaType;
    @NotNull
    private static final OooOOOO UpgradeRequired;
    @NotNull
    private static final OooOOOO UseProxy;
    @NotNull
    private static final OooOOOO VariantAlsoNegotiates;
    @NotNull
    private static final OooOOOO VersionNotSupported;
    @NotNull
    private static final List<OooOOOO> allStatusCodes;
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<Integer, OooOOOO> statusCodesMap;
    @NotNull
    private final String description;
    private final int value;

    static {
        OooOOOO oooOOOO = new OooOOOO(100, "Continue");
        Continue = oooOOOO;
        OooOOOO oooOOOO2 = new OooOOOO(101, "Switching Protocols");
        SwitchingProtocols = oooOOOO2;
        OooOOOO oooOOOO3 = new OooOOOO(102, "Processing");
        Processing = oooOOOO3;
        OooOOOO oooOOOO4 = new OooOOOO(200, "OK");
        OK = oooOOOO4;
        OooOOOO oooOOOO5 = new OooOOOO(201, "Created");
        Created = oooOOOO5;
        OooOOOO oooOOOO6 = new OooOOOO(202, "Accepted");
        Accepted = oooOOOO6;
        OooOOOO oooOOOO7 = new OooOOOO(203, "Non-Authoritative Information");
        NonAuthoritativeInformation = oooOOOO7;
        OooOOOO oooOOOO8 = new OooOOOO(204, "No Content");
        NoContent = oooOOOO8;
        OooOOOO oooOOOO9 = new OooOOOO(205, "Reset Content");
        ResetContent = oooOOOO9;
        OooOOOO oooOOOO10 = new OooOOOO(206, "Partial Content");
        PartialContent = oooOOOO10;
        OooOOOO oooOOOO11 = new OooOOOO(207, "Multi-Status");
        MultiStatus = oooOOOO11;
        OooOOOO oooOOOO12 = new OooOOOO(LogSeverity.NOTICE_VALUE, "Multiple Choices");
        MultipleChoices = oooOOOO12;
        OooOOOO oooOOOO13 = new OooOOOO(Sdk$SDKError.Reason.MRAID_ERROR_VALUE, "Moved Permanently");
        MovedPermanently = oooOOOO13;
        OooOOOO oooOOOO14 = new OooOOOO(Sdk$SDKError.Reason.INVALID_IFA_STATUS_VALUE, "Found");
        Found = oooOOOO14;
        OooOOOO oooOOOO15 = new OooOOOO(303, "See Other");
        SeeOther = oooOOOO15;
        OooOOOO oooOOOO16 = oooOOOO15;
        OooOOOO oooOOOO17 = new OooOOOO(Sdk$SDKError.Reason.AD_EXPIRED_VALUE, "Not Modified");
        NotModified = oooOOOO17;
        OooOOOO oooOOOO18 = oooOOOO17;
        OooOOOO oooOOOO19 = new OooOOOO(Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, "Use Proxy");
        UseProxy = oooOOOO19;
        OooOOOO oooOOOO20 = oooOOOO19;
        OooOOOO oooOOOO21 = new OooOOOO(306, "Switch Proxy");
        SwitchProxy = oooOOOO21;
        OooOOOO oooOOOO22 = oooOOOO21;
        OooOOOO oooOOOO23 = new OooOOOO(307, "Temporary Redirect");
        TemporaryRedirect = oooOOOO23;
        OooOOOO oooOOOO24 = oooOOOO23;
        OooOOOO oooOOOO25 = new OooOOOO(308, "Permanent Redirect");
        PermanentRedirect = oooOOOO25;
        OooOOOO oooOOOO26 = oooOOOO25;
        OooOOOO oooOOOO27 = new OooOOOO(400, "Bad Request");
        BadRequest = oooOOOO27;
        OooOOOO oooOOOO28 = oooOOOO27;
        OooOOOO oooOOOO29 = new OooOOOO(401, "Unauthorized");
        Unauthorized = oooOOOO29;
        OooOOOO oooOOOO30 = oooOOOO29;
        OooOOOO oooOOOO31 = new OooOOOO(TTAdConstant.AD_ID_IS_NULL_CODE, "Payment Required");
        PaymentRequired = oooOOOO31;
        OooOOOO oooOOOO32 = oooOOOO31;
        OooOOOO oooOOOO33 = new OooOOOO(403, "Forbidden");
        Forbidden = oooOOOO33;
        OooOOOO oooOOOO34 = oooOOOO33;
        OooOOOO oooOOOO35 = new OooOOOO(404, "Not Found");
        NotFound = oooOOOO35;
        OooOOOO oooOOOO36 = oooOOOO35;
        OooOOOO oooOOOO37 = new OooOOOO(405, "Method Not Allowed");
        MethodNotAllowed = oooOOOO37;
        OooOOOO oooOOOO38 = oooOOOO37;
        OooOOOO oooOOOO39 = new OooOOOO(406, "Not Acceptable");
        NotAcceptable = oooOOOO39;
        OooOOOO oooOOOO40 = oooOOOO39;
        OooOOOO oooOOOO41 = new OooOOOO(407, "Proxy Authentication Required");
        ProxyAuthenticationRequired = oooOOOO41;
        OooOOOO oooOOOO42 = oooOOOO41;
        OooOOOO oooOOOO43 = new OooOOOO(408, "Request Timeout");
        RequestTimeout = oooOOOO43;
        OooOOOO oooOOOO44 = oooOOOO43;
        OooOOOO oooOOOO45 = new OooOOOO(409, "Conflict");
        Conflict = oooOOOO45;
        OooOOOO oooOOOO46 = oooOOOO45;
        OooOOOO oooOOOO47 = new OooOOOO(410, "Gone");
        Gone = oooOOOO47;
        OooOOOO oooOOOO48 = oooOOOO47;
        OooOOOO oooOOOO49 = new OooOOOO(411, "Length Required");
        LengthRequired = oooOOOO49;
        OooOOOO oooOOOO50 = oooOOOO49;
        OooOOOO oooOOOO51 = new OooOOOO(412, "Precondition Failed");
        PreconditionFailed = oooOOOO51;
        OooOOOO oooOOOO52 = oooOOOO51;
        OooOOOO oooOOOO53 = new OooOOOO(TTAdConstant.VIDEO_INFO_CODE, "Payload Too Large");
        PayloadTooLarge = oooOOOO53;
        OooOOOO oooOOOO54 = oooOOOO53;
        OooOOOO oooOOOO55 = new OooOOOO(TTAdConstant.VIDEO_URL_CODE, "Request-URI Too Long");
        RequestURITooLong = oooOOOO55;
        OooOOOO oooOOOO56 = oooOOOO55;
        OooOOOO oooOOOO57 = new OooOOOO(TTAdConstant.VIDEO_COVER_URL_CODE, "Unsupported Media Type");
        UnsupportedMediaType = oooOOOO57;
        OooOOOO oooOOOO58 = oooOOOO57;
        OooOOOO oooOOOO59 = new OooOOOO(TTAdConstant.PACKAGE_NAME_CODE, "Requested Range Not Satisfiable");
        RequestedRangeNotSatisfiable = oooOOOO59;
        OooOOOO oooOOOO60 = oooOOOO59;
        OooOOOO oooOOOO61 = new OooOOOO(TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, "Expectation Failed");
        ExpectationFailed = oooOOOO61;
        OooOOOO oooOOOO62 = oooOOOO61;
        OooOOOO oooOOOO63 = new OooOOOO(422, "Unprocessable Entity");
        UnprocessableEntity = oooOOOO63;
        OooOOOO oooOOOO64 = oooOOOO63;
        OooOOOO oooOOOO65 = new OooOOOO(423, "Locked");
        Locked = oooOOOO65;
        OooOOOO oooOOOO66 = oooOOOO65;
        OooOOOO oooOOOO67 = new OooOOOO(424, "Failed Dependency");
        FailedDependency = oooOOOO67;
        OooOOOO oooOOOO68 = oooOOOO67;
        OooOOOO oooOOOO69 = new OooOOOO(425, "Too Early");
        TooEarly = oooOOOO69;
        OooOOOO oooOOOO70 = oooOOOO69;
        OooOOOO oooOOOO71 = new OooOOOO(426, "Upgrade Required");
        UpgradeRequired = oooOOOO71;
        OooOOOO oooOOOO72 = oooOOOO71;
        OooOOOO oooOOOO73 = new OooOOOO(429, "Too Many Requests");
        TooManyRequests = oooOOOO73;
        OooOOOO oooOOOO74 = oooOOOO73;
        OooOOOO oooOOOO75 = new OooOOOO(431, "Request Header Fields Too Large");
        RequestHeaderFieldTooLarge = oooOOOO75;
        OooOOOO oooOOOO76 = oooOOOO75;
        OooOOOO oooOOOO77 = new OooOOOO(500, "Internal Server Error");
        InternalServerError = oooOOOO77;
        OooOOOO oooOOOO78 = oooOOOO77;
        OooOOOO oooOOOO79 = new OooOOOO(501, "Not Implemented");
        NotImplemented = oooOOOO79;
        OooOOOO oooOOOO80 = oooOOOO79;
        OooOOOO oooOOOO81 = new OooOOOO(502, "Bad Gateway");
        BadGateway = oooOOOO81;
        OooOOOO oooOOOO82 = oooOOOO81;
        OooOOOO oooOOOO83 = new OooOOOO(PglCryptUtils.COMPRESS_FAILED, "Service Unavailable");
        ServiceUnavailable = oooOOOO83;
        OooOOOO oooOOOO84 = oooOOOO83;
        OooOOOO oooOOOO85 = new OooOOOO(PglCryptUtils.BASE64_FAILED, "Gateway Timeout");
        GatewayTimeout = oooOOOO85;
        OooOOOO oooOOOO86 = oooOOOO85;
        OooOOOO oooOOOO87 = new OooOOOO(505, "HTTP Version Not Supported");
        VersionNotSupported = oooOOOO87;
        OooOOOO oooOOOO88 = oooOOOO87;
        OooOOOO oooOOOO89 = new OooOOOO(506, "Variant Also Negotiates");
        VariantAlsoNegotiates = oooOOOO89;
        OooOOOO oooOOOO90 = new OooOOOO(PglCryptUtils.UNKNOWN_ERR, "Insufficient Storage");
        InsufficientStorage = oooOOOO90;
        List<OooOOOO> o00Ooo = OooOO0O.o00Ooo(oooOOOO, oooOOOO2, oooOOOO3, oooOOOO4, oooOOOO5, oooOOOO6, oooOOOO7, oooOOOO8, oooOOOO9, oooOOOO10, oooOOOO11, oooOOOO12, oooOOOO13, oooOOOO14, oooOOOO16, oooOOOO18, oooOOOO20, oooOOOO22, oooOOOO24, oooOOOO26, oooOOOO28, oooOOOO30, oooOOOO32, oooOOOO34, oooOOOO36, oooOOOO38, oooOOOO40, oooOOOO42, oooOOOO44, oooOOOO46, oooOOOO48, oooOOOO50, oooOOOO52, oooOOOO54, oooOOOO56, oooOOOO58, oooOOOO60, oooOOOO62, oooOOOO64, oooOOOO66, oooOOOO68, oooOOOO70, oooOOOO72, oooOOOO74, oooOOOO76, oooOOOO78, oooOOOO80, oooOOOO82, oooOOOO84, oooOOOO86, oooOOOO88, oooOOOO89, oooOOOO90);
        allStatusCodes = o00Ooo;
        Iterable iterable = o00Ooo;
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(iterable, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (Object next : iterable) {
            linkedHashMap.put(Integer.valueOf(((OooOOOO) next).value), next);
        }
        statusCodesMap = linkedHashMap;
    }

    public OooOOOO(int i, String str) {
        this.value = i;
        this.description = str;
    }

    public final int OooO0oo() {
        return this.value;
    }

    public final int compareTo(Object obj) {
        OooOOOO oooOOOO = (OooOOOO) obj;
        C8255OooO0o0.OooOOO0(oooOOOO, "other");
        return this.value - oooOOOO.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OooOOOO) && ((OooOOOO) obj).value == this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return this.value + ' ' + this.description;
    }
}
