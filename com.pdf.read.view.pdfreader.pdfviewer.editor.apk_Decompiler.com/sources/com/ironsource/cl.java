package com.ironsource;

import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface cl {

    public static final class a implements cl {
        @Nullable
        private WebView a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f4671b;

        public a() {
            this(0, 1, (C8263OyIbF7L6XB) null);
        }

        private final void b(String str) {
            WebView webView = this.a;
            if (webView != null) {
                webView.evaluateJavascript(str, (ValueCallback) null);
            }
        }

        private final void c(String str) {
            WebView webView = this.a;
            if (webView != null) {
                webView.loadUrl("javascript:" + str);
            }
        }

        public void a(@NotNull WebView webView) {
            C8255OooO0o0.OooOOO0(webView, "webView");
            this.a = webView;
        }

        public a(int i) {
            this.f4671b = i >= 19;
        }

        public void a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "script");
            try {
                if (this.f4671b) {
                    b(str);
                } else {
                    c(str);
                }
            } catch (Throwable th) {
                q9.d().a(th);
                this.f4671b = false;
                c(str);
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(int i, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i2 & 1) != 0 ? Build.VERSION.SDK_INT : i);
        }

        public boolean a() {
            return this.a != null;
        }
    }

    void a(@NotNull WebView webView);

    void a(@NotNull String str);

    boolean a();
}
