package com.bytedance.sdk.component.VH;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.VH.rJU;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class eV extends WebView {
    private boolean EM;
    private boolean Eq;
    public long Is = System.currentTimeMillis();
    private boolean eV;
    private Eq rJU;
    private final HashSet<String> vDE = new HashSet<>();

    public eV(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Is();
    }

    private void Is() {
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new rJU.Is());
    }

    private void vDE() {
        if (!this.Eq) {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this);
            }
            setOnClickListener((View.OnClickListener) null);
            setOnTouchListener((View.OnTouchListener) null);
            Iterator<String> it2 = this.vDE.iterator();
            while (it2.hasNext()) {
                super.removeJavascriptInterface(it2.next());
            }
        }
    }

    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (!this.Eq && !this.eV) {
            super.addJavascriptInterface(obj, str);
            this.vDE.add(str);
        }
    }

    public void clearCache(boolean z) {
        if (!this.Eq && !this.eV) {
            super.clearCache(z);
        }
    }

    public void destroy() {
        toString();
        if (!this.Eq) {
            this.Eq = true;
            vDE();
            super.destroy();
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.Eq && !this.eV) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }

    public void goBack() {
        if (!this.Eq && !this.eV) {
            super.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (!this.Eq && !this.eV) {
            super.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (!this.Eq && !this.eV) {
            super.goForward();
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.Eq && !this.eV) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        if (!this.Eq && !this.eV) {
            try {
                super.loadUrl(str);
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
            }
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.EM) {
            destroy();
        }
    }

    public void onDraw(Canvas canvas) {
        if (!this.Eq && !this.eV) {
            super.onDraw(canvas);
        }
    }

    public void onMeasure(int i, int i2) {
        if (this.Eq || this.eV) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onPause() {
        if (!this.Eq && !this.eV) {
            try {
                super.onPause();
            } catch (Exception unused) {
            }
        }
    }

    public void onResume() {
        if (!this.Eq && !this.eV) {
            try {
                super.onResume();
            } catch (Exception unused) {
            }
        }
    }

    public void pauseTimers() {
        if (!this.Eq && !this.eV) {
            super.pauseTimers();
        }
    }

    public void reload() {
        if (!this.Eq && !this.eV) {
            super.reload();
        }
    }

    public void removeJavascriptInterface(String str) {
        if (!this.Eq && !this.eV) {
            super.removeJavascriptInterface(str);
            this.vDE.remove(str);
        }
    }

    public void resumeTimers() {
        if (!this.Eq && !this.eV) {
            super.resumeTimers();
        }
    }

    public void setDestroyOnDetached(boolean z) {
        this.EM = z;
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        Eq eq = this.rJU;
        if (eq == null) {
            super.setOnTouchListener(onTouchListener);
            return;
        }
        eq.Is(onTouchListener);
        super.setOnTouchListener(this.rJU);
    }

    public void setRecycler(boolean z) {
        this.eV = z;
    }

    public void setTouchListenerProxy(Eq eq) {
        this.rJU = eq;
    }

    public void stopLoading() {
        if (!this.Eq && !this.eV) {
            try {
                super.stopLoading();
            } catch (Exception unused) {
            }
        }
    }

    public void loadUrl(String str, Map<String, String> map) {
        if (!this.Eq && !this.eV) {
            try {
                super.loadUrl(str, map);
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
            }
        }
    }

    public eV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Is();
    }
}
