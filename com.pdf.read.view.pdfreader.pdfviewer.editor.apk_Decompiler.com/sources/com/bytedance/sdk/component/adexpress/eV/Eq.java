package com.bytedance.sdk.component.adexpress.eV;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

public class Eq {
    private WeakReference<vDE> Is;

    public Eq(vDE vde) {
        this.Is = new WeakReference<>(vde);
    }

    public void Is(vDE vde) {
        this.Is = new WeakReference<>(vde);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get();
        }
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<vDE> weakReference = this.Is;
        return (weakReference == null || weakReference.get() == null) ? "" : this.Is.get().adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<vDE> weakReference = this.Is;
        return (weakReference == null || weakReference.get() == null) ? "" : this.Is.get().appInfo();
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().changeVideoState(str);
        }
    }

    @JavascriptInterface
    public void chooseAdResult(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().chooseAdResult(str);
        }
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().clickEvent(str);
        }
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().dynamicTrack(str);
        }
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<vDE> weakReference = this.Is;
        return (weakReference == null || weakReference.get() == null) ? "" : this.Is.get().getCurrentVideoState();
    }

    @JavascriptInterface
    public String getData(String str) {
        WeakReference<vDE> weakReference = this.Is;
        return (weakReference == null || weakReference.get() == null) ? "" : this.Is.get().getData(str);
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<vDE> weakReference = this.Is;
        return (weakReference == null || weakReference.get() == null) ? "" : this.Is.get().getTemplateInfo();
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().initRenderFinish();
        }
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().muteVideo(str);
        }
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().renderDidFinish(str);
        }
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().Is(str);
        }
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().skipVideo();
        }
    }

    @JavascriptInterface
    public void videoFrameChanged(String str) {
        WeakReference<vDE> weakReference = this.Is;
        if (weakReference != null && weakReference.get() != null) {
            this.Is.get().videoFrameChanged(str);
        }
    }
}
