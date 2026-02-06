package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.google.gson.Gson;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOoO.C6367DxDJysLV5r;
import oOOO0O0O.o0oo00o.cWbN6pumKk;
import oOOO0O0O.o0oooo.C7085OooO0O0;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.o0ooooO0.C7140HISPj7KHQ7;
import oOOO0O0O.o0ooooO0.C7141Wja3o2vx62;
import oOOO0O0O.o0ooooO0.C7142eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7 autoIntAdHelper = new com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7();
    private static int autoIntStatusAdStatus = -1;
    /* access modifiers changed from: private */
    @NotNull
    public static Gson gson = new Gson();
    private static boolean isLoadClickInterstitialAdAtClickOnCreateMethodGotCalled;

    public static Unit BsUTWEAMAI(Activity activity, String str, Integer num) {
        Log.e("AutoIntAdController", "shouldAdLoadAfterTapCountUpdated ad status: " + autoIntStatusAdStatus);
        int i = autoIntStatusAdStatus;
        if (i != 0 && i != 1) {
            OooO0O0(activity, str);
        } else if (C8255OooO0o0.OooO0o(autoIntAdHelper.Wja3o2vx62(), "mix")) {
            if (autoIntAdHelper.eyd3OXAZgV() == null) {
                autoIntAdHelper.OooO0O0(Integer.valueOf((num != null ? num.intValue() : -2) + 1));
            } else {
                autoIntAdHelper.getClass();
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit DxDJysLV5r() {
        autoIntStatusAdStatus = 1;
        if (C8255OooO0o0.OooO0o(autoIntAdHelper.Wja3o2vx62(), "mix") && autoIntAdHelper.DxDJysLV5r() != null) {
            C8395OoooOoO DxDJysLV5r = autoIntAdHelper.DxDJysLV5r();
            if (DxDJysLV5r != null) {
                DxDJysLV5r.Wja3o2vx62((CancellationException) null);
            }
            autoIntAdHelper.OooO0o0();
        }
        return Unit.INSTANCE;
    }

    public static Unit HISPj7KHQ7(C7085OooO0O0 oooO0O0, Activity activity, String str) {
        oooO0O0.invoke();
        autoIntAdHelper.getClass();
        com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooO0Oo();
        autoIntAdHelper.OooO0o();
        autoIntStatusAdStatus = 2;
        C7142eyd3OXAZgV eyd3oxazgv = new C7142eyd3OXAZgV(activity, str, 1);
        if (!C8255OooO0o0.OooO0o(autoIntAdHelper.Wja3o2vx62(), "tap")) {
            if (autoIntAdHelper.OooO()) {
                eyd3oxazgv.invoke();
            } else {
                int i = autoIntStatusAdStatus;
                if (!(i == 0 || i == 1 || autoIntAdHelper.OooO())) {
                    com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7 hISPj7KHQ7 = autoIntAdHelper;
                    hISPj7KHQ7.OooO00o((long) ((hISPj7KHQ7.BsUTWEAMAI() * 1000) / 2), new C7085OooO0O0(eyd3oxazgv, 4));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static boolean OooO00o() {
        return isLoadClickInterstitialAdAtClickOnCreateMethodGotCalled;
    }

    public static void OooO0O0(Activity activity, String str) {
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(activity)) {
            eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.HISPj7KHQ7;
            autoIntStatusAdStatus = eyd3oxazgv.Wja3o2vx62("gen", true) ? 1 : 0;
            eyd3oxazgv.SJowARcXwM(activity, str, EventKeys.int_tap, true, new C7098Wja3o2vx62(10));
        }
    }

    public static void OooO0OO(Activity activity) {
        int cWbN6pumKk;
        C8255OooO0o0.OooOOO0(activity, "activity");
        int i = autoIntStatusAdStatus;
        if (i != 0 && i != 1) {
            C7142eyd3OXAZgV eyd3oxazgv = new C7142eyd3OXAZgV(activity);
            String Wja3o2vx62 = autoIntAdHelper.Wja3o2vx62();
            int hashCode = Wja3o2vx62.hashCode();
            if (hashCode != 108124) {
                if (hashCode != 114595) {
                    if (hashCode == 3560141 && Wja3o2vx62.equals("time")) {
                        Log.e("AutoIntAdController", "tap_int loadClickInterstitialAdAtClickOnCreate: time");
                        autoIntAdHelper.getClass();
                        com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooO0Oo();
                        int cWbN6pumKk2 = autoIntAdHelper.cWbN6pumKk();
                        if (1 <= cWbN6pumKk2 && cWbN6pumKk2 < 16) {
                            eyd3oxazgv.invoke();
                        } else if (autoIntAdHelper.cWbN6pumKk() > 15) {
                            autoIntStatusAdStatus = 0;
                            autoIntAdHelper.OooO00o((long) ((autoIntAdHelper.cWbN6pumKk() * 1000) / 2), new C7085OooO0O0(eyd3oxazgv, 6));
                        }
                    }
                } else if (Wja3o2vx62.equals("tap")) {
                    Log.e("AutoIntAdController", "tap_int loadClickInterstitialAdAtClickOnCreate: tap");
                    int R7N8DF4OVS = autoIntAdHelper.R7N8DF4OVS();
                    if (1 <= R7N8DF4OVS && R7N8DF4OVS < 5) {
                        eyd3oxazgv.invoke();
                    }
                }
            } else if (Wja3o2vx62.equals("mix")) {
                Log.e("AutoIntAdController", "tap_int loadClickInterstitialAdAtClickOnCreate: mix");
                autoIntAdHelper.getClass();
                com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooO0Oo();
                int R7N8DF4OVS2 = autoIntAdHelper.R7N8DF4OVS();
                if ((1 <= R7N8DF4OVS2 && R7N8DF4OVS2 < 5) || (1 <= (cWbN6pumKk = autoIntAdHelper.cWbN6pumKk()) && cWbN6pumKk < 16)) {
                    eyd3oxazgv.invoke();
                } else if (autoIntAdHelper.cWbN6pumKk() > 15) {
                    autoIntAdHelper.OooO00o((long) ((autoIntAdHelper.cWbN6pumKk() * 1000) / 2), new C7085OooO0O0(eyd3oxazgv, 7));
                }
            }
        }
    }

    public static void OooO0Oo(Context context) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        autoIntAdHelper = new com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7();
        com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(0);
        autoIntStatusAdStatus = -1;
    }

    public static void OooO0o(boolean z) {
        isLoadClickInterstitialAdAtClickOnCreateMethodGotCalled = z;
    }

    public static void OooO0o0(Context context, long j, Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AutoIntAdController$setAutoIntAdData$1(j, oooo000, (C9872eyd3OXAZgV<? super AutoIntAdController$setAutoIntAdData$1>) null), 3);
    }

    public static void OooO0oO(Activity activity, int i, boolean z, Function0 function0) {
        if (activity != null && com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(activity)) {
            if (!PreferenceHolder.INSTANCE.isSubscribed(activity)) {
                String OooOo0o = C3607eyd3OXAZgV.OooOo0o(i, activity);
                C7140HISPj7KHQ7 hISPj7KHQ7 = new C7140HISPj7KHQ7(activity, function0, 0);
                if (!z || autoIntAdHelper.SJowARcXwM()) {
                    autoIntAdHelper.getClass();
                    com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooOO0o();
                    Log.e("AutoIntAdController", "showAutoInt: count as a tap: " + com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.tapCount);
                    C7085OooO0O0 oooO0O0 = new C7085OooO0O0(hISPj7KHQ7, 5);
                    if (autoIntStatusAdStatus == 1) {
                        String Wja3o2vx62 = autoIntAdHelper.Wja3o2vx62();
                        int hashCode = Wja3o2vx62.hashCode();
                        if (hashCode != 108124) {
                            if (hashCode != 114595) {
                                if (hashCode == 3560141 && Wja3o2vx62.equals("time")) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    if (autoIntAdHelper.OooOO0O(currentTimeMillis) || autoIntAdHelper.OooOO0(currentTimeMillis)) {
                                        OooO0oo(activity, OooOo0o, new C7141Wja3o2vx62(oooO0O0, activity, OooOo0o, 1));
                                    } else {
                                        oooO0O0.invoke();
                                    }
                                    Unit unit = Unit.INSTANCE;
                                }
                            } else if (Wja3o2vx62.equals("tap")) {
                                if (autoIntAdHelper.R7N8DF4OVS() <= 0 || !autoIntAdHelper.OyIbF7L6XB()) {
                                    oooO0O0.invoke();
                                } else {
                                    OooO0oo(activity, OooOo0o, new C7141Wja3o2vx62(oooO0O0, activity, OooOo0o, 0));
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                        } else if (Wja3o2vx62.equals("mix")) {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (autoIntAdHelper.OooOO0O(currentTimeMillis2) || autoIntAdHelper.OooOO0(currentTimeMillis2) || (autoIntAdHelper.R7N8DF4OVS() > 0 && autoIntAdHelper.OyIbF7L6XB())) {
                                OooO0oo(activity, OooOo0o, new C7141Wja3o2vx62(oooO0O0, activity, OooOo0o, 2));
                            } else {
                                oooO0O0.invoke();
                            }
                        }
                        oooO0O0.invoke();
                    } else {
                        oooO0O0.invoke();
                    }
                    if (autoIntAdHelper.Wja3o2vx62().length() > 0) {
                        C2516DxDJysLV5r dxDJysLV5r = new C2516DxDJysLV5r(26, activity, OooOo0o);
                        if (autoIntAdHelper.eyd3OXAZgV() != null) {
                            int HISPj7KHQ72 = com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.tapCount;
                            Integer eyd3OXAZgV = autoIntAdHelper.eyd3OXAZgV();
                            if (eyd3OXAZgV != null && HISPj7KHQ72 == eyd3OXAZgV.intValue()) {
                                dxDJysLV5r.invoke((Object) null);
                                autoIntAdHelper.OooO0O0((Integer) null);
                            }
                        }
                        if (!C8255OooO0o0.OooO0o(autoIntAdHelper.Wja3o2vx62(), "time")) {
                            autoIntAdHelper.OooO0oo(new C6367DxDJysLV5r(dxDJysLV5r, 3));
                            return;
                        }
                        return;
                    }
                    return;
                }
                hISPj7KHQ7.invoke();
            } else if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static void OooO0oo(Activity activity, String str, Function0 function0) {
        eyd3OXAZgV.OooOOoo(activity, str, EventKeys.int_tap, true, false, new cWbN6pumKk(function0, 2), 112);
    }

    public static Unit R7N8DF4OVS(Activity activity, String str) {
        int i = autoIntStatusAdStatus;
        if (!(i == 0 || i == 1)) {
            OooO0O0(activity, str);
        }
        return Unit.INSTANCE;
    }

    public static Unit Wja3o2vx62(C7085OooO0O0 oooO0O0, Activity activity, String str) {
        autoIntAdHelper.getClass();
        com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooO0Oo();
        com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(autoIntAdHelper.R7N8DF4OVS());
        if (autoIntAdHelper.DxDJysLV5r() != null) {
            C8395OoooOoO DxDJysLV5r = autoIntAdHelper.DxDJysLV5r();
            if (DxDJysLV5r != null) {
                DxDJysLV5r.Wja3o2vx62((CancellationException) null);
            }
            autoIntAdHelper.OooO0o0();
        }
        oooO0O0.invoke();
        autoIntAdHelper.OooO0o();
        autoIntStatusAdStatus = 2;
        C7142eyd3OXAZgV eyd3oxazgv = new C7142eyd3OXAZgV(activity, str, 0);
        if (C8255OooO0o0.OooO0o(autoIntAdHelper.Wja3o2vx62(), "mix")) {
            if (com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.tapCount < autoIntAdHelper.R7N8DF4OVS()) {
                com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(autoIntAdHelper.R7N8DF4OVS());
            }
            if (autoIntAdHelper.OooO()) {
                eyd3oxazgv.invoke();
            } else {
                int i = autoIntStatusAdStatus;
                if (!(i == 0 || i == 1 || autoIntAdHelper.OooO())) {
                    com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7 hISPj7KHQ7 = autoIntAdHelper;
                    hISPj7KHQ7.OooO00o((long) ((hISPj7KHQ7.BsUTWEAMAI() * 1000) / 2), new C7085OooO0O0(eyd3oxazgv, 3));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit cWbN6pumKk(Activity activity, String str) {
        int i = autoIntStatusAdStatus;
        if (!(i == 0 || i == 1)) {
            OooO0O0(activity, str);
        }
        return Unit.INSTANCE;
    }

    public static Unit eyd3OXAZgV(C7085OooO0O0 oooO0O0, Activity activity, String str) {
        int i;
        oooO0O0.invoke();
        autoIntStatusAdStatus = 2;
        if (!(!autoIntAdHelper.OooO() || (i = autoIntStatusAdStatus) == 0 || i == 1)) {
            OooO0O0(activity, str);
        }
        return Unit.INSTANCE;
    }
}
