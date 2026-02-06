package com.apm.insight.runtime;

import com.apm.insight.e;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.inmobi.commons.core.configs.CrashConfig;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public final class b {
    private static long a = -30000;

    /* renamed from: b  reason: collision with root package name */
    private static File f3234b;

    public static void a(long j) {
        if (j - a >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            a = j;
            try {
                if (f3234b == null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    String j2 = j.j(e.g());
                    f3234b = new File(j2, "apminsight/TrackInfo/" + ((currentTimeMillis - (currentTimeMillis % SignalManager.TWENTY_FOUR_HOURS_MILLIS)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS) + RemoteSettings.FORWARD_SLASH_STRING + e.f());
                }
                f.a(f3234b, String.valueOf(System.currentTimeMillis()), false);
            } catch (IOException unused) {
            }
        }
    }

    public static String a(long j, String str) {
        try {
            String j2 = j.j(e.g());
            return f.a(new File(j2, "apminsight/TrackInfo/" + ((j - (j % SignalManager.TWENTY_FOUR_HOURS_MILLIS)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS) + RemoteSettings.FORWARD_SLASH_STRING + str), "\n");
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    public static void a() {
        File file = new File(j.j(e.g()), "apminsight/TrackInfo/");
        String[] list = file.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            for (int i = 0; i < list.length - 5; i++) {
                f.a(new File(file, list[i]));
            }
        }
    }
}
