package com.inmobi.media;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import com.facebook.internal.C3570OooOOo0;
import oOOO0O0O.o0oo0OOO.C6538OooOo;
import oOOO0O0O.o0oo0OOO.C6543OooOoO;
import oOOO0O0O.o0oo0OOO.C6544OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Ua extends WebChromeClient {
    public final /* synthetic */ Ya a;

    public Ua(Ya ya) {
        this.a = ya;
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public static final void b(JsResult jsResult, DialogInterface dialogInterface, int i) {
        C8255OooO0o0.OooOOO0(jsResult, "$result");
        jsResult.confirm();
    }

    public static final void c(JsResult jsResult, DialogInterface dialogInterface, int i) {
        C8255OooO0o0.OooOOO0(jsResult, "$result");
        jsResult.cancel();
    }

    public final Bitmap getDefaultVideoPoster() {
        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
        return defaultVideoPoster == null ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : defaultVideoPoster;
    }

    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        C8255OooO0o0.OooOOO0(consoleMessage, "cm");
        String str = consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId();
        C5810f5 f5Var = this.a.i;
        if (f5Var == null) {
            return true;
        }
        String str2 = Ya.P0;
        ((C5825g5) f5Var).c(str2, C5886k6.a(str2, "access$getTAG$cp(...)", "Console message:", str));
        return true;
    }

    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        C8255OooO0o0.OooOOO0(str, "origin");
        C8255OooO0o0.OooOOO0(callback, "callback");
        if (this.a.k.get() != null) {
            new AlertDialog.Builder((Context) this.a.k.get()).setTitle("Location Permission").setMessage("Allow location access").setPositiveButton(17039370, new C6543OooOoO(callback, str, 0)).setNegativeButton(17039360, new C6543OooOoO(callback, str, 1)).create().show();
        }
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    public final void onHideCustomView() {
        a();
        super.onHideCustomView();
    }

    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(jsResult, "result");
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str3 = Ya.P0;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str3, "jsAlert called with: " + str2 + str);
        }
        if (!Ya.a(this.a, jsResult)) {
            return true;
        }
        Activity fullScreenActivity = this.a.getFullScreenActivity();
        if (fullScreenActivity != null) {
            new AlertDialog.Builder(fullScreenActivity).setMessage(str2).setTitle(str).setPositiveButton(17039370, new C6538OooOo(jsResult, 2)).setCancelable(false).create().show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(jsResult, "result");
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str3 = Ya.P0;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str3, "jsConfirm called with: " + str2 + str);
        }
        if (!Ya.a(this.a, jsResult)) {
            return true;
        }
        if (this.a.getFullScreenActivity() != null) {
            new AlertDialog.Builder(this.a.getFullScreenActivity()).setMessage(str2).setPositiveButton(17039370, new C6538OooOo(jsResult, 0)).setNegativeButton(17039360, new C6538OooOo(jsResult, 1)).create().show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C8255OooO0o0.OooOOO0(webView, "view");
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(str3, "defaultValue");
        C8255OooO0o0.OooOOO0(jsPromptResult, "result");
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str4 = Ya.P0;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str4, "jsPrompt called with: " + str2 + str);
        }
        if (!Ya.a(this.a, (JsResult) jsPromptResult)) {
            return true;
        }
        if (this.a.getFullScreenActivity() != null) {
            return false;
        }
        jsPromptResult.cancel();
        return true;
    }

    public final void onProgressChanged(WebView webView, int i) {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            ((C5825g5) f5Var).c(str, C6075x8.a(str, "access$getTAG$cp(...)", "webview progress changed - ", i));
        }
        super.onProgressChanged(webView, i);
    }

    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(customViewCallback, "callback");
        if (this.a.k.get() != null) {
            Ya ya = this.a;
            ya.I = view;
            ya.J = customViewCallback;
            view.setOnTouchListener(new C3570OooOOo0(3));
            Activity activity = (Activity) this.a.k.get();
            FrameLayout frameLayout = activity != null ? (FrameLayout) activity.findViewById(16908290) : null;
            View view2 = this.a.I;
            if (view2 != null) {
                view2.setBackgroundColor(-16777216);
            }
            if (frameLayout != null) {
                frameLayout.addView(this.a.I, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
            }
            View view3 = this.a.I;
            if (view3 != null) {
                view3.requestFocus();
            }
            Ya ya2 = this.a;
            View view4 = ya2.I;
            C6544OooOoO0 oooOoO0 = new C6544OooOoO0(ya2, this);
            if (view4 != null) {
                view4.setOnKeyListener(oooOoO0);
            }
            if (view4 != null) {
                view4.setFocusable(true);
            }
            if (view4 != null) {
                view4.setFocusableInTouchMode(true);
            }
            if (view4 != null) {
                view4.requestFocus();
            }
        }
    }

    public static final void a(JsResult jsResult, DialogInterface dialogInterface, int i) {
        C8255OooO0o0.OooOOO0(jsResult, "$result");
        jsResult.confirm();
    }

    public static final void b(GeolocationPermissions.Callback callback, String str, DialogInterface dialogInterface, int i) {
        C8255OooO0o0.OooOOO0(callback, "$callback");
        C8255OooO0o0.OooOOO0(str, "$origin");
        callback.invoke(str, false, false);
    }

    public static final boolean a(Ya ya, Ua ua, View view, int i, KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(ya, "this$0");
        C8255OooO0o0.OooOOO0(ua, "this$1");
        if (4 != keyEvent.getKeyCode() || keyEvent.getAction() != 0) {
            return false;
        }
        C5810f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, "Back pressed when HTML5 video is playing.");
        }
        ua.a();
        return true;
    }

    public final void a() {
        Ya ya = this.a;
        if (ya.I != null) {
            WebChromeClient.CustomViewCallback customViewCallback = ya.J;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
            Ya ya2 = this.a;
            ya2.J = null;
            View view = ya2.I;
            if ((view != null ? view.getParent() : null) != null) {
                View view2 = this.a.I;
                ViewParent parent = view2 != null ? view2.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.a.I);
                }
                this.a.I = null;
            }
        }
    }

    public static final void a(GeolocationPermissions.Callback callback, String str, DialogInterface dialogInterface, int i) {
        C8255OooO0o0.OooOOO0(callback, "$callback");
        C8255OooO0o0.OooOOO0(str, "$origin");
        callback.invoke(str, true, false);
    }
}
