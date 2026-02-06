package com.mbridge.msdk.preload.listenter;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

public class a implements PreloadListener {
    WeakReference<PreloadListener> a;

    /* renamed from: b  reason: collision with root package name */
    private int f5778b = 0;
    private boolean c = false;

    public a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.a = new WeakReference<>(preloadListener);
        }
    }

    public boolean a() {
        return this.c;
    }

    public void onPreloadFaild(String str) {
        WeakReference<PreloadListener> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            this.a.get().onPreloadFaild(str);
        }
    }

    public void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            this.a.get().onPreloadSucceed();
        }
    }

    public void a(boolean z) {
        this.c = z;
    }
}
