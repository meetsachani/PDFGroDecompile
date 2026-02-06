package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.ironsource.fv;
import com.ironsource.oi;
import com.ironsource.rv;
import com.ironsource.wv;
import oOOO0O0O.o0oo0oOo.C6618HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class TestSuiteActivity extends Activity implements oi {
    private RelativeLayout a;

    /* renamed from: b  reason: collision with root package name */
    private wv f4983b;
    private rv c;

    private final String a() {
        Bundle extras;
        if (getIntent() == null || getIntent().getExtras() == null || (extras = getIntent().getExtras()) == null) {
            return null;
        }
        return extras.getString("controllerUrl");
    }

    private final JSONObject b() {
        String b2 = new fv().b(this);
        if (b2 != null) {
            try {
                if (b2.length() != 0) {
                    return new JSONObject(b2);
                }
            } catch (Exception unused) {
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    private final RelativeLayout.LayoutParams c() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @NotNull
    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        C8255OooO0o0.Ooooo00("mContainer");
        throw null;
    }

    public void onBackPressed() {
    }

    public void onClosed() {
        runOnUiThread(new C6618HISPj7KHQ7(this, 0));
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.a = relativeLayout;
        setContentView(relativeLayout, c());
        wv wvVar = new wv(this, this, b(), a());
        this.f4983b = wvVar;
        rv rvVar = new rv(wvVar);
        this.c = rvVar;
        rvVar.d();
        RelativeLayout relativeLayout2 = this.a;
        if (relativeLayout2 != null) {
            wv wvVar2 = this.f4983b;
            if (wvVar2 != null) {
                relativeLayout2.addView(wvVar2.d(), c());
            } else {
                C8255OooO0o0.Ooooo00("mWebViewWrapper");
                throw null;
            }
        } else {
            C8255OooO0o0.Ooooo00("mContainer");
            throw null;
        }
    }

    public void onDestroy() {
        rv rvVar = this.c;
        if (rvVar != null) {
            rvVar.a();
            RelativeLayout relativeLayout = this.a;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
                wv wvVar = this.f4983b;
                if (wvVar != null) {
                    wvVar.a();
                    super.onDestroy();
                    return;
                }
                C8255OooO0o0.Ooooo00("mWebViewWrapper");
                throw null;
            }
            C8255OooO0o0.Ooooo00("mContainer");
            throw null;
        }
        C8255OooO0o0.Ooooo00("mNativeBridge");
        throw null;
    }

    public void onUIReady() {
        runOnUiThread(new C6618HISPj7KHQ7(this, 1));
    }

    /* access modifiers changed from: private */
    public static final void a(TestSuiteActivity testSuiteActivity) {
        C8255OooO0o0.OooOOO0(testSuiteActivity, "this$0");
        testSuiteActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void b(TestSuiteActivity testSuiteActivity) {
        C8255OooO0o0.OooOOO0(testSuiteActivity, "this$0");
        wv wvVar = testSuiteActivity.f4983b;
        if (wvVar == null) {
            C8255OooO0o0.Ooooo00("mWebViewWrapper");
            throw null;
        } else if (wvVar.c().getParent() == null) {
            RelativeLayout relativeLayout = testSuiteActivity.a;
            if (relativeLayout != null) {
                wv wvVar2 = testSuiteActivity.f4983b;
                if (wvVar2 != null) {
                    relativeLayout.removeView(wvVar2.d());
                    RelativeLayout relativeLayout2 = testSuiteActivity.a;
                    if (relativeLayout2 != null) {
                        wv wvVar3 = testSuiteActivity.f4983b;
                        if (wvVar3 != null) {
                            relativeLayout2.addView(wvVar3.c(), testSuiteActivity.c());
                            wv wvVar4 = testSuiteActivity.f4983b;
                            if (wvVar4 != null) {
                                wvVar4.b();
                            } else {
                                C8255OooO0o0.Ooooo00("mWebViewWrapper");
                                throw null;
                            }
                        } else {
                            C8255OooO0o0.Ooooo00("mWebViewWrapper");
                            throw null;
                        }
                    } else {
                        C8255OooO0o0.Ooooo00("mContainer");
                        throw null;
                    }
                } else {
                    C8255OooO0o0.Ooooo00("mWebViewWrapper");
                    throw null;
                }
            } else {
                C8255OooO0o0.Ooooo00("mContainer");
                throw null;
            }
        }
    }
}
