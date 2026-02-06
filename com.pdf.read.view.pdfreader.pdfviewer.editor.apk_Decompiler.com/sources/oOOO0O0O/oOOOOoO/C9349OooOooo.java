package oOOO0O0O.oOOOOoo;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import com.ironsource.ne;
import java.util.HashMap;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7548eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOOOOoo.OooOooo  reason: case insensitive filesystem */
public final class C9349OooOooo {
    private final ActivityManager activityManager;
    private final Context context;

    public C9349OooOooo(Context context2) {
        this.context = context2;
        this.activityManager = (ActivityManager) context2.getSystemService("activity");
    }

    public static Locale HISPj7KHQ7(Context context2) {
        return context2.getResources().getConfiguration().getLocales().get(0);
    }

    public final HashMap Wja3o2vx62() {
        HashMap hashMap = new HashMap();
        String str = Build.VERSION.RELEASE;
        if (!"unknown".equals(str)) {
            boolean eyd3OXAZgV = C7545DxDJysLV5r.eyd3OXAZgV(str);
        }
        int i = Build.VERSION.SDK_INT;
        Locale locale = Locale.US;
        String OyIbF7L6XB = OooOOO0.OyIbF7L6XB(str, RemoteSettings.FORWARD_SLASH_STRING, i);
        String str2 = Build.MODEL;
        boolean z = true;
        boolean z2 = "unknown".equals(str2) || C7545DxDJysLV5r.eyd3OXAZgV(str2);
        String str3 = Build.DEVICE;
        if (!"unknown".equals(str3) && !C7545DxDJysLV5r.eyd3OXAZgV(str3)) {
            z = false;
        }
        String str4 = "";
        if (z2 && z) {
            str2 = str4;
        } else if (!str2.equals(str3)) {
            str2 = C0810OooO0o.OooO0oo(str2, RemoteSettings.FORWARD_SLASH_STRING, str3);
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(memoryInfo);
        C7543eyd3OXAZgV.Wja3o2vx62("DeviceInfo", "Using getTotalMemoryApi() to determine memory", new Object[0]);
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(memoryInfo2);
        long j = memoryInfo2.totalMem - memoryInfo.availMem;
        C7543eyd3OXAZgV.Wja3o2vx62("DeviceInfo", "Using getTotalMemoryApi() to determine memory", new Object[0]);
        ActivityManager.MemoryInfo memoryInfo3 = new ActivityManager.MemoryInfo();
        this.activityManager.getMemoryInfo(memoryInfo3);
        long j2 = memoryInfo3.totalMem;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        long blockCountLong2 = statFs2.getBlockCountLong() * statFs2.getBlockSizeLong();
        StatFs statFs3 = new StatFs(Environment.getDataDirectory().getPath());
        long availableBlocksLong = blockCountLong2 - (statFs3.getAvailableBlocksLong() * statFs3.getBlockSizeLong());
        Intent registerReceiver = this.context.getApplicationContext().registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
        String Wja3o2vx62 = C7548eyd3OXAZgV.Wja3o2vx62(Locale.getDefault());
        String str5 = Build.MANUFACTURER;
        if (!"unknown".equals(str5) && !C7545DxDJysLV5r.eyd3OXAZgV(str5)) {
            str4 = str5;
        }
        if (!C7545DxDJysLV5r.eyd3OXAZgV(OyIbF7L6XB)) {
            hashMap.put(ne.E, OyIbF7L6XB);
        }
        if (!C7545DxDJysLV5r.eyd3OXAZgV(str2)) {
            hashMap.put("model", str2);
        }
        if (j != -1) {
            hashMap.put("memory_used", String.valueOf(j / 1048576));
        }
        if (j2 != -1) {
            hashMap.put("memory_total", String.valueOf(j2 / 1048576));
        }
        if (blockCountLong != -1) {
            hashMap.put("disk_total", String.valueOf(blockCountLong / 1048576));
        }
        if (availableBlocksLong != -1) {
            hashMap.put("disk_used", String.valueOf(availableBlocksLong / 1048576));
        }
        if (intExtra != -1) {
            hashMap.put("battery_level", String.valueOf(intExtra));
        }
        if (!C7545DxDJysLV5r.eyd3OXAZgV(Wja3o2vx62)) {
            hashMap.put("sys_locale", Wja3o2vx62);
        }
        if (!C7545DxDJysLV5r.eyd3OXAZgV(str4)) {
            hashMap.put("manufacturer", str4);
        }
        hashMap.put(ne.G, d9.d);
        return hashMap;
    }
}
