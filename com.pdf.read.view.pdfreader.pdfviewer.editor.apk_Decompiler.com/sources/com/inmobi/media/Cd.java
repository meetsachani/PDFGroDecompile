package com.inmobi.media;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.internal.ws.RealWebSocket;

public final class Cd {
    public L3 a;

    /* renamed from: b  reason: collision with root package name */
    public final Bd f4339b = new Bd();

    public Cd(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(webAssetCacheConfig, "webAssetCacheConfig");
        Kb.a((Runnable) new C3429HISPj7KHQ7(webAssetCacheConfig, 19, this, context));
    }

    public final InputStream a(String str, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        L3 l3 = this.a;
        if (l3 != null) {
            try {
                K3 b2 = l3.b(String.valueOf(str.hashCode()));
                if (b2 != null && str.equals(Wc.a(new InputStreamReader(b2.a[0], Wc.f4437b)))) {
                    return b2.a[1];
                }
                if (f5Var != null) {
                    ((C5825g5) f5Var).a("WebAssetLRUCacheHelper", "did not find any valid cache entry for ".concat(str));
                }
                return null;
            } catch (Exception e) {
                if (f5Var != null) {
                    ((C5825g5) f5Var).a("WebAssetLRUCacheHelper", "Failed to read from cache with: " + e.getMessage() + " for " + str);
                }
            }
        } else {
            if (f5Var != null) {
                ((C5825g5) f5Var).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed readFromCache: ".concat(str));
            }
            return null;
        }
    }

    public static final void a(AdConfig.WebAssetCacheConfig webAssetCacheConfig, Cd cd, Context context) {
        C8255OooO0o0.OooOOO0(webAssetCacheConfig, "$webAssetCacheConfig");
        C8255OooO0o0.OooOOO0(cd, "this$0");
        C8255OooO0o0.OooOOO0(context, "$context");
        try {
            long e = E3.a.e();
            if (e < ((long) webAssetCacheConfig.getMinAvailableDiskSpace())) {
                a(context, e);
                ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(context, "web_asset_file_key"), "cache_enabled", false, false, 4, (Object) null);
                return;
            }
            cd.a(context, webAssetCacheConfig, e);
            ConcurrentHashMap concurrentHashMap2 = C5796e6.f4488b;
            C5796e6.a(C5781d6.a(context, "web_asset_file_key"), "cache_enabled", true, false, 4, (Object) null);
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void a(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig, long j) {
        int i;
        File file = new File(context.getFilesDir(), "inmobiwebassetcache");
        C8255OooO0o0.OooOOO0(webAssetCacheConfig, "webAssetCacheConfig");
        if (j == -1) {
            i = 0;
        } else {
            i = Math.min(webAssetCacheConfig.getCacheSize(), (int) ((j * ((long) webAssetCacheConfig.getCacheSizeToDiskSpaceMaxPercent())) / ((long) 100)));
        }
        long j2 = ((long) i) * RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE * ((long) 1024);
        Bd bd = this.f4339b;
        Pattern pattern = L3.p;
        if (j2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else if (!file2.renameTo(file3)) {
                    throw new IOException();
                }
            }
            L3 l3 = new L3(file, j2, bd);
            if (l3.f4376b.exists()) {
                try {
                    l3.c();
                    l3.b();
                    l3.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(l3.f4376b, true), Wc.a));
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    l3.close();
                    Wc.a(l3.a);
                }
                this.a = l3;
                return;
            }
            file.mkdirs();
            l3 = new L3(file, j2, bd);
            l3.d();
            this.a = l3;
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void a(Context context, long j) {
        Pair pair = new Pair("size", Long.valueOf(j));
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(pair, new Pair("state", Boolean.valueOf(C5781d6.a(context, "web_asset_file_key").a.getBoolean("cache_enabled", false))));
        C5862ic icVar = C5862ic.a;
        C5862ic.b("LowAvailableSpaceForCache", OyIbF7L6XB, C5922mc.SDK);
    }
}
