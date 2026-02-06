package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdPayloadError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AssetDownloadError;
import com.vungle.ads.AssetRequestError;
import com.vungle.ads.AssetResponseDataError;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.InvalidEventIdError;
import com.vungle.ads.InvalidTemplateURLError;
import com.vungle.ads.MraidJsError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.TemplateUnzipError;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.HISPj7KHQ7;
import com.vungle.ads.internal.downloader.AssetDownloader;
import com.vungle.ads.internal.downloader.DownloadRequest$Priority;
import com.vungle.ads.internal.model.AdAsset$FileType;
import com.vungle.ads.internal.model.AdAsset$Status;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.task.ResendTpatJob;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO00o.C7405OooO0Oo;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00o.C7407OyIbF7L6XB;
import oOOO0O0O.oO00oO0.C7439HISPj7KHQ7;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.OooO;
import oOOO0O0O.oO00oO0.OooO0O0;
import oOOO0O0O.oO00oO0.SJowARcXwM;
import oOOO0O0O.oO00oO0.o000000;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.C7757OooOOo;
import oOOO0O0O.oO0OO00O.C7759OooOOoo;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00o0o.C9883BsUTWEAMAI;
import oOOO0O0O.oOo00o0o.C9884DxDJysLV5r;
import oOOO0O0O.oOo00o0o.C9885HISPj7KHQ7;
import oOOO0O0O.oOo00o0o.C9887Wja3o2vx62;
import oOOO0O0O.oOo00o0o.C9889eyd3OXAZgV;
import oOOO0O0O.oOo00oO0.C9900OooO0oo;
import oOOO0O0O.oOo00oO0.C9903SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BaseAdLoader {
    @NotNull
    public static final C9887Wja3o2vx62 Companion = new C9887Wja3o2vx62((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String DOWNLOADED_FILE_NOT_FOUND = "Downloaded file not found!";
    @NotNull
    private static final String TAG = "BaseAdLoader";
    @NotNull
    private final List<C7439HISPj7KHQ7> adAssets = new ArrayList();
    /* access modifiers changed from: private */
    @Nullable
    public C9885HISPj7KHQ7 adLoaderCallback;
    @NotNull
    private C7847OoooOO0 adOptionalDownloadDurationMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
    @NotNull
    private final AdRequest adRequest;
    @NotNull
    private C7847OoooOO0 adRequiredDownloadDurationMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
    @Nullable
    private C7449OooOo0 advertisement;
    @NotNull
    private C7847OoooOO0 assetDownloadDurationMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
    @NotNull
    private final Context context;
    /* access modifiers changed from: private */
    @NotNull
    public final AtomicLong downloadCount = new AtomicLong(0);
    /* access modifiers changed from: private */
    @NotNull
    public final AtomicLong downloadRequiredCount = new AtomicLong(0);
    @NotNull
    private final C7406OooO0o0 downloader;
    /* access modifiers changed from: private */
    @NotNull
    public AtomicBoolean fullyDownloaded = new AtomicBoolean(true);
    @Nullable
    private C7753OooO0oO logEntry;
    /* access modifiers changed from: private */
    @NotNull
    public C7843OoooO mainVideoSizeMetric = new C7843OoooO(Sdk$SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
    @NotNull
    private AtomicBoolean notifyFailed = new AtomicBoolean(false);
    @NotNull
    private AtomicBoolean notifySuccess = new AtomicBoolean(false);
    @NotNull
    private final C7506Wja3o2vx62 omInjector;
    @NotNull
    private final OooOO0O pathProvider;
    /* access modifiers changed from: private */
    @NotNull
    public AtomicBoolean requiredAssetDownloaded = new AtomicBoolean(true);
    @NotNull
    private final C7768HISPj7KHQ7 sdkExecutors;
    /* access modifiers changed from: private */
    @NotNull
    public C7843OoooO templateHtmlSizeMetric = new C7843OoooO(Sdk$SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
    /* access modifiers changed from: private */
    @NotNull
    public C7843OoooO templateSizeMetric = new C7843OoooO(Sdk$SDKMetric.SDKMetricType.TEMPLATE_ZIP_SIZE);
    @NotNull
    private final VungleApiClient vungleApiClient;

    public BaseAdLoader(@NotNull Context context2, @NotNull VungleApiClient vungleApiClient2, @NotNull C7768HISPj7KHQ7 hISPj7KHQ7, @NotNull C7506Wja3o2vx62 wja3o2vx62, @NotNull C7406OooO0o0 oooO0o0, @NotNull OooOO0O oooOO0O, @NotNull AdRequest adRequest2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(vungleApiClient2, "vungleApiClient");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "sdkExecutors");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "omInjector");
        C8255OooO0o0.OooOOO0(oooO0o0, "downloader");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        C8255OooO0o0.OooOOO0(adRequest2, "adRequest");
        this.context = context2;
        this.vungleApiClient = vungleApiClient2;
        this.sdkExecutors = hISPj7KHQ7;
        this.omInjector = wja3o2vx62;
        this.downloader = oooO0o0;
        this.pathProvider = oooOO0O;
        this.adRequest = adRequest2;
    }

    /* access modifiers changed from: private */
    public final void downloadAssets() {
        this.assetDownloadDurationMetric.markStart();
        this.adRequiredDownloadDurationMetric.markStart();
        this.adOptionalDownloadDurationMetric.markStart();
        this.downloadCount.set((long) this.adAssets.size());
        AtomicLong atomicLong = this.downloadRequiredCount;
        ArrayList arrayList = new ArrayList();
        for (Object next : this.adAssets) {
            if (((C7439HISPj7KHQ7) next).isRequired()) {
                arrayList.add(next);
            }
        }
        atomicLong.set((long) arrayList.size());
        for (C7439HISPj7KHQ7 next2 : this.adAssets) {
            C7405OooO0Oo oooO0Oo = new C7405OooO0Oo(getAssetPriority(next2), next2, this.logEntry);
            if (oooO0Oo.isTemplate()) {
                oooO0Oo.startRecord();
            }
            ((AssetDownloader) this.downloader).download(oooO0Oo, getAssetDownloadListener());
        }
    }

    private final boolean fileIsValid(File file, C7439HISPj7KHQ7 hISPj7KHQ7) {
        return file.exists() && file.length() == hISPj7KHQ7.getFileSize();
    }

    private final C7407OyIbF7L6XB getAssetDownloadListener() {
        return new C9889eyd3OXAZgV(this);
    }

    private final DownloadRequest$Priority getAssetPriority(C7439HISPj7KHQ7 hISPj7KHQ7) {
        return hISPj7KHQ7.isRequired() ? DownloadRequest$Priority.CRITICAL : DownloadRequest$Priority.HIGHEST;
    }

    private final File getDestinationDir(C7449OooOo0 oooOo0) {
        return this.pathProvider.getDownloadsDirForAd(oooOo0.eventId());
    }

    private final VungleError getErrorInfo(C7449OooOo0 oooOo0) {
        SJowARcXwM adUnit = oooOo0.adUnit();
        String str = null;
        Integer errorCode = adUnit != null ? adUnit.getErrorCode() : null;
        SJowARcXwM adUnit2 = oooOo0.adUnit();
        Integer sleep = adUnit2 != null ? adUnit2.getSleep() : null;
        SJowARcXwM adUnit3 = oooOo0.adUnit();
        if (adUnit3 != null) {
            str = adUnit3.getInfo();
        }
        String str2 = "Response error: " + sleep + ", Request failed with error: " + errorCode + ", " + str;
        if ((errorCode == null || errorCode.intValue() != 10001) && ((errorCode == null || errorCode.intValue() != 10002) && ((errorCode == null || errorCode.intValue() != 20001) && ((errorCode == null || errorCode.intValue() != 30001) && (errorCode == null || errorCode.intValue() != 30002))))) {
            return new AdPayloadError(Sdk$SDKError.Reason.PLACEMENT_SLEEP, str2);
        }
        Sdk$SDKError.Reason forNumber = Sdk$SDKError.Reason.forNumber(errorCode.intValue());
        C8255OooO0o0.OooOO0o(forNumber, "forNumber(errorCode)");
        return new AdPayloadError(forNumber, str2);
    }

    private final VungleError getTemplateError(C7449OooOo0 oooOo0) {
        SJowARcXwM adUnit = oooOo0.adUnit();
        OooO templateSettings = adUnit != null ? adUnit.getTemplateSettings() : null;
        if (templateSettings == null) {
            return new AssetResponseDataError("Missing template settings");
        }
        Map<String, OooO0O0> cacheableReplacements = templateSettings.getCacheableReplacements();
        if (!oooOo0.isNativeTemplateType()) {
            SJowARcXwM adUnit2 = oooOo0.adUnit();
            String templateURL = adUnit2 != null ? adUnit2.getTemplateURL() : null;
            SJowARcXwM adUnit3 = oooOo0.adUnit();
            String vmURL = adUnit3 != null ? adUnit3.getVmURL() : null;
            if ((templateURL == null || templateURL.length() == 0) && (vmURL == null || vmURL.length() == 0)) {
                return new InvalidTemplateURLError("Failed to prepare null vmURL or templateURL for downloading.");
            }
            if (templateURL != null && templateURL.length() != 0 && !C7759OooOOoo.INSTANCE.isUrlValid(templateURL)) {
                return new AssetRequestError(C0810OooO0o.OooO0o("Failed to load template: ", templateURL));
            }
            if (!(vmURL == null || vmURL.length() == 0 || C7759OooOOoo.INSTANCE.isUrlValid(vmURL))) {
                return new AssetRequestError(C0810OooO0o.OooO0o("Failed to load vm url: ", vmURL));
            }
        } else if (cacheableReplacements != null) {
            OooO0O0 oooO0O0 = cacheableReplacements.get(HISPj7KHQ7.TOKEN_MAIN_IMAGE);
            if ((oooO0O0 != null ? oooO0O0.getUrl() : null) == null) {
                return new NativeAssetError("Unable to load null main image.");
            }
            OooO0O0 oooO0O02 = cacheableReplacements.get(HISPj7KHQ7.TOKEN_VUNGLE_PRIVACY_ICON_URL);
            if ((oooO0O02 != null ? oooO0O02.getUrl() : null) == null) {
                return new NativeAssetError("Unable to load null privacy image.");
            }
        }
        if (cacheableReplacements != null) {
            for (Map.Entry<String, OooO0O0> value : cacheableReplacements.entrySet()) {
                String url = ((OooO0O0) value.getValue()).getUrl();
                if (url == null || url.length() == 0) {
                    return new InvalidAssetUrlError(C0810OooO0o.OooO0o("Invalid asset URL ", url));
                }
                if (!C7759OooOOoo.INSTANCE.isUrlValid(url)) {
                    return new AssetRequestError(C0810OooO0o.OooO0o("Invalid asset URL ", url));
                }
            }
        }
        return null;
    }

    /* renamed from: handleAdMetaData$lambda-6  reason: not valid java name */
    private static final oOOO0O0O.oO0OoooO.OooOO0O m4363handleAdMetaData$lambda6(C8218SJowARcXwM sJowARcXwM) {
        return (oOOO0O0O.oO0OoooO.OooOO0O) sJowARcXwM.getValue();
    }

    public static /* synthetic */ void handleAdMetaData$vungle_ads_release$default(BaseAdLoader baseAdLoader, C7449OooOo0 oooOo0, C7843OoooO ooooO, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                ooooO = null;
            }
            baseAdLoader.handleAdMetaData$vungle_ads_release(oooOo0, ooooO);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAdMetaData");
    }

    private final boolean injectMraidJS(File file) {
        try {
            File file2 = new File(file.getPath(), C7804OooO0Oo.AD_MRAID_JS_FILE_NAME);
            File file3 = new File(this.pathProvider.getJsAssetDir(ConfigManager.INSTANCE.getMraidJsVersion()), C7804OooO0Oo.MRAID_JS_FILE_NAME);
            if (file3.exists()) {
                OyIbF7L6XB.Oooo00O(file3, file2);
                return true;
            }
            new MraidJsError(Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST, "mraid js source file not exist.").setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = oOOO0O0O.oO0OO00O.OooO.Companion;
            oooO0oo.e(TAG, "Failed to inject mraid.js: " + e.getMessage());
            new MraidJsError(Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED, C3038OoooO.OooO0Oo(e, new StringBuilder("Failed to copy mraid js to ad folder: "))).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: loadAd$lambda-0  reason: not valid java name */
    public static final void m4364loadAd$lambda0(BaseAdLoader baseAdLoader) {
        C8255OooO0o0.OooOOO0(baseAdLoader, "this$0");
        baseAdLoader.requestAd();
    }

    private final void onAdReady() {
        C7449OooOo0 oooOo0 = this.advertisement;
        if (oooOo0 != null && !this.notifyFailed.get() && this.notifySuccess.compareAndSet(false, true)) {
            onAdLoadReady();
            C9885HISPj7KHQ7 hISPj7KHQ7 = this.adLoaderCallback;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.onSuccess(oooOo0);
            }
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            ((C9900OooO0oo) m4365onAdReady$lambda3$lambda2(kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new BaseAdLoader$onAdReady$lambda3$$inlined$inject$1(this.context)))).execute(ResendTpatJob.Companion.makeJobInfo());
        }
    }

    /* renamed from: onAdReady$lambda-3$lambda-2  reason: not valid java name */
    private static final C9903SJowARcXwM m4365onAdReady$lambda3$lambda2(C8218SJowARcXwM sJowARcXwM) {
        return (C9903SJowARcXwM) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    public final void onDownloadCompleted(AdRequest adRequest2) {
        C7754OooO0oo oooO0oo = oOOO0O0O.oO0OO00O.OooO.Companion;
        oooO0oo.d(TAG, "All download completed " + adRequest2);
        C7449OooOo0 oooOo0 = this.advertisement;
        if (oooOo0 != null) {
            oooOo0.setAssetFullyDownloaded();
        }
        onAdReady();
        this.assetDownloadDurationMetric.markEnd();
        oOOO0O0O.oO0OOOo0.SJowARcXwM sJowARcXwM = oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE;
        oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, this.assetDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
        this.adOptionalDownloadDurationMetric.markEnd();
        oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, this.adOptionalDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void onRequiredDownloadCompleted() {
        this.adRequiredDownloadDurationMetric.markEnd();
        oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE, this.adRequiredDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
        onAdReady();
    }

    /* access modifiers changed from: private */
    public final boolean processVmTemplate(C7439HISPj7KHQ7 hISPj7KHQ7, C7449OooOo0 oooOo0) {
        if (oooOo0 == null || hISPj7KHQ7.getStatus() != AdAsset$Status.DOWNLOAD_SUCCESS || hISPj7KHQ7.getLocalPath().length() == 0) {
            return false;
        }
        File file = new File(hISPj7KHQ7.getLocalPath());
        if (!fileIsValid(file, hISPj7KHQ7)) {
            return false;
        }
        File destinationDir = getDestinationDir(oooOo0);
        if (destinationDir == null || !destinationDir.isDirectory()) {
            oOOO0O0O.oO0OO00O.OooO.Companion.e(TAG, "Unable to access Destination Directory");
            return false;
        } else if (hISPj7KHQ7.getFileType() == AdAsset$FileType.ZIP && !unzipFile(file, destinationDir)) {
            return false;
        } else {
            if (oooOo0.omEnabled()) {
                try {
                    this.omInjector.init();
                    this.omInjector.injectJsFiles$vungle_ads_release(destinationDir);
                } catch (Exception e) {
                    C7754OooO0oo oooO0oo = oOOO0O0O.oO0OO00O.OooO.Companion;
                    oooO0oo.e(TAG, "Failed to inject OMSDK: " + e.getMessage());
                    new OmSdkJsError(Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED, C3038OoooO.OooO0Oo(e, new StringBuilder("Failed to inject OMSDK: "))).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
                }
            }
            boolean injectMraidJS = injectMraidJS(destinationDir);
            OooO00o.printDirectoryTree(destinationDir);
            return injectMraidJS;
        }
    }

    private final boolean unzipFile(File file, File file2) {
        ArrayList arrayList = new ArrayList();
        for (C7439HISPj7KHQ7 next : this.adAssets) {
            if (next.getFileType() == AdAsset$FileType.ASSET) {
                arrayList.add(next.getLocalPath());
            }
        }
        try {
            C7757OooOOo oooOOo = C7757OooOOo.INSTANCE;
            String path = file.getPath();
            String path2 = file2.getPath();
            C8255OooO0o0.OooOO0o(path2, "destinationDir.path");
            oooOOo.unzip(path, path2, new C9883BsUTWEAMAI(arrayList));
            if (!new File(file2.getPath(), C7804OooO0Oo.AD_INDEX_FILE_NAME).exists()) {
                new IndexHtmlError(Sdk$SDKError.Reason.INVALID_INDEX_URL, "Failed to retrieve indexFileUrl from the Ad").setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
                return false;
            }
            OooO00o.delete(file);
            return true;
        } catch (Exception e) {
            new TemplateUnzipError(C3038OoooO.OooO0Oo(e, new StringBuilder("Unzip failed: "))).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
    }

    private final VungleError validateAdMetadata(C7449OooOo0 oooOo0) {
        SJowARcXwM adUnit = oooOo0.adUnit();
        if (adUnit != null && adUnit.getSleep() != null) {
            return getErrorInfo(oooOo0);
        }
        String referenceId = this.adRequest.getPlacement().getReferenceId();
        C7449OooOo0 oooOo02 = this.advertisement;
        String str = null;
        if (!C8255OooO0o0.OooO0o(referenceId, oooOo02 != null ? oooOo02.placementId() : null)) {
            StringBuilder sb = new StringBuilder("Requests and responses don't match ");
            C7449OooOo0 oooOo03 = this.advertisement;
            if (oooOo03 != null) {
                str = oooOo03.placementId();
            }
            return new AdResponseEmptyError(OooOOO0.OooO0OO(sb, str, '.'));
        }
        VungleError templateError = getTemplateError(oooOo0);
        if (templateError != null) {
            return templateError;
        }
        if (oooOo0.hasExpired()) {
            return new AdExpiredError("The ad markup has expired for playback.");
        }
        String eventId = oooOo0.eventId();
        if (eventId == null || eventId.length() == 0) {
            return new InvalidEventIdError("Event id is invalid.");
        }
        return null;
    }

    public final void cancel() {
        ((AssetDownloader) this.downloader).cancelAll();
    }

    @NotNull
    public final AdRequest getAdRequest() {
        return this.adRequest;
    }

    @Nullable
    public final C7449OooOo0 getAdvertisement$vungle_ads_release() {
        return this.advertisement;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final C7753OooO0oO getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    @NotNull
    public final OooOO0O getPathProvider() {
        return this.pathProvider;
    }

    @NotNull
    public final C7768HISPj7KHQ7 getSdkExecutors() {
        return this.sdkExecutors;
    }

    @NotNull
    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    public final void handleAdMetaData$vungle_ads_release(@NotNull C7449OooOo0 oooOo0, @Nullable C7843OoooO ooooO) {
        List<String> loadAdUrls;
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        this.advertisement = oooOo0;
        oooOo0.setLogEntry$vungle_ads_release(this.logEntry);
        C7753OooO0oO oooO0oO = this.logEntry;
        if (oooO0oO != null) {
            oooO0oO.setEventId$vungle_ads_release(oooOo0.eventId());
        }
        C7753OooO0oO oooO0oO2 = this.logEntry;
        if (oooO0oO2 != null) {
            oooO0oO2.setCreativeId$vungle_ads_release(oooOo0.getCreativeId());
        }
        C7753OooO0oO oooO0oO3 = this.logEntry;
        if (oooO0oO3 != null) {
            oooO0oO3.setAdSource$vungle_ads_release(oooOo0.getAdSource());
        }
        C7753OooO0oO oooO0oO4 = this.logEntry;
        if (oooO0oO4 != null) {
            oooO0oO4.setMediationName$vungle_ads_release(oooOo0.getMediationName());
        }
        C7753OooO0oO oooO0oO5 = this.logEntry;
        if (oooO0oO5 != null) {
            oooO0oO5.setVmVersion$vungle_ads_release(oooOo0.getViewMasterVersion());
        }
        o000000 config = oooOo0.config();
        if (config != null) {
            ConfigManager.INSTANCE.initWithConfig$vungle_ads_release(this.context, config, false, ooooO);
        }
        VungleError validateAdMetadata = validateAdMetadata(oooOo0);
        if (validateAdMetadata != null) {
            onAdLoadFailed(validateAdMetadata.setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        File destinationDir = getDestinationDir(oooOo0);
        if (destinationDir == null || !destinationDir.isDirectory() || !destinationDir.exists()) {
            Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.ASSET_WRITE_ERROR;
            onAdLoadFailed(new AssetDownloadError(reason, "Invalid directory. " + destinationDir).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        C8218SJowARcXwM HISPj7KHQ7 = kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new BaseAdLoader$handleAdMetaData$$inlined$inject$1(this.context));
        SJowARcXwM adUnit = oooOo0.adUnit();
        if (!(adUnit == null || (loadAdUrls = adUnit.getLoadAdUrls()) == null)) {
            for (String oooO0oO6 : loadAdUrls) {
                oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(m4363handleAdMetaData$lambda6(HISPj7KHQ7), new C8044OooO0oO(oooO0oO6).tpatKey(C7804OooO0Oo.LOAD_AD).withLogEntry(this.logEntry).build(), false, 2, (Object) null);
            }
        }
        if (!this.adAssets.isEmpty()) {
            this.adAssets.clear();
        }
        this.adAssets.addAll(oooOo0.getDownloadableAssets(destinationDir));
        if (this.adAssets.isEmpty()) {
            onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.INVALID_ASSET_URL, "No assets to download.").setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
        } else {
            oOOO0O0O.oOo00o0o.OooO00o.INSTANCE.downloadJs(this.pathProvider, this.downloader, ((R7N8DF4OVS) this.sdkExecutors).getBackgroundExecutor(), new C9884DxDJysLV5r(this), oooOo0);
        }
    }

    public final void loadAd(@NotNull C9885HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "adLoaderCallback");
        this.adLoaderCallback = hISPj7KHQ7;
        ((R7N8DF4OVS) this.sdkExecutors).getBackgroundExecutor().execute(new C6600OooOo00((Object) this, 26));
    }

    public final void onAdLoadFailed(@NotNull VungleError vungleError) {
        C9885HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(vungleError, "error");
        if (!this.notifySuccess.get() && this.notifyFailed.compareAndSet(false, true) && (hISPj7KHQ7 = this.adLoaderCallback) != null) {
            hISPj7KHQ7.onFailure(vungleError);
        }
    }

    public abstract void onAdLoadReady();

    public abstract void requestAd();

    public final void setAdvertisement$vungle_ads_release(@Nullable C7449OooOo0 oooOo0) {
        this.advertisement = oooOo0;
    }

    public final void setLogEntry$vungle_ads_release(@Nullable C7753OooO0oO oooO0oO) {
        this.logEntry = oooO0oO;
    }
}
