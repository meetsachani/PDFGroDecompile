package oOOO0O0O.oOo00o0o;

import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.AssetDownloader;
import com.vungle.ads.internal.downloader.DownloadRequest$Priority;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdAsset$FileType;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.oO00o.C7405OooO0Oo;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00oO0.C7439HISPj7KHQ7;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO00o {
    @NotNull
    public static final OooO00o INSTANCE = new OooO00o();
    public static final int MRAID_AVAILABLE = 13;
    public static final int MRAID_DOWNLOADED = 10;
    public static final int MRAID_DOWNLOAD_FAILED = 12;
    public static final int MRAID_INVALID_ENDPOINT = 11;
    @NotNull
    private static final String TAG = "MraidJsLoader";
    @NotNull
    private static final AtomicBoolean isDownloading = new AtomicBoolean(false);
    @NotNull
    private static final CopyOnWriteArrayList<SJowARcXwM> listeners = new CopyOnWriteArrayList<>();

    private OooO00o() {
    }

    public static /* synthetic */ void downloadJs$default(OooO00o oooO00o, OooOO0O oooOO0O, C7406OooO0o0 oooO0o0, VungleThreadPoolExecutor vungleThreadPoolExecutor, SJowARcXwM sJowARcXwM, C7449OooOo0 oooOo0, int i, Object obj) {
        oooO00o.downloadJs(oooOO0O, oooO0o0, vungleThreadPoolExecutor, (i & 8) != 0 ? null : sJowARcXwM, (i & 16) != 0 ? null : oooOo0);
    }

    /* access modifiers changed from: private */
    /* renamed from: downloadJs$lambda-1  reason: not valid java name */
    public static final void m4447downloadJs$lambda1(SJowARcXwM sJowARcXwM, C7449OooOo0 oooOo0, OooOO0O oooOO0O, C7406OooO0o0 oooO0o0, VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        C8255OooO0o0.OooOOO0(oooOO0O, "$pathProvider");
        C8255OooO0o0.OooOOO0(oooO0o0, "$downloader");
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "$executor");
        if (sJowARcXwM != null) {
            try {
                listeners.add(sJowARcXwM);
            } catch (Exception e) {
                OooO.Companion.e(TAG, "Failed to download mraid js", e);
                return;
            }
        }
        if (isDownloading.getAndSet(true)) {
            OooO.Companion.w(TAG, "mraid js is downloading, waiting for the previous request.");
            return;
        }
        ConfigManager configManager = ConfigManager.INSTANCE;
        String mraidEndpoint = configManager.getMraidEndpoint();
        C7753OooO0oO oooO0oO = null;
        if (mraidEndpoint != null) {
            if (mraidEndpoint.length() != 0) {
                File file = new File(oooOO0O.getJsAssetDir(configManager.getMraidJsVersion()), C7804OooO0Oo.MRAID_JS_FILE_NAME);
                if (file.exists()) {
                    OooO.Companion.w(TAG, "mraid js already downloaded");
                    INSTANCE.notifyListeners(13);
                    return;
                }
                File jsDir = oooOO0O.getJsDir();
                oOOO0O0O.oO0OO00O.OooO00o.deleteContents(jsDir);
                String absolutePath = file.getAbsolutePath();
                C8255OooO0o0.OooOO0o(absolutePath, "mraidJsFile.absolutePath");
                C7439HISPj7KHQ7 hISPj7KHQ7 = new C7439HISPj7KHQ7(C7804OooO0Oo.MRAID_JS_FILE_NAME, mraidEndpoint + "/mraid.min.js", absolutePath, AdAsset$FileType.ASSET, true);
                DownloadRequest$Priority downloadRequest$Priority = DownloadRequest$Priority.HIGH;
                if (oooOo0 != null) {
                    oooO0oO = oooOo0.getLogEntry$vungle_ads_release();
                }
                ((AssetDownloader) oooO0o0).download(new C7405OooO0Oo(downloadRequest$Priority, hISPj7KHQ7, oooO0oO), new OyIbF7L6XB(vungleThreadPoolExecutor, oooOo0, jsDir, file));
                return;
            }
        }
        MraidJsError mraidJsError = new MraidJsError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "Mraid endpoint is empty");
        if (oooOo0 != null) {
            oooO0oO = oooOo0.getLogEntry$vungle_ads_release();
        }
        mraidJsError.setLogEntry$vungle_ads_release(oooO0oO).logErrorNoReturnValue$vungle_ads_release();
        INSTANCE.notifyListeners(11);
    }

    /* access modifiers changed from: private */
    public final void notifyListeners(int i) {
        for (SJowARcXwM sJowARcXwM : listeners) {
            ((C9884DxDJysLV5r) sJowARcXwM).onDownloadResult(i);
        }
        listeners.clear();
        isDownloading.set(false);
    }

    public final void downloadJs(@NotNull OooOO0O oooOO0O, @NotNull C7406OooO0o0 oooO0o0, @NotNull VungleThreadPoolExecutor vungleThreadPoolExecutor, @Nullable SJowARcXwM sJowARcXwM, @Nullable C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        C8255OooO0o0.OooOOO0(oooO0o0, "downloader");
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "executor");
        vungleThreadPoolExecutor.execute(new OooOo(sJowARcXwM, oooOo0, oooOO0O, oooO0o0, vungleThreadPoolExecutor, 8));
    }
}
