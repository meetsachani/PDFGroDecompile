package com.ironsource.mediationsdk.server;

import android.text.TextUtils;
import com.ironsource.dc;
import com.ironsource.ff;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.q9;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jetbrains.annotations.Nullable;

@Deprecated
public class HttpFunctions {
    public static final String ERROR_PREFIX = "ERROR:";
    private static final int a = 15000;

    /* renamed from: b  reason: collision with root package name */
    private static final String f4981b = "GET";
    private static final String c = "POST";
    private static final String d = "UTF-8";
    private static final String e = "Bad Request - 400";
    private static final ExecutorService f = Executors.newSingleThreadExecutor();

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4982b;
        final /* synthetic */ ff c;

        public a(String str, String str2, ff ffVar) {
            this.a = str;
            this.f4982b = str2;
            this.c = ffVar;
        }

        public void run() {
            OutputStream outputStream;
            HttpURLConnection httpURLConnection;
            try {
                httpURLConnection = HttpFunctions.b(this.a);
                try {
                    outputStream = httpURLConnection.getOutputStream();
                } catch (Exception e) {
                    e = e;
                    outputStream = null;
                    try {
                        q9.d().a((Throwable) e);
                        IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                        this.c.a(false);
                        HttpFunctions.b(outputStream, httpURLConnection, (BufferedReader) null);
                    } catch (Throwable th) {
                        th = th;
                        HttpFunctions.b(outputStream, httpURLConnection, (BufferedReader) null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = null;
                    HttpFunctions.b(outputStream, httpURLConnection, (BufferedReader) null);
                    throw th;
                }
                try {
                    HttpFunctions.b(this.f4982b, outputStream);
                    int responseCode = httpURLConnection.getResponseCode();
                    boolean z = responseCode == 200;
                    if (!z) {
                        IronLog.INTERNAL.error("invalid response code " + responseCode + " sending request");
                    }
                    this.c.a(z);
                } catch (Exception e2) {
                    e = e2;
                    q9.d().a((Throwable) e);
                    IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                    this.c.a(false);
                    HttpFunctions.b(outputStream, httpURLConnection, (BufferedReader) null);
                }
            } catch (Exception e3) {
                e = e3;
                httpURLConnection = null;
                outputStream = null;
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                this.c.a(false);
                HttpFunctions.b(outputStream, httpURLConnection, (BufferedReader) null);
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = null;
                outputStream = null;
                HttpFunctions.b(outputStream, httpURLConnection, (BufferedReader) null);
                throw th;
            }
            HttpFunctions.b(outputStream, httpURLConnection, (BufferedReader) null);
        }
    }

    @Nullable
    private static String a(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            sb.append(readLine);
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            return null;
        }
        return sb2;
    }

    /* access modifiers changed from: private */
    public static HttpURLConnection b(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    public static String getStringFromURL(String str) throws Exception {
        return getStringFromURL(str, (p.c) null);
    }

    @Nullable
    public static String sendPostRequest(String str, String str2, p.c cVar) {
        BufferedReader bufferedReader;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        Exception e2;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = b(str);
            try {
                httpURLConnection.setRequestProperty(dc.K, "application/json; charset=utf-8");
                outputStream = httpURLConnection.getOutputStream();
            } catch (Exception e3) {
                e2 = e3;
                outputStream = null;
                bufferedReader = null;
                try {
                    q9.d().a((Throwable) e2);
                    IronLog.INTERNAL.error("exception while sending request " + e2.getMessage());
                    b(outputStream, httpURLConnection, bufferedReader);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection2 = httpURLConnection;
                    httpURLConnection = httpURLConnection2;
                    b(outputStream, httpURLConnection, bufferedReader);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
                outputStream = null;
                httpURLConnection2 = httpURLConnection;
                httpURLConnection = httpURLConnection2;
                b(outputStream, httpURLConnection, bufferedReader);
                throw th;
            }
            try {
                b(str2, outputStream);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        String a2 = a(bufferedReader);
                        b(outputStream, httpURLConnection, bufferedReader);
                        return a2;
                    } catch (Exception e4) {
                        e2 = e4;
                        q9.d().a((Throwable) e2);
                        IronLog.INTERNAL.error("exception while sending request " + e2.getMessage());
                        b(outputStream, httpURLConnection, bufferedReader);
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        b(outputStream, httpURLConnection, bufferedReader);
                        throw th;
                    }
                } else {
                    if (responseCode == 400 && cVar != null) {
                        cVar.a(e);
                    }
                    b(outputStream, httpURLConnection, (BufferedReader) null);
                    return null;
                }
            } catch (Exception e5) {
                e2 = e5;
                bufferedReader = null;
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error("exception while sending request " + e2.getMessage());
                b(outputStream, httpURLConnection, bufferedReader);
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                httpURLConnection2 = httpURLConnection;
                httpURLConnection = httpURLConnection2;
                b(outputStream, httpURLConnection, bufferedReader);
                throw th;
            }
        } catch (Exception e6) {
            e2 = e6;
            httpURLConnection = null;
            outputStream = null;
            bufferedReader = null;
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error("exception while sending request " + e2.getMessage());
            b(outputStream, httpURLConnection, bufferedReader);
            return null;
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
            outputStream = null;
            httpURLConnection = httpURLConnection2;
            b(outputStream, httpURLConnection, bufferedReader);
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public static void b(OutputStream outputStream, HttpURLConnection httpURLConnection, BufferedReader bufferedReader) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                q9.d().a((Throwable) e2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("exception while closing output stream " + e2.getMessage());
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e3) {
                q9.d().a((Throwable) e3);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("exception while closing reader " + e3.getMessage());
            }
        }
    }

    public static String getStringFromURL(String str, p.c cVar) {
        BufferedReader bufferedReader;
        HttpURLConnection httpURLConnection;
        Throwable th;
        Throwable th2;
        BufferedReader bufferedReader2;
        Exception e2;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 400) {
                    if (cVar != null) {
                        cVar.a(e);
                    }
                    b((OutputStream) null, httpURLConnection, (BufferedReader) null);
                    return null;
                }
                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                try {
                    String a2 = a(bufferedReader);
                    b((OutputStream) null, httpURLConnection, bufferedReader);
                    return a2;
                } catch (Exception e3) {
                    e2 = e3;
                    try {
                        q9.d().a((Throwable) e2);
                        b((OutputStream) null, httpURLConnection, bufferedReader);
                        return null;
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        bufferedReader2 = bufferedReader;
                        th2 = th4;
                        BufferedReader bufferedReader3 = bufferedReader2;
                        th = th2;
                        bufferedReader = bufferedReader3;
                        b((OutputStream) null, httpURLConnection, bufferedReader);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    b((OutputStream) null, httpURLConnection, bufferedReader);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                e2 = e;
                bufferedReader = null;
                q9.d().a((Throwable) e2);
                b((OutputStream) null, httpURLConnection, bufferedReader);
                return null;
            } catch (Throwable th6) {
                th2 = th6;
                bufferedReader2 = null;
                BufferedReader bufferedReader32 = bufferedReader2;
                th = th2;
                bufferedReader = bufferedReader32;
                b((OutputStream) null, httpURLConnection, bufferedReader);
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            httpURLConnection = null;
            e2 = e;
            bufferedReader = null;
            q9.d().a((Throwable) e2);
            b((OutputStream) null, httpURLConnection, bufferedReader);
            return null;
        } catch (Throwable th7) {
            th2 = th7;
            httpURLConnection = null;
            bufferedReader2 = null;
            BufferedReader bufferedReader322 = bufferedReader2;
            th = th2;
            bufferedReader = bufferedReader322;
            b((OutputStream) null, httpURLConnection, bufferedReader);
            throw th;
        }
    }

    public static void sendPostRequest(String str, String str2, ff ffVar) {
        f.submit(new a(str, str2, ffVar));
    }

    /* access modifiers changed from: private */
    public static void b(String str, OutputStream outputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
        bufferedWriter.write(str);
        bufferedWriter.flush();
        bufferedWriter.close();
    }
}
