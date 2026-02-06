package com.google.android.gms.ads.internal.util.client;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.client.zzfv;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbfn;
import com.google.android.gms.internal.ads.zzfoc;
import com.google.android.gms.internal.ads.zzfrw;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzf {
    public static final Handler zza = new zzfrw(Looper.getMainLooper());
    private static final String zzb = AdView.class.getName();
    private static final String zzc = InterstitialAd.class.getName();
    private static final String zzd = AdManagerAdView.class.getName();
    private static final String zze = AdManagerInterstitialAd.class.getName();
    private static final String zzf = zzfoc.class.getName();
    private static final String zzg = AdLoader.class.getName();
    private float zzh = -1.0f;

    public static final int zzA(DisplayMetrics displayMetrics, int i) {
        return Math.round(((float) i) / displayMetrics.density);
    }

    public static final void zzB(Context context, @Nullable String str, String str2, Bundle bundle, boolean z, zze zze2) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        bundle.putString(ne.E, Build.VERSION.RELEASE);
        bundle.putString("api", String.valueOf(Build.VERSION.SDK_INT));
        bundle.putString("appid", applicationContext.getPackageName());
        if (str == null) {
            str = OooOOO0.DxDJysLV5r(GoogleApiAvailabilityLight.getInstance().getApkVersion(context), ".252530000");
        }
        bundle.putString("js", str);
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme(TournamentShareDialogURIBuilder.scheme).path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", "gmob-apps");
        for (String next : bundle.keySet()) {
            appendQueryParameter.appendQueryParameter(next, bundle.getString(next));
        }
        zze2.zza(appendQueryParameter.toString());
    }

    public static final int zzC(Context context, int i) {
        return zzu(context.getResources().getDisplayMetrics(), i);
    }

    @Nullable
    public static final String zzD(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
        if (string == null || zzw()) {
            string = "emulator";
        }
        return zzE(string, SameMD5.TAG);
    }

    @Nullable
    private static String zzE(String str, String str2) {
        int i = 0;
        while (i < 2) {
            try {
                MessageDigest instance = MessageDigest.getInstance(str2);
                instance.update(str.getBytes());
                return String.format(Locale.US, "%032X", new Object[]{new BigInteger(1, instance.digest())});
            } catch (NoSuchAlgorithmException unused) {
                i++;
            } catch (ArithmeticException unused2) {
                return null;
            }
        }
        return null;
    }

    private final JSONArray zzF(Collection collection) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object zzG : collection) {
            zzG(jSONArray, zzG);
        }
        return jSONArray;
    }

    private final void zzG(JSONArray jSONArray, @Nullable Object obj) throws JSONException {
        if (obj instanceof Bundle) {
            jSONArray.put(zzn((Bundle) obj));
        } else if (obj instanceof Map) {
            jSONArray.put(zzo((Map) obj));
        } else if (obj instanceof Collection) {
            jSONArray.put(zzF((Collection) obj));
        } else if (obj instanceof Object[]) {
            jSONArray.put(zzm((Object[]) obj));
        } else {
            jSONArray.put(obj);
        }
    }

    private final void zzH(JSONObject jSONObject, String str, @Nullable Object obj) throws JSONException {
        Boolean[] boolArr;
        Long[] lArr;
        Double[] dArr;
        Integer[] numArr;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzq)).booleanValue()) {
            str = String.valueOf(str);
        }
        if (obj instanceof Bundle) {
            jSONObject.put(str, zzn((Bundle) obj));
        } else if (obj instanceof Map) {
            jSONObject.put(str, zzo((Map) obj));
        } else if (obj instanceof Collection) {
            jSONObject.put(String.valueOf(str), zzF((Collection) obj));
        } else if (obj instanceof Object[]) {
            jSONObject.put(str, zzF(Arrays.asList((Object[]) obj)));
        } else {
            int i = 0;
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    numArr = new Integer[0];
                } else {
                    int length = iArr.length;
                    Integer[] numArr2 = new Integer[length];
                    while (i < length) {
                        numArr2[i] = Integer.valueOf(iArr[i]);
                        i++;
                    }
                    numArr = numArr2;
                }
                jSONObject.put(str, zzm(numArr));
            } else if (obj instanceof double[]) {
                double[] dArr2 = (double[]) obj;
                if (dArr2 == null) {
                    dArr = new Double[0];
                } else {
                    int length2 = dArr2.length;
                    Double[] dArr3 = new Double[length2];
                    while (i < length2) {
                        dArr3[i] = Double.valueOf(dArr2[i]);
                        i++;
                    }
                    dArr = dArr3;
                }
                jSONObject.put(str, zzm(dArr));
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    lArr = new Long[0];
                } else {
                    int length3 = jArr.length;
                    Long[] lArr2 = new Long[length3];
                    while (i < length3) {
                        lArr2[i] = Long.valueOf(jArr[i]);
                        i++;
                    }
                    lArr = lArr2;
                }
                jSONObject.put(str, zzm(lArr));
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    boolArr = new Boolean[0];
                } else {
                    int length4 = zArr.length;
                    Boolean[] boolArr2 = new Boolean[length4];
                    while (i < length4) {
                        boolArr2[i] = Boolean.valueOf(zArr[i]);
                        i++;
                    }
                    boolArr = boolArr2;
                }
                jSONObject.put(str, zzm(boolArr));
            } else {
                jSONObject.put(str, obj);
            }
        }
    }

    private static final void zzI(ViewGroup viewGroup, zzr zzr, @Nullable String str, int i, int i2) {
        if (viewGroup.getChildCount() == 0) {
            Context context = viewGroup.getContext();
            TextView textView = new TextView(context);
            textView.setGravity(17);
            textView.setText(str);
            textView.setTextColor(i);
            textView.setBackgroundColor(i2);
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setBackgroundColor(i);
            int zzC = zzC(context, 3);
            int i3 = zzr.zzf;
            int i4 = zzr.zzc;
            frameLayout.addView(textView, new FrameLayout.LayoutParams(i3 - zzC, i4 - zzC, 17));
            viewGroup.addView(frameLayout, i3, i4);
        }
    }

    public static int zza(Context context, int i) {
        DisplayMetrics displayMetrics;
        Configuration configuration;
        if (context == null) {
            return -1;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null || (configuration = resources.getConfiguration()) == null) {
            return -1;
        }
        int i2 = configuration.orientation;
        if (i == 0) {
            i = i2;
        }
        return i == i2 ? Math.round(((float) displayMetrics.heightPixels) / displayMetrics.density) : Math.round(((float) displayMetrics.widthPixels) / displayMetrics.density);
    }

    @Nullable
    public static ActivityManager.MemoryInfo zzc(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
        } catch (NullPointerException unused) {
            zzo.zzj("Error retrieving the memory information.");
        }
        return memoryInfo;
    }

    public static AdSize zzd(Context context, int i, int i2, int i3) {
        int zza2 = zza(context, i3);
        if (zza2 == -1) {
            return AdSize.INVALID;
        }
        return new AdSize(i, Math.max(Math.min(i > 655 ? Math.round((((float) i) / 728.0f) * 90.0f) : i > 632 ? 81 : i > 526 ? Math.round((((float) i) / 468.0f) * 60.0f) : i > 432 ? 68 : Math.round((((float) i) / 320.0f) * 50.0f), Math.min(90, Math.round(((float) zza2) * 0.15f))), 50));
    }

    public static zzfv zze(Context context, PreloadConfiguration preloadConfiguration, int i) {
        int i2;
        int i3;
        zzm zza2 = zzq.zza.zza(context, preloadConfiguration.getAdRequest().zza());
        int i4 = 1;
        if (i == 1) {
            zza2.zzc.putBoolean("is_sdk_preload", true);
        } else {
            zza2.zzc.putBoolean("zenith_v2", true);
        }
        if (preloadConfiguration.getBufferSize() <= 0) {
            AdFormat adFormat = preloadConfiguration.getAdFormat();
            AdFormat adFormat2 = AdFormat.BANNER;
            int ordinal = adFormat.ordinal();
            if (ordinal == 1) {
                i2 = ((Integer) zzbd.zzc().zzb(zzbde.zzK)).intValue();
            } else if (ordinal == 2) {
                i2 = ((Integer) zzbd.zzc().zzb(zzbde.zzL)).intValue();
            } else if (ordinal != 5) {
                i2 = 1;
            } else {
                i2 = ((Integer) zzbd.zzc().zzb(zzbde.zzJ)).intValue();
            }
        } else {
            i2 = preloadConfiguration.getBufferSize();
        }
        AdFormat adFormat3 = preloadConfiguration.getAdFormat();
        AdFormat adFormat4 = AdFormat.BANNER;
        int ordinal2 = adFormat3.ordinal();
        if (ordinal2 == 1) {
            i3 = ((Integer) zzbd.zzc().zzb(zzbde.zzH)).intValue();
        } else if (ordinal2 == 2) {
            i3 = ((Integer) zzbd.zzc().zzb(zzbde.zzI)).intValue();
        } else if (ordinal2 != 5) {
            i3 = 1;
        } else {
            i3 = ((Integer) zzbd.zzc().zzb(zzbde.zzG)).intValue();
        }
        int max = Math.max(Math.min(i3, 15), 1);
        int ordinal3 = preloadConfiguration.getAdFormat().ordinal();
        if (ordinal3 == 1) {
            i4 = ((Integer) zzbd.zzc().zzb(zzbde.zzN)).intValue();
        } else if (ordinal3 == 2) {
            i4 = ((Integer) zzbd.zzc().zzb(zzbde.zzO)).intValue();
        } else if (ordinal3 == 5) {
            i4 = ((Integer) zzbd.zzc().zzb(zzbde.zzM)).intValue();
        }
        return new zzfv(preloadConfiguration.getAdUnitId(), preloadConfiguration.getAdFormat().getValue(), zza2, Math.max(Math.min(i2, max), Math.min(i4, max)));
    }

    public static zzfv zzf(Context context, PreloadConfiguration preloadConfiguration, AdFormat adFormat) {
        PreloadConfiguration.Builder builder = new PreloadConfiguration.Builder(preloadConfiguration.getAdUnitId(), adFormat);
        builder.setAdRequest(preloadConfiguration.getAdRequest());
        builder.setBufferSize(preloadConfiguration.getBufferSize());
        return zze(context, builder.build(), 2);
    }

    @Nullable
    public static PreloadConfiguration zzg(zzfv zzfv) {
        PreloadConfiguration zzh2 = zzh(zzfv);
        if (zzh2 == null) {
            return null;
        }
        PreloadConfiguration.Builder builder = new PreloadConfiguration.Builder(zzh2.getAdUnitId());
        builder.setAdRequest(zzh2.getAdRequest());
        builder.setBufferSize(zzh2.getBufferSize());
        return builder.build();
    }

    @Nullable
    public static PreloadConfiguration zzh(@NonNull zzfv zzfv) {
        String str = zzfv.zza;
        AdFormat adFormat = AdFormat.getAdFormat(zzfv.zzb);
        if (adFormat == null) {
            return null;
        }
        zzm zzm = zzfv.zzc;
        AdRequest.Builder builder = new AdRequest.Builder();
        List<String> list = zzm.zze;
        if (list != null) {
            for (String addKeyword : list) {
                builder.addKeyword(addKeyword);
            }
        }
        builder.zzc(zzm.zzm);
        Bundle bundle = zzm.zzn;
        for (String next : bundle.keySet()) {
            builder.addCustomTargeting(next, bundle.getString(next));
        }
        builder.setAdString(zzm.zzx);
        String str2 = zzm.zzl;
        if (str2 != null) {
            builder.setContentUrl(str2);
        }
        builder.setNeighboringContentUrls(zzm.zzv);
        builder.setRequestAgent(zzm.zzp);
        AdRequest build = builder.build();
        PreloadConfiguration.Builder builder2 = new PreloadConfiguration.Builder(str, adFormat);
        builder2.setAdRequest(build);
        builder2.setBufferSize(zzfv.zzd);
        return builder2.build();
    }

    public static Object zzi(Map map, Object obj, Object obj2) {
        return map.containsKey(obj) ? map.get(obj) : obj2;
    }

    public static String zzj() {
        UUID randomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(randomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(randomUUID.getMostSignificantBits()).toByteArray();
        String bigInteger = new BigInteger(1, byteArray).toString();
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
                instance.update(byteArray);
                instance.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(instance.digest(), 0, bArr, 0, 8);
                bigInteger = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return bigInteger;
    }

    @Nullable
    public static String zzk(String str) {
        return zzE(str, SameMD5.TAG);
    }

    @Nullable
    public static String zzl(String str) {
        return zzE(str, "SHA-256");
    }

    public static boolean zzt(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith((String) zzbfn.zzd.zze());
    }

    public static final int zzu(DisplayMetrics displayMetrics, int i) {
        return (int) TypedValue.applyDimension(1, (float) i, displayMetrics);
    }

    @Nullable
    public static final String zzv(StackTraceElement[] stackTraceElementArr, String str) {
        int i;
        String str2;
        int i2 = 0;
        while (true) {
            i = i2 + 1;
            if (i >= stackTraceElementArr.length) {
                str2 = null;
                break;
            }
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            String className = stackTraceElement.getClassName();
            if (!"loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) || (!zzb.equalsIgnoreCase(className) && !zzc.equalsIgnoreCase(className) && !zzd.equalsIgnoreCase(className) && !zze.equalsIgnoreCase(className) && !zzf.equalsIgnoreCase(className) && !zzg.equalsIgnoreCase(className))) {
                i2 = i;
            }
        }
        str2 = stackTraceElementArr[i].getClassName();
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            StringBuilder sb = new StringBuilder();
            if (stringTokenizer.hasMoreElements()) {
                sb.append(stringTokenizer.nextToken());
                for (int i3 = 2; i3 > 0 && stringTokenizer.hasMoreElements(); i3--) {
                    sb.append(".");
                    sb.append(stringTokenizer.nextToken());
                }
                str = sb.toString();
            }
            if (str2 == null || str2.contains(str)) {
                return null;
            }
            return str2;
        }
        return null;
    }

    public static final boolean zzw() {
        boolean booleanValue = ((Boolean) zzbd.zzc().zzb(zzbde.zzlQ)).booleanValue();
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        if (str.contains("generic") || str.contains("emulator")) {
            return true;
        }
        return booleanValue && Build.HARDWARE.contains("ranchu");
    }

    public static final boolean zzx(Context context, int i) {
        return GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, i) == 0;
    }

    public static final boolean zzy(Context context) {
        int isGooglePlayServicesAvailable = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE);
        return isGooglePlayServicesAvailable == 0 || isGooglePlayServicesAvailable == 2;
    }

    public static final boolean zzz() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public final int zzb(Context context, int i) {
        if (this.zzh < 0.0f) {
            synchronized (this) {
                try {
                    if (this.zzh < 0.0f) {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        if (windowManager == null) {
                            return 0;
                        }
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        defaultDisplay.getMetrics(displayMetrics);
                        this.zzh = displayMetrics.density;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Math.round(((float) i) / this.zzh);
    }

    public final JSONArray zzm(Object[] objArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object zzG : objArr) {
            zzG(jSONArray, zzG);
        }
        return jSONArray;
    }

    public final JSONObject zzn(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String next : bundle.keySet()) {
            zzH(jSONObject, next, bundle.get(next));
        }
        return jSONObject;
    }

    public final JSONObject zzo(Map map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                zzH(jSONObject, str, map.get(str));
            }
            return jSONObject;
        } catch (ClassCastException e) {
            throw new JSONException("Could not convert map to JSON: ".concat(String.valueOf(e.getMessage())));
        }
    }

    public final JSONObject zzp(@Nullable Bundle bundle, JSONObject jSONObject) {
        if (bundle == null) {
            return null;
        }
        try {
            return zzn(bundle);
        } catch (JSONException e) {
            zzo.zzh("Error converting Bundle to JSON", e);
            return null;
        }
    }

    public final void zzq(ViewGroup viewGroup, zzr zzr, @Nullable String str, @Nullable String str2) {
        if (str2 != null) {
            zzo.zzj(str2);
        }
        zzI(viewGroup, zzr, str, -65536, -16777216);
    }

    public final void zzr(ViewGroup viewGroup, zzr zzr, @Nullable String str) {
        zzI(viewGroup, zzr, "Ads by Google", -16777216, -1);
    }

    public final void zzs(Context context, @Nullable String str, String str2, Bundle bundle, boolean z) {
        zzB(context, str, "gmob-apps", bundle, true, new zzc(this, context));
    }
}
