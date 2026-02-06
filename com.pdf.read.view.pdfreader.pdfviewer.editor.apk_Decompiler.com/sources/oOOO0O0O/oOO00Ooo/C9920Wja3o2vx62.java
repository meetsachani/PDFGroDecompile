package oOOO0O0O.oOo00ooo;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.tasks.Task;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO000O0O.OooOO0O;
import oOOO0O0O.oO00oO0.C7450OooOo0O;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9920Wja3o2vx62 implements C9918DxDJysLV5r {
    @NotNull
    public static final C9919HISPj7KHQ7 Companion = new C9919HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "AndroidPlatform";
    @Nullable
    private C7450OooOo0O advertisingInfo;
    @Nullable
    private String appSetId;
    @Nullable
    private Integer appSetIdScope;
    @NotNull
    private final AudioManager audioManager;
    @NotNull
    private final Context context;
    private final boolean isSideLoaded;
    @NotNull
    private final PowerManager powerManager;
    @NotNull
    private final VungleThreadPoolExecutor uaExecutor;
    @Nullable
    private String userAgent;

    public C9920Wja3o2vx62(@NotNull Context context2, @NotNull VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "uaExecutor");
        this.context = context2;
        this.uaExecutor = vungleThreadPoolExecutor;
        updateAppSetID();
        Object systemService = context2.getSystemService("power");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.powerManager = (PowerManager) systemService;
        Object systemService2 = context2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        C8255OooO0o0.OooOO0O(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService2;
    }

    private final C7450OooOo0O getAmazonAdvertisingInfo() {
        C7450OooOo0O oooOo0O = new C7450OooOo0O();
        try {
            ContentResolver contentResolver = this.context.getContentResolver();
            boolean z = true;
            if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 1) {
                z = false;
            }
            oooOo0O.setLimitAdTracking(z);
            oooOo0O.setAdvertisingId(Settings.Secure.getString(contentResolver, "advertising_id"));
        } catch (Settings.SettingNotFoundException e) {
            OooO.Companion.w(TAG, "Error getting Amazon advertising info: Setting not found.", e);
        } catch (Exception e2) {
            OooO.Companion.w(TAG, "Error getting Amazon advertising info", e2);
        }
        return oooOo0O;
    }

    private final C7450OooOo0O getGoogleAdvertisingInfo() {
        C7450OooOo0O oooOo0O = new C7450OooOo0O();
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.context);
            C8255OooO0o0.OooOO0o(advertisingIdInfo, "getAdvertisingIdInfo(context)");
            oooOo0O.setAdvertisingId(advertisingIdInfo.getId());
            oooOo0O.setLimitAdTracking(advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (NoClassDefFoundError e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Play services Not available: " + e.getLocalizedMessage());
            oooOo0O.setAdvertisingId(Settings.Secure.getString(this.context.getContentResolver(), "advertising_id"));
        } catch (GooglePlayServicesNotAvailableException e2) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            oooO0oo2.e(TAG, "Play services Not available: " + e2.getLocalizedMessage());
        } catch (Exception e3) {
            C7754OooO0oo oooO0oo3 = OooO.Companion;
            oooO0oo3.e(TAG, "Error getting Google advertising info: " + e3.getLocalizedMessage());
        }
        return oooOo0O;
    }

    /* access modifiers changed from: private */
    /* renamed from: getUserAgentLazy$lambda-0  reason: not valid java name */
    public static final void m4454getUserAgentLazy$lambda0(C9920Wja3o2vx62 wja3o2vx62, C1505Wja3o2vx62 wja3o2vx622) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "this$0");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "$consumer");
        C9917BsUTWEAMAI.INSTANCE.getUserAgent(wja3o2vx62.context, wja3o2vx622);
    }

    private final void updateAppSetID() {
        String str = this.appSetId;
        if (str == null || str.length() == 0) {
            try {
                AppSetIdClient client = AppSet.getClient(this.context);
                C8255OooO0o0.OooOO0o(client, "getClient(context)");
                Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
                C8255OooO0o0.OooOO0o(appSetIdInfo, "client.appSetIdInfo");
                appSetIdInfo.addOnSuccessListener(new C4762BsUTWEAMAI(this, 24));
            } catch (NoClassDefFoundError e) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e(TAG, "Required libs to get AppSetID Not available: " + e.getLocalizedMessage());
            } catch (Exception e2) {
                C7754OooO0oo oooO0oo2 = OooO.Companion;
                oooO0oo2.e(TAG, "Error getting AppSetID: " + e2.getLocalizedMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: updateAppSetID$lambda-4  reason: not valid java name */
    public static final void m4455updateAppSetID$lambda4(C9920Wja3o2vx62 wja3o2vx62, AppSetIdInfo appSetIdInfo) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "this$0");
        if (appSetIdInfo != null) {
            wja3o2vx62.appSetId = appSetIdInfo.getId();
            wja3o2vx62.appSetIdScope = Integer.valueOf(appSetIdInfo.getScope());
        }
    }

    @NotNull
    public C7450OooOo0O getAdvertisingInfo() {
        String advertisingId;
        C7450OooOo0O oooOo0O = this.advertisingInfo;
        if (oooOo0O != null && (advertisingId = oooOo0O.getAdvertisingId()) != null && advertisingId.length() != 0) {
            return oooOo0O;
        }
        C7450OooOo0O amazonAdvertisingInfo = C8337OooOOo0.o00Oo0(Build.MANUFACTURER, "Amazon", true) ? getAmazonAdvertisingInfo() : getGoogleAdvertisingInfo();
        this.advertisingInfo = amazonAdvertisingInfo;
        return amazonAdvertisingInfo;
    }

    @Nullable
    public String getAppSetId() {
        return this.appSetId;
    }

    @Nullable
    public Integer getAppSetIdScope() {
        return this.appSetIdScope;
    }

    public long getBuildTime() {
        return Build.TIME;
    }

    @NotNull
    public String getCarrierName() {
        String carrierName$vungle_ads_release = Companion.getCarrierName$vungle_ads_release(this.context);
        C8255OooO0o0.OooOO0o(carrierName$vungle_ads_release, "getCarrierName(context)");
        return carrierName$vungle_ads_release;
    }

    public long getLastBootTime() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    public long getOSInstallationTime() {
        long j;
        try {
            j = Result.m4391constructorimpl(Long.valueOf((Build.VERSION.SDK_INT >= 33 ? this.context.getPackageManager().getPackageInfo("android", PackageManager.PackageInfoFlags.of(0)) : this.context.getPackageManager().getPackageInfo("android", 0)).firstInstallTime));
        } catch (Throwable th) {
            j = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        Throwable r1 = Result.m4394exceptionOrNullimpl(j);
        if (r1 != null) {
            if (r1 instanceof PackageManager.NameNotFoundException) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e(TAG, "Error getting OS installation time: " + ((PackageManager.NameNotFoundException) r1).getLocalizedMessage());
            }
            j = -1L;
        }
        return ((Number) j).longValue();
    }

    @Nullable
    public String getUserAgent() {
        String str = this.userAgent;
        return str == null ? System.getProperty("http.agent") : str;
    }

    public void getUserAgentLazy(@NotNull C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "consumer");
        this.uaExecutor.execute(new OooOO0O(11, this, wja3o2vx62));
    }

    public float getVolumeLevel() {
        try {
            return ((float) this.audioManager.getStreamVolume(3)) / ((float) this.audioManager.getStreamMaxVolume(3));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public boolean isBatterySaverEnabled() {
        return this.powerManager.isPowerSaveMode();
    }

    public boolean isSdCardPresent() {
        try {
            return C8255OooO0o0.OooO0o(Environment.getExternalStorageState(), "mounted");
        } catch (Exception e) {
            OooO.Companion.e(TAG, "Acquiring external storage state failed", e);
            return false;
        }
    }

    public boolean isSideLoaded() {
        return this.isSideLoaded;
    }

    public boolean isSilentModeEnabled() {
        try {
            return this.audioManager.getRingerMode() == 0 || this.audioManager.getRingerMode() == 1;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isSoundEnabled() {
        try {
            return this.audioManager.getStreamVolume(3) > 0;
        } catch (Exception unused) {
            return true;
        }
    }

    public void setUserAgent(@Nullable String str) {
        this.userAgent = str;
    }
}
