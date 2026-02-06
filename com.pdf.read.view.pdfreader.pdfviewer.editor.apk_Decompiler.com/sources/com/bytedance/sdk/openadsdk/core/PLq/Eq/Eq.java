package com.bytedance.sdk.openadsdk.core.PLq.Eq;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.PLq.Is.Is;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class Eq {
    @NonNull
    private final List<String> Is;
    @NonNull
    private final Map<vDE, String> vDE;

    public Eq(@NonNull List<String> list) {
        this.Is = list;
        HashMap hashMap = new HashMap();
        this.vDE = hashMap;
        hashMap.put(vDE.CACHEBUSTING, vDE());
    }

    @NonNull
    private String vDE() {
        return String.format(Locale.US, "%08d", new Object[]{Long.valueOf(Math.round(Math.random() * 1.0E8d))});
    }

    @NonNull
    public List<String> Is() {
        ArrayList arrayList = new ArrayList();
        for (String next : this.Is) {
            if (!TextUtils.isEmpty(next)) {
                for (vDE vde : vDE.values()) {
                    String str = this.vDE.get(vde);
                    if (str == null) {
                        str = "";
                    }
                    next = next.replaceAll("\\[" + vde.name() + "\\]", str);
                }
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NonNull
    private String vDE(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % TimeUnit.HOURS.toMinutes(1)), Long.valueOf(timeUnit.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1)), Long.valueOf(j % 1000)});
    }

    @NonNull
    public Eq Is(@Nullable Is is) {
        if (is != null) {
            this.vDE.put(vDE.ERRORCODE, is.Is());
        }
        return this;
    }

    @NonNull
    public Eq Is(@Nullable long j) {
        if (j >= 0) {
            String vDE2 = vDE(j);
            if (!TextUtils.isEmpty(vDE2)) {
                this.vDE.put(vDE.CONTENTPLAYHEAD, vDE2);
            }
        }
        return this;
    }

    @NonNull
    public Eq Is(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, C.UTF8_NAME);
            } catch (Throwable unused) {
            }
            this.vDE.put(vDE.ASSETURI, str);
        }
        return this;
    }
}
