package com.mbridge.msdk.activity;

import android.os.Bundle;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.b;

public class MBCommonActivity extends DomainMBCommonActivity {
    public static final /* synthetic */ int e = 0;
    private boolean d = false;

    public void finish() {
        BrowserView browserView = this.browserView;
        if (browserView != null) {
            browserView.setListener((BrowserView.e) null);
            this.browserView.destroy();
        }
        BrowserView remove = b.a.remove(this.a);
        if (remove != null) {
            remove.setListener((BrowserView.e) null);
            remove.destroy();
        }
        this.d = true;
        super.finish();
    }

    public void onCreate(Bundle bundle) {
        setRequestedOrientation(1);
        super.onCreate(bundle);
    }

    public void onDestroy() {
        super.onDestroy();
        if (!this.d) {
            BrowserView browserView = this.browserView;
            if (browserView != null) {
                browserView.setListener((BrowserView.e) null);
                this.browserView.destroy();
            }
            BrowserView remove = b.a.remove(this.a);
            if (remove != null) {
                remove.setListener((BrowserView.e) null);
                remove.destroy();
            }
        }
    }
}
