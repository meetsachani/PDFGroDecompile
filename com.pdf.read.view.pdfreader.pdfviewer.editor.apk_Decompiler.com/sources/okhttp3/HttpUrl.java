package okhttp3;

import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.text.Regex;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HttpUrl {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET = "";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    /* access modifiers changed from: private */
    @NotNull
    public static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    @NotNull
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    @NotNull
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
    @NotNull
    public static final String QUERY_ENCODE_SET = " \"'<>#";
    @NotNull
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @Nullable
    private final String fragment;
    @NotNull
    private final String host;
    private final boolean isHttps;
    @NotNull
    private final String password;
    @NotNull
    private final List<String> pathSegments;
    private final int port;
    @Nullable
    private final List<String> queryNamesAndValues;
    @NotNull
    private final String scheme;
    @NotNull
    private final String url;
    @NotNull
    private final String username;

    public static final class Builder {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        public static final String INVALID_HOST = "Invalid URL host";
        @Nullable
        private String encodedFragment;
        @NotNull
        private String encodedPassword = "";
        @NotNull
        private final List<String> encodedPathSegments;
        @Nullable
        private List<String> encodedQueryNamesAndValues;
        @NotNull
        private String encodedUsername = "";
        @Nullable
        private String host;
        private int port = -1;
        @Nullable
        private String scheme;

        public static final class Companion {
            private Companion() {
            }

            /* access modifiers changed from: private */
            public final int parsePort(String str, int i, int i2) {
                try {
                    int parseInt = Integer.parseInt(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i, i2, "", false, false, false, false, (Charset) null, 248, (Object) null));
                    if (1 > parseInt || parseInt >= 65536) {
                        return -1;
                    }
                    return parseInt;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* access modifiers changed from: private */
            public final int portColonOffset(String str, int i, int i2) {
                while (i < i2) {
                    char charAt = str.charAt(i);
                    if (charAt == '[') {
                        do {
                            i++;
                            if (i >= i2) {
                                break;
                            }
                        } while (str.charAt(i) == ']');
                    } else if (charAt == ':') {
                        return i;
                    }
                    i++;
                }
                return i2;
            }

            /* access modifiers changed from: private */
            public final int schemeDelimiterOffset(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char charAt = str.charAt(i);
                if ((C8255OooO0o0.OooOOo(charAt, 97) < 0 || C8255OooO0o0.OooOOo(charAt, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE) > 0) && (C8255OooO0o0.OooOOo(charAt, 65) < 0 || C8255OooO0o0.OooOOo(charAt, 90) > 0)) {
                    return -1;
                }
                int i3 = i + 1;
                while (i3 < i2) {
                    int i4 = i3 + 1;
                    char charAt2 = str.charAt(i3);
                    if (('a' <= charAt2 && charAt2 < '{') || (('A' <= charAt2 && charAt2 < '[') || (('0' <= charAt2 && charAt2 < ':') || charAt2 == '+' || charAt2 == '-' || charAt2 == '.'))) {
                        i3 = i4;
                    } else if (charAt2 == ':') {
                        return i3;
                    } else {
                        return -1;
                    }
                }
                return -1;
            }

            /* access modifiers changed from: private */
            public final int slashCount(String str, int i, int i2) {
                int i3 = 0;
                while (i < i2) {
                    int i4 = i + 1;
                    char charAt = str.charAt(i);
                    if (charAt != '\\' && charAt != '/') {
                        break;
                    }
                    i3++;
                    i = i4;
                }
                return i3;
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add("");
        }

        private final int effectivePort() {
            int i = this.port;
            if (i != -1) {
                return i;
            }
            Companion companion = HttpUrl.Companion;
            String str = this.scheme;
            C8255OooO0o0.OooOO0(str);
            return companion.defaultPort(str);
        }

        private final boolean isDot(String str) {
            return C8255OooO0o0.OooO0o(str, ".") || C8337OooOOo0.o00Oo0(str, "%2e", true);
        }

        private final boolean isDotDot(String str) {
            return C8255OooO0o0.OooO0o(str, "..") || C8337OooOOo0.o00Oo0(str, "%2e.", true) || C8337OooOOo0.o00Oo0(str, ".%2e", true) || C8337OooOOo0.o00Oo0(str, "%2e%2e", true);
        }

        private final void pop() {
            List<String> list = this.encodedPathSegments;
            if (list.remove(list.size() - 1).length() != 0 || !(!this.encodedPathSegments.isEmpty())) {
                this.encodedPathSegments.add("");
                return;
            }
            List<String> list2 = this.encodedPathSegments;
            list2.set(list2.size() - 1, "");
        }

        private final void push(String str, int i, int i2, boolean z, boolean z2) {
            String canonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, false, (Charset) null, PsExtractor.VIDEO_STREAM_MASK, (Object) null);
            if (!isDot(canonicalize$okhttp$default)) {
                if (isDotDot(canonicalize$okhttp$default)) {
                    pop();
                    return;
                }
                if (((CharSequence) C3038OoooO.OooO00o(1, this.encodedPathSegments)).length() == 0) {
                    List<String> list = this.encodedPathSegments;
                    list.set(list.size() - 1, canonicalize$okhttp$default);
                } else {
                    this.encodedPathSegments.add(canonicalize$okhttp$default);
                }
                if (z) {
                    this.encodedPathSegments.add("");
                }
            }
        }

        private final void removeAllCanonicalQueryParameters(String str) {
            List<String> list = this.encodedQueryNamesAndValues;
            C8255OooO0o0.OooOO0(list);
            int size = list.size() - 2;
            int OooOOOo = SJowARcXwM.OooOOOo(size, 0, -2);
            if (OooOOOo <= size) {
                while (true) {
                    int i = size - 2;
                    List<String> list2 = this.encodedQueryNamesAndValues;
                    C8255OooO0o0.OooOO0(list2);
                    if (C8255OooO0o0.OooO0o(str, list2.get(size))) {
                        List<String> list3 = this.encodedQueryNamesAndValues;
                        C8255OooO0o0.OooOO0(list3);
                        list3.remove(size + 1);
                        List<String> list4 = this.encodedQueryNamesAndValues;
                        C8255OooO0o0.OooOO0(list4);
                        list4.remove(size);
                        List<String> list5 = this.encodedQueryNamesAndValues;
                        C8255OooO0o0.OooOO0(list5);
                        if (list5.isEmpty()) {
                            this.encodedQueryNamesAndValues = null;
                            return;
                        }
                    }
                    if (size != OooOOOo) {
                        size = i;
                    } else {
                        return;
                    }
                }
            }
        }

        private final void resolvePath(String str, int i, int i2) {
            if (i != i2) {
                char charAt = str.charAt(i);
                if (charAt == '/' || charAt == '\\') {
                    this.encodedPathSegments.clear();
                    this.encodedPathSegments.add("");
                    i++;
                } else {
                    List<String> list = this.encodedPathSegments;
                    list.set(list.size() - 1, "");
                }
                while (true) {
                    int i3 = i;
                    while (true) {
                        if (i3 < i2) {
                            i = Util.delimiterOffset(str, "/\\", i3, i2);
                            boolean z = i < i2;
                            push(str, i3, i, z, true);
                            if (z) {
                                i3 = i + 1;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }

        @NotNull
        public final Builder addEncodedPathSegment(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "encodedPathSegment");
            push(str, 0, str.length(), false, true);
            return this;
        }

        @NotNull
        public final Builder addEncodedPathSegments(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "encodedPathSegments");
            return addPathSegments(str, true);
        }

        @NotNull
        public final Builder addEncodedQueryParameter(@NotNull String str, @Nullable String str2) {
            C8255OooO0o0.OooOOO0(str, "encodedName");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                setEncodedQueryNamesAndValues$okhttp(new ArrayList());
            }
            List<String> encodedQueryNamesAndValues$okhttp = getEncodedQueryNamesAndValues$okhttp();
            C8255OooO0o0.OooOO0(encodedQueryNamesAndValues$okhttp);
            Companion companion = HttpUrl.Companion;
            encodedQueryNamesAndValues$okhttp.add(Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, (Charset) null, 211, (Object) null));
            List<String> encodedQueryNamesAndValues$okhttp2 = getEncodedQueryNamesAndValues$okhttp();
            C8255OooO0o0.OooOO0(encodedQueryNamesAndValues$okhttp2);
            encodedQueryNamesAndValues$okhttp2.add(str2 == null ? null : Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, (Charset) null, 211, (Object) null));
            return this;
        }

        @NotNull
        public final Builder addPathSegment(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "pathSegment");
            push(str, 0, str.length(), false, false);
            return this;
        }

        @NotNull
        public final Builder addPathSegments(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "pathSegments");
            return addPathSegments(str, false);
        }

        @NotNull
        public final Builder addQueryParameter(@NotNull String str, @Nullable String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                setEncodedQueryNamesAndValues$okhttp(new ArrayList());
            }
            List<String> encodedQueryNamesAndValues$okhttp = getEncodedQueryNamesAndValues$okhttp();
            C8255OooO0o0.OooOO0(encodedQueryNamesAndValues$okhttp);
            Companion companion = HttpUrl.Companion;
            encodedQueryNamesAndValues$okhttp.add(Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, (Charset) null, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, (Object) null));
            List<String> encodedQueryNamesAndValues$okhttp2 = getEncodedQueryNamesAndValues$okhttp();
            C8255OooO0o0.OooOO0(encodedQueryNamesAndValues$okhttp2);
            encodedQueryNamesAndValues$okhttp2.add(str2 == null ? null : Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, (Charset) null, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, (Object) null));
            return this;
        }

        @NotNull
        public final HttpUrl build() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str != null) {
                Companion companion = HttpUrl.Companion;
                String percentDecode$okhttp$default = Companion.percentDecode$okhttp$default(companion, this.encodedUsername, 0, 0, false, 7, (Object) null);
                String percentDecode$okhttp$default2 = Companion.percentDecode$okhttp$default(companion, this.encodedPassword, 0, 0, false, 7, (Object) null);
                String str2 = this.host;
                if (str2 != null) {
                    int effectivePort = effectivePort();
                    Iterable<String> iterable = this.encodedPathSegments;
                    ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
                    for (String percentDecode$okhttp$default3 : iterable) {
                        arrayList2.add(Companion.percentDecode$okhttp$default(HttpUrl.Companion, percentDecode$okhttp$default3, 0, 0, false, 7, (Object) null));
                    }
                    List<String> list = this.encodedQueryNamesAndValues;
                    if (list == null) {
                        arrayList = null;
                    } else {
                        Iterable<String> iterable2 = list;
                        arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable2, 10));
                        for (String str3 : iterable2) {
                            arrayList.add(str3 == null ? null : Companion.percentDecode$okhttp$default(HttpUrl.Companion, str3, 0, 0, true, 3, (Object) null));
                        }
                    }
                    String str4 = this.encodedFragment;
                    return new HttpUrl(str, percentDecode$okhttp$default, percentDecode$okhttp$default2, str2, effectivePort, arrayList2, arrayList, str4 == null ? null : Companion.percentDecode$okhttp$default(HttpUrl.Companion, str4, 0, 0, false, 7, (Object) null), toString());
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        @NotNull
        public final Builder encodedFragment(@Nullable String str) {
            setEncodedFragment$okhttp(str == null ? null : Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", true, false, false, true, (Charset) null, 179, (Object) null));
            return this;
        }

        @NotNull
        public final Builder encodedPassword(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "encodedPassword");
            setEncodedPassword$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset) null, 243, (Object) null));
            return this;
        }

        @NotNull
        public final Builder encodedPath(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "encodedPath");
            if (C8337OooOOo0.o0ooOOo(str, RemoteSettings.FORWARD_SLASH_STRING, false)) {
                resolvePath(str, 0, str.length());
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "unexpected encodedPath: ").toString());
        }

        @NotNull
        public final Builder encodedQuery(@Nullable String str) {
            List<String> list = null;
            if (str != null) {
                Companion companion = HttpUrl.Companion;
                String canonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, (Charset) null, 211, (Object) null);
                if (canonicalize$okhttp$default != null) {
                    list = companion.toQueryNamesAndValues$okhttp(canonicalize$okhttp$default);
                }
            }
            setEncodedQueryNamesAndValues$okhttp(list);
            return this;
        }

        @NotNull
        public final Builder encodedUsername(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "encodedUsername");
            setEncodedUsername$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset) null, 243, (Object) null));
            return this;
        }

        @NotNull
        public final Builder fragment(@Nullable String str) {
            setEncodedFragment$okhttp(str == null ? null : Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", false, false, false, true, (Charset) null, 187, (Object) null));
            return this;
        }

        @Nullable
        public final String getEncodedFragment$okhttp() {
            return this.encodedFragment;
        }

        @NotNull
        public final String getEncodedPassword$okhttp() {
            return this.encodedPassword;
        }

        @NotNull
        public final List<String> getEncodedPathSegments$okhttp() {
            return this.encodedPathSegments;
        }

        @Nullable
        public final List<String> getEncodedQueryNamesAndValues$okhttp() {
            return this.encodedQueryNamesAndValues;
        }

        @NotNull
        public final String getEncodedUsername$okhttp() {
            return this.encodedUsername;
        }

        @Nullable
        public final String getHost$okhttp() {
            return this.host;
        }

        public final int getPort$okhttp() {
            return this.port;
        }

        @Nullable
        public final String getScheme$okhttp() {
            return this.scheme;
        }

        @NotNull
        public final Builder host(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "host");
            String canonicalHost = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, 0, 0, false, 7, (Object) null));
            if (canonicalHost != null) {
                setHost$okhttp(canonicalHost);
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "unexpected host: "));
        }

        @NotNull
        public final Builder parse$okhttp(@Nullable HttpUrl httpUrl, @NotNull String str) {
            int i;
            int delimiterOffset;
            int i2;
            int i3;
            boolean z;
            boolean z2;
            String str2 = str;
            C8255OooO0o0.OooOOO0(str2, "input");
            int indexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(str2, 0, 0, 3, (Object) null);
            int indexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(str2, indexOfFirstNonAsciiWhitespace$default, 0, 2, (Object) null);
            Companion companion = Companion;
            int access$schemeDelimiterOffset = companion.schemeDelimiterOffset(str2, indexOfFirstNonAsciiWhitespace$default, indexOfLastNonAsciiWhitespace$default);
            boolean z3 = true;
            char c = 65535;
            if (access$schemeDelimiterOffset != -1) {
                if (C8337OooOOo0.o0ooOO0(str2, "https:", indexOfFirstNonAsciiWhitespace$default, true)) {
                    this.scheme = TournamentShareDialogURIBuilder.scheme;
                    indexOfFirstNonAsciiWhitespace$default += 6;
                } else if (C8337OooOOo0.o0ooOO0(str2, "http:", indexOfFirstNonAsciiWhitespace$default, true)) {
                    this.scheme = "http";
                    indexOfFirstNonAsciiWhitespace$default += 5;
                } else {
                    StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String substring = str2.substring(0, access$schemeDelimiterOffset);
                    C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb.append(substring);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
            } else if (httpUrl != null) {
                this.scheme = httpUrl.scheme();
            } else {
                if (str.length() > 6) {
                    str2 = C8255OooO0o0.OoooOoO("...", OooOO0.o0000oOo(6, str2));
                }
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str2, "Expected URL scheme 'http' or 'https' but no scheme was found for "));
            }
            int access$slashCount = companion.slashCount(str2, indexOfFirstNonAsciiWhitespace$default, indexOfLastNonAsciiWhitespace$default);
            char c2 = '?';
            char c3 = '#';
            if (access$slashCount >= 2 || httpUrl == null || !C8255OooO0o0.OooO0o(httpUrl.scheme(), this.scheme)) {
                boolean z4 = false;
                boolean z5 = false;
                int i4 = indexOfFirstNonAsciiWhitespace$default + access$slashCount;
                while (true) {
                    delimiterOffset = Util.delimiterOffset(str2, "@/\\?#", i4, indexOfLastNonAsciiWhitespace$default);
                    char charAt = delimiterOffset != indexOfLastNonAsciiWhitespace$default ? str2.charAt(delimiterOffset) : c;
                    if (charAt == c || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        int i5 = delimiterOffset;
                        boolean z6 = z3;
                        i = indexOfLastNonAsciiWhitespace$default;
                        Companion companion2 = Companion;
                        int access$portColonOffset = companion2.portColonOffset(str2, i4, i5);
                        int i6 = access$portColonOffset + 1;
                    } else if (charAt == '@') {
                        if (!z4) {
                            int delimiterOffset2 = Util.delimiterOffset(str2, ':', i4, delimiterOffset);
                            Companion companion3 = HttpUrl.Companion;
                            String str3 = "%40";
                            int i7 = delimiterOffset;
                            int i8 = delimiterOffset2;
                            z = z3;
                            String canonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion3, str, i4, delimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset) null, PsExtractor.VIDEO_STREAM_MASK, (Object) null);
                            if (z5) {
                                canonicalize$okhttp$default = C0810OooO0o.OooOO0O(new StringBuilder(), this.encodedUsername, str3, canonicalize$okhttp$default);
                            }
                            this.encodedUsername = canonicalize$okhttp$default;
                            int i9 = i7;
                            int i10 = i8;
                            if (i10 != i9) {
                                i2 = i9;
                                this.encodedPassword = Companion.canonicalize$okhttp$default(companion3, str, i10 + 1, i9, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset) null, PsExtractor.VIDEO_STREAM_MASK, (Object) null);
                                z2 = z;
                            } else {
                                i2 = i9;
                                z2 = z4;
                            }
                            z4 = z2;
                            i3 = indexOfLastNonAsciiWhitespace$default;
                            z5 = z;
                        } else {
                            i2 = delimiterOffset;
                            z = z3;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.encodedPassword);
                            sb2.append("%40");
                            i3 = indexOfLastNonAsciiWhitespace$default;
                            StringBuilder sb3 = sb2;
                            sb3.append(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i4, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset) null, PsExtractor.VIDEO_STREAM_MASK, (Object) null));
                            this.encodedPassword = sb3.toString();
                        }
                        i4 = i2 + 1;
                        z3 = z;
                        indexOfLastNonAsciiWhitespace$default = i3;
                        c3 = '#';
                        c2 = '?';
                        c = 65535;
                    }
                }
                int i52 = delimiterOffset;
                boolean z62 = z3;
                i = indexOfLastNonAsciiWhitespace$default;
                Companion companion22 = Companion;
                int access$portColonOffset2 = companion22.portColonOffset(str2, i4, i52);
                int i62 = access$portColonOffset2 + 1;
                if (i62 < i52) {
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, i4, access$portColonOffset2, false, 4, (Object) null));
                    int access$parsePort = companion22.parsePort(str2, i62, i52);
                    this.port = access$parsePort;
                    if (access$parsePort == -1) {
                        StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                        String substring2 = str2.substring(i62, i52);
                        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb4.append(substring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                } else {
                    Companion companion4 = HttpUrl.Companion;
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(companion4, str, i4, access$portColonOffset2, false, 4, (Object) null));
                    String str4 = this.scheme;
                    C8255OooO0o0.OooOO0(str4);
                    this.port = companion4.defaultPort(str4);
                }
                if (this.host != null) {
                    indexOfFirstNonAsciiWhitespace$default = i52;
                } else {
                    StringBuilder sb5 = new StringBuilder("Invalid URL host: \"");
                    String substring3 = str2.substring(i4, access$portColonOffset2);
                    C8255OooO0o0.OooOO0o(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb5.append(substring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
            } else {
                this.encodedUsername = httpUrl.encodedUsername();
                this.encodedPassword = httpUrl.encodedPassword();
                this.host = httpUrl.host();
                this.port = httpUrl.port();
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(httpUrl.encodedPathSegments());
                if (indexOfFirstNonAsciiWhitespace$default == indexOfLastNonAsciiWhitespace$default || str2.charAt(indexOfFirstNonAsciiWhitespace$default) == '#') {
                    encodedQuery(httpUrl.encodedQuery());
                }
                i = indexOfLastNonAsciiWhitespace$default;
            }
            int i11 = i;
            int delimiterOffset3 = Util.delimiterOffset(str2, "?#", indexOfFirstNonAsciiWhitespace$default, i11);
            resolvePath(str2, indexOfFirstNonAsciiWhitespace$default, delimiterOffset3);
            if (delimiterOffset3 < i11 && str2.charAt(delimiterOffset3) == '?') {
                int delimiterOffset4 = Util.delimiterOffset(str2, '#', delimiterOffset3, i11);
                Companion companion5 = HttpUrl.Companion;
                this.encodedQueryNamesAndValues = companion5.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(companion5, str, delimiterOffset3 + 1, delimiterOffset4, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, (Charset) null, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, (Object) null));
                delimiterOffset3 = delimiterOffset4;
            }
            if (delimiterOffset3 < i11 && str2.charAt(delimiterOffset3) == '#') {
                this.encodedFragment = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, delimiterOffset3 + 1, i11, "", true, false, false, true, (Charset) null, 176, (Object) null);
            }
            return this;
        }

        @NotNull
        public final Builder password(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "password");
            setEncodedPassword$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, (Charset) null, 251, (Object) null));
            return this;
        }

        @NotNull
        public final Builder port(int i) {
            if (1 > i || i >= 65536) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "unexpected port: ").toString());
            }
            setPort$okhttp(i);
            return this;
        }

        @NotNull
        public final Builder query(@Nullable String str) {
            List<String> list = null;
            if (str != null) {
                Companion companion = HttpUrl.Companion;
                String canonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_ENCODE_SET, false, false, true, false, (Charset) null, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, (Object) null);
                if (canonicalize$okhttp$default != null) {
                    list = companion.toQueryNamesAndValues$okhttp(canonicalize$okhttp$default);
                }
            }
            setEncodedQueryNamesAndValues$okhttp(list);
            return this;
        }

        @NotNull
        public final Builder reencodeForUri$okhttp() {
            String host$okhttp = getHost$okhttp();
            String str = null;
            setHost$okhttp(host$okhttp == null ? null : new Regex("[\"<>^`{|}]").replace((CharSequence) host$okhttp, ""));
            int size = getEncodedPathSegments$okhttp().size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                getEncodedPathSegments$okhttp().set(i2, Companion.canonicalize$okhttp$default(HttpUrl.Companion, getEncodedPathSegments$okhttp().get(i2), 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, (Charset) null, 227, (Object) null));
            }
            List<String> encodedQueryNamesAndValues$okhttp = getEncodedQueryNamesAndValues$okhttp();
            if (encodedQueryNamesAndValues$okhttp != null) {
                int size2 = encodedQueryNamesAndValues$okhttp.size();
                while (i < size2) {
                    int i3 = i + 1;
                    String str2 = encodedQueryNamesAndValues$okhttp.get(i);
                    encodedQueryNamesAndValues$okhttp.set(i, str2 == null ? null : Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, (Charset) null, 195, (Object) null));
                    i = i3;
                }
            }
            String encodedFragment$okhttp = getEncodedFragment$okhttp();
            if (encodedFragment$okhttp != null) {
                str = Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedFragment$okhttp, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, true, (Charset) null, 163, (Object) null);
            }
            setEncodedFragment$okhttp(str);
            return this;
        }

        @NotNull
        public final Builder removeAllEncodedQueryParameters(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "encodedName");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, (Charset) null, 211, (Object) null));
            return this;
        }

        @NotNull
        public final Builder removeAllQueryParameters(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "name");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, (Charset) null, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, (Object) null));
            return this;
        }

        @NotNull
        public final Builder removePathSegment(int i) {
            getEncodedPathSegments$okhttp().remove(i);
            if (getEncodedPathSegments$okhttp().isEmpty()) {
                getEncodedPathSegments$okhttp().add("");
            }
            return this;
        }

        @NotNull
        public final Builder scheme(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "scheme");
            if (str.equalsIgnoreCase("http")) {
                setScheme$okhttp("http");
            } else if (str.equalsIgnoreCase(TournamentShareDialogURIBuilder.scheme)) {
                setScheme$okhttp(TournamentShareDialogURIBuilder.scheme);
            } else {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "unexpected scheme: "));
            }
            return this;
        }

        public final void setEncodedFragment$okhttp(@Nullable String str) {
            this.encodedFragment = str;
        }

        public final void setEncodedPassword$okhttp(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.encodedPassword = str;
        }

        @NotNull
        public final Builder setEncodedPathSegment(int i, @NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "encodedPathSegment");
            String canonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, true, false, false, false, (Charset) null, 243, (Object) null);
            getEncodedPathSegments$okhttp().set(i, canonicalize$okhttp$default);
            if (!isDot(canonicalize$okhttp$default) && !isDotDot(canonicalize$okhttp$default)) {
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "unexpected path segment: ").toString());
        }

        public final void setEncodedQueryNamesAndValues$okhttp(@Nullable List<String> list) {
            this.encodedQueryNamesAndValues = list;
        }

        @NotNull
        public final Builder setEncodedQueryParameter(@NotNull String str, @Nullable String str2) {
            C8255OooO0o0.OooOOO0(str, "encodedName");
            removeAllEncodedQueryParameters(str);
            addEncodedQueryParameter(str, str2);
            return this;
        }

        public final void setEncodedUsername$okhttp(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.encodedUsername = str;
        }

        public final void setHost$okhttp(@Nullable String str) {
            this.host = str;
        }

        @NotNull
        public final Builder setPathSegment(int i, @NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "pathSegment");
            String canonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, false, false, false, false, (Charset) null, 251, (Object) null);
            if (isDot(canonicalize$okhttp$default) || isDotDot(canonicalize$okhttp$default)) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "unexpected path segment: ").toString());
            }
            getEncodedPathSegments$okhttp().set(i, canonicalize$okhttp$default);
            return this;
        }

        public final void setPort$okhttp(int i) {
            this.port = i;
        }

        @NotNull
        public final Builder setQueryParameter(@NotNull String str, @Nullable String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            removeAllQueryParameters(str);
            addQueryParameter(str, str2);
            return this;
        }

        public final void setScheme$okhttp(@Nullable String str) {
            this.scheme = str;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a4, code lost:
            if (r1 != r3.defaultPort(r4)) goto L_0x00a6;
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String toString() {
            /*
                r5 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r5.getScheme$okhttp()
                if (r1 == 0) goto L_0x0018
                java.lang.String r1 = r5.getScheme$okhttp()
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                goto L_0x001d
            L_0x0018:
                java.lang.String r1 = "//"
                r0.append(r1)
            L_0x001d:
                java.lang.String r1 = r5.getEncodedUsername$okhttp()
                int r1 = r1.length()
                r2 = 58
                if (r1 <= 0) goto L_0x002a
                goto L_0x0034
            L_0x002a:
                java.lang.String r1 = r5.getEncodedPassword$okhttp()
                int r1 = r1.length()
                if (r1 <= 0) goto L_0x0054
            L_0x0034:
                java.lang.String r1 = r5.getEncodedUsername$okhttp()
                r0.append(r1)
                java.lang.String r1 = r5.getEncodedPassword$okhttp()
                int r1 = r1.length()
                if (r1 <= 0) goto L_0x004f
                r0.append(r2)
                java.lang.String r1 = r5.getEncodedPassword$okhttp()
                r0.append(r1)
            L_0x004f:
                r1 = 64
                r0.append(r1)
            L_0x0054:
                java.lang.String r1 = r5.getHost$okhttp()
                if (r1 == 0) goto L_0x0080
                java.lang.String r1 = r5.getHost$okhttp()
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
                boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0OO00O(r1, r2)
                if (r1 == 0) goto L_0x0079
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r5.getHost$okhttp()
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L_0x0080
            L_0x0079:
                java.lang.String r1 = r5.getHost$okhttp()
                r0.append(r1)
            L_0x0080:
                int r1 = r5.getPort$okhttp()
                r3 = -1
                if (r1 != r3) goto L_0x008d
                java.lang.String r1 = r5.getScheme$okhttp()
                if (r1 == 0) goto L_0x00ac
            L_0x008d:
                int r1 = r5.effectivePort()
                java.lang.String r3 = r5.getScheme$okhttp()
                if (r3 == 0) goto L_0x00a6
                okhttp3.HttpUrl$Companion r3 = okhttp3.HttpUrl.Companion
                java.lang.String r4 = r5.getScheme$okhttp()
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
                int r3 = r3.defaultPort(r4)
                if (r1 == r3) goto L_0x00ac
            L_0x00a6:
                r0.append(r2)
                r0.append(r1)
            L_0x00ac:
                okhttp3.HttpUrl$Companion r1 = okhttp3.HttpUrl.Companion
                java.util.List r2 = r5.getEncodedPathSegments$okhttp()
                r1.toPathString$okhttp(r2, r0)
                java.util.List r2 = r5.getEncodedQueryNamesAndValues$okhttp()
                if (r2 == 0) goto L_0x00ca
                r2 = 63
                r0.append(r2)
                java.util.List r2 = r5.getEncodedQueryNamesAndValues$okhttp()
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
                r1.toQueryString$okhttp(r2, r0)
            L_0x00ca:
                java.lang.String r1 = r5.getEncodedFragment$okhttp()
                if (r1 == 0) goto L_0x00dc
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r5.getEncodedFragment$okhttp()
                r0.append(r1)
            L_0x00dc:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.toString():java.lang.String");
        }

        @NotNull
        public final Builder username(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
            setEncodedUsername$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, (Charset) null, 251, (Object) null));
            return this;
        }

        private final Builder addPathSegments(String str, boolean z) {
            int i = 0;
            do {
                int delimiterOffset = Util.delimiterOffset(str, "/\\", i, str.length());
                push(str, i, delimiterOffset, delimiterOffset < str.length(), z);
                i = delimiterOffset + 1;
            } while (i <= str.length());
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ String canonicalize$okhttp$default(Companion companion, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            int i4 = i3;
            return companion.canonicalize$okhttp(str, (i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? str.length() : i2, str2, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? false : z2, (i4 & 32) != 0 ? false : z3, (i4 & 64) != 0 ? false : z4, (i4 & 128) != 0 ? null : charset);
        }

        private final boolean isPercentEncoded(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && Util.parseHexDigit(str.charAt(i + 1)) != -1 && Util.parseHexDigit(str.charAt(i3)) != -1;
        }

        public static /* synthetic */ String percentDecode$okhttp$default(Companion companion, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return companion.percentDecode$okhttp(str, i, i2, z);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0061, code lost:
            if (isPercentEncoded(r15, r4, r2) == false) goto L_0x006c;
         */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void writeCanonicalized(oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB r14, java.lang.String r15, int r16, int r17, java.lang.String r18, boolean r19, boolean r20, boolean r21, boolean r22, java.nio.charset.Charset r23) {
            /*
                r13 = this;
                r0 = r14
                r1 = r15
                r2 = r17
                r3 = r23
                r4 = 0
                r5 = r4
                r4 = r16
            L_0x000a:
                if (r4 >= r2) goto L_0x00b9
                int r6 = r15.codePointAt(r4)
                if (r19 == 0) goto L_0x0027
                r7 = 9
                if (r6 == r7) goto L_0x0022
                r7 = 10
                if (r6 == r7) goto L_0x0022
                r7 = 12
                if (r6 == r7) goto L_0x0022
                r7 = 13
                if (r6 != r7) goto L_0x0027
            L_0x0022:
                r7 = r13
                r9 = r18
                goto L_0x00b2
            L_0x0027:
                r7 = 43
                if (r6 != r7) goto L_0x0038
                if (r21 == 0) goto L_0x0038
                if (r19 == 0) goto L_0x0032
                java.lang.String r7 = "+"
                goto L_0x0034
            L_0x0032:
                java.lang.String r7 = "%2B"
            L_0x0034:
                r14.o0000OOo(r7)
                goto L_0x0022
            L_0x0038:
                r7 = 32
                r8 = 37
                if (r6 < r7) goto L_0x0049
                r7 = 127(0x7f, float:1.78E-43)
                if (r6 == r7) goto L_0x0049
                r7 = 128(0x80, float:1.794E-43)
                if (r6 < r7) goto L_0x004d
                if (r22 == 0) goto L_0x0049
                goto L_0x004d
            L_0x0049:
                r7 = r13
                r9 = r18
                goto L_0x006c
            L_0x004d:
                char r7 = (char) r6
                r9 = r18
                boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0OO00O(r9, r7)
                if (r7 != 0) goto L_0x0066
                if (r6 != r8) goto L_0x0064
                if (r19 == 0) goto L_0x0066
                if (r20 == 0) goto L_0x0064
                r7 = r13
                boolean r10 = r13.isPercentEncoded(r15, r4, r2)
                if (r10 != 0) goto L_0x0068
                goto L_0x006c
            L_0x0064:
                r7 = r13
                goto L_0x0068
            L_0x0066:
                r7 = r13
                goto L_0x006c
            L_0x0068:
                r14.o0000Oo0(r6)
                goto L_0x00b2
            L_0x006c:
                if (r5 != 0) goto L_0x0073
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r5 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
                r5.<init>()
            L_0x0073:
                if (r3 == 0) goto L_0x0087
                java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
                boolean r10 = r3.equals(r10)
                if (r10 == 0) goto L_0x007e
                goto L_0x0087
            L_0x007e:
                int r10 = java.lang.Character.charCount(r6)
                int r10 = r10 + r4
                r5.o0000OO0(r15, r4, r10, r3)
                goto L_0x008a
            L_0x0087:
                r5.o0000Oo0(r6)
            L_0x008a:
                boolean r10 = r5.Oooooo0()
                if (r10 != 0) goto L_0x00b2
                byte r10 = r5.readByte()
                r11 = r10 & 255(0xff, float:3.57E-43)
                r14.o00000o0(r8)
                char[] r12 = okhttp3.HttpUrl.HEX_DIGITS
                int r11 = r11 >> 4
                r11 = r11 & 15
                char r11 = r12[r11]
                r14.o00000o0(r11)
                char[] r11 = okhttp3.HttpUrl.HEX_DIGITS
                r10 = r10 & 15
                char r10 = r11[r10]
                r14.o00000o0(r10)
                goto L_0x008a
            L_0x00b2:
                int r6 = java.lang.Character.charCount(r6)
                int r4 = r4 + r6
                goto L_0x000a
            L_0x00b9:
                r7 = r13
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Companion.writeCanonicalized(oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean, java.nio.charset.Charset):void");
        }

        private final void writePercentDecoded(C8803OyIbF7L6XB oyIbF7L6XB, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                int codePointAt = str.codePointAt(i);
                if (codePointAt == 37 && (i3 = i + 2) < i2) {
                    int parseHexDigit = Util.parseHexDigit(str.charAt(i + 1));
                    int parseHexDigit2 = Util.parseHexDigit(str.charAt(i3));
                    if (!(parseHexDigit == -1 || parseHexDigit2 == -1)) {
                        oyIbF7L6XB.o00000o0((parseHexDigit << 4) + parseHexDigit2);
                        i = Character.charCount(codePointAt) + i3;
                    }
                } else if (codePointAt == 43 && z) {
                    oyIbF7L6XB.o00000o0(32);
                    i++;
                }
                oyIbF7L6XB.o0000Oo0(codePointAt);
                i += Character.charCount(codePointAt);
            }
        }

        @C8197BsUTWEAMAI
        @NotNull
        /* renamed from: -deprecated_get  reason: not valid java name */
        public final HttpUrl m4527deprecated_get(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "url");
            return get(str);
        }

        @C8197BsUTWEAMAI
        @Nullable
        /* renamed from: -deprecated_parse  reason: not valid java name */
        public final HttpUrl m4530deprecated_parse(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "url");
            return parse(str);
        }

        /* JADX WARNING: type inference failed for: r12v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
        @NotNull
        public final String canonicalize$okhttp(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
            String str3 = str;
            int i3 = i2;
            String str4 = str2;
            C8255OooO0o0.OooOOO0(str, "<this>");
            C8255OooO0o0.OooOOO0(str4, "encodeSet");
            int i4 = i;
            while (i4 < i3) {
                int codePointAt = str.codePointAt(i4);
                if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || z4) && !OooOO0.o0OO00O(str4, (char) codePointAt))) {
                    if (codePointAt == 37) {
                        if (z) {
                            if (z2) {
                                if (!isPercentEncoded(str, i4, i3)) {
                                    ? obj = new Object();
                                    int i5 = i;
                                    obj.o0000OOO(i, i4, str);
                                    writeCanonicalized(obj, str, i4, i2, str2, z, z2, z3, z4, charset);
                                    return obj.Oooo0o0();
                                }
                                if (codePointAt == 43 || !z3) {
                                    i4 += Character.charCount(codePointAt);
                                } else {
                                    ? obj2 = new Object();
                                    int i52 = i;
                                    obj2.o0000OOO(i, i4, str);
                                    writeCanonicalized(obj2, str, i4, i2, str2, z, z2, z3, z4, charset);
                                    return obj2.Oooo0o0();
                                }
                            }
                        }
                    }
                    if (codePointAt == 43) {
                    }
                    i4 += Character.charCount(codePointAt);
                }
                ? obj22 = new Object();
                int i522 = i;
                obj22.o0000OOO(i, i4, str);
                writeCanonicalized(obj22, str, i4, i2, str2, z, z2, z3, z4, charset);
                return obj22.Oooo0o0();
            }
            int i6 = i;
            String substring = str.substring(i, i2);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public final int defaultPort(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "scheme");
            if (str.equals("http")) {
                return 80;
            }
            return str.equals(TournamentShareDialogURIBuilder.scheme) ? 443 : -1;
        }

        @NotNull
        public final HttpUrl get(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<this>");
            return new Builder().parse$okhttp((HttpUrl) null, str).build();
        }

        @Nullable
        public final HttpUrl parse(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<this>");
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
        @NotNull
        public final String percentDecode$okhttp(@NotNull String str, int i, int i2, boolean z) {
            C8255OooO0o0.OooOOO0(str, "<this>");
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char charAt = str.charAt(i3);
                if (charAt == '%' || (charAt == '+' && z)) {
                    ? obj = new Object();
                    obj.o0000OOO(i, i3, str);
                    writePercentDecoded(obj, str, i3, i2, z);
                    return obj.Oooo0o0();
                }
                i3 = i4;
            }
            String substring = str.substring(i, i2);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public final void toPathString$okhttp(@NotNull List<String> list, @NotNull StringBuilder sb) {
            C8255OooO0o0.OooOOO0(list, "<this>");
            C8255OooO0o0.OooOOO0(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append(list.get(i));
            }
        }

        @NotNull
        public final List<String> toQueryNamesAndValues$okhttp(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int o00000OO = OooOO0.o00000OO(str, '&', i, false, 4);
                if (o00000OO == -1) {
                    o00000OO = str.length();
                }
                int o00000OO2 = OooOO0.o00000OO(str, dc.T, i, false, 4);
                if (o00000OO2 == -1 || o00000OO2 > o00000OO) {
                    String substring = str.substring(i, o00000OO);
                    C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    arrayList.add((Object) null);
                } else {
                    String substring2 = str.substring(i, o00000OO2);
                    C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    String substring3 = str.substring(o00000OO2 + 1, o00000OO);
                    C8255OooO0o0.OooOO0o(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring3);
                }
                i = o00000OO + 1;
            }
            return arrayList;
        }

        public final void toQueryString$okhttp(@NotNull List<String> list, @NotNull StringBuilder sb) {
            C8255OooO0o0.OooOOO0(list, "<this>");
            C8255OooO0o0.OooOOO0(sb, "out");
            C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, list.size()));
            int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
            int DxDJysLV5r = o00000oO.DxDJysLV5r();
            int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
            if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
                while (true) {
                    int i = HISPj7KHQ7 + BsUTWEAMAI;
                    String str = list.get(HISPj7KHQ7);
                    String str2 = list.get(HISPj7KHQ7 + 1);
                    if (HISPj7KHQ7 > 0) {
                        sb.append('&');
                    }
                    sb.append(str);
                    if (str2 != null) {
                        sb.append(dc.T);
                        sb.append(str2);
                    }
                    if (HISPj7KHQ7 != DxDJysLV5r) {
                        HISPj7KHQ7 = i;
                    } else {
                        return;
                    }
                }
            }
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @C8197BsUTWEAMAI
        @Nullable
        /* renamed from: -deprecated_get  reason: not valid java name */
        public final HttpUrl m4529deprecated_get(@NotNull URL url) {
            C8255OooO0o0.OooOOO0(url, "url");
            return get(url);
        }

        @Nullable
        public final HttpUrl get(@NotNull URL url) {
            C8255OooO0o0.OooOOO0(url, "<this>");
            String url2 = url.toString();
            C8255OooO0o0.OooOO0o(url2, "toString()");
            return parse(url2);
        }

        @C8197BsUTWEAMAI
        @Nullable
        /* renamed from: -deprecated_get  reason: not valid java name */
        public final HttpUrl m4528deprecated_get(@NotNull URI uri) {
            C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
            return get(uri);
        }

        @Nullable
        public final HttpUrl get(@NotNull URI uri) {
            C8255OooO0o0.OooOOO0(uri, "<this>");
            String uri2 = uri.toString();
            C8255OooO0o0.OooOO0o(uri2, "toString()");
            return parse(uri2);
        }
    }

    public HttpUrl(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull List<String> list, @Nullable List<String> list2, @Nullable String str5, @NotNull String str6) {
        C8255OooO0o0.OooOOO0(str, "scheme");
        C8255OooO0o0.OooOOO0(str2, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        C8255OooO0o0.OooOOO0(str3, "password");
        C8255OooO0o0.OooOOO0(str4, "host");
        C8255OooO0o0.OooOOO0(list, "pathSegments");
        C8255OooO0o0.OooOOO0(str6, "url");
        this.scheme = str;
        this.username = str2;
        this.password = str3;
        this.host = str4;
        this.port = i;
        this.pathSegments = list;
        this.queryNamesAndValues = list2;
        this.fragment = str5;
        this.url = str6;
        this.isHttps = C8255OooO0o0.OooO0o(str, TournamentShareDialogURIBuilder.scheme);
    }

    public static final int defaultPort(@NotNull String str) {
        return Companion.defaultPort(str);
    }

    @NotNull
    public static final HttpUrl get(@NotNull String str) {
        return Companion.get(str);
    }

    @Nullable
    public static final HttpUrl parse(@NotNull String str) {
        return Companion.parse(str);
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_encodedFragment  reason: not valid java name */
    public final String m4508deprecated_encodedFragment() {
        return encodedFragment();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_encodedPassword  reason: not valid java name */
    public final String m4509deprecated_encodedPassword() {
        return encodedPassword();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_encodedPath  reason: not valid java name */
    public final String m4510deprecated_encodedPath() {
        return encodedPath();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_encodedPathSegments  reason: not valid java name */
    public final List<String> m4511deprecated_encodedPathSegments() {
        return encodedPathSegments();
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_encodedQuery  reason: not valid java name */
    public final String m4512deprecated_encodedQuery() {
        return encodedQuery();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_encodedUsername  reason: not valid java name */
    public final String m4513deprecated_encodedUsername() {
        return encodedUsername();
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_fragment  reason: not valid java name */
    public final String m4514deprecated_fragment() {
        return this.fragment;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_host  reason: not valid java name */
    public final String m4515deprecated_host() {
        return this.host;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_password  reason: not valid java name */
    public final String m4516deprecated_password() {
        return this.password;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_pathSegments  reason: not valid java name */
    public final List<String> m4517deprecated_pathSegments() {
        return this.pathSegments;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_pathSize  reason: not valid java name */
    public final int m4518deprecated_pathSize() {
        return pathSize();
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_port  reason: not valid java name */
    public final int m4519deprecated_port() {
        return this.port;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_query  reason: not valid java name */
    public final String m4520deprecated_query() {
        return query();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_queryParameterNames  reason: not valid java name */
    public final Set<String> m4521deprecated_queryParameterNames() {
        return queryParameterNames();
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_querySize  reason: not valid java name */
    public final int m4522deprecated_querySize() {
        return querySize();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_scheme  reason: not valid java name */
    public final String m4523deprecated_scheme() {
        return this.scheme;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_uri  reason: not valid java name */
    public final URI m4524deprecated_uri() {
        return uri();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_url  reason: not valid java name */
    public final URL m4525deprecated_url() {
        return url();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_username  reason: not valid java name */
    public final String m4526deprecated_username() {
        return this.username;
    }

    @Nullable
    public final String encodedFragment() {
        if (this.fragment == null) {
            return null;
        }
        String substring = this.url.substring(OooOO0.o00000OO(this.url, '#', 0, false, 6) + 1);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    @NotNull
    public final String encodedPassword() {
        if (this.password.length() == 0) {
            return "";
        }
        int o00000OO = OooOO0.o00000OO(this.url, '@', 0, false, 6);
        String substring = this.url.substring(OooOO0.o00000OO(this.url, ':', this.scheme.length() + 3, false, 4) + 1, o00000OO);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    public final String encodedPath() {
        int o00000OO = OooOO0.o00000OO(this.url, '/', this.scheme.length() + 3, false, 4);
        String str = this.url;
        String substring = this.url.substring(o00000OO, Util.delimiterOffset(str, "?#", o00000OO, str.length()));
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    public final List<String> encodedPathSegments() {
        int o00000OO = OooOO0.o00000OO(this.url, '/', this.scheme.length() + 3, false, 4);
        String str = this.url;
        int delimiterOffset = Util.delimiterOffset(str, "?#", o00000OO, str.length());
        ArrayList arrayList = new ArrayList();
        while (o00000OO < delimiterOffset) {
            int i = o00000OO + 1;
            int delimiterOffset2 = Util.delimiterOffset(this.url, '/', i, delimiterOffset);
            String substring = this.url.substring(i, delimiterOffset2);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            o00000OO = delimiterOffset2;
        }
        return arrayList;
    }

    @Nullable
    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int o00000OO = OooOO0.o00000OO(this.url, '?', 0, false, 6) + 1;
        String str = this.url;
        String substring = this.url.substring(o00000OO, Util.delimiterOffset(str, '#', o00000OO, str.length()));
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    public final String encodedUsername() {
        if (this.username.length() == 0) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String substring = this.url.substring(length, Util.delimiterOffset(str, ":@", length, str.length()));
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof HttpUrl) && C8255OooO0o0.OooO0o(((HttpUrl) obj).url, this.url);
    }

    @Nullable
    public final String fragment() {
        return this.fragment;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @NotNull
    public final String host() {
        return this.host;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.setScheme$okhttp(this.scheme);
        builder.setEncodedUsername$okhttp(encodedUsername());
        builder.setEncodedPassword$okhttp(encodedPassword());
        builder.setHost$okhttp(this.host);
        builder.setPort$okhttp(this.port != Companion.defaultPort(this.scheme) ? this.port : -1);
        builder.getEncodedPathSegments$okhttp().clear();
        builder.getEncodedPathSegments$okhttp().addAll(encodedPathSegments());
        builder.encodedQuery(encodedQuery());
        builder.setEncodedFragment$okhttp(encodedFragment());
        return builder;
    }

    @NotNull
    public final String password() {
        return this.password;
    }

    @NotNull
    public final List<String> pathSegments() {
        return this.pathSegments;
    }

    public final int pathSize() {
        return this.pathSegments.size();
    }

    public final int port() {
        return this.port;
    }

    @Nullable
    public final String query() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Companion.toQueryString$okhttp(this.queryNamesAndValues, sb);
        return sb.toString();
    }

    @Nullable
    public final String queryParameter(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            return null;
        }
        C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, list.size()));
        int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
        int DxDJysLV5r = o00000oO.DxDJysLV5r();
        int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
        if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
            while (true) {
                int i = HISPj7KHQ7 + BsUTWEAMAI;
                if (str.equals(this.queryNamesAndValues.get(HISPj7KHQ7))) {
                    return this.queryNamesAndValues.get(HISPj7KHQ7 + 1);
                }
                if (HISPj7KHQ7 == DxDJysLV5r) {
                    break;
                }
                HISPj7KHQ7 = i;
            }
        }
        return null;
    }

    @NotNull
    public final String queryParameterName(int i) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            String str = list.get(i * 2);
            C8255OooO0o0.OooOO0(str);
            return str;
        }
        throw new IndexOutOfBoundsException();
    }

    @NotNull
    public final Set<String> queryParameterNames() {
        if (this.queryNamesAndValues == null) {
            return EmptySet.INSTANCE;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, this.queryNamesAndValues.size()));
        int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
        int DxDJysLV5r = o00000oO.DxDJysLV5r();
        int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
        if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
            while (true) {
                int i = HISPj7KHQ7 + BsUTWEAMAI;
                String str = this.queryNamesAndValues.get(HISPj7KHQ7);
                C8255OooO0o0.OooOO0(str);
                linkedHashSet.add(str);
                if (HISPj7KHQ7 == DxDJysLV5r) {
                    break;
                }
                HISPj7KHQ7 = i;
            }
        }
        Set<String> unmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(result)");
        return unmodifiableSet;
    }

    @Nullable
    public final String queryParameterValue(int i) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.get((i * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @NotNull
    public final List<String> queryParameterValues(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        if (this.queryNamesAndValues == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, C6676OooO0o.o0000oo(0, this.queryNamesAndValues.size()));
        int HISPj7KHQ7 = o00000oO.HISPj7KHQ7();
        int DxDJysLV5r = o00000oO.DxDJysLV5r();
        int BsUTWEAMAI = o00000oO.BsUTWEAMAI();
        if ((BsUTWEAMAI > 0 && HISPj7KHQ7 <= DxDJysLV5r) || (BsUTWEAMAI < 0 && DxDJysLV5r <= HISPj7KHQ7)) {
            while (true) {
                int i = HISPj7KHQ7 + BsUTWEAMAI;
                if (str.equals(this.queryNamesAndValues.get(HISPj7KHQ7))) {
                    arrayList.add(this.queryNamesAndValues.get(HISPj7KHQ7 + 1));
                }
                if (HISPj7KHQ7 == DxDJysLV5r) {
                    break;
                }
                HISPj7KHQ7 = i;
            }
        }
        List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
        C8255OooO0o0.OooOO0o(unmodifiableList, "unmodifiableList(result)");
        return unmodifiableList;
    }

    public final int querySize() {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    @NotNull
    public final String redact() {
        Builder newBuilder = newBuilder("/...");
        C8255OooO0o0.OooOO0(newBuilder);
        return newBuilder.username("").password("").build().toString();
    }

    @Nullable
    public final HttpUrl resolve(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "link");
        Builder newBuilder = newBuilder(str);
        if (newBuilder == null) {
            return null;
        }
        return newBuilder.build();
    }

    @NotNull
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    public String toString() {
        return this.url;
    }

    @Nullable
    public final String topPrivateDomain() {
        if (Util.canParseAsIpAddress(this.host)) {
            return null;
        }
        return PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
    }

    @NotNull
    public final URI uri() {
        String builder = newBuilder().reencodeForUri$okhttp().toString();
        try {
            return new URI(builder);
        } catch (URISyntaxException e) {
            try {
                URI create = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace((CharSequence) builder, ""));
                C8255OooO0o0.OooOO0o(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    @NotNull
    public final URL url() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @NotNull
    public final String username() {
        return this.username;
    }

    @Nullable
    public static final HttpUrl get(@NotNull URI uri) {
        return Companion.get(uri);
    }

    @Nullable
    public static final HttpUrl get(@NotNull URL url2) {
        return Companion.get(url2);
    }

    @Nullable
    public final Builder newBuilder(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "link");
        try {
            return new Builder().parse$okhttp(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
