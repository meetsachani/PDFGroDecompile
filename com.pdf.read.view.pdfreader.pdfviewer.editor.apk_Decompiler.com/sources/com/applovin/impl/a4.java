package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.applovin.impl.sdk.ad.b;
import com.applovin.sdk.AppLovinSdkUtils;

public class a4 {
    private final Activity a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3260b;
    private final int c;
    private final boolean d;
    private final boolean e;

    public a4(Activity activity) {
        this.a = activity;
        int c2 = a7.c((Context) activity);
        this.c = c2;
        boolean isTablet = AppLovinSdkUtils.isTablet(activity);
        this.d = isTablet;
        this.f3260b = a(c2, isTablet);
        this.e = isTablet && 2 == a((Context) activity);
    }

    public void a(b bVar) {
        int i;
        if (!bVar.L0() || (i = this.f3260b) == -1) {
            a(bVar.g0());
        } else {
            a(i);
        }
    }

    private int a(int i, boolean z) {
        if (!z || !this.e) {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 9;
            }
            return i == 3 ? 8 : -1;
        } else if (i == 0) {
            return 0;
        } else {
            if (i == 1) {
                return 9;
            }
            if (i == 2) {
                return 8;
            }
            return i == 3 ? 1 : -1;
        }
    }

    private void a(b.c cVar) {
        int i = 1;
        if (cVar == b.c.ACTIVITY_PORTRAIT) {
            if (!this.d || !this.e) {
                int i2 = this.c;
                if (i2 == 0 || i2 == 2) {
                    if (i2 != 0) {
                        i = 9;
                    }
                    a(i);
                    return;
                }
                a(1);
                return;
            }
            int i3 = this.c;
            if (i3 != 1 && i3 != 3) {
                a(1);
            } else if (i3 == 1) {
                a(9);
            } else {
                a(1);
            }
        } else if (cVar == b.c.ACTIVITY_LANDSCAPE) {
            int i4 = 8;
            if (!this.d || !this.e) {
                int i5 = this.c;
                if (i5 == 1 || i5 == 3) {
                    if (i5 == 1) {
                        i4 = 0;
                    }
                    a(i4);
                    return;
                }
                a(0);
                return;
            }
            int i6 = this.c;
            if (i6 == 0 || i6 == 2) {
                if (i6 != 2) {
                    i4 = 0;
                }
                a(i4);
                return;
            }
            a(0);
        }
    }

    private static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) {
            return 2;
        }
        return 1;
    }

    private void a(int i) {
        try {
            this.a.setRequestedOrientation(i);
        } catch (Throwable unused) {
        }
    }
}
