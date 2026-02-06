package com.mbridge.msdk.video.dynview;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.dynview.listener.h;
import com.mbridge.msdk.video.dynview.ui.a;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class b {

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f6060b;
    public Map<String, SoftReference<View>> a = new HashMap();

    private b() {
    }

    public static b a() {
        b bVar;
        if (f6060b != null) {
            return f6060b;
        }
        synchronized (b.class) {
            try {
                if (f6060b == null) {
                    f6060b = new b();
                }
                bVar = f6060b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public void a(Context context, List<CampaignEx> list, h hVar, Map<String, Object> map) {
        new a(context, list, hVar, map);
    }

    public void a(c cVar, h hVar) {
        new a(cVar, hVar, new HashMap());
    }

    public void a(c cVar, h hVar, Map<String, Object> map) {
        new a(cVar, hVar, map);
    }
}
