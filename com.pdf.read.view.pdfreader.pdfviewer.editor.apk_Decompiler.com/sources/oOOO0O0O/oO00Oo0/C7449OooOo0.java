package oOOO0O0O.oO00oO0;

import com.ironsource.vc;
import com.vungle.ads.internal.model.AdAsset$FileType;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import kotlinx.serialization.HISPj7KHQ7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.DxDJysLV5r;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOOOO;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO0.C8631OooOO0;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO00.o00O0O;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OooOo0  reason: case insensitive filesystem */
public final class C7449OooOo0 {
    @NotNull
    public static final OooO0OO Companion = new OooO0OO((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String FILE_SCHEME = "file://";
    @NotNull
    public static final String INCENTIVIZED_BODY_TEXT = "INCENTIVIZED_BODY_TEXT";
    @NotNull
    public static final String INCENTIVIZED_CLOSE_TEXT = "INCENTIVIZED_CLOSE_TEXT";
    @NotNull
    public static final String INCENTIVIZED_CONTINUE_TEXT = "INCENTIVIZED_CONTINUE_TEXT";
    @NotNull
    public static final String INCENTIVIZED_TITLE_TEXT = "INCENTIVIZED_TITLE_TEXT";
    @NotNull
    public static final String KEY_TEMPLATE = "template";
    @NotNull
    public static final String KEY_VM = "vmURL";
    @NotNull
    public static final String TPAT_CLICK_COORDINATES_URLS = "video.clickCoordinates";
    @NotNull
    private static final String UNKNOWN = "unknown";
    @Nullable
    private eyd3OXAZgV adConfig;
    @Nullable
    private final List<OooO0o> ads;
    @Nullable
    private File assetDirectory;
    private boolean assetsFullyDownloaded;
    @Nullable
    private final o000000 config;
    @NotNull
    private Map<String, String> incentivizedTextSettings;
    @Nullable
    private C7753OooO0oO logEntry;
    @NotNull
    private ConcurrentHashMap<String, String> mraidFiles;

    public C7449OooOo0() {
        this((List) null, (o000000) null, 3, (C8263OyIbF7L6XB) null);
    }

    private final String complexReplace(String str, String str2, String str3) {
        String quote = Pattern.quote(str2);
        C8255OooO0o0.OooOO0o(quote, "quote(oldValue)");
        return new Regex(quote).replace((CharSequence) str, valueOrEmpty(str3));
    }

    private final OooO0o getAd() {
        List<OooO0o> list = this.ads;
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        return list.get(0);
    }

    public static /* synthetic */ void getAdConfig$annotations() {
    }

    private final SJowARcXwM getAdMarkup() {
        OooO0o ad = getAd();
        if (ad != null) {
            return ad.getAdMarkup();
        }
        return null;
    }

    private static /* synthetic */ void getAds$annotations() {
    }

    public static /* synthetic */ void getAssetDirectory$annotations() {
    }

    private static /* synthetic */ void getConfig$annotations() {
    }

    public static /* synthetic */ void getIncentivizedTextSettings$annotations() {
    }

    public static /* synthetic */ void getLogEntry$vungle_ads_release$annotations() {
    }

    private static /* synthetic */ void getMraidFiles$annotations() {
    }

    public static /* synthetic */ List getTpatUrls$default(C7449OooOo0 oooOo0, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return oooOo0.getTpatUrls(str, str2, str3);
    }

    private final String valueOrEmpty(String str) {
        return str == null ? "" : str;
    }

    public static final void write$Self(@NotNull C7449OooOo0 oooOo0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooOo0, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooOo0.ads != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, new C8643DxDJysLV5r(C7440OooO0Oo.INSTANCE), oooOo0.ads);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooOo0.config != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C7479Ooooo0o.INSTANCE, oooOo0.config);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || !C8255OooO0o0.OooO0o(oooOo0.mraidFiles, new ConcurrentHashMap())) {
            C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(ConcurrentHashMap.class);
            o00O0O o00o0o = o00O0O.HISPj7KHQ7;
            wja3o2vx62.cWbN6pumKk(serialDescriptor, 2, new HISPj7KHQ7(Wja3o2vx62, new KSerializer[]{o00o0o, o00o0o}), oooOo0.mraidFiles);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || !C8255OooO0o0.OooO0o(oooOo0.incentivizedTextSettings, new HashMap())) {
            o00O0O o00o0o2 = o00O0O.HISPj7KHQ7;
            wja3o2vx62.cWbN6pumKk(serialDescriptor, 3, new Oooo0(o00o0o2, o00o0o2), oooOo0.incentivizedTextSettings);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooOo0.assetsFullyDownloaded) {
            wja3o2vx62.OooOOOo(serialDescriptor, 4, oooOo0.assetsFullyDownloaded);
        }
    }

    public final int adHeight() {
        BsUTWEAMAI adSizeInfo;
        Integer height;
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup == null || (adSizeInfo = adMarkup.getAdSizeInfo()) == null || (height = adSizeInfo.getHeight()) == null) {
            return 0;
        }
        return height.intValue();
    }

    public final boolean adLoadOptimizationEnabled() {
        Boolean adLoadOptimizationEnabled;
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup == null || (adLoadOptimizationEnabled = adMarkup.getAdLoadOptimizationEnabled()) == null) {
            return true;
        }
        return adLoadOptimizationEnabled.booleanValue();
    }

    @Nullable
    public final SJowARcXwM adUnit() {
        return getAdMarkup();
    }

    public final int adWidth() {
        BsUTWEAMAI adSizeInfo;
        Integer width;
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup == null || (adSizeInfo = adMarkup.getAdSizeInfo()) == null || (width = adSizeInfo.getWidth()) == null) {
            return 0;
        }
        return width.intValue();
    }

    @Nullable
    public final String advAppId() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getAdvAppId();
        }
        return null;
    }

    @Nullable
    public final o000000 config() {
        return this.config;
    }

    @NotNull
    public final DxDJysLV5r createMRAIDArgs() {
        Map<String, String> mRAIDArgsInMap = getMRAIDArgsInMap();
        C8631OooOO0 oooOO0 = new C8631OooOO0();
        for (Map.Entry next : mRAIDArgsInMap.entrySet()) {
            C9591OooOO0o.Oooo00o(oooOO0, (String) next.getKey(), (String) next.getValue());
        }
        return oooOO0.HISPj7KHQ7();
    }

    @Nullable
    public final String eventId() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getId();
        }
        return null;
    }

    @Nullable
    public final eyd3OXAZgV getAdConfig() {
        return this.adConfig;
    }

    @Nullable
    public final String getAdSource() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getAdSource();
        }
        return null;
    }

    @Nullable
    public final File getAssetDirectory() {
        return this.assetDirectory;
    }

    public final boolean getAssetsFullyDownloaded() {
        return this.assetsFullyDownloaded;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getCreativeId();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getCreativeId() {
        /*
            r1 = this;
            oOOO0O0O.oO00oO0.SJowARcXwM r0 = r1.getAdMarkup()
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = r0.getCreativeId()
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = "unknown"
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7449OooOo0.getCreativeId():java.lang.String");
    }

    @NotNull
    public final List<C7439HISPj7KHQ7> getDownloadableAssets(@NotNull File file) {
        OooO templateSettings;
        Map<String, OooO0O0> cacheableReplacements;
        String templateURL;
        String vmURL;
        File file2 = file;
        C8255OooO0o0.OooOOO0(file2, "dir");
        this.assetDirectory = file2;
        ArrayList arrayList = new ArrayList();
        if (!isNativeTemplateType()) {
            SJowARcXwM adMarkup = getAdMarkup();
            if (adMarkup == null || (vmURL = adMarkup.getVmURL()) == null) {
                SJowARcXwM adMarkup2 = getAdMarkup();
                if (!(adMarkup2 == null || (templateURL = adMarkup2.getTemplateURL()) == null || !OooO00o.INSTANCE.isValidUrl(templateURL))) {
                    String absolutePath = new File(file2, "template").getAbsolutePath();
                    C8255OooO0o0.OooOO0o(absolutePath, vc.c.c);
                    arrayList.add(new C7439HISPj7KHQ7("template", templateURL, absolutePath, AdAsset$FileType.ZIP, true));
                }
            } else if (OooO00o.INSTANCE.isValidUrl(vmURL)) {
                String absolutePath2 = new File(file2, C7804OooO0Oo.AD_INDEX_FILE_NAME).getAbsolutePath();
                C8255OooO0o0.OooOO0o(absolutePath2, vc.c.c);
                arrayList.add(new C7439HISPj7KHQ7(KEY_VM, vmURL, absolutePath2, AdAsset$FileType.ASSET, true));
            }
        }
        SJowARcXwM adMarkup3 = getAdMarkup();
        if (!(adMarkup3 == null || (templateSettings = adMarkup3.getTemplateSettings()) == null || (cacheableReplacements = templateSettings.getCacheableReplacements()) == null)) {
            for (Map.Entry next : cacheableReplacements.entrySet()) {
                OooO0O0 oooO0O0 = (OooO0O0) next.getValue();
                if (oooO0O0.getUrl() != null) {
                    OooO00o oooO00o = OooO00o.INSTANCE;
                    if (oooO00o.isValidUrl(oooO0O0.getUrl())) {
                        Boolean required = oooO0O0.getRequired();
                        boolean booleanValue = (!isNativeTemplateType() && adLoadOptimizationEnabled()) ? !isCacheableAssetsRequired() ? false : required != null ? required.booleanValue() : false : true;
                        String absolutePath3 = new File(file2, oooO00o.guessFileName(oooO0O0.getUrl(), oooO0O0.getExtension())).getAbsolutePath();
                        String url = oooO0O0.getUrl();
                        C8255OooO0o0.OooOO0o(absolutePath3, vc.c.c);
                        arrayList.add(new C7439HISPj7KHQ7((String) next.getKey(), url, absolutePath3, AdAsset$FileType.ASSET, booleanValue));
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            OooOOOO.o0ooOoO(arrayList, new OooOo00());
        }
        return arrayList;
    }

    @NotNull
    public final Map<String, String> getIncentivizedTextSettings() {
        return this.incentivizedTextSettings;
    }

    @Nullable
    public final C7753OooO0oO getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    @NotNull
    public final Map<String, String> getMRAIDArgsInMap() {
        OooO templateSettings;
        Map<String, OooO0O0> cacheableReplacements;
        OooO templateSettings2;
        Map<String, String> normalReplacements;
        SJowARcXwM adMarkup = getAdMarkup();
        if ((adMarkup != null ? adMarkup.getTemplateSettings() : null) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            SJowARcXwM adMarkup2 = getAdMarkup();
            if (!(adMarkup2 == null || (templateSettings2 = adMarkup2.getTemplateSettings()) == null || (normalReplacements = templateSettings2.getNormalReplacements()) == null)) {
                linkedHashMap.putAll(normalReplacements);
            }
            SJowARcXwM adMarkup3 = getAdMarkup();
            if (!(adMarkup3 == null || (templateSettings = adMarkup3.getTemplateSettings()) == null || (cacheableReplacements = templateSettings.getCacheableReplacements()) == null)) {
                for (Map.Entry next : cacheableReplacements.entrySet()) {
                    String url = ((OooO0O0) next.getValue()).getUrl();
                    if (url != null) {
                        linkedHashMap.put(next.getKey(), url);
                    }
                }
            }
            if (!this.mraidFiles.isEmpty()) {
                linkedHashMap.putAll(this.mraidFiles);
            }
            if (!this.incentivizedTextSettings.isEmpty()) {
                linkedHashMap.putAll(this.incentivizedTextSettings);
            }
            return linkedHashMap;
        }
        throw new IllegalArgumentException("Advertisement does not have MRAID Arguments!".toString());
    }

    @Nullable
    public final String getMediationName() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getMediationName();
        }
        return null;
    }

    public final int getShowCloseDelay(@Nullable Boolean bool) {
        Integer showClose;
        Integer showCloseIncentivized;
        if (C8255OooO0o0.OooO0o(bool, Boolean.TRUE)) {
            SJowARcXwM adMarkup = getAdMarkup();
            if (adMarkup == null || (showCloseIncentivized = adMarkup.getShowCloseIncentivized()) == null) {
                return 0;
            }
            return showCloseIncentivized.intValue() * 1000;
        }
        SJowARcXwM adMarkup2 = getAdMarkup();
        if (adMarkup2 == null || (showClose = adMarkup2.getShowClose()) == null) {
            return 0;
        }
        return showClose.intValue() * 1000;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0035, code lost:
        r0 = r0.getTpat();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.lang.String> getTpatUrls(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.Nullable java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            oOOO0O0O.oO00oO0.SJowARcXwM r0 = r5.getAdMarkup()
            r1 = 0
            if (r0 == 0) goto L_0x002f
            java.util.Map r0 = r0.getTpat()
            if (r0 == 0) goto L_0x002f
            boolean r0 = r0.containsKey(r6)
            if (r0 != 0) goto L_0x002f
            com.vungle.ads.TpatError r7 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r8 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.INVALID_TPAT_KEY
            java.lang.String r0 = "Arbitrary tpat key: "
            java.lang.String r6 = r0.concat(r6)
            r7.<init>(r8, r6)
            oOOO0O0O.oO0OO00O.OooO0oO r6 = r5.logEntry
            com.vungle.ads.VungleError r6 = r7.setLogEntry$vungle_ads_release(r6)
            r6.logErrorNoReturnValue$vungle_ads_release()
            return r1
        L_0x002f:
            oOOO0O0O.oO00oO0.SJowARcXwM r0 = r5.getAdMarkup()
            if (r0 == 0) goto L_0x0042
            java.util.Map r0 = r0.getTpat()
            if (r0 == 0) goto L_0x0042
            java.lang.Object r0 = r0.get(r6)
            java.util.List r0 = (java.util.List) r0
            goto L_0x0043
        L_0x0042:
            r0 = r1
        L_0x0043:
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x0160
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0050
            goto L_0x0160
        L_0x0050:
            int r1 = r6.hashCode()
            java.lang.String r2 = "{{{vol}}}"
            r3 = 10
            switch(r1) {
                case -2125915830: goto L_0x011f;
                case -747709511: goto L_0x00f1;
                case -132489083: goto L_0x00c2;
                case 1516630125: goto L_0x008f;
                case 1940309120: goto L_0x005d;
                default: goto L_0x005b;
            }
        L_0x005b:
            goto L_0x015f
        L_0x005d:
            java.lang.String r8 = "deeplink.click"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x0067
            goto L_0x015f
        L_0x0067:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r8 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r0, r3)
            r6.<init>(r8)
            java.util.Iterator r8 = r0.iterator()
        L_0x0076:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x008c
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "{{{is_success}}}"
            java.lang.String r0 = r5.complexReplace(r0, r1, r7)
            r6.add(r0)
            goto L_0x0076
        L_0x008c:
            r0 = r6
            goto L_0x015f
        L_0x008f:
            java.lang.String r1 = "ad.close"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0099
            goto L_0x015f
        L_0x0099:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r1 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r0, r3)
            r6.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x00a8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x008c
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "{{{dur}}}"
            java.lang.String r1 = r5.complexReplace(r1, r3, r7)
            java.lang.String r1 = r5.complexReplace(r1, r2, r8)
            r6.add(r1)
            goto L_0x00a8
        L_0x00c2:
            java.lang.String r8 = "ad.loadDuration"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x00cc
            goto L_0x015f
        L_0x00cc:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r8 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r0, r3)
            r6.<init>(r8)
            java.util.Iterator r8 = r0.iterator()
        L_0x00db:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x008c
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "{{{time_dl}}}"
            java.lang.String r0 = r5.complexReplace(r0, r1, r7)
            r6.add(r0)
            goto L_0x00db
        L_0x00f1:
            java.lang.String r8 = "video.length"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x00fa
            goto L_0x015f
        L_0x00fa:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r8 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r0, r3)
            r6.<init>(r8)
            java.util.Iterator r8 = r0.iterator()
        L_0x0109:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x008c
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "{{{vlen}}}"
            java.lang.String r0 = r5.complexReplace(r0, r1, r7)
            r6.add(r0)
            goto L_0x0109
        L_0x011f:
            java.lang.String r1 = "checkpoint.0"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0128
            goto L_0x015f
        L_0x0128:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r1 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r0, r3)
            r6.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x0137:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x008c
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = r5.assetsFullyDownloaded
            r3 = r3 ^ 1
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "{{{remote_play}}}"
            java.lang.String r1 = r5.complexReplace(r1, r4, r3)
            java.lang.String r3 = "{{{carrier}}}"
            java.lang.String r1 = r5.complexReplace(r1, r3, r7)
            java.lang.String r1 = r5.complexReplace(r1, r2, r8)
            r6.add(r1)
            goto L_0x0137
        L_0x015f:
            return r0
        L_0x0160:
            com.vungle.ads.TpatError r7 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r8 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.EMPTY_TPAT_ERROR
            java.lang.String r0 = "Empty tpat key: "
            java.lang.String r6 = r0.concat(r6)
            r7.<init>(r8, r6)
            oOOO0O0O.oO0OO00O.OooO0oO r6 = r5.logEntry
            com.vungle.ads.VungleError r6 = r7.setLogEntry$vungle_ads_release(r6)
            r6.logErrorNoReturnValue$vungle_ads_release()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7449OooOo0.getTpatUrls(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    @Nullable
    public final String getViewMasterVersion() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getVmVersion();
        }
        return null;
    }

    @Nullable
    public final C7448OooOOoo getWebViewSettings() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getWebViewSettings();
        }
        return null;
    }

    @Nullable
    public final List<String> getWinNotifications() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getNotification();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r0.getExpiry();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean hasExpired() {
        /*
            r8 = this;
            oOOO0O0O.oO00oO0.SJowARcXwM r0 = r8.getAdMarkup()
            r1 = 0
            if (r0 == 0) goto L_0x001e
            java.lang.Integer r0 = r0.getExpiry()
            if (r0 == 0) goto L_0x001e
            int r0 = r0.intValue()
            long r2 = (long) r0
            long r4 = java.lang.System.currentTimeMillis()
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x001e
            r1 = 1
        L_0x001e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7449OooOo0.hasExpired():boolean");
    }

    public final boolean heartbeatEnabled() {
        Boolean templateHeartbeatCheck;
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup == null || (templateHeartbeatCheck = adMarkup.getTemplateHeartbeatCheck()) == null) {
            return false;
        }
        return templateHeartbeatCheck.booleanValue();
    }

    public final boolean isCacheableAssetsRequired() {
        Boolean isCacheableAssetsRequired;
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup == null || (isCacheableAssetsRequired = adMarkup.isCacheableAssetsRequired()) == null) {
            return true;
        }
        return isCacheableAssetsRequired.booleanValue();
    }

    public final boolean isClickCoordinatesTrackingEnabled() {
        Boolean clickCoordinatesEnabled;
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup == null || (clickCoordinatesEnabled = adMarkup.getClickCoordinatesEnabled()) == null) {
            return false;
        }
        return clickCoordinatesEnabled.booleanValue();
    }

    public final boolean isCriticalAsset(@NotNull String str) {
        OooO templateSettings;
        Map<String, OooO0O0> cacheableReplacements;
        C8255OooO0o0.OooOOO0(str, "failingUrl");
        if (!isNativeTemplateType()) {
            SJowARcXwM adMarkup = getAdMarkup();
            if (C8255OooO0o0.OooO0o(adMarkup != null ? adMarkup.getTemplateURL() : null, str)) {
                return true;
            }
        }
        SJowARcXwM adMarkup2 = getAdMarkup();
        if (adMarkup2 == null || (templateSettings = adMarkup2.getTemplateSettings()) == null || (cacheableReplacements = templateSettings.getCacheableReplacements()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : cacheableReplacements.entrySet()) {
            if (C8255OooO0o0.OooO0o(((OooO0O0) next.getValue()).getUrl(), str)) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public final boolean isNativeTemplateType() {
        return C8255OooO0o0.OooO0o(templateType(), "native");
    }

    public final boolean omEnabled() {
        OooOOO0 viewAbility;
        C7445OooOOOo om;
        Boolean isEnabled;
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup == null || (viewAbility = adMarkup.getViewAbility()) == null || (om = viewAbility.getOm()) == null || (isEnabled = om.isEnabled()) == null) {
            return false;
        }
        return isEnabled.booleanValue();
    }

    @Nullable
    public final String placementId() {
        OooO0o ad = getAd();
        if (ad != null) {
            return ad.getPlacementReferenceId();
        }
        return null;
    }

    public final void setAdConfig(@Nullable eyd3OXAZgV eyd3oxazgv) {
        this.adConfig = eyd3oxazgv;
    }

    public final void setAssetFullyDownloaded() {
        this.assetsFullyDownloaded = true;
    }

    public final void setAssetsFullyDownloaded(boolean z) {
        this.assetsFullyDownloaded = z;
    }

    public final void setIncentivizedText(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(str, "title");
        C8255OooO0o0.OooOOO0(str2, "body");
        C8255OooO0o0.OooOOO0(str3, "keepWatching");
        C8255OooO0o0.OooOOO0(str4, "close");
        if (str.length() > 0) {
            this.incentivizedTextSettings.put(INCENTIVIZED_TITLE_TEXT, str);
        }
        if (str2.length() > 0) {
            this.incentivizedTextSettings.put(INCENTIVIZED_BODY_TEXT, str2);
        }
        if (str3.length() > 0) {
            this.incentivizedTextSettings.put(INCENTIVIZED_CONTINUE_TEXT, str3);
        }
        if (str4.length() > 0) {
            this.incentivizedTextSettings.put(INCENTIVIZED_CLOSE_TEXT, str4);
        }
    }

    public final void setIncentivizedTextSettings(@NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(map, "<set-?>");
        this.incentivizedTextSettings = map;
    }

    public final void setLogEntry$vungle_ads_release(@Nullable C7753OooO0oO oooO0oO) {
        this.logEntry = oooO0oO;
    }

    @Nullable
    public final String templateType() {
        SJowARcXwM adMarkup = getAdMarkup();
        if (adMarkup != null) {
            return adMarkup.getTemplateType();
        }
        return null;
    }

    public final synchronized void updateAdAssetPath(@Nullable C7439HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7 != null) {
            if (!"template".equals(hISPj7KHQ7.getAdIdentifier())) {
                File file = new File(hISPj7KHQ7.getLocalPath());
                if (file.exists()) {
                    String adIdentifier = hISPj7KHQ7.getAdIdentifier();
                    ConcurrentHashMap<String, String> concurrentHashMap = this.mraidFiles;
                    String put = concurrentHashMap.put(adIdentifier, FILE_SCHEME + file.getPath());
                }
            }
        }
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7449OooOo0(int i, List list, o000000 o000000, ConcurrentHashMap concurrentHashMap, Map map, boolean z, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.ads = null;
        } else {
            this.ads = list;
        }
        if ((i & 2) == 0) {
            this.config = null;
        } else {
            this.config = o000000;
        }
        if ((i & 4) == 0) {
            this.mraidFiles = new ConcurrentHashMap<>();
        } else {
            this.mraidFiles = concurrentHashMap;
        }
        if ((i & 8) == 0) {
            this.incentivizedTextSettings = new HashMap();
        } else {
            this.incentivizedTextSettings = map;
        }
        if ((i & 16) == 0) {
            this.assetsFullyDownloaded = false;
        } else {
            this.assetsFullyDownloaded = z;
        }
        this.adConfig = null;
        this.logEntry = null;
        this.assetDirectory = null;
    }

    public C7449OooOo0(@Nullable List<OooO0o> list, @Nullable o000000 o000000) {
        this.ads = list;
        this.config = o000000;
        this.mraidFiles = new ConcurrentHashMap<>();
        this.incentivizedTextSettings = new HashMap();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7449OooOo0(List list, o000000 o000000, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : o000000);
    }
}
