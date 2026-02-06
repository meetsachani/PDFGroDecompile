package okhttp3.internal;

import com.artifex.mupdf.fitz.Document;
import com.ironsource.d9;
import com.ironsource.m5;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8186OooOo0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8247DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oooO.C8763HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8790OooOo0O;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Header;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Util {
    @NotNull
    public static final byte[] EMPTY_BYTE_ARRAY;
    @NotNull
    public static final Headers EMPTY_HEADERS = Headers.Companion.of(new String[0]);
    @NotNull
    public static final RequestBody EMPTY_REQUEST;
    @NotNull
    public static final ResponseBody EMPTY_RESPONSE;
    @NotNull
    private static final C8790OooOo0O UNICODE_BOMS = OooO0O0.OooOo0O(C8771OooO0OO.Wja3o2vx62("efbbbf"), C8771OooO0OO.Wja3o2vx62("feff"), C8771OooO0OO.Wja3o2vx62("fffe"), C8771OooO0OO.Wja3o2vx62("0000ffff"), C8771OooO0OO.Wja3o2vx62("ffff0000"));
    @NotNull
    public static final TimeZone UTC;
    @NotNull
    private static final Regex VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    public static final boolean assertionsEnabled = false;
    @NotNull
    public static final String okHttpName = OooOO0.o0000O0(OooOO0.o0000oO(OkHttpClient.class.getName(), "okhttp3."), "Client");
    @NotNull
    public static final String userAgent = "okhttp/4.11.0";

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, bArr, (MediaType) null, 1, (Object) null);
        EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        ByteString.Companion.getClass();
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C8255OooO0o0.OooOO0(timeZone);
        UTC = timeZone;
    }

    public static final <E> void addIfAbsent(@NotNull List<E> list, E e) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (!list.contains(e)) {
            list.add(e);
        }
    }

    public static final int and(byte b2, int i) {
        return b2 & i;
    }

    @NotNull
    public static final EventListener.Factory asFactory(@NotNull EventListener eventListener) {
        C8255OooO0o0.OooOOO0(eventListener, "<this>");
        return new C4762BsUTWEAMAI(eventListener, 23);
    }

    /* access modifiers changed from: private */
    /* renamed from: asFactory$lambda-8  reason: not valid java name */
    public static final EventListener m4591asFactory$lambda8(EventListener eventListener, Call call) {
        C8255OooO0o0.OooOOO0(eventListener, "$this_asFactory");
        C8255OooO0o0.OooOOO0(call, "it");
        return eventListener;
    }

    public static final void assertThreadDoesntHoldLock(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "<this>");
        if (assertionsEnabled && Thread.holdsLock(obj)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + obj);
        }
    }

    public static final void assertThreadHoldsLock(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "<this>");
        if (assertionsEnabled && !Thread.holdsLock(obj)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + obj);
        }
    }

    public static final boolean canParseAsIpAddress(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        return VERIFY_AS_IP_ADDRESS.matches(str);
    }

    public static final boolean canReuseConnectionFor(@NotNull HttpUrl httpUrl, @NotNull HttpUrl httpUrl2) {
        C8255OooO0o0.OooOOO0(httpUrl, "<this>");
        C8255OooO0o0.OooOOO0(httpUrl2, "other");
        return C8255OooO0o0.OooO0o(httpUrl.host(), httpUrl2.host()) && httpUrl.port() == httpUrl2.port() && C8255OooO0o0.OooO0o(httpUrl.scheme(), httpUrl2.scheme());
    }

    public static final int checkDuration(@NotNull String str, long j, @Nullable TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(str, "name");
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i < 0) {
            throw new IllegalStateException(C8255OooO0o0.OoooOoO(" < 0", str).toString());
        } else if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(" too large.", str).toString());
            } else if (millis != 0 || i <= 0) {
                return (int) millis;
            } else {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(" too small.", str).toString());
            }
        } else {
            throw new IllegalStateException("unit == null".toString());
        }
    }

    public static final void checkOffsetAndCount(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void closeQuietly(@NotNull Closeable closeable) {
        C8255OooO0o0.OooOOO0(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    @NotNull
    public static final String[] concat(@NotNull String[] strArr, @NotNull String str) {
        C8255OooO0o0.OooOOO0(strArr, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        strArr2[strArr2.length - 1] = str;
        return strArr2;
    }

    public static final int delimiterOffset(@NotNull String str, @NotNull String str2, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(str2, "delimiters");
        while (i < i2) {
            int i3 = i + 1;
            if (OooOO0.o0OO00O(str2, str.charAt(i))) {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return delimiterOffset(str, str2, i, i2);
    }

    public static final boolean discard(@NotNull Oooo000 oooo000, int i, @NotNull TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(oooo000, "<this>");
        C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
        try {
            return skipAll(oooo000, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    @NotNull
    public static final <T> List<T> filterList(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, Boolean> function1) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        C8255OooO0o0.OooOOO0(function1, "predicate");
        List list = EmptyList.INSTANCE;
        for (Object next : iterable) {
            if (function1.invoke(next).booleanValue()) {
                if (list.isEmpty()) {
                    list = new ArrayList();
                }
                C8259OooOO0O.OooO00o(list).add(next);
            }
        }
        return list;
    }

    @NotNull
    public static final String format(@NotNull String str, @NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(str, Document.META_FORMAT);
        C8255OooO0o0.OooOOO0(objArr, "args");
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final boolean hasIntersection(@NotNull String[] strArr, @Nullable String[] strArr2, @NotNull Comparator<? super String> comparator) {
        C8255OooO0o0.OooOOO0(strArr, "<this>");
        C8255OooO0o0.OooOOO0(comparator, "comparator");
        if (!(strArr.length == 0 || strArr2 == null || strArr2.length == 0)) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                i++;
                C8247DxDJysLV5r Oooo00o = C3595DxDJysLV5r.Oooo00o(strArr2);
                while (true) {
                    if (Oooo00o.hasNext()) {
                        if (comparator.compare(str, (String) Oooo00o.next()) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long headersContentLength(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, "<this>");
        String str = response.headers().get("Content-Length");
        if (str == null) {
            return -1;
        }
        return toLongOrDefault(str, -1);
    }

    public static final void ignoreIoExceptions(@NotNull Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(function0, "block");
        try {
            function0.invoke();
        } catch (IOException unused) {
        }
    }

    @NotNull
    @SafeVarargs
    public static final <T> List<T> immutableListOf(@NotNull T... tArr) {
        C8255OooO0o0.OooOOO0(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        List<T> unmodifiableList = Collections.unmodifiableList(OooOO0O.o00Ooo(Arrays.copyOf(objArr, objArr.length)));
        C8255OooO0o0.OooOO0o(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int indexOf(@NotNull String[] strArr, @NotNull String str, @NotNull Comparator<String> comparator) {
        C8255OooO0o0.OooOOO0(strArr, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        C8255OooO0o0.OooOOO0(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfControlOrNonAscii(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (C8255OooO0o0.OooOOo(charAt, 31) <= 0 || C8255OooO0o0.OooOOo(charAt, 127) >= 0) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(@NotNull String str, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        while (i < i2) {
            int i3 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != 9 && charAt != 10 && charAt != 12 && charAt != 13 && charAt != ' ') {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i, i2);
    }

    public static final int indexOfLastNonAsciiWhitespace(@NotNull String str, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                int i4 = i3 - 1;
                char charAt = str.charAt(i3);
                if (charAt != 9 && charAt != 10 && charAt != 12 && charAt != 13 && charAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3 = i4;
            }
        }
        return i;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i, i2);
    }

    public static final int indexOfNonWhitespace(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        int length = str.length();
        while (i < length) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != 9) {
                return i;
            }
            i = i2;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return indexOfNonWhitespace(str, i);
    }

    @NotNull
    public static final String[] intersect(@NotNull String[] strArr, @NotNull String[] strArr2, @NotNull Comparator<? super String> comparator) {
        C8255OooO0o0.OooOOO0(strArr, "<this>");
        C8255OooO0o0.OooOOO0(strArr2, "other");
        C8255OooO0o0.OooOOO0(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String str = strArr[i];
            i++;
            int length2 = strArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                String str2 = strArr2[i2];
                i2++;
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0028, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
        r2 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, (java.lang.Throwable) null);
        r3.delete(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        return false;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0019 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean isCivilized(@org.jetbrains.annotations.NotNull okhttp3.internal.io.FileSystem r3, @org.jetbrains.annotations.NotNull java.io.File r4) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "file"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            oOOO0O0O.oO0oooOO.OooOooO r0 = r3.sink(r4)
            r1 = 0
            r3.delete(r4)     // Catch:{ IOException -> 0x0019 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            r3 = 1
            return r3
        L_0x0017:
            r3 = move-exception
            goto L_0x0023
        L_0x0019:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0017 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            r3.delete(r4)
            r3 = 0
            return r3
        L_0x0023:
            throw r3     // Catch:{ all -> 0x0024 }
        L_0x0024:
            r4 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.Util.isCivilized(okhttp3.internal.io.FileSystem, java.io.File):boolean");
    }

    public static final boolean isHealthy(@NotNull Socket socket, @NotNull C8770OooO0O0 oooO0O0) {
        int soTimeout;
        C8255OooO0o0.OooOOO0(socket, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "source");
        try {
            soTimeout = socket.getSoTimeout();
            socket.setSoTimeout(1);
            boolean z = !oooO0O0.Oooooo0();
            socket.setSoTimeout(soTimeout);
            return z;
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        } catch (Throwable th) {
            socket.setSoTimeout(soTimeout);
            throw th;
        }
    }

    public static final boolean isSensitiveHeader(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final void notify(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "<this>");
        obj.notify();
    }

    public static final void notifyAll(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "<this>");
        obj.notifyAll();
    }

    public static final int parseHexDigit(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    @NotNull
    public static final String peerName(@NotNull Socket socket) {
        C8255OooO0o0.OooOOO0(socket, "<this>");
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof InetSocketAddress)) {
            return remoteSocketAddress.toString();
        }
        String hostName = ((InetSocketAddress) remoteSocketAddress).getHostName();
        C8255OooO0o0.OooOO0o(hostName, "address.hostName");
        return hostName;
    }

    @NotNull
    public static final Charset readBomAsCharset(@NotNull C8770OooO0O0 oooO0O0, @NotNull Charset charset) throws IOException {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(charset, "default");
        int OooOO0o = oooO0O0.OooOO0o(UNICODE_BOMS);
        if (OooOO0o == -1) {
            return charset;
        }
        if (OooOO0o == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            C8255OooO0o0.OooOO0o(charset2, "UTF_8");
            return charset2;
        } else if (OooOO0o == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            C8255OooO0o0.OooOO0o(charset3, "UTF_16BE");
            return charset3;
        } else if (OooOO0o == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            C8255OooO0o0.OooOO0o(charset4, "UTF_16LE");
            return charset4;
        } else if (OooOO0o == 3) {
            return eyd3OXAZgV.HISPj7KHQ7();
        } else {
            if (OooOO0o == 4) {
                return eyd3OXAZgV.Wja3o2vx62();
            }
            throw new AssertionError();
        }
    }

    @Nullable
    public static final <T> T readFieldOrNull(@NotNull Object obj, @NotNull Class<T> cls, @NotNull String str) {
        Object readFieldOrNull;
        C8255OooO0o0.OooOOO0(obj, m5.p);
        C8255OooO0o0.OooOOO0(cls, "fieldType");
        C8255OooO0o0.OooOOO0(str, "fieldName");
        Class cls2 = obj.getClass();
        while (true) {
            Class<Object> cls3 = Object.class;
            if (!cls2.equals(cls3)) {
                try {
                    Field declaredField = cls2.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (!cls.isInstance(obj2)) {
                        return null;
                    }
                    return cls.cast(obj2);
                } catch (NoSuchFieldException unused) {
                    cls2 = cls2.getSuperclass();
                    C8255OooO0o0.OooOO0o(cls2, "c.superclass");
                }
            } else if (str.equals("delegate") || (readFieldOrNull = readFieldOrNull(obj, cls3, "delegate")) == null) {
                return null;
            } else {
                return readFieldOrNull(readFieldOrNull, cls, str);
            }
        }
    }

    public static final int readMedium(@NotNull C8770OooO0O0 oooO0O0) throws IOException {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        return and(oooO0O0.readByte(), 255) | (and(oooO0O0.readByte(), 255) << 16) | (and(oooO0O0.readByte(), 255) << 8);
    }

    /* JADX WARNING: type inference failed for: r12v6, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static final boolean skipAll(@NotNull Oooo000 oooo000, int i, @NotNull TimeUnit timeUnit) throws IOException {
        C8255OooO0o0.OooOOO0(oooo000, "<this>");
        C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long deadlineNanoTime = oooo000.timeout().hasDeadline() ? oooo000.timeout().deadlineNanoTime() - nanoTime : Long.MAX_VALUE;
        oooo000.timeout().deadlineNanoTime(Math.min(deadlineNanoTime, timeUnit.toNanos((long) i)) + nanoTime);
        try {
            ? obj = new Object();
            while (oooo000.read(obj, 8192) != -1) {
                obj.Wja3o2vx62();
            }
            if (deadlineNanoTime == Long.MAX_VALUE) {
                oooo000.timeout().clearDeadline();
            } else {
                oooo000.timeout().deadlineNanoTime(nanoTime + deadlineNanoTime);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (deadlineNanoTime == Long.MAX_VALUE) {
                oooo000.timeout().clearDeadline();
            } else {
                oooo000.timeout().deadlineNanoTime(nanoTime + deadlineNanoTime);
            }
            return false;
        } catch (Throwable th) {
            if (deadlineNanoTime == Long.MAX_VALUE) {
                oooo000.timeout().clearDeadline();
            } else {
                oooo000.timeout().deadlineNanoTime(nanoTime + deadlineNanoTime);
            }
            throw th;
        }
    }

    @NotNull
    public static final ThreadFactory threadFactory(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        return new C8763HISPj7KHQ7(str, z);
    }

    /* access modifiers changed from: private */
    /* renamed from: threadFactory$lambda-1  reason: not valid java name */
    public static final Thread m4592threadFactory$lambda1(String str, boolean z, Runnable runnable) {
        C8255OooO0o0.OooOOO0(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z);
        return thread;
    }

    public static final void threadName(@NotNull String str, @NotNull Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(function0, "block");
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(str);
        try {
            function0.invoke();
        } finally {
            currentThread.setName(name);
        }
    }

    @NotNull
    public static final List<Header> toHeaderList(@NotNull Headers headers) {
        C8255OooO0o0.OooOOO0(headers, "<this>");
        C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, headers.size());
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000oo, 10));
        Iterator it2 = o0000oo.iterator();
        while (it2.hasNext()) {
            int HISPj7KHQ7 = ((C8186OooOo0) it2).HISPj7KHQ7();
            arrayList.add(new Header(headers.name(HISPj7KHQ7), headers.value(HISPj7KHQ7)));
        }
        return arrayList;
    }

    @NotNull
    public static final Headers toHeaders(@NotNull List<Header> list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        Headers.Builder builder = new Headers.Builder();
        for (Header next : list) {
            builder.addLenient$okhttp(next.component1().utf8(), next.component2().utf8());
        }
        return builder.build();
    }

    @NotNull
    public static final String toHexString(long j) {
        String hexString = Long.toHexString(j);
        C8255OooO0o0.OooOO0o(hexString, "toHexString(this)");
        return hexString;
    }

    @NotNull
    public static final String toHostHeader(@NotNull HttpUrl httpUrl, boolean z) {
        String str;
        C8255OooO0o0.OooOOO0(httpUrl, "<this>");
        if (OooOO0.o0Oo0oo(httpUrl.host(), ":", false)) {
            str = d9.i.d + httpUrl.host() + ']';
        } else {
            str = httpUrl.host();
        }
        if (!z && httpUrl.port() == HttpUrl.Companion.defaultPort(httpUrl.scheme())) {
            return str;
        }
        return str + ':' + httpUrl.port();
    }

    public static /* synthetic */ String toHostHeader$default(HttpUrl httpUrl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toHostHeader(httpUrl, z);
    }

    @NotNull
    public static final <T> List<T> toImmutableList(@NotNull List<? extends T> list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        List<T> unmodifiableList = Collections.unmodifiableList(oOOO0O0O.oO0oO0.OooOO0.o0000ooO(list));
        C8255OooO0o0.OooOO0o(unmodifiableList, "unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    @NotNull
    public static final <K, V> Map<K, V> toImmutableMap(@NotNull Map<K, ? extends V> map) {
        C8255OooO0o0.OooOOO0(map, "<this>");
        if (map.isEmpty()) {
            return HISPj7KHQ7.BsUTWEAMAI();
        }
        Map<K, V> unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        C8255OooO0o0.OooOO0o(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return unmodifiableMap;
    }

    public static final long toLongOrDefault(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public static final int toNonNegativeInt(@Nullable String str, int i) {
        Long l;
        if (str == null) {
            l = null;
        } else {
            try {
                l = Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        if (l == null) {
            return i;
        }
        long longValue = l.longValue();
        if (longValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (longValue < 0) {
            return 0;
        }
        return (int) longValue;
    }

    @NotNull
    public static final String trimSubstring(@NotNull String str, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        int indexOfFirstNonAsciiWhitespace = indexOfFirstNonAsciiWhitespace(str, i, i2);
        String substring = str.substring(indexOfFirstNonAsciiWhitespace, indexOfLastNonAsciiWhitespace(str, indexOfFirstNonAsciiWhitespace, i2));
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return trimSubstring(str, i, i2);
    }

    public static final void wait(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "<this>");
        obj.wait();
    }

    @NotNull
    public static final Throwable withSuppressed(@NotNull Exception exc, @NotNull List<? extends Exception> list) {
        C8255OooO0o0.OooOOO0(exc, "<this>");
        C8255OooO0o0.OooOOO0(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        for (Exception OooO0O0 : list) {
            C6887OooO0oo.OooO0O0(exc, OooO0O0);
        }
        return exc;
    }

    public static final void writeMedium(@NotNull C8769OooO00o oooO00o, int i) throws IOException {
        C8255OooO0o0.OooOOO0(oooO00o, "<this>");
        oooO00o.writeByte((i >>> 16) & 255);
        oooO00o.writeByte((i >>> 8) & 255);
        oooO00o.writeByte(i & 255);
    }

    public static final int and(short s, int i) {
        return s & i;
    }

    public static final int delimiterOffset(@NotNull String str, char c, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        while (i < i2) {
            int i3 = i + 1;
            if (str.charAt(i) == c) {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return delimiterOffset(str, c, i, i2);
    }

    @NotNull
    public static final String toHexString(int i) {
        String hexString = Integer.toHexString(i);
        C8255OooO0o0.OooOO0o(hexString, "toHexString(this)");
        return hexString;
    }

    public static final long and(int i, long j) {
        return ((long) i) & j;
    }

    public static final void closeQuietly(@NotNull Socket socket) {
        C8255OooO0o0.OooOOO0(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!C8255OooO0o0.OooO0o(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    public static final void closeQuietly(@NotNull ServerSocket serverSocket) {
        C8255OooO0o0.OooOOO0(serverSocket, "<this>");
        try {
            serverSocket.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final int skipAll(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, byte b2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "<this>");
        int i = 0;
        while (!oyIbF7L6XB.Oooooo0() && oyIbF7L6XB.OooO0O0(0) == b2) {
            i++;
            oyIbF7L6XB.readByte();
        }
        return i;
    }
}
