package okhttp3.internal.http;

import com.ironsource.d9;
import com.ironsource.qt;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

public final class HttpHeaders {
    @NotNull
    private static final ByteString QUOTED_STRING_DELIMITERS = C8771OooO0OO.eyd3OXAZgV("\"\\");
    @NotNull
    private static final ByteString TOKEN_DELIMITERS = C8771OooO0OO.eyd3OXAZgV("\t ,=");

    static {
        ByteString.Companion.getClass();
    }

    @C8197BsUTWEAMAI
    public static final boolean hasBody(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, qt.n);
        return promisesBody(response);
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    @NotNull
    public static final List<Challenge> parseChallenges(@NotNull Headers headers, @NotNull String str) {
        C8255OooO0o0.OooOOO0(headers, "<this>");
        C8255OooO0o0.OooOOO0(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (str.equalsIgnoreCase(headers.name(i))) {
                ? obj = new Object();
                obj.o0000OOo(headers.value(i));
                try {
                    readChallengeHeader(obj, arrayList);
                } catch (EOFException e) {
                    Platform.Companion.get().log("Unable to parse challenge", 5, e);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public static final boolean promisesBody(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, "<this>");
        if (C8255OooO0o0.OooO0o(response.request().method(), "HEAD")) {
            return false;
        }
        int code = response.code();
        return (((code >= 100 && code < 200) || code == 204 || code == 304) && Util.headersContentLength(response) == -1 && !"chunked".equalsIgnoreCase(Response.header$default(response, "Transfer-Encoding", (String) null, 2, (Object) null))) ? false : true;
    }

    private static final void readChallengeHeader(C8803OyIbF7L6XB oyIbF7L6XB, List<Challenge> list) throws EOFException {
        String readToken;
        int skipAll;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    skipCommasAndWhitespace(oyIbF7L6XB);
                    str = readToken(oyIbF7L6XB);
                    if (str == null) {
                        return;
                    }
                }
                boolean skipCommasAndWhitespace = skipCommasAndWhitespace(oyIbF7L6XB);
                readToken = readToken(oyIbF7L6XB);
                if (readToken != null) {
                    skipAll = Util.skipAll(oyIbF7L6XB, (byte) 61);
                    boolean skipCommasAndWhitespace2 = skipCommasAndWhitespace(oyIbF7L6XB);
                    if (skipCommasAndWhitespace || (!skipCommasAndWhitespace2 && !oyIbF7L6XB.Oooooo0())) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int skipAll2 = Util.skipAll(oyIbF7L6XB, (byte) 61) + skipAll;
                        while (true) {
                            if (readToken == null) {
                                readToken = readToken(oyIbF7L6XB);
                                if (skipCommasAndWhitespace(oyIbF7L6XB)) {
                                    continue;
                                    break;
                                }
                                skipAll2 = Util.skipAll(oyIbF7L6XB, (byte) 61);
                            }
                            if (skipAll2 == 0) {
                                continue;
                                break;
                            } else if (skipAll2 <= 1 && !skipCommasAndWhitespace(oyIbF7L6XB)) {
                                String readQuotedString = startsWith(oyIbF7L6XB, (byte) 34) ? readQuotedString(oyIbF7L6XB) : readToken(oyIbF7L6XB);
                                if (readQuotedString == null || ((String) linkedHashMap.put(readToken, readQuotedString)) != null) {
                                    return;
                                }
                                if (skipCommasAndWhitespace(oyIbF7L6XB) || oyIbF7L6XB.Oooooo0()) {
                                    readToken = null;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        list.add(new Challenge(str, (Map<String, String>) linkedHashMap));
                        str = readToken;
                    }
                } else if (oyIbF7L6XB.Oooooo0()) {
                    list.add(new Challenge(str, (Map<String, String>) HISPj7KHQ7.BsUTWEAMAI()));
                    return;
                } else {
                    return;
                }
            }
            Map singletonMap = Collections.singletonMap((Object) null, C8255OooO0o0.OoooOoO(C8337OooOOo0.oo000o(skipAll, d9.i.f4696b), readToken));
            C8255OooO0o0.OooOO0o(singletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
            list.add(new Challenge(str, (Map<String, String>) singletonMap));
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    private static final String readQuotedString(C8803OyIbF7L6XB oyIbF7L6XB) throws EOFException {
        if (oyIbF7L6XB.readByte() == 34) {
            ? obj = new Object();
            while (true) {
                long OooOOo0 = oyIbF7L6XB.OooOOo0(QUOTED_STRING_DELIMITERS);
                if (OooOOo0 == -1) {
                    return null;
                }
                if (oyIbF7L6XB.OooO0O0(OooOOo0) == 34) {
                    obj.write(oyIbF7L6XB, OooOOo0);
                    oyIbF7L6XB.readByte();
                    return obj.Oooo0o0();
                } else if (oyIbF7L6XB.o000oOoO() == OooOOo0 + 1) {
                    return null;
                } else {
                    obj.write(oyIbF7L6XB, OooOOo0);
                    oyIbF7L6XB.readByte();
                    obj.write(oyIbF7L6XB, 1);
                }
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private static final String readToken(C8803OyIbF7L6XB oyIbF7L6XB) {
        long OooOOo0 = oyIbF7L6XB.OooOOo0(TOKEN_DELIMITERS);
        if (OooOOo0 == -1) {
            OooOOo0 = oyIbF7L6XB.o000oOoO();
        }
        if (OooOOo0 != 0) {
            return oyIbF7L6XB.OooOoOO(OooOOo0, eyd3OXAZgV.HISPj7KHQ7);
        }
        return null;
    }

    public static final void receiveHeaders(@NotNull CookieJar cookieJar, @NotNull HttpUrl httpUrl, @NotNull Headers headers) {
        C8255OooO0o0.OooOOO0(cookieJar, "<this>");
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        C8255OooO0o0.OooOOO0(headers, "headers");
        if (cookieJar != CookieJar.NO_COOKIES) {
            List<Cookie> parseAll = Cookie.Companion.parseAll(httpUrl, headers);
            if (!parseAll.isEmpty()) {
                cookieJar.saveFromResponse(httpUrl, parseAll);
            }
        }
    }

    private static final boolean skipCommasAndWhitespace(C8803OyIbF7L6XB oyIbF7L6XB) {
        boolean z = false;
        while (!oyIbF7L6XB.Oooooo0()) {
            byte OooO0O0 = oyIbF7L6XB.OooO0O0(0);
            if (OooO0O0 == 44) {
                oyIbF7L6XB.readByte();
                z = true;
            } else if (OooO0O0 != 32 && OooO0O0 != 9) {
                break;
            } else {
                oyIbF7L6XB.readByte();
            }
        }
        return z;
    }

    private static final boolean startsWith(C8803OyIbF7L6XB oyIbF7L6XB, byte b2) {
        return !oyIbF7L6XB.Oooooo0() && oyIbF7L6XB.OooO0O0(0) == b2;
    }
}
