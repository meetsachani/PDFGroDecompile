package com.box.androidsdk.content.requests;

import android.text.TextUtils;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxSharedLinkSession;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.d.a.a;
import com.d.a.d;
import com.d.a.g;
import com.ironsource.d9;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000O.OyIbF7L6XB;
import oOOO0O0O.o0O000o.C3585OooO0oO;
import oOOO0O0O.o0O000o0.BsUTWEAMAI;
import oOOO0O0O.o0O000o0.DxDJysLV5r;
import oOOO0O0O.o0O000o0.Wja3o2vx62;
import oOOO0O0O.o0O000o0.eyd3OXAZgV;
import oOOO0O0O.o0OoOoOo.C4749Wja3o2vx62;

public abstract class BoxRequest<T extends BoxObject, R extends BoxRequest<T, R>> implements Serializable {
    protected transient C4749Wja3o2vx62 a;

    /* renamed from: b  reason: collision with root package name */
    transient Wja3o2vx62 f3975b;
    private transient WeakReference<eyd3OXAZgV> c;
    protected LinkedHashMap<String, Object> mBodyMap = new LinkedHashMap<>();
    Class<T> mClazz;
    protected ContentTypes mContentType = ContentTypes.JSON;
    protected LinkedHashMap<String, String> mHeaderMap = new LinkedHashMap<>();
    private String mIfMatchEtag;
    private String mIfNoneMatchEtag;
    protected HashMap<String, String> mQueryMap = new HashMap<>();
    protected Methods mRequestMethod;
    protected String mRequestUrlString;
    protected boolean mRequiresSocket = false;
    protected BoxSession mSession;
    private String mStringBody;
    protected int mTimeout;

    public enum ContentTypes {
        JSON(dc.L),
        URL_ENCODED("application/x-www-form-urlencoded"),
        JSON_PATCH("application/json-patch+json");
        
        private String mName;

        private ContentTypes(String str) {
            this.mName = str;
        }

        public String toString() {
            return this.mName;
        }
    }

    public enum Methods {
        GET,
        POST,
        PUT,
        DELETE,
        OPTIONS
    }

    public BoxRequest(Class<T> cls, String str, BoxSession boxSession) {
        this.mClazz = cls;
        this.mRequestUrlString = str;
        this.mSession = boxSession;
        a(new Wja3o2vx62(this));
    }

    private T a(Wja3o2vx62 wja3o2vx62, BsUTWEAMAI bsUTWEAMAI, Exception exc) throws BoxException {
        if (exc instanceof BoxException) {
            BoxException boxException = (BoxException) exc;
            if (wja3o2vx62.eyd3OXAZgV(this, bsUTWEAMAI, boxException)) {
                return f();
            }
            throw boxException;
        }
        BoxException boxException2 = new BoxException("Couldn't connect to the Box API due to a network error.", (Throwable) exc);
        wja3o2vx62.eyd3OXAZgV(this, bsUTWEAMAI, boxException2);
        throw boxException2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.f3975b = new Wja3o2vx62(this);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public OyIbF7L6XB b() {
        return new OyIbF7L6XB(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: oOOO0O0O.o0O000o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.net.HttpURLConnection} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.net.HttpURLConnection} */
    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.o0O000o0.eyd3OXAZgV, java.lang.Object, javax.net.ssl.SSLSocketFactory] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:63:0x00b2=Splitter:B:63:0x00b2, B:56:0x00a5=Splitter:B:56:0x00a5, B:49:0x0098=Splitter:B:49:0x0098, B:42:0x008b=Splitter:B:42:0x008b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T c() throws com.box.androidsdk.content.BoxException {
        /*
            r7 = this;
            oOOO0O0O.o0O000o0.Wja3o2vx62 r0 = r7.e()
            r1 = 0
            oOOO0O0O.o0O000o0.DxDJysLV5r r2 = r7.g()     // Catch:{ IOException -> 0x00af, InstantiationException -> 0x00a2, IllegalAccessException -> 0x0095, BoxException -> 0x0088 }
            java.net.HttpURLConnection r3 = r2.HISPj7KHQ7     // Catch:{ IOException -> 0x00af, InstantiationException -> 0x00a2, IllegalAccessException -> 0x0095, BoxException -> 0x0088 }
            boolean r4 = r7.mRequiresSocket     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            if (r4 == 0) goto L_0x003a
            boolean r4 = r3 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            if (r4 == 0) goto L_0x003a
            r4 = r3
            javax.net.ssl.HttpsURLConnection r4 = (javax.net.ssl.HttpsURLConnection) r4     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            javax.net.ssl.SSLSocketFactory r4 = r4.getSSLSocketFactory()     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            oOOO0O0O.o0O000o0.eyd3OXAZgV r5 = new oOOO0O0O.o0O000o0.eyd3OXAZgV     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r5.<init>()     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r5.HISPj7KHQ7 = r4     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r4.<init>(r5)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r7.c = r4     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r4 = r3
            javax.net.ssl.HttpsURLConnection r4 = (javax.net.ssl.HttpsURLConnection) r4     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r4.setSSLSocketFactory(r5)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            goto L_0x003a
        L_0x002f:
            r2 = move-exception
            goto L_0x0072
        L_0x0031:
            r2 = move-exception
            goto L_0x0077
        L_0x0033:
            r2 = move-exception
            goto L_0x007c
        L_0x0035:
            r2 = move-exception
            goto L_0x0081
        L_0x0037:
            r0 = move-exception
            goto L_0x00bd
        L_0x003a:
            int r4 = r7.mTimeout     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            if (r4 <= 0) goto L_0x0046
            r3.setConnectTimeout(r4)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            int r4 = r7.mTimeout     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r3.setReadTimeout(r4)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
        L_0x0046:
            oOOO0O0O.o0O000o0.BsUTWEAMAI r1 = r7.a((oOOO0O0O.o0O000o0.DxDJysLV5r) r2, (java.net.HttpURLConnection) r3)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r7.a((oOOO0O0O.o0O000o0.BsUTWEAMAI) r1)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r0.getClass()     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            int r2 = r1.Wja3o2vx62     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            r4 = 200(0xc8, float:2.8E-43)
            if (r2 < r4) goto L_0x005a
            r4 = 300(0x12c, float:4.2E-43)
            if (r2 < r4) goto L_0x005e
        L_0x005a:
            r4 = 429(0x1ad, float:6.01E-43)
            if (r2 != r4) goto L_0x006a
        L_0x005e:
            java.lang.Class<T> r2 = r7.mClazz     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            com.box.androidsdk.content.models.BoxObject r0 = r0.Wja3o2vx62(r2, r1)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            if (r3 == 0) goto L_0x0069
            r3.disconnect()
        L_0x0069:
            return r0
        L_0x006a:
            com.box.androidsdk.content.BoxException r2 = new com.box.androidsdk.content.BoxException     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            java.lang.String r4 = "An error occurred while sending the request"
            r2.<init>((java.lang.String) r4, (oOOO0O0O.o0O000o0.BsUTWEAMAI) r1)     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
            throw r2     // Catch:{ IOException -> 0x0035, InstantiationException -> 0x0033, IllegalAccessException -> 0x0031, BoxException -> 0x002f, all -> 0x0037 }
        L_0x0072:
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L_0x008b
        L_0x0077:
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L_0x0098
        L_0x007c:
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L_0x00a5
        L_0x0081:
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L_0x00b2
        L_0x0086:
            r0 = move-exception
            goto L_0x00bc
        L_0x0088:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x008b:
            com.box.androidsdk.content.models.BoxObject r0 = r7.a(r0, r2, r3)     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x0094
            r1.disconnect()
        L_0x0094:
            return r0
        L_0x0095:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x0098:
            com.box.androidsdk.content.models.BoxObject r0 = r7.a(r0, r2, r3)     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x00a1
            r1.disconnect()
        L_0x00a1:
            return r0
        L_0x00a2:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x00a5:
            com.box.androidsdk.content.models.BoxObject r0 = r7.a(r0, r2, r3)     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x00ae
            r1.disconnect()
        L_0x00ae:
            return r0
        L_0x00af:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x00b2:
            com.box.androidsdk.content.models.BoxObject r0 = r7.a(r0, r2, r3)     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x00bb
            r1.disconnect()
        L_0x00bb:
            return r0
        L_0x00bc:
            r3 = r1
        L_0x00bd:
            if (r3 == 0) goto L_0x00c2
            r3.disconnect()
        L_0x00c2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.requests.BoxRequest.c():com.box.androidsdk.content.models.BoxObject");
    }

    public BoxSession d() {
        return this.mSession;
    }

    public Wja3o2vx62 e() {
        return this.f3975b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BoxRequest)) {
            return false;
        }
        BoxRequest boxRequest = (BoxRequest) obj;
        return this.mRequestMethod == boxRequest.mRequestMethod && this.mRequestUrlString.equals(boxRequest.mRequestUrlString) && a((HashMap<String, String>) this.mHeaderMap, (HashMap<String, String>) boxRequest.mHeaderMap) && a(this.mQueryMap, boxRequest.mQueryMap);
    }

    public final T f() throws BoxException {
        T t = null;
        try {
            e = null;
            t = c();
        } catch (Exception e) {
            e = e;
        }
        a(new BoxResponse(t, e, this));
        if (e == null) {
            return t;
        }
        if (e instanceof BoxException) {
            throw ((BoxException) e);
        }
        throw new BoxException("unexpected exception ", (Throwable) e);
    }

    public DxDJysLV5r g() throws IOException, BoxException {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(h(), this.mRequestMethod);
        a(dxDJysLV5r);
        b(dxDJysLV5r);
        return dxDJysLV5r;
    }

    public URL h() throws MalformedURLException, UnsupportedEncodingException {
        String a2 = a((Map<String, String>) this.mQueryMap);
        if (TextUtils.isEmpty(a2)) {
            return new URL(this.mRequestUrlString);
        }
        Locale locale = Locale.ENGLISH;
        return new URL(C0810OooO0o.OooO0oo(this.mRequestUrlString, "?", a2));
    }

    public int hashCode() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mRequestMethod);
        sb.append(this.mRequestUrlString);
        a(sb, (HashMap<String, String>) this.mHeaderMap);
        a(sb, this.mQueryMap);
        return sb.toString().hashCode();
    }

    public void i() {
        this.mHeaderMap.clear();
        BoxAuthentication$BoxAuthenticationInfo f = this.mSession.f();
        String b2 = f == null ? null : f.b();
        if (!HISPj7KHQ7.BsUTWEAMAI(b2)) {
            LinkedHashMap<String, String> linkedHashMap = this.mHeaderMap;
            Locale locale = Locale.ENGLISH;
            linkedHashMap.put("Authorization", "Bearer " + b2);
        }
        this.mHeaderMap.put(Command.HTTP_HEADER_USER_AGENT, this.mSession.j());
        this.mHeaderMap.put("Accept-Encoding", "gzip");
        this.mHeaderMap.put("Accept-Charset", dc.N);
        this.mHeaderMap.put(dc.K, this.mContentType.toString());
        String str = this.mIfMatchEtag;
        if (str != null) {
            this.mHeaderMap.put("If-Match", str);
        }
        String str2 = this.mIfNoneMatchEtag;
        if (str2 != null) {
            this.mHeaderMap.put("If-None-Match", str2);
        }
        BoxSession boxSession = this.mSession;
        if (boxSession instanceof BoxSharedLinkSession) {
            BoxSharedLinkSession boxSharedLinkSession = (BoxSharedLinkSession) boxSession;
            if (!TextUtils.isEmpty(boxSharedLinkSession.w())) {
                Locale locale2 = Locale.ENGLISH;
                String OooO0o = C0810OooO0o.OooO0o("shared_link=", boxSharedLinkSession.w());
                if (!TextUtils.isEmpty(boxSharedLinkSession.x())) {
                    String x = boxSharedLinkSession.x();
                    OooO0o = OooO0o.concat("&shared_link_password=" + x);
                }
                this.mHeaderMap.put("BoxApi", OooO0o);
            }
        }
    }

    public String j() throws UnsupportedEncodingException {
        String str;
        String str2 = this.mStringBody;
        if (str2 != null) {
            return str2;
        }
        int i = oOOO0O0O.o0O000o0.HISPj7KHQ7.HISPj7KHQ7[this.mContentType.ordinal()];
        if (i == 1) {
            d dVar = new d();
            for (Map.Entry<String, Object> a2 : this.mBodyMap.entrySet()) {
                a(dVar, a2);
            }
            str = dVar.toString();
        } else if (i != 2) {
            if (i == 3) {
                C2371HISPj7KHQ7.OooOo00(this.mBodyMap.get("json_object"));
                throw null;
            }
            return this.mStringBody;
        } else {
            HashMap hashMap = new HashMap();
            for (Map.Entry next : this.mBodyMap.entrySet()) {
                hashMap.put(next.getKey(), (String) next.getValue());
            }
            str = a((Map<String, String>) hashMap);
        }
        this.mStringBody = str;
        return this.mStringBody;
    }

    public void k() {
        try {
            h().toString();
        } catch (UnsupportedEncodingException | MalformedURLException unused) {
        }
        Locale locale = Locale.ENGLISH;
        Objects.toString(this.mRequestMethod);
        C3585OooO0oO.HISPj7KHQ7();
        C3585OooO0oO.eyd3OXAZgV();
        int i = oOOO0O0O.o0O000o0.HISPj7KHQ7.HISPj7KHQ7[this.mContentType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                HashMap hashMap = new HashMap();
                for (Map.Entry next : this.mBodyMap.entrySet()) {
                    hashMap.put(next.getKey(), (String) next.getValue());
                }
                C3585OooO0oO.eyd3OXAZgV();
                return;
            } else if (i != 3) {
                return;
            }
        }
        if (!HISPj7KHQ7.cWbN6pumKk(this.mStringBody)) {
            C3585OooO0oO.HISPj7KHQ7();
        }
    }

    public Socket l() {
        WeakReference<eyd3OXAZgV> weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.c.get().HISPj7KHQ7();
    }

    public R a(ContentTypes contentTypes) {
        this.mContentType = contentTypes;
        return this;
    }

    public void b(BoxResponse<T> boxResponse) throws BoxException {
    }

    public R a(Wja3o2vx62 wja3o2vx62) {
        this.f3975b = wja3o2vx62;
        return this;
    }

    public void b(DxDJysLV5r dxDJysLV5r) throws IOException {
        if (!this.mBodyMap.isEmpty()) {
            dxDJysLV5r.HISPj7KHQ7(new ByteArrayInputStream(j().getBytes(C.UTF8_NAME)));
        }
    }

    public g a(Object obj) {
        return g.e(((BoxJsonObject) obj).j());
    }

    public String a(Map<String, String> map) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder();
        String str = "%s=%s";
        boolean z = true;
        for (Map.Entry next : map.entrySet()) {
            sb.append(String.format(Locale.ENGLISH, str, new Object[]{URLEncoder.encode((String) next.getKey(), C.UTF8_NAME), URLEncoder.encode((String) next.getValue(), C.UTF8_NAME)}));
            if (z) {
                str = C0810OooO0o.OooO0o(d9.i.c, str);
                z = false;
            }
        }
        return sb.toString();
    }

    public BsUTWEAMAI a(DxDJysLV5r dxDJysLV5r, HttpURLConnection httpURLConnection) throws IOException, BoxException {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(httpURLConnection);
        bsUTWEAMAI.Wja3o2vx62();
        return bsUTWEAMAI;
    }

    public void a(BoxResponse<T> boxResponse) throws BoxException {
    }

    public void a(d dVar, Map.Entry<String, Object> entry) {
        String str;
        g gVar;
        String str2;
        String str3;
        Object value = entry.getValue();
        if (value instanceof BoxJsonObject) {
            str = entry.getKey();
            gVar = a(value);
        } else {
            if (value instanceof Double) {
                str2 = entry.getKey();
                str3 = Double.toString(((Double) value).doubleValue());
            } else if ((value instanceof Enum) || (value instanceof Boolean)) {
                str2 = entry.getKey();
                str3 = value.toString();
            } else if (value instanceof a) {
                str = entry.getKey();
                gVar = (a) value;
            } else {
                dVar.a(entry.getKey(), (String) entry.getValue());
                return;
            }
            dVar.a(str2, str3);
            return;
        }
        dVar.a(str, gVar);
    }

    private void a(StringBuilder sb, HashMap<String, String> hashMap) {
        for (String next : hashMap.keySet()) {
            sb.append(next);
            sb.append(hashMap.get(next));
        }
    }

    public void a(DxDJysLV5r dxDJysLV5r) {
        i();
        for (Map.Entry next : this.mHeaderMap.entrySet()) {
            dxDJysLV5r.HISPj7KHQ7.addRequestProperty((String) next.getKey(), (String) next.getValue());
        }
    }

    public void a(BsUTWEAMAI bsUTWEAMAI) throws BoxException {
        k();
        Locale locale = Locale.ENGLISH;
        int i = bsUTWEAMAI.Wja3o2vx62;
        bsUTWEAMAI.DxDJysLV5r();
        C3585OooO0oO.HISPj7KHQ7();
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x001a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a(java.util.HashMap<java.lang.String, java.lang.String> r5, java.util.HashMap<java.lang.String, java.lang.String> r6) {
        /*
            r4 = this;
            int r0 = r5.size()
            int r1 = r6.size()
            r2 = 0
            if (r0 == r1) goto L_0x000c
            return r2
        L_0x000c:
            java.util.Set r0 = r5.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0038
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = r6.containsKey(r1)
            if (r3 != 0) goto L_0x0027
            return r2
        L_0x0027:
            java.lang.Object r3 = r5.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r6.get(r1)
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L_0x0014
            return r2
        L_0x0038:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.requests.BoxRequest.a(java.util.HashMap, java.util.HashMap):boolean");
    }
}
