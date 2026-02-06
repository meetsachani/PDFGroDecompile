package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.OrientationEventListener;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.o0;

public abstract class MBBaseActivity extends Activity {
    /* access modifiers changed from: private */
    public Display a;

    /* renamed from: b  reason: collision with root package name */
    private OrientationEventListener f5396b;
    /* access modifiers changed from: private */
    public int c = -1;
    private volatile boolean d = false;
    private Runnable e;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            try {
                MBBaseActivity.this.b();
            } catch (Exception e) {
                o0.b("MBBaseActivity", e.getMessage());
            }
        }
    }

    public class b extends OrientationEventListener {
        public b(Context context, int i) {
            super(context, i);
        }

        public void onOrientationChanged(int i) {
            int rotation = MBBaseActivity.this.a != null ? MBBaseActivity.this.a.getRotation() : 0;
            if (rotation == 1 && MBBaseActivity.this.c != 1) {
                int unused = MBBaseActivity.this.c = 1;
                MBBaseActivity.this.getNotchParams();
                o0.b("MBBaseActivity", "Orientation Left");
            } else if (rotation == 3 && MBBaseActivity.this.c != 2) {
                int unused2 = MBBaseActivity.this.c = 2;
                MBBaseActivity.this.getNotchParams();
                o0.b("MBBaseActivity", "Orientation Right");
            } else if (rotation == 0 && MBBaseActivity.this.c != 3) {
                int unused3 = MBBaseActivity.this.c = 3;
                MBBaseActivity.this.getNotchParams();
                o0.b("MBBaseActivity", "Orientation Top");
            } else if (rotation == 2 && MBBaseActivity.this.c != 4) {
                int unused4 = MBBaseActivity.this.c = 4;
                MBBaseActivity.this.getNotchParams();
                o0.b("MBBaseActivity", "Orientation Bottom");
            }
        }
    }

    private void d() {
        b bVar = new b(this, 1);
        this.f5396b = bVar;
        if (bVar.canDetectOrientation()) {
            this.f5396b.enable();
            return;
        }
        this.f5396b.disable();
        this.f5396b = null;
    }

    public void getNotchParams() {
        if (!this.d) {
            this.e = new a();
            getWindow().getDecorView().postDelayed(this.e, 500);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d = false;
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            getWindow().addFlags(512);
            c();
            a();
            c1.a(getWindow());
        } catch (Exception e2) {
            o0.b("MBBaseActivity", e2.getMessage());
        }
    }

    public void onDestroy() {
        this.d = true;
        super.onDestroy();
        try {
            OrientationEventListener orientationEventListener = this.f5396b;
            if (orientationEventListener != null) {
                orientationEventListener.disable();
                this.f5396b = null;
            }
            if (this.e != null) {
                getWindow().getDecorView().removeCallbacks(this.e);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("MBBaseActivity", e2.getMessage());
            }
        }
    }

    public void onResume() {
        super.onResume();
        if (!com.mbridge.msdk.foundation.feedback.b.f) {
            getNotchParams();
            c();
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        c();
    }

    public abstract void setTopControllerPadding(int i, int i2, int i3, int i4, int i5);

    /* access modifiers changed from: private */
    public void b() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        DisplayCutout displayCutout;
        int i6;
        if (!this.d) {
            WindowInsets rootWindowInsets = getWindow().getDecorView().getRootWindowInsets();
            int i7 = -1;
            if (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
                i5 = -1;
                i4 = 0;
                i3 = 0;
                i2 = 0;
                i = 0;
            } else {
                int safeInsetLeft = displayCutout.getSafeInsetLeft();
                int safeInsetRight = displayCutout.getSafeInsetRight();
                int safeInsetTop = displayCutout.getSafeInsetTop();
                int safeInsetBottom = displayCutout.getSafeInsetBottom();
                Display display = this.a;
                if (display != null) {
                    i6 = display.getRotation();
                } else {
                    i6 = a();
                }
                if (this.c == -1) {
                    this.c = i6 == 0 ? 3 : i6 == 1 ? 1 : i6 == 2 ? 4 : i6 == 3 ? 2 : -1;
                    o0.b("MBBaseActivity", this.c + "");
                }
                if (i6 != 0) {
                    if (i6 == 1) {
                        i7 = 90;
                    } else if (i6 == 2) {
                        i7 = 180;
                    } else if (i6 == 3) {
                        i7 = 270;
                    }
                    i = safeInsetBottom;
                    i5 = i7;
                } else {
                    i = safeInsetBottom;
                    i5 = 0;
                }
                i4 = safeInsetLeft;
                i3 = safeInsetRight;
                i2 = safeInsetTop;
            }
            setTopControllerPadding(i5, i4, i3, i2, i);
            if (this.f5396b == null) {
                d();
            }
        }
    }

    private void c() {
        try {
            getWindow().addFlags(67108864);
            getWindow().getDecorView().setSystemUiVisibility(4098);
        } catch (Throwable th) {
            o0.b("MBBaseActivity", th.getMessage());
        }
    }

    private int a() {
        if (this.a == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.a = getDisplay();
            } else {
                this.a = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            }
        }
        Display display = this.a;
        if (display != null) {
            return display.getRotation();
        }
        return -1;
    }
}
