package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.dc;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public final class iv {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2512 = 1;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static char f2513 = 7;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2514 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean f2515 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f2516 = {173, 196, 211, 180, 200, 203, 210, 198, 217, 207};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2517 = 95;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f2518 = {'E', 'r', 'o', ' ', 's', 'e', 'n', 'd', 'i', 'g', 'p', 't', 'q', 'u', ':', 'U', 'T', 'F', '-', '8', 'C', 'c', 'P', 'O', 'S', 'y', 'a', 'l', '/', 'j', ';', 'h', dc.T, 'f', 'G', ',', '\"', '}', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'Q', 'R', 'V', 'W'};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean f2519 = true;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static iu m3475(JSONObject jSONObject, String str) {
        f2512 = (f2514 + 61) % 128;
        try {
            HttpURLConnection r10 = m3480(str);
            byte[] r9 = m3477(r10, jSONObject);
            long r1 = ju.m3767();
            m3481(r10, r9);
            String r4 = m3483(r10);
            int responseCode = r10.getResponseCode();
            String responseMessage = r10.getResponseMessage();
            if (responseCode >= 400) {
                r10.disconnect();
            }
            iu iuVar = new iu(r4, responseCode, responseMessage, ju.m3767() - r1);
            int i = f2514 + 7;
            f2512 = i % 128;
            if (i % 2 == 0) {
                int i2 = 80 / 0;
            }
            return iuVar;
        } catch (Throwable th) {
            String intern = m3476((String) null, (int[]) null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m3486((byte) (View.MeasureSpec.getMode(0) + Sdk$SDKError.Reason.TPAT_ERROR_VALUE), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0006\u0000\r\r\u0001\n\u0002\t\u0003\u000b\u0012\u0004\u0002\f\u0013\f\u0006\u000b\u0012\u0011\u0000", TextUtils.indexOf("", '0') + 29).intern());
            sb.append(th.getLocalizedMessage());
            n.m3958(intern, sb.toString(), th);
            return null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static HttpURLConnection m3478(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(m3486((byte) (119 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))), "\u001c\u0006Ë", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 3).intern());
        int i = f2514 + 97;
        f2512 = i % 128;
        if (i % 2 == 0) {
            int i2 = 5 / 0;
        }
        return httpURLConnection;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m3481(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.connect();
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
        m3484((Closeable) dataOutputStream);
        f2514 = (f2512 + 7) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3483(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        BufferedReader bufferedReader;
        String str = null;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        f2512 = (f2514 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(13);
                            f2512 = (f2514 + 83) % 128;
                        }
                        stringBuffer.append(readLine);
                        f2512 = (f2514 + 105) % 128;
                    }
                    str = stringBuffer.toString();
                } catch (Throwable th) {
                    th = th;
                    try {
                        n.m3958(m3476((String) null, (int[]) null, 126 - TextUtils.lastIndexOf("", '0'), "").intern(), m3486((byte) (ViewConfiguration.getPressedStateDuration() >> 16), "\u0001\u0002\u0002\u0003\u0002\u0004\f\u0002tt\r\u0001\n\u0002\u0002\u0006\u0003\u000b\u0003\u0000\u0005\u0006", 23 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern(), th);
                        m3484((Closeable) inputStream);
                        m3484((Closeable) bufferedReader);
                        return str;
                    } catch (Throwable th2) {
                        m3484((Closeable) inputStream);
                        m3484((Closeable) bufferedReader);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                n.m3958(m3476((String) null, (int[]) null, 126 - TextUtils.lastIndexOf("", '0'), "").intern(), m3486((byte) (ViewConfiguration.getPressedStateDuration() >> 16), "\u0001\u0002\u0002\u0003\u0002\u0004\f\u0002tt\r\u0001\n\u0002\u0002\u0006\u0003\u000b\u0003\u0000\u0005\u0006", 23 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern(), th);
                m3484((Closeable) inputStream);
                m3484((Closeable) bufferedReader);
                return str;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            bufferedReader = null;
            n.m3958(m3476((String) null, (int[]) null, 126 - TextUtils.lastIndexOf("", '0'), "").intern(), m3486((byte) (ViewConfiguration.getPressedStateDuration() >> 16), "\u0001\u0002\u0002\u0003\u0002\u0004\f\u0002tt\r\u0001\n\u0002\u0002\u0006\u0003\u000b\u0003\u0000\u0005\u0006", 23 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern(), th);
            m3484((Closeable) inputStream);
            m3484((Closeable) bufferedReader);
            return str;
        }
        m3484((Closeable) inputStream);
        m3484((Closeable) bufferedReader);
        return str;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static String m3487(iu iuVar) {
        int i = f2512 + 3;
        f2514 = i % 128;
        if (i % 2 != 0) {
            int i2 = 23 / 0;
            if (iuVar == null) {
                return null;
            }
        } else if (iuVar == null) {
            return null;
        }
        String r2 = iuVar.m3470();
        f2512 = (f2514 + 11) % 128;
        return r2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3486(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f2518     // Catch:{ all -> 0x001e }
            char r2 = f2513     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iv.m3486(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static HttpURLConnection m3480(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(m3486((byte) (105 - ExpandableListView.getPackedPositionChild(0)), "\u0017\u0018\u0017\u0011", 4 - KeyEvent.getDeadChar(0, 0)).intern());
        httpURLConnection.setRequestProperty(m3486((byte) (ViewConfiguration.getPressedStateDuration() >> 16), "\u0010\u0006\u0004\r\u0006\u0000\u0012\u0019\u0012\u0017\f\u0003", TextUtils.lastIndexOf("", '0', 0) + 13).intern(), m3486((byte) (99 - TextUtils.indexOf("", "", 0)), "\u0018\f\r\u0018\u0007\u0016\u0019\f\t\u0001\u0000\" \u0001\u0003\u0000\u001f\u0002\u0018\u001c\u0016\u0005\u0005\u0006\u0012'\u0007\f \u0013", (ViewConfiguration.getFadingEdgeLength() >> 16) + 31).intern());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setReadTimeout(60000);
        int i = f2512 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2514 = i % 128;
        if (i % 2 == 0) {
            return httpURLConnection;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0041, code lost:
        if (r3 >= 400) goto L_0x0043;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.ironsource.adqualitysdk.sdk.i.iu m3474(java.lang.String r8) {
        /*
            int r0 = f2512
            int r0 = r0 + 119
            int r1 = r0 % 128
            f2514 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x002b
            java.net.HttpURLConnection r8 = m3478(r8)     // Catch:{ all -> 0x0029 }
            long r0 = com.ironsource.adqualitysdk.sdk.i.ju.m3767()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = m3483((java.net.HttpURLConnection) r8)     // Catch:{ all -> 0x0029 }
            int r3 = r8.getResponseCode()     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = r8.getResponseMessage()     // Catch:{ all -> 0x0029 }
            r5 = 22809(0x5919, float:3.1962E-41)
            if (r3 < r5) goto L_0x0025
            goto L_0x0043
        L_0x0025:
            r5 = r4
            r4 = r3
            r3 = r2
            goto L_0x004f
        L_0x0029:
            r8 = move-exception
            goto L_0x0063
        L_0x002b:
            java.net.HttpURLConnection r8 = m3478(r8)     // Catch:{ all -> 0x0029 }
            long r0 = com.ironsource.adqualitysdk.sdk.i.ju.m3767()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = m3483((java.net.HttpURLConnection) r8)     // Catch:{ all -> 0x0029 }
            int r3 = r8.getResponseCode()     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = r8.getResponseMessage()     // Catch:{ all -> 0x0029 }
            r5 = 400(0x190, float:5.6E-43)
            if (r3 < r5) goto L_0x0025
        L_0x0043:
            int r5 = f2514
            int r5 = r5 + 21
            int r5 = r5 % 128
            f2512 = r5
            r8.disconnect()     // Catch:{ all -> 0x0029 }
            goto L_0x0025
        L_0x004f:
            com.ironsource.adqualitysdk.sdk.i.iu r8 = new com.ironsource.adqualitysdk.sdk.i.iu     // Catch:{ all -> 0x0029 }
            long r6 = com.ironsource.adqualitysdk.sdk.i.ju.m3767()     // Catch:{ all -> 0x0029 }
            long r6 = r6 - r0
            r2 = r8
            r2.<init>(r3, r4, r5, r6)     // Catch:{ all -> 0x0029 }
            int r0 = f2512
            int r0 = r0 + 97
            int r0 = r0 % 128
            f2514 = r0
            return r8
        L_0x0063:
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            int r0 = r0 >> 8
            int r0 = 127 - r0
            java.lang.String r1 = ""
            r2 = 0
            java.lang.String r0 = m3476(r2, r2, r0, r1)
            java.lang.String r0 = r0.intern()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            int r3 = r3 + 50
            byte r3 = (byte) r3
            java.lang.String r4 = ""
            int r4 = android.view.MotionEvent.axisFromString(r4)
            int r4 = r4 + 28
            java.lang.String r5 = "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0006\u0000\r\r\u0001\n\u0002\f\u0002\n\u0004\u0002\u0006\r\u0007\u0006\u0005\u0007\u0012R"
            java.lang.String r3 = m3486(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            r1.append(r3)
            java.lang.String r3 = r8.getLocalizedMessage()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.ironsource.adqualitysdk.sdk.i.n.m3958(r0, r1, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iv.m3474(java.lang.String):com.ironsource.adqualitysdk.sdk.i.iu");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0032 A[SYNTHETIC, Splitter:B:19:0x0032] */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static byte[] m3482(byte[] r3) {
        /*
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0023 }
            r1.<init>()     // Catch:{ Exception -> 0x0023 }
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch:{ Exception -> 0x0023 }
            r2.<init>(r1)     // Catch:{ Exception -> 0x0023 }
            r2.write(r3)     // Catch:{ Exception -> 0x0028, all -> 0x0025 }
            r2.flush()     // Catch:{ Exception -> 0x0028, all -> 0x0025 }
            r2.close()     // Catch:{ Exception -> 0x0028, all -> 0x0025 }
            byte[] r3 = r1.toByteArray()     // Catch:{ Exception -> 0x0023 }
            int r0 = f2512
            int r0 = r0 + 51
            int r0 = r0 % 128
            f2514 = r0
            return r3
        L_0x0021:
            r3 = move-exception
            goto L_0x0030
        L_0x0023:
            r3 = move-exception
            goto L_0x002a
        L_0x0025:
            r3 = move-exception
            r0 = r2
            goto L_0x0030
        L_0x0028:
            r3 = move-exception
            r0 = r2
        L_0x002a:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ all -> 0x0021 }
            r1.<init>(r3)     // Catch:{ all -> 0x0021 }
            throw r1     // Catch:{ all -> 0x0021 }
        L_0x0030:
            if (r0 == 0) goto L_0x0035
            r0.close()     // Catch:{ Exception -> 0x0035 }
        L_0x0035:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iv.m3482(byte[]):byte[]");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m3484(Closeable closeable) {
        int i = f2512;
        int i2 = i + 51;
        f2514 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        } else if (closeable != null) {
            int i3 = i + 7;
            f2514 = i3 % 128;
            if (i3 % 2 == 0) {
                try {
                    closeable.close();
                } catch (Throwable unused) {
                }
            } else {
                closeable.close();
                throw null;
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static boolean m3485(String str) {
        f2514 = (f2512 + 97) % 128;
        if (str.length() <= 256) {
            return false;
        }
        f2512 = (f2514 + 21) % 128;
        return true;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m3479(JSONObject jSONObject) {
        String jSONObject2 = jSONObject.toString();
        String r0 = jv.m3772(jSONObject2);
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(jSONObject2.substring(0, jSONObject2.lastIndexOf(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)));
        OooOO0O.append(m3486((byte) (37 - View.resolveSizeAndState(0, 0, 0)), "$% \u0003#\u000fG", 7 - TextUtils.indexOf("", "", 0, 0)).intern());
        OooOO0O.append(r0);
        String OooOOOo = C5436HISPj7KHQ7.OooOOOo(OooOO0O, m3486((byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 25), "%&", ExpandableListView.getPackedPositionChild(0) + 3));
        f2512 = (f2514 + 27) % 128;
        return OooOOOo;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0031, code lost:
        if (m3485(r6) != true) goto L_0x0097;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0057, code lost:
        if (m3485(r6) != false) goto L_0x0059;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static byte[] m3477(java.net.HttpURLConnection r5, org.json.JSONObject r6) throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            int r0 = f2514
            int r0 = r0 + 25
            int r1 = r0 % 128
            f2512 = r1
            int r0 = r0 % 2
            java.lang.String r1 = "\u0010\u0011\u0012\u0013"
            r2 = 0
            if (r0 != 0) goto L_0x0034
            java.lang.String r6 = m3479((org.json.JSONObject) r6)
            r0 = 1
            int r3 = android.graphics.Color.argb(r0, r2, r2, r2)
            int r3 = r3 + 64
            byte r3 = (byte) r3
            int r4 = android.os.Process.myTid()
            int r4 = r4 * 150
            java.lang.String r1 = m3486(r3, r1, r4)
            java.lang.String r1 = r1.intern()
            byte[] r1 = r6.getBytes(r1)
            boolean r6 = m3485((java.lang.String) r6)
            if (r6 == r0) goto L_0x0059
            goto L_0x0097
        L_0x0034:
            java.lang.String r6 = m3479((org.json.JSONObject) r6)
            int r0 = android.graphics.Color.argb(r2, r2, r2, r2)
            int r0 = r0 + 94
            byte r0 = (byte) r0
            int r3 = android.os.Process.myTid()
            int r3 = r3 >> 22
            int r3 = 5 - r3
            java.lang.String r0 = m3486(r0, r1, r3)
            java.lang.String r0 = r0.intern()
            byte[] r1 = r6.getBytes(r0)
            boolean r6 = m3485((java.lang.String) r6)
            if (r6 == 0) goto L_0x0097
        L_0x0059:
            int r6 = f2512
            int r6 = r6 + 27
            int r6 = r6 % 128
            f2514 = r6
            int r6 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r6 = r6 >> 16
            int r6 = r6 + 50
            byte r6 = (byte) r6
            r0 = 0
            float r3 = android.graphics.PointF.length(r0, r0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            int r3 = 16 - r3
            java.lang.String r4 = "\u0010\u0006\u0004\r\u0006\u0000\u0012\u0019\u0001\u0000\u0017\u0000\b\t\u0002\r"
            java.lang.String r6 = m3486(r6, r4, r3)
            java.lang.String r6 = r6.intern()
            float r2 = android.util.TypedValue.complexToFraction(r2, r0, r0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            int r0 = r0 + 127
            java.lang.String r2 = ""
            r3 = 0
            java.lang.String r0 = m3476(r3, r3, r0, r2)
            java.lang.String r0 = r0.intern()
            r5.setRequestProperty(r6, r0)
            byte[] r1 = m3482((byte[]) r1)
        L_0x0097:
            int r5 = f2514
            int r5 = r5 + 105
            int r5 = r5 % 128
            f2512 = r5
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iv.m3477(java.net.HttpURLConnection, org.json.JSONObject):byte[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3476(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r5 == 0) goto L_0x0010
            char[] r5 = r5.toCharArray()
        L_0x0010:
            char[] r5 = (char[]) r5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f2516     // Catch:{ all -> 0x0042 }
            int r2 = f2517     // Catch:{ all -> 0x0042 }
            boolean r3 = f2515     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r6 >= r3) goto L_0x0044
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r6] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f2519     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r6 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r5 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iv.m3476(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }
}
