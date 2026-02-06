package com.vungle.ads.internal.downloader;

import com.vungle.ads.NoSpaceError;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO00o.C7400DxDJysLV5r;
import oOOO0O0O.oO00o.C7402OooO00o;
import oOOO0O0O.oO00o.C7404OooO0OO;
import oOOO0O0O.oO00o.C7405OooO0Oo;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00o.C7407OyIbF7L6XB;
import oOOO0O0O.oO00o.C7412eyd3OXAZgV;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8782OooOOOO;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AssetDownloader implements C7406OooO0o0 {
    @NotNull
    private static final String CONTENT_ENCODING = "Content-Encoding";
    @NotNull
    private static final String CONTENT_TYPE = "Content-Type";
    @NotNull
    public static final C7402OooO00o Companion = new C7402OooO00o((C8263OyIbF7L6XB) null);
    private static final int DOWNLOAD_CHUNK_SIZE = 2048;
    @NotNull
    private static final String GZIP = "gzip";
    private static final int MINIMUM_SPACE_REQUIRED_MB = 20971520;
    @NotNull
    private static final String TAG = "AssetDownloader";
    @NotNull
    private final VungleThreadPoolExecutor downloadExecutor;
    @NotNull
    private final C8218SJowARcXwM okHttpClient$delegate = HISPj7KHQ7.Wja3o2vx62(new AssetDownloader$okHttpClient$2(this));
    /* access modifiers changed from: private */
    @NotNull
    public final OooOO0O pathProvider;
    @NotNull
    private final List<C7405OooO0Oo> transitioning = new ArrayList();

    public AssetDownloader(@NotNull VungleThreadPoolExecutor vungleThreadPoolExecutor, @NotNull OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "downloadExecutor");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        this.downloadExecutor = vungleThreadPoolExecutor;
        this.pathProvider = oooOO0O;
    }

    private final boolean checkSpaceAvailable(C7405OooO0Oo oooO0Oo) {
        OooOO0O oooOO0O = this.pathProvider;
        String absolutePath = oooOO0O.getVungleDir().getAbsolutePath();
        C8255OooO0o0.OooOO0o(absolutePath, "pathProvider.getVungleDir().absolutePath");
        long availableBytes = oooOO0O.getAvailableBytes(absolutePath);
        if (availableBytes >= 20971520) {
            return true;
        }
        new NoSpaceError(OooOOO0.BsUTWEAMAI(availableBytes, "Insufficient space ")).setLogEntry$vungle_ads_release(oooO0Oo.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
        return false;
    }

    private final ResponseBody decodeGzipIfNeeded(Response response) {
        ResponseBody body = response.body();
        if (!GZIP.equalsIgnoreCase(Response.header$default(response, CONTENT_ENCODING, (String) null, 2, (Object) null)) || body == null) {
            return body;
        }
        return new RealResponseBody(Response.header$default(response, "Content-Type", (String) null, 2, (Object) null), -1, SJowARcXwM.OooO0Oo(new C8782OooOOOO(body.source())));
    }

    private final void deliverError(C7405OooO0Oo oooO0Oo, C7407OyIbF7L6XB oyIbF7L6XB, C7400DxDJysLV5r dxDJysLV5r) {
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.onError(dxDJysLV5r, oooO0Oo);
        }
    }

    private final void deliverSuccess(File file, C7405OooO0Oo oooO0Oo, C7407OyIbF7L6XB oyIbF7L6XB) {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d(TAG, "On success " + oooO0Oo);
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.onSuccess(file, oooO0Oo);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: download$lambda-0  reason: not valid java name */
    public static final void m4359download$lambda0(C7405OooO0Oo oooO0Oo, AssetDownloader assetDownloader, C7407OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(assetDownloader, "this$0");
        assetDownloader.deliverError(oooO0Oo, oyIbF7L6XB, new C7400DxDJysLV5r(-1, new OutOfMemory("Failed to execute download request: " + oooO0Oo.getAsset().getServerPath()), C7412eyd3OXAZgV.Companion.getINTERNAL_ERROR()));
    }

    private final OkHttpClient getOkHttpClient() {
        return (OkHttpClient) this.okHttpClient$delegate.getValue();
    }

    private final boolean isValidUrl(String str) {
        return (str == null || str.length() == 0 || HttpUrl.Companion.parse(str) == null) ? false : true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v30, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v37, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v38, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v39, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v40, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v42, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v34, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v43, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v44, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v37, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v45, resolved type: oOOO0O0O.oO0oooOO.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v12, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v45, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v46, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v13, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v49, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v14, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v50, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v17, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v19, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v21, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v22, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v23, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v24, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v25, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v53, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v55, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v56, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v57, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v59, resolved type: oOOO0O0O.oO0oooOO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v26, resolved type: okhttp3.Response} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v27, resolved type: okhttp3.Response} */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: type inference failed for: r1v16 */
    /* JADX WARNING: type inference failed for: r4v60 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:133:?, code lost:
        r1.flush();
        r0 = r6.getStatus();
        r2 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x02d0, code lost:
        if (r0 != r2.getIN_PROGRESS()) goto L_0x02d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:?, code lost:
        r6.setStatus(r2.getDONE());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x02dd, code lost:
        if (r14.body() == null) goto L_0x02e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x02df, code lost:
        r0 = r14.body();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02e3, code lost:
        if (r0 == null) goto L_0x02e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x02e5, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02e8, code lost:
        r12.cancel();
        r0 = oOOO0O0O.oO0OO00O.OooO00o.INSTANCE;
        r0.closeQuietly(r1);
        r0.closeQuietly(r4);
        r0 = oOOO0O0O.oO0OO00O.OooO.Companion;
        r0.d(TAG, "download status: " + r6.getStatus());
        r1 = r6.getStatus();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0310, code lost:
        if (r1 != r2.getERROR()) goto L_0x0319;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0312, code lost:
        r3 = r26;
        r10 = r27;
        r11 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x031d, code lost:
        if (r1 != r2.getSTARTED()) goto L_0x0326;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0320, code lost:
        r3.deliverError(r10, r11, r13);
        r2 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0326, code lost:
        r3 = r26;
        r10 = r27;
        r11 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0330, code lost:
        if (r1 != r2.getCANCELLED()) goto L_0x0344;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0332, code lost:
        r2 = r22;
        r0.d(TAG, r2 + r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0344, code lost:
        r2 = r22;
        r3.deliverSuccess(r9, r10, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0349, code lost:
        r25 = r9;
        r9 = r3;
        r3 = r13;
        r13 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x03c8, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x03c9, code lost:
        r10 = r2;
        r11 = r3;
        r2 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x03cd, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x03ce, code lost:
        r10 = r2;
        r11 = r3;
        r2 = r4;
        r21 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x041f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0424, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0425, code lost:
        r4 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x042e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x042f, code lost:
        r10 = r2;
        r11 = r3;
        r2 = r4;
        r3 = r1;
        r19 = r13;
        r1 = null;
        r4 = null;
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01af, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01b0, code lost:
        r22 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01b7, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01b8, code lost:
        r22 = r4;
        r21 = r15;
        r10 = r2;
        r11 = r3;
        r19 = r13;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x03c8 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:42:0x016d] */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x041f A[ExcHandler: all (th java.lang.Throwable), Splitter:B:194:0x03dd] */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0475 A[SYNTHETIC, Splitter:B:226:0x0475] */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x04b3 A[Catch:{ all -> 0x04aa, all -> 0x04a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x04eb  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0500  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x052a  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x053c  */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x0576  */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x057d  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x058e  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x05c2  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x05dc  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01af A[ExcHandler: all (th java.lang.Throwable), Splitter:B:50:0x017d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void launchRequest(oOOO0O0O.oO00o.C7405OooO0Oo r27, oOOO0O0O.oO00o.C7407OyIbF7L6XB r28) {
        /*
            r26 = this;
            r1 = r26
            r2 = r27
            r3 = r28
            java.lang.String r4 = "On cancel "
            java.lang.String r5 = "download status: "
            oOOO0O0O.oO0OO00O.OooO0oo r0 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "launch request in thread: "
            r6.<init>(r7)
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            long r7 = r7.getId()
            r6.append(r7)
            java.lang.String r7 = " request: "
            r6.append(r7)
            oOOO0O0O.oO00oO0.HISPj7KHQ7 r7 = r27.getAsset()
            java.lang.String r7 = r7.getServerPath()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "AssetDownloader"
            r0.d(r7, r6)
            boolean r6 = r27.isCancelled()
            if (r6 == 0) goto L_0x006a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Request "
            r3.<init>(r4)
            oOOO0O0O.oO00oO0.HISPj7KHQ7 r2 = r27.getAsset()
            java.lang.String r2 = r2.getServerPath()
            r3.append(r2)
            java.lang.String r2 = " is cancelled before starting"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.d(r7, r2)
            oOOO0O0O.oO00o.SJowARcXwM r0 = new oOOO0O0O.oO00o.SJowARcXwM
            r0.<init>()
            oOOO0O0O.oO00o.R7N8DF4OVS r2 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion
            int r2 = r2.getCANCELLED()
            r0.setStatus(r2)
            return
        L_0x006a:
            oOOO0O0O.oO00o.SJowARcXwM r6 = new oOOO0O0O.oO00o.SJowARcXwM
            r6.<init>()
            long r8 = java.lang.System.currentTimeMillis()
            r6.setTimestampDownloadStart(r8)
            oOOO0O0O.oO00oO0.HISPj7KHQ7 r0 = r27.getAsset()
            java.lang.String r8 = r0.getServerPath()
            oOOO0O0O.oO00oO0.HISPj7KHQ7 r0 = r27.getAsset()
            java.lang.String r0 = r0.getLocalPath()
            int r9 = r8.length()
            r10 = -1
            if (r9 != 0) goto L_0x008e
            goto L_0x0094
        L_0x008e:
            boolean r9 = r1.isValidUrl(r8)
            if (r9 != 0) goto L_0x00bc
        L_0x0094:
            oOOO0O0O.oO00o.DxDJysLV5r r0 = new oOOO0O0O.oO00o.DxDJysLV5r
            com.vungle.ads.AssetDownloadError r4 = new com.vungle.ads.AssetDownloadError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r5 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.INVALID_ASSET_URL
            java.lang.String r6 = "invalid url: "
            java.lang.String r6 = r6.concat(r8)
            r4.<init>(r5, r6)
            oOOO0O0O.oO0OO00O.OooO0oO r5 = r27.getLogEntry$vungle_ads_release()
            com.vungle.ads.VungleError r4 = r4.setLogEntry$vungle_ads_release(r5)
            com.vungle.ads.VungleError r4 = r4.logError$vungle_ads_release()
            oOOO0O0O.oO00o.Wja3o2vx62 r5 = oOOO0O0O.oO00o.C7412eyd3OXAZgV.Companion
            int r5 = r5.getINTERNAL_ERROR()
            r0.<init>(r10, r4, r5)
            r1.deliverError(r2, r3, r0)
            return
        L_0x00bc:
            int r9 = r0.length()
            if (r9 != 0) goto L_0x00ea
            oOOO0O0O.oO00o.DxDJysLV5r r4 = new oOOO0O0O.oO00o.DxDJysLV5r
            com.vungle.ads.AssetDownloadError r5 = new com.vungle.ads.AssetDownloadError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r6 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.ASSET_WRITE_ERROR
            java.lang.String r7 = "invalid path: "
            java.lang.String r0 = r7.concat(r0)
            r5.<init>(r6, r0)
            oOOO0O0O.oO0OO00O.OooO0oO r0 = r27.getLogEntry$vungle_ads_release()
            com.vungle.ads.VungleError r0 = r5.setLogEntry$vungle_ads_release(r0)
            com.vungle.ads.VungleError r0 = r0.logError$vungle_ads_release()
            oOOO0O0O.oO00o.Wja3o2vx62 r5 = oOOO0O0O.oO00o.C7412eyd3OXAZgV.Companion
            int r5 = r5.getFILE_NOT_FOUND_ERROR()
            r4.<init>(r10, r0, r5)
            r1.deliverError(r2, r3, r4)
            return
        L_0x00ea:
            boolean r9 = r26.checkSpaceAvailable(r27)
            r11 = 1
            r12 = 0
            if (r9 != 0) goto L_0x0112
            oOOO0O0O.oO00o.DxDJysLV5r r0 = new oOOO0O0O.oO00o.DxDJysLV5r
            com.vungle.ads.NoSpaceError r4 = new com.vungle.ads.NoSpaceError
            r4.<init>(r12, r11, r12)
            oOOO0O0O.oO0OO00O.OooO0oO r5 = r27.getLogEntry$vungle_ads_release()
            com.vungle.ads.VungleError r4 = r4.setLogEntry$vungle_ads_release(r5)
            com.vungle.ads.VungleError r4 = r4.logError$vungle_ads_release()
            oOOO0O0O.oO00o.Wja3o2vx62 r5 = oOOO0O0O.oO00o.C7412eyd3OXAZgV.Companion
            int r5 = r5.getDISK_ERROR()
            r0.<init>(r10, r4, r5)
            r1.deliverError(r2, r3, r0)
            return
        L_0x0112:
            java.io.File r9 = new java.io.File
            r9.<init>(r0)
            r0 = 0
            r13 = r12
        L_0x0119:
            if (r0 != 0) goto L_0x05e2
            java.io.File r0 = r9.getParentFile()     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            if (r0 == 0) goto L_0x0145
            boolean r14 = r0.exists()     // Catch:{ Exception -> 0x0138, all -> 0x012b }
            if (r14 != 0) goto L_0x0145
            r0.mkdirs()     // Catch:{ Exception -> 0x0138, all -> 0x012b }
            goto L_0x0145
        L_0x012b:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r4 = r12
            r14 = r4
            r19 = r13
            r13 = r9
            r9 = r1
            r1 = r14
            goto L_0x0574
        L_0x0138:
            r0 = move-exception
            r11 = r3
            r15 = r10
            r14 = r12
            r19 = r13
            r3 = r1
            r10 = r2
            r2 = r4
            r1 = r14
            r4 = r1
            goto L_0x0466
        L_0x0145:
            boolean r0 = r9.exists()     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            if (r0 == 0) goto L_0x0152
            long r16 = r9.length()     // Catch:{ Exception -> 0x0138, all -> 0x012b }
            r10 = r16
            goto L_0x0154
        L_0x0152:
            r10 = 0
        L_0x0154:
            okhttp3.Request$Builder r0 = new okhttp3.Request$Builder     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            r0.<init>()     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            okhttp3.Request$Builder r0 = r0.url((java.lang.String) r8)     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            okhttp3.OkHttpClient r12 = r26.getOkHttpClient()     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            okhttp3.Request r0 = r0.build()     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            okhttp3.Call r12 = r12.newCall(r0)     // Catch:{ Exception -> 0x045b, all -> 0x0450 }
            okhttp3.Response r14 = r12.execute()     // Catch:{ Exception -> 0x0445, all -> 0x0439 }
            int r15 = r14.code()     // Catch:{ Exception -> 0x042e, all -> 0x03c8 }
            boolean r0 = r14.isSuccessful()     // Catch:{ Exception -> 0x0428, all -> 0x03c8 }
            if (r0 == 0) goto L_0x03d7
            okhttp3.Response r0 = r14.cacheResponse()     // Catch:{ Exception -> 0x03cd, all -> 0x03c8 }
            if (r0 == 0) goto L_0x01c1
            oOOO0O0O.oO0OOOo0.SJowARcXwM r0 = oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE     // Catch:{ Exception -> 0x01b7, all -> 0x01af }
            r21 = r15
            oOOO0O0O.oO0OOOo0.OoooO r15 = new oOOO0O0O.oO0OOOo0.OoooO     // Catch:{ Exception -> 0x01b3, all -> 0x01af }
            r22 = r4
            com.vungle.ads.internal.protos.Sdk$SDKMetric$SDKMetricType r4 = com.vungle.ads.internal.protos.Sdk$SDKMetric.SDKMetricType.CACHED_ASSETS_USED     // Catch:{ Exception -> 0x01a1, all -> 0x0194 }
            r15.<init>(r4)     // Catch:{ Exception -> 0x01a1, all -> 0x0194 }
            oOOO0O0O.oO0OO00O.OooO0oO r4 = r27.getLogEntry$vungle_ads_release()     // Catch:{ Exception -> 0x01a1, all -> 0x0194 }
            r0.logMetric$vungle_ads_release((oOOO0O0O.oO0OOOo0.C7843OoooO) r15, (oOOO0O0O.oO0OO00O.C7753OooO0oO) r4, (java.lang.String) r8)     // Catch:{ Exception -> 0x01a1, all -> 0x0194 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ Exception -> 0x01a1, all -> 0x0194 }
            goto L_0x01c5
        L_0x0194:
            r0 = move-exception
        L_0x0195:
            r10 = r2
            r11 = r3
            r19 = r13
            r2 = r22
            r4 = 0
            r13 = r9
            r9 = r1
            r1 = 0
            goto L_0x0574
        L_0x01a1:
            r0 = move-exception
        L_0x01a2:
            r10 = r2
            r11 = r3
            r19 = r13
            r15 = r21
        L_0x01a8:
            r2 = r22
            r4 = 0
            r3 = r1
        L_0x01ac:
            r1 = 0
            goto L_0x0466
        L_0x01af:
            r0 = move-exception
            r22 = r4
            goto L_0x0195
        L_0x01b3:
            r0 = move-exception
            r22 = r4
            goto L_0x01a2
        L_0x01b7:
            r0 = move-exception
            r22 = r4
            r21 = r15
            r10 = r2
            r11 = r3
            r19 = r13
            goto L_0x01a8
        L_0x01c1:
            r22 = r4
            r21 = r15
        L_0x01c5:
            okhttp3.ResponseBody r0 = r1.decodeGzipIfNeeded(r14)     // Catch:{ Exception -> 0x03ba, all -> 0x03af }
            if (r0 == 0) goto L_0x01d0
            oOOO0O0O.oO0oooOO.OooO0O0 r4 = r0.source()     // Catch:{ Exception -> 0x01a1, all -> 0x0194 }
            goto L_0x01d1
        L_0x01d0:
            r4 = 0
        L_0x01d1:
            oOOO0O0O.oO0OO00O.OooO0oo r15 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ Exception -> 0x03a8, all -> 0x03a1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x039e, all -> 0x039b }
            r1.<init>()     // Catch:{ Exception -> 0x039e, all -> 0x039b }
            java.lang.String r2 = "Start download from bytes:"
            r1.append(r2)     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
            r1.append(r10)     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
            java.lang.String r2 = ", url: "
            r1.append(r2)     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
            r1.append(r8)     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
            r15.d(r7, r1)     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
            r1 = 0
            int r15 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r15 != 0) goto L_0x0217
            oOOO0O0O.oO0oooOO.OooOo0o r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooOoo(r9)     // Catch:{ Exception -> 0x0208, all -> 0x01fa }
            goto L_0x021b
        L_0x01fa:
            r0 = move-exception
            r10 = r27
            r11 = r3
            r19 = r13
            r2 = r22
            r1 = 0
        L_0x0203:
            r13 = r9
            r9 = r26
            goto L_0x0574
        L_0x0208:
            r0 = move-exception
            r10 = r27
            r11 = r3
            r19 = r13
            r15 = r21
            r2 = r22
            r1 = 0
        L_0x0213:
            r3 = r26
            goto L_0x0466
        L_0x0217:
            oOOO0O0O.oO0oooOO.OooOo0o r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0O0(r9)     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
        L_0x021b:
            oOOO0O0O.oO0oooOO.OooOoO r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r1)     // Catch:{ Exception -> 0x038d, all -> 0x0381 }
            oOOO0O0O.oO00o.R7N8DF4OVS r2 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion     // Catch:{ Exception -> 0x0378, all -> 0x036f }
            int r2 = r2.getSTARTED()     // Catch:{ Exception -> 0x0378, all -> 0x036f }
            r6.setStatus(r2)     // Catch:{ Exception -> 0x0378, all -> 0x036f }
            if (r0 == 0) goto L_0x0245
            long r23 = r0.contentLength()     // Catch:{ Exception -> 0x023a, all -> 0x0231 }
            r2 = r23
            goto L_0x0247
        L_0x0231:
            r0 = move-exception
            r10 = r27
            r11 = r3
        L_0x0235:
            r19 = r13
            r2 = r22
            goto L_0x0203
        L_0x023a:
            r0 = move-exception
            r10 = r27
            r11 = r3
            r19 = r13
            r15 = r21
            r2 = r22
            goto L_0x0213
        L_0x0245:
            r2 = 0
        L_0x0247:
            r6.setSizeBytes(r2)     // Catch:{ Exception -> 0x0360, all -> 0x0351 }
            r6.setStartBytes(r10)     // Catch:{ Exception -> 0x0360, all -> 0x0351 }
        L_0x024d:
            if (r4 == 0) goto L_0x026d
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r1.o0000OO     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r2 = 2048(0x800, double:1.0118E-320)
            long r2 = r4.read(r0, r2)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            goto L_0x026f
        L_0x0258:
            r0 = move-exception
            r10 = r27
            r11 = r28
            goto L_0x0235
        L_0x025e:
            r0 = move-exception
            r3 = r26
            r10 = r27
            r11 = r28
            r19 = r13
            r15 = r21
            r2 = r22
            goto L_0x0466
        L_0x026d:
            r2 = -1
        L_0x026f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ Exception -> 0x0360, all -> 0x0351 }
            r10 = 0
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 <= 0) goto L_0x02c3
            boolean r0 = r9.exists()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            if (r0 == 0) goto L_0x029a
            boolean r0 = r27.isCancelled()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            if (r0 == 0) goto L_0x028d
            oOOO0O0O.oO00o.R7N8DF4OVS r0 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            int r0 = r0.getCANCELLED()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r6.setStatus(r0)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            goto L_0x02c3
        L_0x028d:
            oOOO0O0O.oO00o.R7N8DF4OVS r0 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            int r0 = r0.getIN_PROGRESS()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r6.setStatus(r0)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r1.OooO0o0()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            goto L_0x024d
        L_0x029a:
            com.vungle.ads.AssetWriteError r0 = new com.vungle.ads.AssetWriteError     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r2.<init>()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            java.lang.String r3 = "Asset save error "
            r2.append(r3)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r2.append(r8)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            oOOO0O0O.oO0OO00O.OooO0oO r2 = r27.getLogEntry$vungle_ads_release()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            com.vungle.ads.VungleError r0 = r0.setLogEntry$vungle_ads_release(r2)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r0.logErrorNoReturnValue$vungle_ads_release()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            com.vungle.ads.internal.downloader.Downloader$RequestException r0 = new com.vungle.ads.internal.downloader.Downloader$RequestException     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            java.lang.String r2 = "File is not existing"
            r0.<init>(r2)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            throw r0     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
        L_0x02c3:
            r1.flush()     // Catch:{ Exception -> 0x0360, all -> 0x0351 }
            int r0 = r6.getStatus()     // Catch:{ Exception -> 0x0360, all -> 0x0351 }
            oOOO0O0O.oO00o.R7N8DF4OVS r2 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion     // Catch:{ Exception -> 0x0360, all -> 0x0351 }
            int r3 = r2.getIN_PROGRESS()     // Catch:{ Exception -> 0x0360, all -> 0x0351 }
            if (r0 != r3) goto L_0x02d9
            int r0 = r2.getDONE()     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
            r6.setStatus(r0)     // Catch:{ Exception -> 0x025e, all -> 0x0258 }
        L_0x02d9:
            okhttp3.ResponseBody r0 = r14.body()
            if (r0 == 0) goto L_0x02e8
            okhttp3.ResponseBody r0 = r14.body()
            if (r0 == 0) goto L_0x02e8
            r0.close()
        L_0x02e8:
            r12.cancel()
            oOOO0O0O.oO0OO00O.OooO00o r0 = oOOO0O0O.oO0OO00O.OooO00o.INSTANCE
            r0.closeQuietly(r1)
            r0.closeQuietly(r4)
            oOOO0O0O.oO0OO00O.OooO0oo r0 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            int r3 = r6.getStatus()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.d(r7, r1)
            int r1 = r6.getStatus()
            int r3 = r2.getERROR()
            if (r1 != r3) goto L_0x0319
        L_0x0312:
            r3 = r26
            r10 = r27
            r11 = r28
            goto L_0x0320
        L_0x0319:
            int r3 = r2.getSTARTED()
            if (r1 != r3) goto L_0x0326
            goto L_0x0312
        L_0x0320:
            r3.deliverError(r10, r11, r13)
            r2 = r22
            goto L_0x0349
        L_0x0326:
            r3 = r26
            r10 = r27
            r11 = r28
            int r2 = r2.getCANCELLED()
            if (r1 != r2) goto L_0x0344
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = r22
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r0.d(r7, r1)
            goto L_0x0349
        L_0x0344:
            r2 = r22
            r3.deliverSuccess(r9, r10, r11)
        L_0x0349:
            r25 = r9
            r9 = r3
            r3 = r13
            r13 = r25
            goto L_0x055f
        L_0x0351:
            r0 = move-exception
            r3 = r26
            r10 = r27
            r11 = r28
            r2 = r22
        L_0x035a:
            r19 = r13
        L_0x035c:
            r13 = r9
            r9 = r3
            goto L_0x0574
        L_0x0360:
            r0 = move-exception
            r3 = r26
            r10 = r27
            r11 = r28
            r2 = r22
        L_0x0369:
            r19 = r13
            r15 = r21
            goto L_0x0466
        L_0x036f:
            r0 = move-exception
            r10 = r27
            r11 = r3
            r2 = r22
            r3 = r26
            goto L_0x035a
        L_0x0378:
            r0 = move-exception
            r10 = r27
            r11 = r3
            r2 = r22
            r3 = r26
            goto L_0x0369
        L_0x0381:
            r0 = move-exception
            r10 = r27
        L_0x0384:
            r11 = r3
            r2 = r22
            r3 = r26
        L_0x0389:
            r19 = r13
            r1 = 0
            goto L_0x035c
        L_0x038d:
            r0 = move-exception
            r10 = r27
        L_0x0390:
            r11 = r3
            r2 = r22
            r3 = r26
        L_0x0395:
            r19 = r13
            r15 = r21
            goto L_0x01ac
        L_0x039b:
            r0 = move-exception
            r10 = r2
            goto L_0x0384
        L_0x039e:
            r0 = move-exception
            r10 = r2
            goto L_0x0390
        L_0x03a1:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r22
            r3 = r1
            goto L_0x0389
        L_0x03a8:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r22
            r3 = r1
            goto L_0x0395
        L_0x03af:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r22
        L_0x03b4:
            r3 = r1
        L_0x03b5:
            r19 = r13
            r1 = 0
            r4 = 0
            goto L_0x035c
        L_0x03ba:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r22
            r3 = r1
            r19 = r13
            r15 = r21
        L_0x03c4:
            r1 = 0
            r4 = 0
            goto L_0x0466
        L_0x03c8:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            goto L_0x03b4
        L_0x03cd:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r21 = r15
        L_0x03d3:
            r3 = r1
        L_0x03d4:
            r19 = r13
            goto L_0x03c4
        L_0x03d7:
            r10 = r2
            r11 = r3
            r2 = r4
            r21 = r15
            r3 = r1
            com.vungle.ads.AssetFailedStatusCodeError r0 = new com.vungle.ads.AssetFailedStatusCodeError     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r21)     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            r4.<init>()     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            java.lang.String r15 = "Asset download does not success: "
            r4.append(r15)     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            java.lang.String r15 = r14.message()     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            r4.append(r15)     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            r0.<init>(r8, r1, r4)     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            oOOO0O0O.oO0OO00O.OooO0oO r1 = r27.getLogEntry$vungle_ads_release()     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            com.vungle.ads.VungleError r0 = r0.setLogEntry$vungle_ads_release(r1)     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            r0.logErrorNoReturnValue$vungle_ads_release()     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            com.vungle.ads.internal.downloader.Downloader$RequestException r0 = new com.vungle.ads.internal.downloader.Downloader$RequestException     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            r1.<init>()     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            java.lang.String r4 = "Code: "
            r1.append(r4)     // Catch:{ Exception -> 0x0424, all -> 0x041f }
            r4 = r21
            r1.append(r4)     // Catch:{ Exception -> 0x0421, all -> 0x041f }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0421, all -> 0x041f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0421, all -> 0x041f }
            throw r0     // Catch:{ Exception -> 0x0421, all -> 0x041f }
        L_0x041f:
            r0 = move-exception
            goto L_0x03b5
        L_0x0421:
            r0 = move-exception
        L_0x0422:
            r15 = r4
            goto L_0x03d4
        L_0x0424:
            r0 = move-exception
            r4 = r21
            goto L_0x0422
        L_0x0428:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r4 = r15
            goto L_0x03d3
        L_0x042e:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r3 = r1
            r19 = r13
            r1 = 0
            r4 = 0
        L_0x0437:
            r15 = -1
            goto L_0x0466
        L_0x0439:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r3 = r1
            r19 = r13
            r1 = 0
            r4 = 0
        L_0x0442:
            r14 = 0
            goto L_0x035c
        L_0x0445:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r3 = r1
            r19 = r13
            r1 = 0
            r4 = 0
        L_0x044e:
            r14 = 0
            goto L_0x0437
        L_0x0450:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r3 = r1
            r19 = r13
            r1 = 0
            r4 = 0
            r12 = 0
            goto L_0x0442
        L_0x045b:
            r0 = move-exception
            r10 = r2
            r11 = r3
            r2 = r4
            r3 = r1
            r19 = r13
            r1 = 0
            r4 = 0
            r12 = 0
            goto L_0x044e
        L_0x0466:
            oOOO0O0O.oO0OO00O.OooO0oo r13 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0571 }
            r20 = r9
            java.lang.String r9 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x056d }
            r13.e(r7, r9)     // Catch:{ all -> 0x056d }
            boolean r9 = r0 instanceof java.net.ProtocolException     // Catch:{ all -> 0x056d }
            if (r9 == 0) goto L_0x04b3
            com.vungle.ads.AssetRequestError r9 = new com.vungle.ads.AssetRequestError     // Catch:{ all -> 0x04aa }
            r22 = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x04a1 }
            r2.<init>()     // Catch:{ all -> 0x04a1 }
            java.lang.String r3 = "Failed to load asset: "
            r2.append(r3)     // Catch:{ all -> 0x04a1 }
            oOOO0O0O.oO00oO0.HISPj7KHQ7 r3 = r27.getAsset()     // Catch:{ all -> 0x04a1 }
            java.lang.String r3 = r3.getServerPath()     // Catch:{ all -> 0x04a1 }
            r2.append(r3)     // Catch:{ all -> 0x04a1 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x04a1 }
            r9.<init>(r2)     // Catch:{ all -> 0x04a1 }
            oOOO0O0O.oO0OO00O.OooO0oO r2 = r27.getLogEntry$vungle_ads_release()     // Catch:{ all -> 0x04a1 }
            com.vungle.ads.VungleError r2 = r9.setLogEntry$vungle_ads_release(r2)     // Catch:{ all -> 0x04a1 }
            r2.logErrorNoReturnValue$vungle_ads_release()     // Catch:{ all -> 0x04a1 }
            goto L_0x04d5
        L_0x04a1:
            r0 = move-exception
            r9 = r26
            r13 = r20
            r2 = r22
            goto L_0x0574
        L_0x04aa:
            r0 = move-exception
            r22 = r2
            r9 = r26
        L_0x04af:
            r13 = r20
            goto L_0x0574
        L_0x04b3:
            r22 = r2
            boolean r2 = r0 instanceof java.net.UnknownHostException     // Catch:{ all -> 0x04a1 }
            if (r2 != 0) goto L_0x04bd
            boolean r2 = r0 instanceof java.io.IOException     // Catch:{ all -> 0x04a1 }
            if (r2 == 0) goto L_0x04d5
        L_0x04bd:
            com.vungle.ads.AssetFailedStatusCodeError r2 = new com.vungle.ads.AssetFailedStatusCodeError     // Catch:{ all -> 0x04a1 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x04a1 }
            java.lang.String r9 = r0.getMessage()     // Catch:{ all -> 0x04a1 }
            r2.<init>(r8, r3, r9)     // Catch:{ all -> 0x04a1 }
            oOOO0O0O.oO0OO00O.OooO0oO r3 = r27.getLogEntry$vungle_ads_release()     // Catch:{ all -> 0x04a1 }
            com.vungle.ads.VungleError r2 = r2.setLogEntry$vungle_ads_release(r3)     // Catch:{ all -> 0x04a1 }
            r2.logErrorNoReturnValue$vungle_ads_release()     // Catch:{ all -> 0x04a1 }
        L_0x04d5:
            oOOO0O0O.oO00o.R7N8DF4OVS r2 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion     // Catch:{ all -> 0x04a1 }
            int r3 = r2.getERROR()     // Catch:{ all -> 0x04a1 }
            r6.setStatus(r3)     // Catch:{ all -> 0x04a1 }
            oOOO0O0O.oO00o.DxDJysLV5r r3 = new oOOO0O0O.oO00o.DxDJysLV5r     // Catch:{ all -> 0x04a1 }
            oOOO0O0O.oO00o.Wja3o2vx62 r9 = oOOO0O0O.oO00o.C7412eyd3OXAZgV.Companion     // Catch:{ all -> 0x04a1 }
            int r9 = r9.getREQUEST_ERROR()     // Catch:{ all -> 0x04a1 }
            r3.<init>(r15, r0, r9)     // Catch:{ all -> 0x04a1 }
            if (r14 == 0) goto L_0x04f0
            okhttp3.ResponseBody r0 = r14.body()
            goto L_0x04f1
        L_0x04f0:
            r0 = 0
        L_0x04f1:
            if (r0 == 0) goto L_0x04fe
            okhttp3.ResponseBody r0 = r14.body()
            if (r0 == 0) goto L_0x04fe
            r0.close()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x04fe:
            if (r12 == 0) goto L_0x0505
            r12.cancel()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0505:
            oOOO0O0O.oO0OO00O.OooO00o r0 = oOOO0O0O.oO0OO00O.OooO00o.INSTANCE
            r0.closeQuietly(r1)
            r0.closeQuietly(r4)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            int r1 = r6.getStatus()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r13.d(r7, r0)
            int r0 = r6.getStatus()
            int r1 = r2.getERROR()
            if (r0 != r1) goto L_0x052d
        L_0x052a:
            r9 = r26
            goto L_0x0534
        L_0x052d:
            int r1 = r2.getSTARTED()
            if (r0 != r1) goto L_0x053c
            goto L_0x052a
        L_0x0534:
            r9.deliverError(r10, r11, r3)
            r13 = r20
            r2 = r22
            goto L_0x055f
        L_0x053c:
            r9 = r26
            int r1 = r2.getCANCELLED()
            if (r0 != r1) goto L_0x0558
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r2 = r22
            r0.<init>(r2)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            r13.d(r7, r0)
            r13 = r20
            goto L_0x055f
        L_0x0558:
            r13 = r20
            r2 = r22
            r9.deliverSuccess(r13, r10, r11)
        L_0x055f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r4 = r2
            r1 = r9
            r2 = r10
            r9 = r13
            r0 = 1
            r10 = -1
            r12 = 0
            r13 = r3
            r3 = r11
            r11 = 1
            goto L_0x0119
        L_0x056d:
            r0 = move-exception
            r9 = r3
            goto L_0x04af
        L_0x0571:
            r0 = move-exception
            goto L_0x035c
        L_0x0574:
            if (r14 == 0) goto L_0x057d
            okhttp3.ResponseBody r3 = r14.body()
            r18 = r3
            goto L_0x057f
        L_0x057d:
            r18 = 0
        L_0x057f:
            if (r18 == 0) goto L_0x058c
            okhttp3.ResponseBody r3 = r14.body()
            if (r3 == 0) goto L_0x058c
            r3.close()
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L_0x058c:
            if (r12 == 0) goto L_0x0593
            r12.cancel()
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L_0x0593:
            oOOO0O0O.oO0OO00O.OooO00o r3 = oOOO0O0O.oO0OO00O.OooO00o.INSTANCE
            r3.closeQuietly(r1)
            r3.closeQuietly(r4)
            oOOO0O0O.oO0OO00O.OooO0oo r1 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r5)
            int r4 = r6.getStatus()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.d(r7, r3)
            int r3 = r6.getStatus()
            oOOO0O0O.oO00o.R7N8DF4OVS r4 = oOOO0O0O.oO00o.C7411cWbN6pumKk.Companion
            int r5 = r4.getERROR()
            if (r3 == r5) goto L_0x05dc
            int r5 = r4.getSTARTED()
            if (r3 == r5) goto L_0x05dc
            int r4 = r4.getCANCELLED()
            if (r3 != r4) goto L_0x05d8
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r10)
            java.lang.String r2 = r3.toString()
            r1.d(r7, r2)
            goto L_0x05e1
        L_0x05d8:
            r9.deliverSuccess(r13, r10, r11)
            goto L_0x05e1
        L_0x05dc:
            r3 = r19
            r9.deliverError(r10, r11, r3)
        L_0x05e1:
            throw r0
        L_0x05e2:
            r9 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.downloader.AssetDownloader.launchRequest(oOOO0O0O.oO00o.OooO0Oo, oOOO0O0O.oO00o.OyIbF7L6XB):void");
    }

    public void cancel(@Nullable C7405OooO0Oo oooO0Oo) {
        if (oooO0Oo != null && !oooO0Oo.isCancelled()) {
            oooO0Oo.cancel();
        }
    }

    public void cancelAll() {
        for (C7405OooO0Oo cancel : this.transitioning) {
            cancel(cancel);
        }
        this.transitioning.clear();
    }

    public void download(@Nullable C7405OooO0Oo oooO0Oo, @Nullable C7407OyIbF7L6XB oyIbF7L6XB) {
        if (oooO0Oo != null) {
            this.transitioning.add(oooO0Oo);
            this.downloadExecutor.execute(new C7404OooO0OO(this, oooO0Oo, oyIbF7L6XB), new C6610SJowARcXwM(oooO0Oo, 9, this, oyIbF7L6XB));
        }
    }
}
