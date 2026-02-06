package oOOO0O0O.o0OOOoO0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.ironsource.ko;
import com.mbridge.msdk.foundation.download.Command;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OO.HISPj7KHQ7;
import oOOO0O0O.o0OOOoO.C4063OooO0OO;
import oOOO0O0O.o0OOOoO.OooOo;
import oOOO0O0O.o0OOOoO.Oooo000;
import oOOO0O0O.o0OOOoOo.OooO00o;
import oOOO0O0O.o0OOOoOo.OyIbF7L6XB;
import oOOO0O0O.o0OOOoo0.OooO0OO;
import oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4092Wja3o2vx62 implements OooO0OO {
    private static final String ACCEPT_ENCODING_HEADER_KEY = "Accept-Encoding";
    private static final int CONNECTION_TIME_OUT = 30000;
    private static final String CONTENT_ENCODING_HEADER_KEY = "Content-Encoding";
    private static final String CONTENT_TYPE_HEADER_KEY = "Content-Type";
    private static final String GZIP_CONTENT_ENCODING = "gzip";
    private static final int INVALID_VERSION_CODE = -1;
    private static final String JSON_CONTENT_TYPE = "application/json";
    private static final String KEY_APPLICATION_BUILD = "application_build";
    private static final String KEY_COUNTRY = "country";
    private static final String KEY_DEVICE = "device";
    private static final String KEY_FINGERPRINT = "fingerprint";
    private static final String KEY_HARDWARE = "hardware";
    private static final String KEY_LOCALE = "locale";
    private static final String KEY_MANUFACTURER = "manufacturer";
    private static final String KEY_MCC_MNC = "mcc_mnc";
    private static final String KEY_MODEL = "model";
    private static final String KEY_OS_BUILD = "os-uild";
    private static final String KEY_PRODUCT = "product";
    private static final String KEY_SDK_VERSION = "sdk-version";
    private static final String KEY_TIMEZONE_OFFSET = "tz-offset";
    private static final String LOG_TAG = "CctTransportBackend";
    private static final int READ_TIME_OUT = 130000;
    public final URL HISPj7KHQ7;
    private final Context applicationContext;
    private final ConnectivityManager connectivityManager;
    private final DataEncoder dataEncoder = new JsonDataEncoderBuilder().configureWith(C4063OooO0OO.HISPj7KHQ7).ignoreNullValues(true).build();
    private final int readTimeout;
    private final C4214HISPj7KHQ7 uptimeClock;
    private final C4214HISPj7KHQ7 wallTimeClock;

    public C4092Wja3o2vx62(Context context, C4214HISPj7KHQ7 hISPj7KHQ7, C4214HISPj7KHQ7 hISPj7KHQ72) {
        this.applicationContext = context;
        this.connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.HISPj7KHQ7 = eyd3OXAZgV(C4091HISPj7KHQ7.HISPj7KHQ7);
        this.uptimeClock = hISPj7KHQ72;
        this.wallTimeClock = hISPj7KHQ7;
        this.readTimeout = READ_TIME_OUT;
    }

    public static HISPj7KHQ7 HISPj7KHQ7(C4092Wja3o2vx62 wja3o2vx62, R7N8DF4OVS r7n8df4ovs) {
        OutputStream outputStream;
        GZIPOutputStream gZIPOutputStream;
        InputStream gZIPInputStream;
        wja3o2vx62.getClass();
        URL url = (URL) r7n8df4ovs.o0000OO;
        String concat = "TRuntime.".concat(LOG_TAG);
        if (Log.isLoggable(concat, 4)) {
            Log.i(concat, "Making request to: " + url);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URL) r7n8df4ovs.o0000OO).openConnection();
        httpURLConnection.setConnectTimeout(CONNECTION_TIME_OUT);
        httpURLConnection.setReadTimeout(wja3o2vx62.readTimeout);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(ko.f4878b);
        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty(CONTENT_ENCODING_HEADER_KEY, GZIP_CONTENT_ENCODING);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty(ACCEPT_ENCODING_HEADER_KEY, GZIP_CONTENT_ENCODING);
        String str = (String) r7n8df4ovs.o0000OOo;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            outputStream = httpURLConnection.getOutputStream();
            gZIPOutputStream = new GZIPOutputStream(outputStream);
            wja3o2vx62.dataEncoder.encode((OooOo) r7n8df4ovs.o0000OOO, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Integer valueOf = Integer.valueOf(responseCode);
            String concat2 = "TRuntime.".concat(LOG_TAG);
            if (Log.isLoggable(concat2, 4)) {
                Log.i(concat2, String.format("Status Code: %d", new Object[]{valueOf}));
            }
            C4126HISPj7KHQ7.HISPj7KHQ7(LOG_TAG, "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
            C4126HISPj7KHQ7.HISPj7KHQ7(LOG_TAG, "Content-Encoding: %s", httpURLConnection.getHeaderField(CONTENT_ENCODING_HEADER_KEY));
            if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                return new HISPj7KHQ7(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0);
            }
            if (responseCode != 200) {
                return new HISPj7KHQ7(responseCode, (URL) null, 0);
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                gZIPInputStream = GZIP_CONTENT_ENCODING.equals(httpURLConnection.getHeaderField(CONTENT_ENCODING_HEADER_KEY)) ? new GZIPInputStream(inputStream) : inputStream;
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(responseCode, (URL) null, Oooo000.HISPj7KHQ7(new BufferedReader(new InputStreamReader(gZIPInputStream))).Wja3o2vx62());
                if (gZIPInputStream != null) {
                    gZIPInputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                return hISPj7KHQ7;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
            throw th;
            throw th;
            throw th;
            throw th;
        } catch (ConnectException | UnknownHostException e) {
            C4126HISPj7KHQ7.eyd3OXAZgV(LOG_TAG, "Couldn't open connection, returning with 500", e);
            return new HISPj7KHQ7(500, (URL) null, 0);
        } catch (EncodingException | IOException e2) {
            C4126HISPj7KHQ7.eyd3OXAZgV(LOG_TAG, "Couldn't encode request, returning with 400", e2);
            return new HISPj7KHQ7(400, (URL) null, 0);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    public static URL eyd3OXAZgV(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0o("Invalid url: ", str), e);
        }
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [oOOO0O0O.o0OOOoO.OooOOoo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v10, types: [java.lang.Object, oOOO0O0O.o0OOOoO.OooO0oO] */
    /* JADX WARNING: type inference failed for: r8v6, types: [java.lang.Object, oOOO0O0O.o0OOOoO.OooO0Oo] */
    /* JADX WARNING: type inference failed for: r8v11, types: [oOOO0O0O.o0OOOoO.OooOo0O, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v16, types: [oOOO0O0O.o0OOOoO.OooOO0O, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v18, types: [oOOO0O0O.o0OOOoO.OooO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r10v15, types: [oOOO0O0O.o0OOOoO.OooOOOO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r11v1, types: [java.lang.Object, oOOO0O0O.o0OOOoO.OooOOO0] */
    /* JADX WARNING: type inference failed for: r8v26, types: [java.lang.Object, oOOO0O0O.o0OOOoO.OooOOo0] */
    /* JADX WARNING: type inference failed for: r9v30, types: [java.lang.Object, oOOO0O0O.o0OOOoO.OooOOo0] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x02cf A[Catch:{ IOException -> 0x02ff }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x02e7 A[Catch:{ IOException -> 0x02ff }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOOoo0.C4113eyd3OXAZgV DxDJysLV5r(oOOO0O0O.o0OOOoo0.C4112Wja3o2vx62 r14) {
        /*
            r13 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.Iterable r1 = r14.HISPj7KHQ7()
            java.util.Iterator r1 = r1.iterator()
        L_0x000d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0039
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o0OOOoOo.OooOO0 r2 = (oOOO0O0O.o0OOOoOo.OooOO0) r2
            java.lang.String r3 = r2.OooO0O0()
            boolean r4 = r0.containsKey(r3)
            if (r4 != 0) goto L_0x002f
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r2)
            r0.put(r3, r4)
            goto L_0x000d
        L_0x002f:
            java.lang.Object r3 = r0.get(r3)
            java.util.List r3 = (java.util.List) r3
            r3.add(r2)
            goto L_0x000d
        L_0x0039:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0046:
            boolean r2 = r0.hasNext()
            r3 = 5
            java.lang.String r4 = "CctTransportBackend"
            if (r2 == 0) goto L_0x0282
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r5 = r2.getValue()
            java.util.List r5 = (java.util.List) r5
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            oOOO0O0O.o0OOOoOo.OooOO0 r5 = (oOOO0O0O.o0OOOoOo.OooOO0) r5
            oOOO0O0O.o0OOOoO.OooOOoo r6 = new oOOO0O0O.o0OOOoO.OooOOoo
            r6.<init>()
            com.google.android.datatransport.cct.internal.QosTier r7 = com.google.android.datatransport.cct.internal.QosTier.DEFAULT
            r6.DxDJysLV5r(r7)
            oOOO0O0O.o0OOo0O0.HISPj7KHQ7 r7 = r13.wallTimeClock
            long r7 = r7.getTime()
            r6.BsUTWEAMAI(r7)
            oOOO0O0O.o0OOo0O0.HISPj7KHQ7 r7 = r13.uptimeClock
            long r7 = r7.getTime()
            r6.R7N8DF4OVS(r7)
            oOOO0O0O.o0OOOoO.OooO0oO r7 = new oOOO0O0O.o0OOOoO.OooO0oO
            r7.<init>()
            com.google.android.datatransport.cct.internal.ClientInfo$ClientType r8 = com.google.android.datatransport.cct.internal.ClientInfo$ClientType.ANDROID_FIREBASE
            r7.eyd3OXAZgV(r8)
            oOOO0O0O.o0OOOoO.OooO0Oo r8 = new oOOO0O0O.o0OOOoO.OooO0Oo
            r8.<init>()
            java.lang.String r9 = "sdk-version"
            int r9 = r5.SJowARcXwM(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.OooO0Oo(r9)
            java.lang.String r9 = "model"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.OooO00o(r9)
            java.lang.String r9 = "hardware"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.R7N8DF4OVS(r9)
            java.lang.String r9 = "device"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.DxDJysLV5r(r9)
            java.lang.String r9 = "product"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.OooO0OO(r9)
            java.lang.String r9 = "os-uild"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.OooO0O0(r9)
            java.lang.String r9 = "manufacturer"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.SJowARcXwM(r9)
            java.lang.String r9 = "fingerprint"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.BsUTWEAMAI(r9)
            java.lang.String r9 = "country"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.eyd3OXAZgV(r9)
            java.lang.String r9 = "locale"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.cWbN6pumKk(r9)
            java.lang.String r9 = "mcc_mnc"
            java.lang.String r9 = r5.HISPj7KHQ7(r9)
            r8.OyIbF7L6XB(r9)
            java.lang.String r9 = "application_build"
            java.lang.String r5 = r5.HISPj7KHQ7(r9)
            r8.Wja3o2vx62(r5)
            oOOO0O0O.o0OOOoO.OooO0o0 r5 = r8.HISPj7KHQ7()
            r7.Wja3o2vx62(r5)
            oOOO0O0O.o0OOOoO.OooO0oo r5 = r7.HISPj7KHQ7()
            r6.Wja3o2vx62(r5)
            java.lang.Object r5 = r2.getKey()     // Catch:{ NumberFormatException -> 0x0119 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ NumberFormatException -> 0x0119 }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x0119 }
            r6.cWbN6pumKk(r5)     // Catch:{ NumberFormatException -> 0x0119 }
            goto L_0x0122
        L_0x0119:
            java.lang.Object r5 = r2.getKey()
            java.lang.String r5 = (java.lang.String) r5
            r6.SJowARcXwM(r5)
        L_0x0122:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0131:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x0276
            java.lang.Object r7 = r2.next()
            oOOO0O0O.o0OOOoOo.OooOO0 r7 = (oOOO0O0O.o0OOOoOo.OooOO0) r7
            oOOO0O0O.o0OOOoOo.OooO r8 = r7.DxDJysLV5r()
            oOOO0O0O.o0OOOo.eyd3OXAZgV r9 = r8.Wja3o2vx62()
            oOOO0O0O.o0OOOo.eyd3OXAZgV r10 = new oOOO0O0O.o0OOOo.eyd3OXAZgV
            java.lang.String r11 = "proto"
            r10.<init>(r11)
            boolean r10 = r9.equals(r10)
            if (r10 == 0) goto L_0x015f
            byte[] r8 = r8.HISPj7KHQ7()
            oOOO0O0O.o0OOOoO.OooOOo0 r9 = new oOOO0O0O.o0OOOoO.OooOOo0
            r9.<init>()
            r9.SJowARcXwM(r8)
            goto L_0x0184
        L_0x015f:
            oOOO0O0O.o0OOOo.eyd3OXAZgV r10 = new oOOO0O0O.o0OOOo.eyd3OXAZgV
            java.lang.String r11 = "json"
            r10.<init>(r11)
            boolean r10 = r9.equals(r10)
            if (r10 == 0) goto L_0x0252
            java.lang.String r9 = new java.lang.String
            byte[] r8 = r8.HISPj7KHQ7()
            java.lang.String r10 = "UTF-8"
            java.nio.charset.Charset r10 = java.nio.charset.Charset.forName(r10)
            r9.<init>(r8, r10)
            oOOO0O0O.o0OOOoO.OooOOo0 r8 = new oOOO0O0O.o0OOOoO.OooOOo0
            r8.<init>()
            r8.OyIbF7L6XB(r9)
            r9 = r8
        L_0x0184:
            long r10 = r7.BsUTWEAMAI()
            r9.DxDJysLV5r(r10)
            long r10 = r7.OooO0OO()
            r9.BsUTWEAMAI(r10)
            java.util.Map r8 = r7.Wja3o2vx62()
            java.lang.String r10 = "tz-offset"
            java.lang.Object r8 = r8.get(r10)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L_0x01a3
            r10 = 0
            goto L_0x01ab
        L_0x01a3:
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            long r10 = r8.longValue()
        L_0x01ab:
            r9.OooO00o(r10)
            oOOO0O0O.o0OOOoO.OooOo0O r8 = new oOOO0O0O.o0OOOoO.OooOo0O
            r8.<init>()
            java.lang.String r10 = "net-type"
            int r10 = r7.SJowARcXwM(r10)
            com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType r10 = com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType.forNumber(r10)
            r8.eyd3OXAZgV(r10)
            java.lang.String r10 = "mobile-subtype"
            int r10 = r7.SJowARcXwM(r10)
            com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype r10 = com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype.forNumber(r10)
            r8.Wja3o2vx62(r10)
            oOOO0O0O.o0OOOoO.OooOo0o r8 = r8.HISPj7KHQ7()
            r9.cWbN6pumKk(r8)
            java.lang.Integer r8 = r7.eyd3OXAZgV()
            if (r8 == 0) goto L_0x01e1
            java.lang.Integer r8 = r7.eyd3OXAZgV()
            r9.eyd3OXAZgV(r8)
        L_0x01e1:
            java.lang.Integer r8 = r7.OyIbF7L6XB()
            if (r8 == 0) goto L_0x0217
            oOOO0O0O.o0OOOoO.OooO r8 = new oOOO0O0O.o0OOOoO.OooO
            r8.<init>()
            oOOO0O0O.o0OOOoO.OooOOOO r10 = new oOOO0O0O.o0OOOoO.OooOOOO
            r10.<init>()
            oOOO0O0O.o0OOOoO.OooOOO0 r11 = new oOOO0O0O.o0OOOoO.OooOOO0
            r11.<init>()
            java.lang.Integer r12 = r7.OyIbF7L6XB()
            r11.Wja3o2vx62(r12)
            oOOO0O0O.o0OOOoO.OooOOO r11 = r11.HISPj7KHQ7()
            r10.Wja3o2vx62(r11)
            oOOO0O0O.o0OOOoO.OooOOOo r10 = r10.HISPj7KHQ7()
            r8.Wja3o2vx62(r10)
            com.google.android.datatransport.cct.internal.ComplianceData$ProductIdOrigin r10 = com.google.android.datatransport.cct.internal.ComplianceData$ProductIdOrigin.EVENT_OVERRIDE
            r8.eyd3OXAZgV(r10)
            oOOO0O0O.o0OOOoO.OooOO0 r8 = r8.HISPj7KHQ7()
            r9.Wja3o2vx62(r8)
        L_0x0217:
            byte[] r8 = r7.R7N8DF4OVS()
            if (r8 != 0) goto L_0x0223
            byte[] r8 = r7.cWbN6pumKk()
            if (r8 == 0) goto L_0x0249
        L_0x0223:
            oOOO0O0O.o0OOOoO.OooOO0O r8 = new oOOO0O0O.o0OOOoO.OooOO0O
            r8.<init>()
            byte[] r10 = r7.R7N8DF4OVS()
            if (r10 == 0) goto L_0x0235
            byte[] r10 = r7.R7N8DF4OVS()
            r8.Wja3o2vx62(r10)
        L_0x0235:
            byte[] r10 = r7.cWbN6pumKk()
            if (r10 == 0) goto L_0x0242
            byte[] r7 = r7.cWbN6pumKk()
            r8.eyd3OXAZgV(r7)
        L_0x0242:
            oOOO0O0O.o0OOOoO.OooOO0o r7 = r8.HISPj7KHQ7()
            r9.R7N8DF4OVS(r7)
        L_0x0249:
            oOOO0O0O.o0OOOoO.OooOOo r7 = r9.HISPj7KHQ7()
            r5.add(r7)
            goto L_0x0131
        L_0x0252:
            java.lang.String r7 = "TRuntime."
            java.lang.String r7 = r7.concat(r4)
            boolean r8 = android.util.Log.isLoggable(r7, r3)
            if (r8 == 0) goto L_0x0131
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Received event of unsupported encoding "
            r8.<init>(r10)
            r8.append(r9)
            java.lang.String r9 = ". Skipping..."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.util.Log.w(r7, r8)
            goto L_0x0131
        L_0x0276:
            r6.eyd3OXAZgV(r5)
            oOOO0O0O.o0OOOoO.OooOo00 r2 = r6.HISPj7KHQ7()
            r1.add(r2)
            goto L_0x0046
        L_0x0282:
            oOOO0O0O.o0OOOoO.OooO0o r0 = new oOOO0O0O.o0OOOoO.OooO0o
            r0.<init>(r1)
            byte[] r1 = r14.Wja3o2vx62()
            r5 = -1
            r2 = 0
            java.net.URL r7 = r13.HISPj7KHQ7
            if (r1 == 0) goto L_0x02bd
            byte[] r14 = r14.Wja3o2vx62()     // Catch:{ IllegalArgumentException -> 0x02b5 }
            oOOO0O0O.o0OOOoO0.HISPj7KHQ7 r14 = oOOO0O0O.o0OOOoO0.C4091HISPj7KHQ7.HISPj7KHQ7(r14)     // Catch:{ IllegalArgumentException -> 0x02b5 }
            java.lang.String r1 = r14.Wja3o2vx62()     // Catch:{ IllegalArgumentException -> 0x02b5 }
            if (r1 == 0) goto L_0x02a5
            java.lang.String r1 = r14.Wja3o2vx62()     // Catch:{ IllegalArgumentException -> 0x02b5 }
            goto L_0x02a6
        L_0x02a5:
            r1 = r2
        L_0x02a6:
            java.lang.String r8 = r14.eyd3OXAZgV()     // Catch:{ IllegalArgumentException -> 0x02b5 }
            if (r8 == 0) goto L_0x02be
            java.lang.String r14 = r14.eyd3OXAZgV()     // Catch:{ IllegalArgumentException -> 0x02b5 }
            java.net.URL r7 = eyd3OXAZgV(r14)     // Catch:{ IllegalArgumentException -> 0x02b5 }
            goto L_0x02be
        L_0x02b5:
            oOOO0O0O.o0OOOoo0.eyd3OXAZgV r14 = new oOOO0O0O.o0OOOoo0.eyd3OXAZgV
            com.google.android.datatransport.runtime.backends.BackendResponse$Status r0 = com.google.android.datatransport.runtime.backends.BackendResponse$Status.FATAL_ERROR
            r14.<init>(r0, r5)
            return r14
        L_0x02bd:
            r1 = r2
        L_0x02be:
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r14 = new com.moloco.sdk.internal.publisher.R7N8DF4OVS     // Catch:{ IOException -> 0x02ff }
            r8 = 10
            r14.<init>((java.lang.Object) r7, (int) r8, (java.lang.Object) r0, (java.lang.Object) r1)     // Catch:{ IOException -> 0x02ff }
        L_0x02c5:
            oOOO0O0O.o0OO.HISPj7KHQ7 r0 = HISPj7KHQ7(r13, r14)     // Catch:{ IOException -> 0x02ff }
            java.lang.Object r1 = r0.eyd3OXAZgV     // Catch:{ IOException -> 0x02ff }
            java.net.URL r1 = (java.net.URL) r1     // Catch:{ IOException -> 0x02ff }
            if (r1 == 0) goto L_0x02e7
            java.lang.String r7 = "Following redirect to: %s"
            oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7.HISPj7KHQ7(r4, r7, r1)     // Catch:{ IOException -> 0x02ff }
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r7 = new com.moloco.sdk.internal.publisher.R7N8DF4OVS     // Catch:{ IOException -> 0x02ff }
            java.lang.Object r8 = r14.o0000OOO     // Catch:{ IOException -> 0x02ff }
            oOOO0O0O.o0OOOoO.OooOo r8 = (oOOO0O0O.o0OOOoO.OooOo) r8     // Catch:{ IOException -> 0x02ff }
            java.lang.Object r14 = r14.o0000OOo     // Catch:{ IOException -> 0x02ff }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ IOException -> 0x02ff }
            oOOO0O0O.o0OOOoO.OooO0o r8 = (oOOO0O0O.o0OOOoO.C4065OooO0o) r8     // Catch:{ IOException -> 0x02ff }
            r9 = 10
            r7.<init>((java.lang.Object) r1, (int) r9, (java.lang.Object) r8, (java.lang.Object) r14)     // Catch:{ IOException -> 0x02ff }
            r14 = r7
            goto L_0x02e8
        L_0x02e7:
            r14 = r2
        L_0x02e8:
            if (r14 == 0) goto L_0x02ef
            int r3 = r3 + -1
            r1 = 1
            if (r3 >= r1) goto L_0x02c5
        L_0x02ef:
            int r14 = r0.HISPj7KHQ7     // Catch:{ IOException -> 0x02ff }
            r1 = 200(0xc8, float:2.8E-43)
            if (r14 != r1) goto L_0x0301
            long r0 = r0.Wja3o2vx62     // Catch:{ IOException -> 0x02ff }
            oOOO0O0O.o0OOOoo0.eyd3OXAZgV r14 = new oOOO0O0O.o0OOOoo0.eyd3OXAZgV     // Catch:{ IOException -> 0x02ff }
            com.google.android.datatransport.runtime.backends.BackendResponse$Status r2 = com.google.android.datatransport.runtime.backends.BackendResponse$Status.OK     // Catch:{ IOException -> 0x02ff }
            r14.<init>(r2, r0)     // Catch:{ IOException -> 0x02ff }
            return r14
        L_0x02ff:
            r14 = move-exception
            goto L_0x0326
        L_0x0301:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r14 >= r0) goto L_0x031e
            r0 = 404(0x194, float:5.66E-43)
            if (r14 != r0) goto L_0x030a
            goto L_0x031e
        L_0x030a:
            r0 = 400(0x190, float:5.6E-43)
            if (r14 != r0) goto L_0x0316
            oOOO0O0O.o0OOOoo0.eyd3OXAZgV r14 = new oOOO0O0O.o0OOOoo0.eyd3OXAZgV     // Catch:{ IOException -> 0x02ff }
            com.google.android.datatransport.runtime.backends.BackendResponse$Status r0 = com.google.android.datatransport.runtime.backends.BackendResponse$Status.INVALID_PAYLOAD     // Catch:{ IOException -> 0x02ff }
            r14.<init>(r0, r5)     // Catch:{ IOException -> 0x02ff }
            return r14
        L_0x0316:
            oOOO0O0O.o0OOOoo0.eyd3OXAZgV r14 = new oOOO0O0O.o0OOOoo0.eyd3OXAZgV     // Catch:{ IOException -> 0x02ff }
            com.google.android.datatransport.runtime.backends.BackendResponse$Status r0 = com.google.android.datatransport.runtime.backends.BackendResponse$Status.FATAL_ERROR     // Catch:{ IOException -> 0x02ff }
            r14.<init>(r0, r5)     // Catch:{ IOException -> 0x02ff }
            return r14
        L_0x031e:
            oOOO0O0O.o0OOOoo0.eyd3OXAZgV r14 = new oOOO0O0O.o0OOOoo0.eyd3OXAZgV     // Catch:{ IOException -> 0x02ff }
            com.google.android.datatransport.runtime.backends.BackendResponse$Status r0 = com.google.android.datatransport.runtime.backends.BackendResponse$Status.TRANSIENT_ERROR     // Catch:{ IOException -> 0x02ff }
            r14.<init>(r0, r5)     // Catch:{ IOException -> 0x02ff }
            return r14
        L_0x0326:
            java.lang.String r0 = "Could not make request to the backend"
            oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7.eyd3OXAZgV(r4, r0, r14)
            oOOO0O0O.o0OOOoo0.eyd3OXAZgV r14 = new oOOO0O0O.o0OOOoo0.eyd3OXAZgV
            com.google.android.datatransport.runtime.backends.BackendResponse$Status r0 = com.google.android.datatransport.runtime.backends.BackendResponse$Status.TRANSIENT_ERROR
            r14.<init>(r0, r5)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOOoO0.C4092Wja3o2vx62.DxDJysLV5r(oOOO0O0O.o0OOOoo0.Wja3o2vx62):oOOO0O0O.o0OOOoo0.eyd3OXAZgV");
    }

    public final OooO00o Wja3o2vx62(OooO00o oooO00o) {
        int i;
        NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
        OyIbF7L6XB OooO0Oo = oooO00o.OooO0Oo();
        OooO0Oo.eyd3OXAZgV().put(KEY_SDK_VERSION, String.valueOf(Build.VERSION.SDK_INT));
        OooO0Oo.HISPj7KHQ7("model", Build.MODEL);
        OooO0Oo.HISPj7KHQ7(KEY_HARDWARE, Build.HARDWARE);
        OooO0Oo.HISPj7KHQ7("device", Build.DEVICE);
        OooO0Oo.HISPj7KHQ7("product", Build.PRODUCT);
        OooO0Oo.HISPj7KHQ7(KEY_OS_BUILD, Build.ID);
        OooO0Oo.HISPj7KHQ7(KEY_MANUFACTURER, Build.MANUFACTURER);
        OooO0Oo.HISPj7KHQ7(KEY_FINGERPRINT, Build.FINGERPRINT);
        Calendar.getInstance();
        OooO0Oo.eyd3OXAZgV().put(KEY_TIMEZONE_OFFSET, String.valueOf((long) (TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000)));
        OooO0Oo.eyd3OXAZgV().put("net-type", String.valueOf(activeNetworkInfo == null ? NetworkConnectionInfo$NetworkType.NONE.getValue() : activeNetworkInfo.getType()));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            i = NetworkConnectionInfo$MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        } else {
            i = activeNetworkInfo.getSubtype();
            if (i == -1) {
                i = NetworkConnectionInfo$MobileSubtype.COMBINED.getValue();
            } else if (NetworkConnectionInfo$MobileSubtype.forNumber(i) == null) {
                i = 0;
            }
        }
        OooO0Oo.eyd3OXAZgV().put("mobile-subtype", String.valueOf(i));
        OooO0Oo.HISPj7KHQ7("country", Locale.getDefault().getCountry());
        OooO0Oo.HISPj7KHQ7(KEY_LOCALE, Locale.getDefault().getLanguage());
        String simOperator = ((TelephonyManager) this.applicationContext.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        OooO0Oo.HISPj7KHQ7(KEY_MCC_MNC, simOperator);
        Context context = this.applicationContext;
        try {
            i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            C4126HISPj7KHQ7.eyd3OXAZgV(LOG_TAG, "Unable to find version code for package", e);
        }
        OooO0Oo.HISPj7KHQ7(KEY_APPLICATION_BUILD, Integer.toString(i2));
        return OooO0Oo.Wja3o2vx62();
    }
}
