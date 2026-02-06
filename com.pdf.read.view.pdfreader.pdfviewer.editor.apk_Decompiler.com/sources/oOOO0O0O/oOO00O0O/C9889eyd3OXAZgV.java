package oOOO0O0O.oOo00o0o;

import com.vungle.ads.AssetDownloadError;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.model.AdAsset$Status;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import java.io.IOException;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO00o.C7400DxDJysLV5r;
import oOOO0O0O.oO00o.C7405OooO0Oo;
import oOOO0O0O.oO00o.C7407OyIbF7L6XB;
import oOOO0O0O.oO00o.C7412eyd3OXAZgV;
import oOOO0O0O.oO00oO0.C7439HISPj7KHQ7;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.OooOOO;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9889eyd3OXAZgV implements C7407OyIbF7L6XB {
    final /* synthetic */ BaseAdLoader this$0;

    public C9889eyd3OXAZgV(BaseAdLoader baseAdLoader) {
        this.this$0 = baseAdLoader;
    }

    /* access modifiers changed from: private */
    /* renamed from: onError$lambda-0  reason: not valid java name */
    public static final void m4452onError$lambda0(BaseAdLoader baseAdLoader, C7405OooO0Oo oooO0Oo, C7400DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(baseAdLoader, "this$0");
        C8255OooO0o0.OooOOO0(oooO0Oo, "$downloadRequest");
        baseAdLoader.fullyDownloaded.set(false);
        if (oooO0Oo.getAsset().isRequired()) {
            baseAdLoader.requiredAssetDownloaded.set(false);
        }
        StringBuilder sb = new StringBuilder("Failed to download assets. required=");
        sb.append(oooO0Oo.getAsset().isRequired());
        sb.append(" reason=");
        Throwable th = null;
        sb.append(dxDJysLV5r != null ? Integer.valueOf(dxDJysLV5r.getReason()) : null);
        sb.append(" cause=");
        if (dxDJysLV5r != null) {
            th = dxDJysLV5r.getCause();
        }
        sb.append(th);
        String sb2 = sb.toString();
        if (oooO0Oo.getAsset().isRequired() && baseAdLoader.downloadRequiredCount.decrementAndGet() <= 0) {
            baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, sb2).setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            baseAdLoader.cancel();
        } else if (baseAdLoader.downloadCount.decrementAndGet() <= 0) {
            baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, sb2).setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: onSuccess$lambda-1  reason: not valid java name */
    public static final void m4453onSuccess$lambda1(File file, C9889eyd3OXAZgV eyd3oxazgv, C7405OooO0Oo oooO0Oo, BaseAdLoader baseAdLoader) {
        C8255OooO0o0.OooOOO0(file, "$file");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "this$0");
        C8255OooO0o0.OooOOO0(oooO0Oo, "$downloadRequest");
        C8255OooO0o0.OooOOO0(baseAdLoader, "this$1");
        if (!file.exists()) {
            eyd3oxazgv.onError(new C7400DxDJysLV5r(-1, new IOException("Downloaded file not found!"), C7412eyd3OXAZgV.Companion.getFILE_NOT_FOUND_ERROR()), oooO0Oo);
            return;
        }
        C7439HISPj7KHQ7 asset = oooO0Oo.getAsset();
        asset.setFileSize(file.length());
        asset.setStatus(AdAsset$Status.DOWNLOAD_SUCCESS);
        if (oooO0Oo.isTemplate()) {
            oooO0Oo.stopRecord();
            C7843OoooO access$getTemplateHtmlSizeMetric$p = oooO0Oo.isHtmlTemplate() ? baseAdLoader.templateHtmlSizeMetric : baseAdLoader.templateSizeMetric;
            access$getTemplateHtmlSizeMetric$p.setValue(Long.valueOf(file.length()));
            SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(access$getTemplateHtmlSizeMetric$p, baseAdLoader.getLogEntry$vungle_ads_release(), asset.getServerPath());
        } else if (oooO0Oo.isMainVideo()) {
            baseAdLoader.mainVideoSizeMetric.setValue(Long.valueOf(file.length()));
            SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(baseAdLoader.mainVideoSizeMetric, baseAdLoader.getLogEntry$vungle_ads_release(), asset.getServerPath());
        }
        C7449OooOo0 advertisement$vungle_ads_release = baseAdLoader.getAdvertisement$vungle_ads_release();
        if (advertisement$vungle_ads_release != null) {
            advertisement$vungle_ads_release.updateAdAssetPath(asset);
        }
        if (oooO0Oo.isTemplate() && !baseAdLoader.processVmTemplate(asset, baseAdLoader.getAdvertisement$vungle_ads_release())) {
            baseAdLoader.fullyDownloaded.set(false);
            if (asset.isRequired()) {
                baseAdLoader.requiredAssetDownloaded.set(false);
            }
        }
        if (asset.isRequired() && baseAdLoader.downloadRequiredCount.decrementAndGet() <= 0) {
            if (baseAdLoader.requiredAssetDownloaded.get()) {
                baseAdLoader.onRequiredDownloadCompleted();
            } else {
                baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, "Failed to download required assets.").setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                baseAdLoader.cancel();
                return;
            }
        }
        if (baseAdLoader.downloadCount.decrementAndGet() > 0) {
            return;
        }
        if (baseAdLoader.fullyDownloaded.get()) {
            baseAdLoader.onDownloadCompleted(baseAdLoader.getAdRequest());
        } else {
            baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, "Failed to download assets.").setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        }
    }

    public void onError(@Nullable C7400DxDJysLV5r dxDJysLV5r, @NotNull C7405OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "downloadRequest");
        C7754OooO0oo oooO0oo = OooO.Companion;
        StringBuilder sb = new StringBuilder("onError called: reason ");
        Throwable th = null;
        sb.append(dxDJysLV5r != null ? Integer.valueOf(dxDJysLV5r.getReason()) : null);
        sb.append("; cause ");
        if (dxDJysLV5r != null) {
            th = dxDJysLV5r.getCause();
        }
        sb.append(th);
        oooO0oo.e("BaseAdLoader", sb.toString());
        ((R7N8DF4OVS) this.this$0.getSdkExecutors()).getBackgroundExecutor().execute(new C6610SJowARcXwM(this.this$0, 15, oooO0Oo, dxDJysLV5r));
    }

    public void onSuccess(@NotNull File file, @NotNull C7405OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(file, "file");
        C8255OooO0o0.OooOOO0(oooO0Oo, "downloadRequest");
        ((R7N8DF4OVS) this.this$0.getSdkExecutors()).getBackgroundExecutor().execute(new OooOOO(file, this, oooO0Oo, this.this$0, 1));
    }
}
