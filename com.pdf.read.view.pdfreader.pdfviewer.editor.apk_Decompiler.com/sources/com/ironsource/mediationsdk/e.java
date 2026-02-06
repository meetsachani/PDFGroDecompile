package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.ironsource.dc;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.ko;
import com.ironsource.m5;
import com.ironsource.mb;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.o5;
import com.ironsource.q9;
import com.ironsource.qt;
import com.ironsource.r4;
import com.ironsource.x4;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONException;
import org.json.JSONObject;

public class e {
    private final String a = "1";

    /* renamed from: b  reason: collision with root package name */
    private final String f4949b = "102";
    private final String c = "102";
    private final String d = "GenericNotifications";
    private f e;
    private IronSource.AD_UNIT f;
    private o5 g;
    private r4 h;
    private ISBannerSize i;

    public static class a implements Runnable {
        protected r4 a;

        /* renamed from: b  reason: collision with root package name */
        protected d.a f4950b;
        protected int c;
        protected String d;
        protected long e;
        protected int f;
        protected String g;
        private int h;
        protected String i = "";
        protected int j = 0;
        private final URL k;
        private final JSONObject l;
        private final boolean m;
        private final int n;
        private final long o;
        private final boolean p;
        private final boolean q;
        private final boolean r;

        public a(r4 r4Var, URL url, JSONObject jSONObject, boolean z, o5 o5Var) {
            this.a = r4Var;
            this.k = url;
            this.l = jSONObject;
            this.m = z;
            this.n = o5Var.g();
            this.o = o5Var.m();
            this.p = o5Var.o();
            this.q = o5Var.p();
            this.h = o5Var.d();
            this.r = o5Var.n();
            this.g = a((Integer) null);
        }

        private String a() {
            return this.h == 2 ? mb.b().d() : mb.b().c();
        }

        private JSONObject b(String str, String str2) throws JSONException {
            IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
            String decryptAndDecompress = IronSourceAES.decryptAndDecompress(str, str2);
            if (decryptAndDecompress != null) {
                return new JSONObject(decryptAndDecompress);
            }
            throw new JSONException("decompression error");
        }

        public void run() {
            boolean b2 = b();
            r4 r4Var = this.a;
            if (r4Var != null) {
                a(b2, r4Var, OooOOO0.Wja3o2vx62() - this.e);
            }
        }

        private String a(Integer num) {
            return x4.a.a(this.r, num);
        }

        public boolean b() {
            String str;
            this.e = OooOOO0.Wja3o2vx62();
            try {
                this.h = this.j == 1015 ? 1 : this.h;
                this.f = 0;
                HttpURLConnection httpURLConnection = null;
                while (true) {
                    int i2 = this.f;
                    int i3 = this.n;
                    if (i2 < i3) {
                        try {
                            long time = new Date().getTime();
                            String str2 = "Auction Handler: auction trial " + (this.f + 1) + " out of " + this.n + " max trials";
                            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, str2, 0);
                            IronSourceUtils.sendAutomationLog(str2);
                            httpURLConnection = a(this.k, this.o);
                            a(httpURLConnection, this.l, this.p);
                            int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode == 200 || responseCode == 204) {
                                try {
                                    a(a(httpURLConnection), this.m, this.q);
                                    httpURLConnection.disconnect();
                                    return true;
                                } catch (JSONException e2) {
                                    q9.d().a((Throwable) e2);
                                    if (e2.getMessage() != null && e2.getMessage().equalsIgnoreCase("decryption error")) {
                                        this.c = 1003;
                                        str = "Auction decryption error";
                                    } else if (e2.getMessage() == null || !e2.getMessage().equalsIgnoreCase("decompression error")) {
                                        this.c = 1002;
                                        str = "Auction parsing error";
                                    } else {
                                        this.c = 1008;
                                        str = "Auction decompression error";
                                    }
                                    this.d = str;
                                    this.g = a(Integer.valueOf(this.c));
                                    IronLog.INTERNAL.error("Auction handle response exception " + e2.getMessage());
                                    httpURLConnection.disconnect();
                                    return false;
                                }
                            } else {
                                this.c = 1001;
                                String str3 = "Auction response code not valid, error code response from server - " + responseCode;
                                this.d = str3;
                                IronLog.INTERNAL.error(str3);
                                httpURLConnection.disconnect();
                                if (this.f < this.n - 1) {
                                    a(this.o, time);
                                }
                                this.f++;
                            }
                        } catch (SocketTimeoutException e3) {
                            q9.d().a((Throwable) e3);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            this.c = 1006;
                            this.d = "Connection timed out";
                            IronLog.INTERNAL.error("Auction socket timeout exception " + e3.getMessage());
                        } catch (Throwable th) {
                            q9.d().a(th);
                            IronLog.INTERNAL.error("getting exception " + th);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            this.c = 1000;
                            this.d = th.getMessage();
                            this.g = a(Integer.valueOf(this.c));
                            return false;
                        }
                    } else {
                        this.f = i3 - 1;
                        this.g = a(Integer.valueOf(this.c));
                        return false;
                    }
                }
            } catch (Exception e4) {
                q9.d().a((Throwable) e4);
                this.c = 1007;
                this.d = e4.getMessage();
                this.f = 0;
                this.g = a(Integer.valueOf(this.c));
                IronLog.INTERNAL.error("Auction request exception " + e4.getMessage());
                return false;
            }
        }

        private String a(HttpURLConnection httpURLConnection) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb.toString();
                }
            }
        }

        private HttpURLConnection a(URL url, long j2) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod(ko.f4878b);
            httpURLConnection.setRequestProperty(dc.K, "application/json; charset=utf-8");
            httpURLConnection.setReadTimeout((int) j2);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }

        private JSONObject a(String str, String str2) throws JSONException {
            String decode = IronSourceAES.decode(str, str2);
            if (!TextUtils.isEmpty(decode)) {
                return new JSONObject(decode);
            }
            throw new JSONException("decryption error");
        }

        public JSONObject a(JSONObject jSONObject, boolean z) throws JSONException {
            String a2 = a();
            String string = jSONObject.getString(this.h == 2 ? UserDataStore.CITY : qt.n);
            return z ? b(a2, string) : a(a2, string);
        }

        private void a(long j2, long j3) {
            long time = j2 - (new Date().getTime() - j3);
            if (time > 0) {
                SystemClock.sleep(time);
            }
        }

        public void a(String str, boolean z, boolean z2) throws JSONException {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (z) {
                    jSONObject = a(jSONObject, z2);
                }
                d.a a2 = d.b().a(jSONObject);
                this.f4950b = a2;
                this.c = a2.c();
                this.d = this.f4950b.d();
                return;
            }
            throw new JSONException("empty response");
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x006a  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:9:0x0056  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void a(java.net.HttpURLConnection r8, org.json.JSONObject r9, boolean r10) throws java.lang.Exception {
            /*
                r7 = this;
                java.io.OutputStream r8 = r8.getOutputStream()
                java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter
                java.lang.String r1 = "UTF-8"
                r0.<init>(r8, r1)
                java.io.BufferedWriter r1 = new java.io.BufferedWriter
                r1.<init>(r0)
                int r2 = r7.h
                r3 = 2
                if (r2 != r3) goto L_0x004a
                com.ironsource.mb r2 = com.ironsource.mb.b()     // Catch:{ JSONException -> 0x001e }
                java.lang.String r2 = r2.a()     // Catch:{ JSONException -> 0x001e }
                goto L_0x004c
            L_0x001e:
                r2 = move-exception
                com.ironsource.q9 r4 = com.ironsource.q9.d()
                r4.a((java.lang.Throwable) r2)
                java.lang.String r4 = r2.getLocalizedMessage()
                r7.i = r4
                r4 = 1015(0x3f7, float:1.422E-42)
                r7.j = r4
                r4 = 1
                r7.h = r4
                com.ironsource.mediationsdk.logger.IronLog r4 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "get encrypted session key exception "
                r5.<init>(r6)
                java.lang.String r2 = r2.getMessage()
                r5.append(r2)
                java.lang.String r2 = r5.toString()
                r4.error(r2)
            L_0x004a:
                java.lang.String r2 = ""
            L_0x004c:
                java.lang.String r9 = r9.toString()
                java.lang.String r4 = r7.a()
                if (r10 == 0) goto L_0x0062
                com.ironsource.mediationsdk.logger.IronLog r10 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.String r5 = "compressing and encrypting auction request"
                r10.verbose(r5)
                java.lang.String r9 = com.ironsource.mediationsdk.utils.IronSourceAES.compressAndEncrypt(r4, r9)
                goto L_0x0066
            L_0x0062:
                java.lang.String r9 = com.ironsource.mediationsdk.utils.IronSourceAES.encode(r4, r9)
            L_0x0066:
                int r10 = r7.h
                if (r10 != r3) goto L_0x0075
                java.lang.Object[] r9 = new java.lang.Object[]{r2, r9}
                java.lang.String r10 = "{\"sk\" : \"%1$s\", \"ct\" : \"%2$s\"}"
                java.lang.String r9 = java.lang.String.format(r10, r9)
                goto L_0x007f
            L_0x0075:
                java.lang.Object[] r9 = new java.lang.Object[]{r9}
                java.lang.String r10 = "{\"request\" : \"%1$s\"}"
                java.lang.String r9 = java.lang.String.format(r10, r9)
            L_0x007f:
                r1.write(r9)
                r1.flush()
                r1.close()
                r0.close()
                r8.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.e.a.a(java.net.HttpURLConnection, org.json.JSONObject, boolean):void");
        }

        public void a(boolean z, r4 r4Var, long j2) {
            if (z) {
                r4Var.a(this.f4950b.h(), this.f4950b.a(), this.f4950b.e(), this.f4950b.f(), this.f4950b.b(), this.f + 1, j2, this.j, this.i);
                return;
            }
            r4Var.a(this.c, this.d, this.f + 1, this.g, j2);
        }
    }

    @Deprecated
    public e(IronSource.AD_UNIT ad_unit, o5 o5Var, r4 r4Var) {
        this.f = ad_unit;
        this.g = o5Var;
        this.h = r4Var;
    }

    private JSONObject a(Map<String, Object> map, List<String> list, h hVar, int i2, boolean z, IronSourceSegment ironSourceSegment) throws JSONException {
        i iVar = new i(this.f);
        iVar.a(map);
        iVar.a(list);
        iVar.a(hVar);
        iVar.a(i2);
        iVar.a(this.i);
        iVar.a(ironSourceSegment);
        iVar.b(z);
        return d.b().a(iVar);
    }

    public e(f fVar) {
        this.e = fVar;
    }

    public void a(Context context, i iVar, r4 r4Var) {
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.e.a(context, iVar, r4Var));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("execute auction exception " + e2.getMessage());
            if (r4Var != null) {
                r4Var.a(1000, e2.getMessage(), 0, x4.a.a(this.e.b(), 1000), 0);
            }
        }
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, h hVar, int i2, IronSourceSegment ironSourceSegment) {
        try {
            boolean isEncryptedResponse = IronSourceUtils.isEncryptedResponse();
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(this.h, new URL(this.g.a(false)), a(map, list, hVar, i2, isEncryptedResponse, ironSourceSegment), isEncryptedResponse, this.g));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("execute auction exception " + e2.getMessage());
            this.h.a(1000, e2.getMessage(), 0, x4.a.a(this.g.n(), 1000), 0);
        }
    }

    @Deprecated
    public void a(Context context, Map<String, Object> map, List<String> list, h hVar, int i2, IronSourceSegment ironSourceSegment, ISBannerSize iSBannerSize) {
        this.i = iSBannerSize;
        a(context, map, list, hVar, i2, ironSourceSegment);
    }

    public void a(m5 m5Var, int i2, m5 m5Var2) {
        for (String a2 : m5Var.h()) {
            d.b().a("reportLoadSuccess", m5Var.c(), d.b().a(a2, i2, m5Var, "", "", ""));
        }
        if (m5Var2 != null) {
            for (String a3 : m5Var2.h()) {
                d.b().a("reportLoadSuccess", "GenericNotifications", d.b().a(a3, i2, m5Var, "", "102", ""));
            }
        }
    }

    public void a(m5 m5Var, int i2, m5 m5Var2, String str) {
        for (String a2 : m5Var.b()) {
            d.b().a("reportImpression", m5Var.c(), d.b().a(a2, i2, m5Var, "", "", str));
        }
        if (m5Var2 != null) {
            for (String a3 : m5Var2.b()) {
                d.b().a("reportImpression", "GenericNotifications", d.b().a(a3, i2, m5Var, "", "102", str));
            }
        }
    }

    public void a(ArrayList<String> arrayList, ConcurrentHashMap<String, m5> concurrentHashMap, int i2, m5 m5Var, m5 m5Var2) {
        int j = m5Var2.j();
        Iterator<String> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (!next.equals(m5Var2.c())) {
                m5 m5Var3 = concurrentHashMap.get(next);
                int j2 = m5Var3.j();
                String i3 = m5Var3.i();
                String str = j2 < j ? "1" : "102";
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("instance=" + m5Var3.c() + ", instancePriceOrder= " + j2 + ", loseReasonCode=" + str + ", winnerInstance=" + m5Var2.c() + ", winnerInstancePriceOrder=" + j);
                for (String a2 : m5Var3.g()) {
                    d.b().a("reportAuctionLose", m5Var3.c(), d.b().a(a2, i2, m5Var2, i3, str, ""));
                }
            } else {
                ConcurrentHashMap<String, m5> concurrentHashMap2 = concurrentHashMap;
            }
        }
        if (m5Var != null) {
            for (String a3 : m5Var.g()) {
                d.b().a("reportAuctionLose", "GenericNotifications", d.b().a(a3, i2, m5Var2, "", "102", ""));
            }
        }
    }

    public void a(CopyOnWriteArrayList<y> copyOnWriteArrayList, ConcurrentHashMap<String, m5> concurrentHashMap, int i2, m5 m5Var, m5 m5Var2) {
        ArrayList arrayList = new ArrayList();
        Iterator<y> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().c());
        }
        a((ArrayList<String>) arrayList, concurrentHashMap, i2, m5Var, m5Var2);
    }

    public boolean a() {
        return this.e.a();
    }
}
