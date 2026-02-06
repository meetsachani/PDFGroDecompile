package oOOO0O0O.o0OO;

import android.graphics.Rect;
import android.os.Build;
import android.view.MenuItem;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.five_corp.ad.AdReportDialogActivity;
import com.five_corp.ad.internal.n;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.material.navigation.NavigationView;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.pdfpro.ui.activities.SplitChooseFileActivity;
import com.ironsource.dc;
import com.ironsource.ko;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0O0;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.o0OOOOOo.eyd3OXAZgV;
import oOOO0O0O.o0OOo0Oo.OooOO0;
import oOOO0O0O.o0OOo0Oo.OooOOO;
import oOOO0O0O.o0OOoO.C4355eyd3OXAZgV;
import oOOO0O0O.o0Oo0.C4542OoooOoO;
import oOOO0O0O.o0OoO0o0.C5020SJowARcXwM;
import oOOO0O0O.o0OoO0o0.C5022cWbN6pumKk;
import oOOO0O0O.o0OoOo00.C5110OooO0oo;
import oOOO0O0O.o0OoOoO0.C5132HISPj7KHQ7;
import oOOO0O0O.o0OoOooO.C5151OooO0o0;
import oOOO0O0O.o0Ooo0oO.C5384OooOo00;
import oOOO0O0O.o0oOoo.C6407BsUTWEAMAI;
import oOOO0O0O.oO000O0.HISPj7KHQ7;
import oOOO0O0O.oO0o.C8072Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;

public final class SJowARcXwM implements OooOOO, OooOO0, C4355eyd3OXAZgV, C4542OoooOoO, C1526OooOo0o, C5132HISPj7KHQ7, OooO0O0, C5151OooO0o0, OnFailureListener, C5384OooOo00, BannerAdListener, C8072Wja3o2vx62, C6407BsUTWEAMAI, HISPj7KHQ7 {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ SJowARcXwM() {
        this.o0000OO0 = 29;
    }

    public void BsUTWEAMAI() {
        AdReportDialogActivity adReportDialogActivity = (AdReportDialogActivity) this.o0000OO;
        adReportDialogActivity.finish();
        if (Build.VERSION.SDK_INT < 34) {
            adReportDialogActivity.overridePendingTransition(0, 0);
        }
    }

    public void HISPj7KHQ7(String str) {
        SplitChooseFileActivity.OooO0oO((SplitChooseFileActivity) this.o0000OO, str, str);
    }

    public oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        switch (this.o0000OO0) {
            case 15:
                ((CoordinatorLayout) this.o0000OO).OooOOO(oo0o0oo);
                return oo0o0oo;
            case 16:
                C5020SJowARcXwM sJowARcXwM = (C5020SJowARcXwM) this.o0000OO;
                if (sJowARcXwM.edgeToEdgeCallback != null) {
                    sJowARcXwM.behavior.Oooo0oo(sJowARcXwM.edgeToEdgeCallback);
                }
                sJowARcXwM.edgeToEdgeCallback = new C5022cWbN6pumKk(sJowARcXwM.bottomSheet, oo0o0oo);
                sJowARcXwM.edgeToEdgeCallback.BsUTWEAMAI(sJowARcXwM.getWindow());
                sJowARcXwM.behavior.OooOoo(sJowARcXwM.edgeToEdgeCallback);
                return oo0o0oo;
            default:
                C5110OooO0oo oooO0oo = (C5110OooO0oo) this.o0000OO;
                if (oooO0oo.o0000OO == null) {
                    oooO0oo.o0000OO = new Rect();
                }
                oooO0oo.o0000OO.set(oo0o0oo.OooO0O0(), oo0o0oo.OooO0Oo(), oo0o0oo.OooO0OO(), oo0o0oo.OooO00o());
                oooO0oo.BsUTWEAMAI(oo0o0oo);
                oooO0oo.setWillNotDraw(!oo0o0oo.OooO0o0() || oooO0oo.o0000OO0 == null);
                oooO0oo.postInvalidateOnAnimation();
                return oo0o0oo.eyd3OXAZgV();
        }
    }

    public boolean OooOO0o(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        ((NavigationView) this.o0000OO).getClass();
        return false;
    }

    public void R7N8DF4OVS(C0744OooO0Oo oooO0Oo) {
    }

    public C4023Wja3o2vx62 Wja3o2vx62(String str, String str2, String str3, String str4) {
        C4023Wja3o2vx62 wja3o2vx62;
        String str5;
        C4023Wja3o2vx62 wja3o2vx622;
        String str6;
        if (str3 != null) {
            " with body ".concat(str3);
        }
        ((C3711cWbN6pumKk) this.o0000OO).getClass();
        C4023Wja3o2vx62 OooOO0o = C3711cWbN6pumKk.OooOO0o(str, str2, str3, (String) null, "gzip, deflate", 10000, 10000, str4);
        if (!OooOO0o.o0000OO0) {
            return new C4023Wja3o2vx62(false, (cWbN6pumKk) OooOO0o.o0000OO, (Object) null);
        }
        oOOO0O0O.o0OOO0OO.HISPj7KHQ7 hISPj7KHQ7 = (oOOO0O0O.o0OOO0OO.HISPj7KHQ7) OooOO0o.o0000OOO;
        eyd3OXAZgV eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
        if (!eyd3OXAZgV.o0000OO0) {
            return new C4023Wja3o2vx62(false, (cWbN6pumKk) eyd3OXAZgV.o0000OO, (Object) null);
        }
        C4023Wja3o2vx62 BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI();
        if (!BsUTWEAMAI.o0000OO0) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) BsUTWEAMAI.o0000OO;
            int i = cwbn6pumkk.HISPj7KHQ7.a;
            wja3o2vx62 = new C4023Wja3o2vx62(false, cwbn6pumkk, (Object) null);
        } else {
            int intValue = ((Integer) BsUTWEAMAI.o0000OOO).intValue();
            if (200 <= intValue && intValue < 300) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[16384];
                while (true) {
                    C4023Wja3o2vx62 Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62(bArr);
                    if (!Wja3o2vx62.o0000OO0) {
                        wja3o2vx62 = new C4023Wja3o2vx62(false, (cWbN6pumKk) Wja3o2vx62.o0000OO, (Object) null);
                        break;
                    }
                    int intValue2 = ((Integer) Wja3o2vx62.o0000OOO).intValue();
                    if (intValue2 > 0) {
                        byteArrayOutputStream.write(bArr, 0, intValue2);
                    } else {
                        try {
                            byteArrayOutputStream.flush();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                str6 = hISPj7KHQ7.HISPj7KHQ7.getContentType();
                            } catch (Throwable unused) {
                                str6 = null;
                            }
                            if (str6 == null || (!str6.contains("text/") && !str6.contains("javascript") && !str6.contains("ecmascript") && !str6.contains(dc.L))) {
                                wja3o2vx622 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, new oOOO0O0O.o0OOO0.HISPj7KHQ7(intValue, byteArray));
                            } else {
                                wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, new oOOO0O0O.o0OOO0.HISPj7KHQ7(intValue, new String(byteArray, StandardCharsets.UTF_8)));
                            }
                        } catch (IOException e) {
                            wja3o2vx622 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.NET_UTIL_BYTE_ARRAY_OUTPUT_STREAM_FLUSH_EXCEPTION, (String) null, e), (Object) null);
                        }
                    }
                }
            } else if (300 > intValue || intValue >= 400) {
                wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, new oOOO0O0O.o0OOO0.HISPj7KHQ7(intValue));
            } else {
                try {
                    str5 = hISPj7KHQ7.HISPj7KHQ7.getHeaderField("Location");
                } catch (Throwable unused2) {
                    str5 = null;
                }
                if (str5 == null) {
                    wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, new oOOO0O0O.o0OOO0.HISPj7KHQ7(intValue));
                } else {
                    try {
                        wja3o2vx62 = Wja3o2vx62(new URL(new URL(str), str5).toString(), ko.a, (String) null, (String) null);
                    } catch (MalformedURLException e2) {
                        wja3o2vx622 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.NET_UTIL_REDIRECT_URL_IS_MALFORMED, (String) null, e2), (Object) null);
                        wja3o2vx62 = wja3o2vx622;
                        hISPj7KHQ7.DxDJysLV5r();
                        return wja3o2vx62;
                    }
                }
            }
        }
        hISPj7KHQ7.DxDJysLV5r();
        return wja3o2vx62;
    }

    public boolean continueLoading(long j) {
        long j2 = j;
        boolean z = false;
        while (true) {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                boolean z2 = false;
                for (C4542OoooOoO ooooOoO : (C4542OoooOoO[]) this.o0000OO) {
                    long nextLoadPositionUs2 = ooooOoO.getNextLoadPositionUs();
                    boolean z3 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j2;
                    if (nextLoadPositionUs2 == nextLoadPositionUs || z3) {
                        z2 |= ooooOoO.continueLoading(j2);
                    }
                }
                z |= z2;
                if (!z2) {
                    break;
                }
            } else {
                break;
            }
        }
        return z;
    }

    public long getBufferedPositionUs() {
        long j = Long.MAX_VALUE;
        for (C4542OoooOoO bufferedPositionUs : (C4542OoooOoO[]) this.o0000OO) {
            long bufferedPositionUs2 = bufferedPositionUs.getBufferedPositionUs();
            if (bufferedPositionUs2 != Long.MIN_VALUE) {
                j = Math.min(j, bufferedPositionUs2);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    public long getNextLoadPositionUs() {
        long j = Long.MAX_VALUE;
        for (C4542OoooOoO nextLoadPositionUs : (C4542OoooOoO[]) this.o0000OO) {
            long nextLoadPositionUs2 = nextLoadPositionUs.getNextLoadPositionUs();
            if (nextLoadPositionUs2 != Long.MIN_VALUE) {
                j = Math.min(j, nextLoadPositionUs2);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    public boolean isLoading() {
        for (C4542OoooOoO isLoading : (C4542OoooOoO[]) this.o0000OO) {
            if (isLoading.isLoading()) {
                return true;
            }
        }
        return false;
    }

    public void onAdClick() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdClick();
        }
    }

    public void onAdClosed() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdClosed();
        }
    }

    public void onAdDisable() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdDisable();
        }
    }

    public void onAdException() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdException();
        }
    }

    public void onAdFailToLoad() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdFailToLoad();
        }
    }

    public void onAdFree() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdFree();
        }
    }

    public void onAdImpression() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdImpression();
        }
    }

    public void onAdLoad() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdLoad();
        }
    }

    public void onAdNoIDFound() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdNoIDFound();
        }
    }

    public void onAdNoInternet() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdNoInternet();
        }
    }

    public void onAdOpened() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000OO;
        if (bannerAdListener != null) {
            bannerAdListener.onAdOpened();
        }
    }

    public void onFailure(Exception exc) {
        C8255OooO0o0.OooOOO0(exc, "exception");
        ((C8529R7N8DF4OVS) ((C8524OooO0o0) this.o0000OO)).BsUTWEAMAI(exc);
    }

    public void reevaluateBuffer(long j) {
        for (C4542OoooOoO reevaluateBuffer : (C4542OoooOoO[]) this.o0000OO) {
            reevaluateBuffer.reevaluateBuffer(j);
        }
    }

    public /* synthetic */ SJowARcXwM(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public SJowARcXwM(File file, String str, SJowARcXwM sJowARcXwM) {
        this.o0000OO0 = 7;
        this.o0000OO = new Wja3o2vx62(file, str, sJowARcXwM);
    }
}
