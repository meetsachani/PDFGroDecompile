package com.bytedance.sdk.component.adexpress.eV;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.Is.DaZ;
import java.lang.ref.WeakReference;

public class EM {
    private WeakReference<DaZ> Is;

    public EM(DaZ daZ) {
        this.Is = new WeakReference<>(daZ);
    }

    public void Is(DaZ daZ) {
        this.Is = new WeakReference<>(daZ);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<DaZ> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().invokeMethod(str);
        }
    }
}
