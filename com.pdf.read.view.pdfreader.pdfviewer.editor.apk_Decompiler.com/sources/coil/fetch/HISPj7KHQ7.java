package coil.fetch;

import android.webkit.MimeTypeMap;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.util.Map;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oOO.C3078OooO0Oo;
import oOOO0O0O.o00oOOO0.C3092OooO00o;
import oOOO0O0O.o00oOOO0.C3093OyIbF7L6XB;
import oOOO0O0O.o00oOOO0.C3096Wja3o2vx62;
import oOOO0O0O.o00oOOOO.C3102OooO00o;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import okhttp3.CacheControl;
import okhttp3.MediaType;
import okhttp3.Request;

public final class HISPj7KHQ7 implements C3102OooO00o {
    private static final CacheControl CACHE_CONTROL_FORCE_NETWORK_NO_CACHE = new CacheControl.Builder().noCache().noStore().build();
    private static final CacheControl CACHE_CONTROL_NO_NETWORK_NO_CACHE = new CacheControl.Builder().noCache().onlyIfCached().build();
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String MIME_TYPE_TEXT_PLAIN = "text/plain";
    private final C8218SJowARcXwM callFactory;
    private final C8218SJowARcXwM diskCache;
    private final OooO0OO options;
    private final boolean respectCacheHeaders;
    private final String url;

    public HISPj7KHQ7(String str, OooO0OO oooO0OO, C8218SJowARcXwM sJowARcXwM, C8218SJowARcXwM sJowARcXwM2, boolean z) {
        this.url = str;
        this.options = oooO0OO;
        this.callFactory = sJowARcXwM;
        this.diskCache = sJowARcXwM2;
        this.respectCacheHeaders = z;
    }

    public static String DxDJysLV5r(String str, MediaType mediaType) {
        String eyd3OXAZgV;
        String mediaType2 = mediaType != null ? mediaType.toString() : null;
        if ((mediaType2 == null || C8337OooOOo0.o0ooOOo(mediaType2, MIME_TYPE_TEXT_PLAIN, false)) && (eyd3OXAZgV = C3167R7N8DF4OVS.eyd3OXAZgV(MimeTypeMap.getSingleton(), str)) != null) {
            return eyd3OXAZgV;
        }
        if (mediaType2 != null) {
            return OooOO0.o0000o0o(mediaType2, ';');
        }
        return null;
    }

    public final Request BsUTWEAMAI() {
        Request.Builder headers = new Request.Builder().url(this.url).headers(this.options.OyIbF7L6XB());
        for (Map.Entry entry : this.options.OooO0o0().HISPj7KHQ7().entrySet()) {
            Object key = entry.getKey();
            C8255OooO0o0.OooOO0O(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            headers.tag((Class) key, entry.getValue());
        }
        boolean readEnabled = this.options.SJowARcXwM().getReadEnabled();
        boolean readEnabled2 = this.options.OooO00o().getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            headers.cacheControl(CacheControl.FORCE_CACHE);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                headers.cacheControl(CACHE_CONTROL_NO_NETWORK_NO_CACHE);
            }
        } else if (this.options.SJowARcXwM().getWriteEnabled()) {
            headers.cacheControl(CacheControl.FORCE_NETWORK);
        } else {
            headers.cacheControl(CACHE_CONTROL_FORCE_NETWORK_NO_CACHE);
        }
        return headers.build();
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x021a A[Catch:{ Exception -> 0x0217 }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0147 A[SYNTHETIC, Splitter:B:62:0x0147] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01d6 A[Catch:{ Exception -> 0x0168 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0209 A[Catch:{ Exception -> 0x0168 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof coil.fetch.HttpUriFetcher$fetch$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            coil.fetch.HttpUriFetcher$fetch$1 r0 = (coil.fetch.HttpUriFetcher$fetch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            coil.fetch.HttpUriFetcher$fetch$1 r0 = new coil.fetch.HttpUriFetcher$fetch$1
            r0.<init>(r14, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            java.lang.String r3 = "response body == null"
            r4 = 0
            r5 = 0
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L_0x005e
            if (r2 == r8) goto L_0x0047
            if (r2 != r7) goto L_0x003f
            java.lang.Object r1 = r0.L$2
            okhttp3.Response r1 = (okhttp3.Response) r1
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.o00oOOO0.OyIbF7L6XB r2 = (oOOO0O0O.o00oOOO0.C3093OyIbF7L6XB) r2
            java.lang.Object r0 = r0.L$0
            coil.fetch.HISPj7KHQ7 r0 = (coil.fetch.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)     // Catch:{ Exception -> 0x003c }
            goto L_0x01cb
        L_0x003c:
            r15 = move-exception
            goto L_0x0213
        L_0x003f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0047:
            java.lang.Object r2 = r0.L$2
            oOOO0O0O.o00oOooO.Wja3o2vx62 r2 = (oOOO0O0O.o00oOooO.C3209Wja3o2vx62) r2
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.o00oOOO0.OyIbF7L6XB r8 = (oOOO0O0O.o00oOOO0.C3093OyIbF7L6XB) r8
            java.lang.Object r9 = r0.L$0
            coil.fetch.HISPj7KHQ7 r9 = (coil.fetch.HISPj7KHQ7) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)     // Catch:{ Exception -> 0x005b }
            r13 = r8
            r8 = r2
            r2 = r13
            goto L_0x013c
        L_0x005b:
            r15 = move-exception
            goto L_0x0224
        L_0x005e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            oOOO0O0O.o00oOo0O.OooO0OO r15 = r14.options
            coil.request.CachePolicy r15 = r15.SJowARcXwM()
            boolean r15 = r15.getReadEnabled()
            if (r15 == 0) goto L_0x0088
            oOOO0O0O.oO0oO00o.SJowARcXwM r15 = r14.diskCache
            java.lang.Object r15 = r15.getValue()
            oOOO0O0O.o00oOOO0.Wja3o2vx62 r15 = (oOOO0O0O.o00oOOO0.C3096Wja3o2vx62) r15
            if (r15 == 0) goto L_0x0088
            oOOO0O0O.o00oOo0O.OooO0OO r2 = r14.options
            java.lang.String r2 = r2.cWbN6pumKk()
            if (r2 != 0) goto L_0x0081
            java.lang.String r2 = r14.url
        L_0x0081:
            oOOO0O0O.o00oOOO0.OooO00o r15 = (oOOO0O0O.o00oOOO0.C3092OooO00o) r15
            oOOO0O0O.o00oOOO0.OyIbF7L6XB r15 = r15.Wja3o2vx62(r2)
            goto L_0x0089
        L_0x0088:
            r15 = r4
        L_0x0089:
            if (r15 == 0) goto L_0x0114
            oOOO0O0O.oO0oooOO.OooO r2 = r14.eyd3OXAZgV()     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.oO0oooOO.OooOo r9 = r15.DxDJysLV5r()     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.oO0oooOO.OooO0oo r2 = r2.OooO00o(r9)     // Catch:{ Exception -> 0x00b8 }
            java.lang.Long r2 = r2.eyd3OXAZgV()     // Catch:{ Exception -> 0x00b8 }
            if (r2 != 0) goto L_0x009e
            goto L_0x00bd
        L_0x009e:
            long r9 = r2.longValue()     // Catch:{ Exception -> 0x00b8 }
            int r2 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x00bd
            oOOO0O0O.o00oOOOO.OooO0o0 r0 = new oOOO0O0O.o00oOOOO.OooO0o0     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.o00oOO.OooO0Oo r1 = r14.cWbN6pumKk(r15)     // Catch:{ Exception -> 0x00b8 }
            java.lang.String r2 = r14.url     // Catch:{ Exception -> 0x00b8 }
            java.lang.String r2 = DxDJysLV5r(r2, r4)     // Catch:{ Exception -> 0x00b8 }
            coil.decode.DataSource r3 = coil.decode.DataSource.DISK     // Catch:{ Exception -> 0x00b8 }
            r0.<init>(r1, r2, r3)     // Catch:{ Exception -> 0x00b8 }
            return r0
        L_0x00b8:
            r0 = move-exception
            r8 = r15
            r15 = r0
            goto L_0x0224
        L_0x00bd:
            boolean r2 = r14.respectCacheHeaders     // Catch:{ Exception -> 0x00b8 }
            if (r2 == 0) goto L_0x00f8
            oOOO0O0O.o00oOooO.HISPj7KHQ7 r2 = new oOOO0O0O.o00oOooO.HISPj7KHQ7     // Catch:{ Exception -> 0x00b8 }
            okhttp3.Request r9 = r14.BsUTWEAMAI()     // Catch:{ Exception -> 0x00b8 }
            coil.network.HISPj7KHQ7 r10 = r14.R7N8DF4OVS(r15)     // Catch:{ Exception -> 0x00b8 }
            r2.<init>(r9, r10)     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.o00oOooO.Wja3o2vx62 r2 = r2.HISPj7KHQ7()     // Catch:{ Exception -> 0x00b8 }
            okhttp3.Request r9 = r2.Wja3o2vx62()     // Catch:{ Exception -> 0x00b8 }
            if (r9 != 0) goto L_0x0121
            coil.network.HISPj7KHQ7 r9 = r2.HISPj7KHQ7()     // Catch:{ Exception -> 0x00b8 }
            if (r9 == 0) goto L_0x0121
            oOOO0O0O.o00oOOOO.OooO0o0 r0 = new oOOO0O0O.o00oOOOO.OooO0o0     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.o00oOO.OooO0Oo r1 = r14.cWbN6pumKk(r15)     // Catch:{ Exception -> 0x00b8 }
            java.lang.String r3 = r14.url     // Catch:{ Exception -> 0x00b8 }
            coil.network.HISPj7KHQ7 r2 = r2.HISPj7KHQ7()     // Catch:{ Exception -> 0x00b8 }
            okhttp3.MediaType r2 = r2.Wja3o2vx62()     // Catch:{ Exception -> 0x00b8 }
            java.lang.String r2 = DxDJysLV5r(r3, r2)     // Catch:{ Exception -> 0x00b8 }
            coil.decode.DataSource r3 = coil.decode.DataSource.DISK     // Catch:{ Exception -> 0x00b8 }
            r0.<init>(r1, r2, r3)     // Catch:{ Exception -> 0x00b8 }
            return r0
        L_0x00f8:
            oOOO0O0O.o00oOOOO.OooO0o0 r0 = new oOOO0O0O.o00oOOOO.OooO0o0     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.o00oOO.OooO0Oo r1 = r14.cWbN6pumKk(r15)     // Catch:{ Exception -> 0x00b8 }
            java.lang.String r2 = r14.url     // Catch:{ Exception -> 0x00b8 }
            coil.network.HISPj7KHQ7 r3 = r14.R7N8DF4OVS(r15)     // Catch:{ Exception -> 0x00b8 }
            if (r3 == 0) goto L_0x010a
            okhttp3.MediaType r4 = r3.Wja3o2vx62()     // Catch:{ Exception -> 0x00b8 }
        L_0x010a:
            java.lang.String r2 = DxDJysLV5r(r2, r4)     // Catch:{ Exception -> 0x00b8 }
            coil.decode.DataSource r3 = coil.decode.DataSource.DISK     // Catch:{ Exception -> 0x00b8 }
            r0.<init>(r1, r2, r3)     // Catch:{ Exception -> 0x00b8 }
            return r0
        L_0x0114:
            oOOO0O0O.o00oOooO.HISPj7KHQ7 r2 = new oOOO0O0O.o00oOooO.HISPj7KHQ7     // Catch:{ Exception -> 0x00b8 }
            okhttp3.Request r9 = r14.BsUTWEAMAI()     // Catch:{ Exception -> 0x00b8 }
            r2.<init>(r9, r4)     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.o00oOooO.Wja3o2vx62 r2 = r2.HISPj7KHQ7()     // Catch:{ Exception -> 0x00b8 }
        L_0x0121:
            okhttp3.Request r9 = r2.Wja3o2vx62()     // Catch:{ Exception -> 0x00b8 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)     // Catch:{ Exception -> 0x00b8 }
            r0.L$0 = r14     // Catch:{ Exception -> 0x00b8 }
            r0.L$1 = r15     // Catch:{ Exception -> 0x00b8 }
            r0.L$2 = r2     // Catch:{ Exception -> 0x00b8 }
            r0.label = r8     // Catch:{ Exception -> 0x00b8 }
            java.lang.Object r8 = r14.Wja3o2vx62(r9, r0)     // Catch:{ Exception -> 0x00b8 }
            if (r8 != r1) goto L_0x0137
            return r1
        L_0x0137:
            r9 = r14
            r13 = r2
            r2 = r15
            r15 = r8
            r8 = r13
        L_0x013c:
            okhttp3.Response r15 = (okhttp3.Response) r15     // Catch:{ Exception -> 0x0217 }
            r9.getClass()     // Catch:{ Exception -> 0x0217 }
            okhttp3.ResponseBody r10 = r15.body()     // Catch:{ Exception -> 0x0217 }
            if (r10 == 0) goto L_0x021a
            okhttp3.Request r11 = r8.Wja3o2vx62()     // Catch:{ Exception -> 0x0168 }
            coil.network.HISPj7KHQ7 r8 = r8.HISPj7KHQ7()     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.o00oOOO0.OyIbF7L6XB r2 = r9.SJowARcXwM(r2, r11, r15, r8)     // Catch:{ Exception -> 0x0168 }
            if (r2 == 0) goto L_0x0177
            oOOO0O0O.o00oOOOO.OooO0o0 r0 = new oOOO0O0O.o00oOOOO.OooO0o0     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.o00oOO.OooO0Oo r1 = r9.cWbN6pumKk(r2)     // Catch:{ Exception -> 0x0168 }
            java.lang.String r3 = r9.url     // Catch:{ Exception -> 0x0168 }
            coil.network.HISPj7KHQ7 r5 = r9.R7N8DF4OVS(r2)     // Catch:{ Exception -> 0x0168 }
            if (r5 == 0) goto L_0x016d
            okhttp3.MediaType r4 = r5.Wja3o2vx62()     // Catch:{ Exception -> 0x0168 }
            goto L_0x016d
        L_0x0168:
            r0 = move-exception
            r1 = r15
            r15 = r0
            goto L_0x0213
        L_0x016d:
            java.lang.String r3 = DxDJysLV5r(r3, r4)     // Catch:{ Exception -> 0x0168 }
            coil.decode.DataSource r4 = coil.decode.DataSource.NETWORK     // Catch:{ Exception -> 0x0168 }
            r0.<init>(r1, r3, r4)     // Catch:{ Exception -> 0x0168 }
            return r0
        L_0x0177:
            long r11 = r10.contentLength()     // Catch:{ Exception -> 0x0168 }
            int r5 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x01b2
            oOOO0O0O.o00oOOOO.OooO0o0 r0 = new oOOO0O0O.o00oOOOO.OooO0o0     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r10.source()     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.o00oOo0O.OooO0OO r3 = r9.options     // Catch:{ Exception -> 0x0168 }
            android.content.Context r3 = r3.R7N8DF4OVS()     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.o00oOO.OooO0oo r5 = new oOOO0O0O.o00oOO.OooO0oo     // Catch:{ Exception -> 0x0168 }
            int r6 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7     // Catch:{ Exception -> 0x0168 }
            java.io.File r3 = r3.getCacheDir()     // Catch:{ Exception -> 0x0168 }
            r3.mkdirs()     // Catch:{ Exception -> 0x0168 }
            r5.<init>(r1, r3, r4)     // Catch:{ Exception -> 0x0168 }
            java.lang.String r1 = r9.url     // Catch:{ Exception -> 0x0168 }
            okhttp3.MediaType r3 = r10.contentType()     // Catch:{ Exception -> 0x0168 }
            java.lang.String r1 = DxDJysLV5r(r1, r3)     // Catch:{ Exception -> 0x0168 }
            okhttp3.Response r3 = r15.networkResponse()     // Catch:{ Exception -> 0x0168 }
            if (r3 == 0) goto L_0x01ac
            coil.decode.DataSource r3 = coil.decode.DataSource.NETWORK     // Catch:{ Exception -> 0x0168 }
            goto L_0x01ae
        L_0x01ac:
            coil.decode.DataSource r3 = coil.decode.DataSource.DISK     // Catch:{ Exception -> 0x0168 }
        L_0x01ae:
            r0.<init>(r5, r1, r3)     // Catch:{ Exception -> 0x0168 }
            return r0
        L_0x01b2:
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r15)     // Catch:{ Exception -> 0x0168 }
            okhttp3.Request r5 = r9.BsUTWEAMAI()     // Catch:{ Exception -> 0x0168 }
            r0.L$0 = r9     // Catch:{ Exception -> 0x0168 }
            r0.L$1 = r2     // Catch:{ Exception -> 0x0168 }
            r0.L$2 = r15     // Catch:{ Exception -> 0x0168 }
            r0.label = r7     // Catch:{ Exception -> 0x0168 }
            java.lang.Object r0 = r9.Wja3o2vx62(r5, r0)     // Catch:{ Exception -> 0x0168 }
            if (r0 != r1) goto L_0x01c8
            return r1
        L_0x01c8:
            r1 = r15
            r15 = r0
            r0 = r9
        L_0x01cb:
            okhttp3.Response r15 = (okhttp3.Response) r15     // Catch:{ Exception -> 0x003c }
            r0.getClass()     // Catch:{ Exception -> 0x0168 }
            okhttp3.ResponseBody r1 = r15.body()     // Catch:{ Exception -> 0x0168 }
            if (r1 == 0) goto L_0x0209
            oOOO0O0O.o00oOOOO.OooO0o0 r3 = new oOOO0O0O.o00oOOOO.OooO0o0     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.oO0oooOO.OooO0O0 r5 = r1.source()     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.o00oOo0O.OooO0OO r6 = r0.options     // Catch:{ Exception -> 0x0168 }
            android.content.Context r6 = r6.R7N8DF4OVS()     // Catch:{ Exception -> 0x0168 }
            oOOO0O0O.o00oOO.OooO0oo r7 = new oOOO0O0O.o00oOO.OooO0oo     // Catch:{ Exception -> 0x0168 }
            int r8 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7     // Catch:{ Exception -> 0x0168 }
            java.io.File r6 = r6.getCacheDir()     // Catch:{ Exception -> 0x0168 }
            r6.mkdirs()     // Catch:{ Exception -> 0x0168 }
            r7.<init>(r5, r6, r4)     // Catch:{ Exception -> 0x0168 }
            java.lang.String r0 = r0.url     // Catch:{ Exception -> 0x0168 }
            okhttp3.MediaType r1 = r1.contentType()     // Catch:{ Exception -> 0x0168 }
            java.lang.String r0 = DxDJysLV5r(r0, r1)     // Catch:{ Exception -> 0x0168 }
            okhttp3.Response r1 = r15.networkResponse()     // Catch:{ Exception -> 0x0168 }
            if (r1 == 0) goto L_0x0203
            coil.decode.DataSource r1 = coil.decode.DataSource.NETWORK     // Catch:{ Exception -> 0x0168 }
            goto L_0x0205
        L_0x0203:
            coil.decode.DataSource r1 = coil.decode.DataSource.DISK     // Catch:{ Exception -> 0x0168 }
        L_0x0205:
            r3.<init>(r7, r0, r1)     // Catch:{ Exception -> 0x0168 }
            return r3
        L_0x0209:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ Exception -> 0x0168 }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x0168 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0168 }
            throw r0     // Catch:{ Exception -> 0x0168 }
        L_0x0213:
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r1)     // Catch:{ Exception -> 0x0217 }
            throw r15     // Catch:{ Exception -> 0x0217 }
        L_0x0217:
            r15 = move-exception
            r8 = r2
            goto L_0x0224
        L_0x021a:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException     // Catch:{ Exception -> 0x0217 }
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x0217 }
            r15.<init>(r0)     // Catch:{ Exception -> 0x0217 }
            throw r15     // Catch:{ Exception -> 0x0217 }
        L_0x0224:
            if (r8 == 0) goto L_0x0229
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r8)
        L_0x0229:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HISPj7KHQ7.HISPj7KHQ7(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final coil.network.HISPj7KHQ7 R7N8DF4OVS(C3093OyIbF7L6XB oyIbF7L6XB) {
        coil.network.HISPj7KHQ7 hISPj7KHQ7;
        try {
            C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(eyd3OXAZgV().OooO0o(oyIbF7L6XB.DxDJysLV5r()));
            try {
                hISPj7KHQ7 = new coil.network.HISPj7KHQ7(OooO0Oo);
                th = null;
            } catch (Throwable th) {
                th = th;
                hISPj7KHQ7 = null;
            }
            try {
                OooO0Oo.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    C6887OooO0oo.OooO0O0(th, th2);
                }
            }
            if (th == null) {
                C8255OooO0o0.OooOO0(hISPj7KHQ7);
                return hISPj7KHQ7;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:41|42|78|79|80|81|82|83) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:82:0x0130 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00oOOO0.C3093OyIbF7L6XB SJowARcXwM(oOOO0O0O.o00oOOO0.C3093OyIbF7L6XB r6, okhttp3.Request r7, okhttp3.Response r8, coil.network.HISPj7KHQ7 r9) {
        /*
            r5 = this;
            oOOO0O0O.o00oOo0O.OooO0OO r0 = r5.options
            coil.request.CachePolicy r0 = r0.SJowARcXwM()
            boolean r0 = r0.getWriteEnabled()
            r1 = 0
            if (r0 == 0) goto L_0x0135
            boolean r0 = r5.respectCacheHeaders
            if (r0 == 0) goto L_0x0037
            okhttp3.CacheControl r7 = r7.cacheControl()
            boolean r7 = r7.noStore()
            if (r7 != 0) goto L_0x0135
            okhttp3.CacheControl r7 = r8.cacheControl()
            boolean r7 = r7.noStore()
            if (r7 != 0) goto L_0x0135
            okhttp3.Headers r7 = r8.headers()
            java.lang.String r0 = "Vary"
            java.lang.String r7 = r7.get(r0)
            java.lang.String r0 = "*"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r0)
            if (r7 != 0) goto L_0x0135
        L_0x0037:
            if (r6 == 0) goto L_0x003e
            oOOO0O0O.o00oOOO0.SJowARcXwM r6 = r6.Wja3o2vx62()
            goto L_0x005a
        L_0x003e:
            oOOO0O0O.oO0oO00o.SJowARcXwM r6 = r5.diskCache
            java.lang.Object r6 = r6.getValue()
            oOOO0O0O.o00oOOO0.Wja3o2vx62 r6 = (oOOO0O0O.o00oOOO0.C3096Wja3o2vx62) r6
            if (r6 == 0) goto L_0x0059
            oOOO0O0O.o00oOo0O.OooO0OO r7 = r5.options
            java.lang.String r7 = r7.cWbN6pumKk()
            if (r7 != 0) goto L_0x0052
            java.lang.String r7 = r5.url
        L_0x0052:
            oOOO0O0O.o00oOOO0.OooO00o r6 = (oOOO0O0O.o00oOOO0.C3092OooO00o) r6
            oOOO0O0O.o00oOOO0.SJowARcXwM r6 = r6.HISPj7KHQ7(r7)
            goto L_0x005a
        L_0x0059:
            r6 = r1
        L_0x005a:
            if (r6 != 0) goto L_0x005d
            return r1
        L_0x005d:
            int r7 = r8.code()     // Catch:{ Exception -> 0x00b4 }
            r0 = 304(0x130, float:4.26E-43)
            if (r7 != r0) goto L_0x00b8
            if (r9 == 0) goto L_0x00b8
            okhttp3.Response$Builder r7 = r8.newBuilder()     // Catch:{ Exception -> 0x00b4 }
            okhttp3.Headers r9 = r9.DxDJysLV5r()     // Catch:{ Exception -> 0x00b4 }
            okhttp3.Headers r0 = r8.headers()     // Catch:{ Exception -> 0x00b4 }
            okhttp3.Headers r9 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooO0o0(r9, r0)     // Catch:{ Exception -> 0x00b4 }
            okhttp3.Response$Builder r7 = r7.headers(r9)     // Catch:{ Exception -> 0x00b4 }
            okhttp3.Response r7 = r7.build()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooO r9 = r5.eyd3OXAZgV()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOo r0 = r6.DxDJysLV5r()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOooO r9 = r9.OooO0o0(r0)     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOoO r9 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r9)     // Catch:{ Exception -> 0x00b4 }
            coil.network.HISPj7KHQ7 r0 = new coil.network.HISPj7KHQ7     // Catch:{ all -> 0x009a }
            r0.<init>((okhttp3.Response) r7)     // Catch:{ all -> 0x009a }
            r0.cWbN6pumKk(r9)     // Catch:{ all -> 0x009a }
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x009a }
            goto L_0x009e
        L_0x009a:
            r7 = move-exception
            r4 = r1
            r1 = r7
            r7 = r4
        L_0x009e:
            r9.close()     // Catch:{ all -> 0x00a2 }
            goto L_0x00aa
        L_0x00a2:
            r9 = move-exception
            if (r1 != 0) goto L_0x00a7
            r1 = r9
            goto L_0x00aa
        L_0x00a7:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r1, r9)     // Catch:{ Exception -> 0x00b4 }
        L_0x00aa:
            if (r1 != 0) goto L_0x00b7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ Exception -> 0x00b4 }
            goto L_0x0121
        L_0x00b1:
            r6 = move-exception
            goto L_0x0131
        L_0x00b4:
            r7 = move-exception
            goto L_0x012b
        L_0x00b7:
            throw r1     // Catch:{ Exception -> 0x00b4 }
        L_0x00b8:
            oOOO0O0O.oO0oooOO.OooO r7 = r5.eyd3OXAZgV()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOo r9 = r6.DxDJysLV5r()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOooO r7 = r7.OooO0o0(r9)     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOoO r7 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r7)     // Catch:{ Exception -> 0x00b4 }
            coil.network.HISPj7KHQ7 r9 = new coil.network.HISPj7KHQ7     // Catch:{ all -> 0x00d5 }
            r9.<init>((okhttp3.Response) r8)     // Catch:{ all -> 0x00d5 }
            r9.cWbN6pumKk(r7)     // Catch:{ all -> 0x00d5 }
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00d5 }
            r0 = r9
            r9 = r1
            goto L_0x00d7
        L_0x00d5:
            r9 = move-exception
            r0 = r1
        L_0x00d7:
            r7.close()     // Catch:{ all -> 0x00db }
            goto L_0x00e3
        L_0x00db:
            r7 = move-exception
            if (r9 != 0) goto L_0x00e0
            r9 = r7
            goto L_0x00e3
        L_0x00e0:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r9, r7)     // Catch:{ Exception -> 0x00b4 }
        L_0x00e3:
            if (r9 != 0) goto L_0x012a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooO r7 = r5.eyd3OXAZgV()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOo r9 = r6.eyd3OXAZgV()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOooO r7 = r7.OooO0o0(r9)     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.oO0oooOO.OooOoO r7 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r7)     // Catch:{ Exception -> 0x00b4 }
            okhttp3.ResponseBody r9 = r8.body()     // Catch:{ all -> 0x010c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)     // Catch:{ all -> 0x010c }
            oOOO0O0O.oO0oooOO.OooO0O0 r9 = r9.source()     // Catch:{ all -> 0x010c }
            long r2 = r9.OooO0o(r7)     // Catch:{ all -> 0x010c }
            java.lang.Long r9 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x010c }
            goto L_0x0110
        L_0x010c:
            r9 = move-exception
            r4 = r1
            r1 = r9
            r9 = r4
        L_0x0110:
            r7.close()     // Catch:{ all -> 0x0114 }
            goto L_0x011c
        L_0x0114:
            r7 = move-exception
            if (r1 != 0) goto L_0x0119
            r1 = r7
            goto L_0x011c
        L_0x0119:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r1, r7)     // Catch:{ Exception -> 0x00b4 }
        L_0x011c:
            if (r1 != 0) goto L_0x0129
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)     // Catch:{ Exception -> 0x00b4 }
        L_0x0121:
            oOOO0O0O.o00oOOO0.OyIbF7L6XB r6 = r6.Wja3o2vx62()     // Catch:{ Exception -> 0x00b4 }
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r8)
            return r6
        L_0x0129:
            throw r1     // Catch:{ Exception -> 0x00b4 }
        L_0x012a:
            throw r9     // Catch:{ Exception -> 0x00b4 }
        L_0x012b:
            int r9 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7     // Catch:{ all -> 0x00b1 }
            r6.HISPj7KHQ7()     // Catch:{ Exception -> 0x0130 }
        L_0x0130:
            throw r7     // Catch:{ all -> 0x00b1 }
        L_0x0131:
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r8)
            throw r6
        L_0x0135:
            if (r6 == 0) goto L_0x013a
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r6)
        L_0x013a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HISPj7KHQ7.SJowARcXwM(oOOO0O0O.o00oOOO0.OyIbF7L6XB, okhttp3.Request, okhttp3.Response, coil.network.HISPj7KHQ7):oOOO0O0O.o00oOOO0.OyIbF7L6XB");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b1 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(okhttp3.Request r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof coil.fetch.HttpUriFetcher$executeNetworkRequest$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            coil.fetch.HttpUriFetcher$executeNetworkRequest$1 r0 = (coil.fetch.HttpUriFetcher$executeNetworkRequest$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            coil.fetch.HttpUriFetcher$executeNetworkRequest$1 r0 = new coil.fetch.HttpUriFetcher$executeNetworkRequest$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0091
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            int r6 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7
            android.os.Looper r6 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r2)
            if (r6 == 0) goto L_0x0065
            oOOO0O0O.o00oOo0O.OooO0OO r6 = r4.options
            coil.request.CachePolicy r6 = r6.OooO00o()
            boolean r6 = r6.getReadEnabled()
            if (r6 != 0) goto L_0x005f
            oOOO0O0O.oO0oO00o.SJowARcXwM r6 = r4.callFactory
            java.lang.Object r6 = r6.getValue()
            okhttp3.Call$Factory r6 = (okhttp3.Call.Factory) r6
            okhttp3.Call r5 = r6.newCall(r5)
            okhttp3.Response r5 = r5.execute()
            goto L_0x0094
        L_0x005f:
            android.os.NetworkOnMainThreadException r5 = new android.os.NetworkOnMainThreadException
            r5.<init>()
            throw r5
        L_0x0065:
            oOOO0O0O.oO0oO00o.SJowARcXwM r6 = r4.callFactory
            java.lang.Object r6 = r6.getValue()
            okhttp3.Call$Factory r6 = (okhttp3.Call.Factory) r6
            okhttp3.Call r5 = r6.newCall(r5)
            r0.label = r3
            oOOO0O0O.oO0oOoO0.OooO0O0 r6 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r6.<init>(r3, r0)
            r6.OooOO0()
            oOOO0O0O.o00oOoOO.cWbN6pumKk r0 = new oOOO0O0O.o00oOoOO.cWbN6pumKk
            r0.<init>(r5, r6)
            r5.enqueue(r0)
            r6.cWbN6pumKk(r0)
            java.lang.Object r6 = r6.OooO()
            if (r6 != r1) goto L_0x0091
            return r1
        L_0x0091:
            r5 = r6
            okhttp3.Response r5 = (okhttp3.Response) r5
        L_0x0094:
            boolean r6 = r5.isSuccessful()
            if (r6 != 0) goto L_0x00b1
            int r6 = r5.code()
            r0 = 304(0x130, float:4.26E-43)
            if (r6 == r0) goto L_0x00b1
            okhttp3.ResponseBody r6 = r5.body()
            if (r6 == 0) goto L_0x00ab
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r6)
        L_0x00ab:
            coil.network.HttpException r6 = new coil.network.HttpException
            r6.<init>(r5)
            throw r6
        L_0x00b1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HISPj7KHQ7.Wja3o2vx62(okhttp3.Request, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C3078OooO0Oo cWbN6pumKk(C3093OyIbF7L6XB oyIbF7L6XB) {
        C8787OooOo eyd3OXAZgV = oyIbF7L6XB.eyd3OXAZgV();
        C8768OooO eyd3OXAZgV2 = eyd3OXAZgV();
        String cWbN6pumKk = this.options.cWbN6pumKk();
        if (cWbN6pumKk == null) {
            cWbN6pumKk = this.url;
        }
        return new C3078OooO0Oo(eyd3OXAZgV, eyd3OXAZgV2, cWbN6pumKk, oyIbF7L6XB);
    }

    public final C8768OooO eyd3OXAZgV() {
        Object value = this.diskCache.getValue();
        C8255OooO0o0.OooOO0(value);
        return ((C3092OooO00o) ((C3096Wja3o2vx62) value)).eyd3OXAZgV();
    }
}
