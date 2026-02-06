package com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingOneActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0o0.C0621OooO0oO;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000OoOO.C1456BsUTWEAMAI;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;
import oOOO0O0O.oO000O0O.OooOO0;
import oOOO0O0O.oO000Ooo.C7214HISPj7KHQ7;
import oOOO0O0O.oO000Ooo.C7229OooOoOO;
import oOOO0O0O.oO000oo0.C7250BsUTWEAMAI;
import oOOO0O0O.oO000oo0.C7251DxDJysLV5r;
import oOOO0O0O.oO000oo0.C7252HISPj7KHQ7;
import oOOO0O0O.oO000oo0.C7254Wja3o2vx62;
import oOOO0O0O.oO000oo0.C7255eyd3OXAZgV;
import oOOO0O0O.oO000oo0.cWbN6pumKk;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppLanguageActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    private int adCallCount;
    @Nullable
    private Handler animationHandler;
    @Nullable
    private Handler animationHandlerOnList;
    @NotNull
    private final Runnable animationRunnable = new C7255eyd3OXAZgV(this, 0);
    @NotNull
    private final Runnable animationRunnableOnList = new C7255eyd3OXAZgV(this, 1);
    @NotNull
    private String appLanguageScreenAdType = "";
    private boolean isAdInProgress;
    @Nullable
    private cWbN6pumKk languageAdapter;
    @Nullable
    private LinearLayoutManager languageLayoutManager;
    /* access modifiers changed from: private */
    @Nullable
    public C7214HISPj7KHQ7 mBinding;
    @NotNull
    private final C8218SJowARcXwM mViewModel$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, new AppLanguageActivity$special$$inlined$viewModel$default$1(this, (C9249HISPj7KHQ7) null, (Function0) null, (Function0) null));
    @Nullable
    private OooOO0 noInternetDialog;
    @Nullable
    private oOOO0O0O.oO0000oO.cWbN6pumKk permissionManager;

    public static void OooO0o(AppLanguageActivity appLanguageActivity) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        C7214HISPj7KHQ7 hISPj7KHQ7 = appLanguageActivity.mBinding;
        if (!(hISPj7KHQ7 == null || (lottieAnimationView2 = hISPj7KHQ7.DxDJysLV5r) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(lottieAnimationView2);
        }
        C7214HISPj7KHQ7 hISPj7KHQ72 = appLanguageActivity.mBinding;
        if (hISPj7KHQ72 != null && (lottieAnimationView = hISPj7KHQ72.DxDJysLV5r) != null) {
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, appLanguageActivity, "hand", 0, true);
        }
    }

    public static Unit OooO0o0(AppLanguageActivity appLanguageActivity, ArrayList arrayList) {
        String str;
        AppLanguageModel appLanguageModel;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Object obj;
        Object obj2;
        if (arrayList == null) {
            return Unit.INSTANCE;
        }
        appLanguageActivity.getClass();
        try {
            str = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.R7N8DF4OVS(appLanguageActivity);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (C8255OooO0o0.OooO0o(((AppLanguageModel) it2.next()).getLanguageCode(), str)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            str = null;
            if (str == null) {
                str = C3607eyd3OXAZgV.OooOo0o(R.string.default_app_language_code, appLanguageActivity);
            }
        } catch (Exception unused) {
            str = C3607eyd3OXAZgV.OooOo0o(R.string.default_app_language_code, appLanguageActivity);
        }
        if (!C3595DxDJysLV5r.OooOOO0(PreferenceHolder.INSTANCE.getSelectedAppLanguageCode(appLanguageActivity).toString()) && C3595DxDJysLV5r.OooOOO0(str)) {
            Collection o0000o0o = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(arrayList, new C7251DxDJysLV5r(str, 0));
            C8255OooO0o0.OooOOO0(o0000o0o, "<this>");
            arrayList = new ArrayList(o0000o0o);
        }
        if (appLanguageActivity.OooOOO0()) {
            String R7N8DF4OVS = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.R7N8DF4OVS(appLanguageActivity);
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it3.next();
                if (C8255OooO0o0.OooO0o(((AppLanguageModel) obj2).getLanguageCode(), R7N8DF4OVS)) {
                    break;
                }
            }
            AppLanguageModel appLanguageModel2 = (AppLanguageModel) obj2;
            if (appLanguageModel2 != null) {
                ArrayList ooOO = OooOO0O.ooOO(new AppLanguageModel(-1, "", appLanguageActivity.getString(R.string.text_system_default), appLanguageModel2.getLanguageTranslatedName(), R7N8DF4OVS, EmptyList.INSTANCE));
                ooOO.addAll(arrayList);
                arrayList = ooOO;
            }
        }
        cWbN6pumKk cwbn6pumkk = appLanguageActivity.languageAdapter;
        if (cwbn6pumkk == null) {
            String selectedAppLanguageCode = PreferenceHolder.INSTANCE.getSelectedAppLanguageCode(appLanguageActivity);
            if (!C3595DxDJysLV5r.OooOOO0(selectedAppLanguageCode)) {
                selectedAppLanguageCode = null;
            }
            if (selectedAppLanguageCode == null) {
                selectedAppLanguageCode = str;
            }
            if (!appLanguageActivity.OooOOO0()) {
                Iterator it4 = arrayList.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it4.next();
                    if (C8255OooO0o0.OooO0o(((AppLanguageModel) obj).getLanguageCode(), selectedAppLanguageCode)) {
                        break;
                    }
                }
                appLanguageModel = (AppLanguageModel) obj;
            } else {
                appLanguageModel = null;
            }
            appLanguageActivity.languageLayoutManager = new LinearLayoutManager(1, false);
            appLanguageActivity.languageAdapter = new cWbN6pumKk(appLanguageActivity, arrayList, appLanguageModel, new C7252HISPj7KHQ7(appLanguageActivity, 5));
            C7214HISPj7KHQ7 hISPj7KHQ7 = appLanguageActivity.mBinding;
            if (!(hISPj7KHQ7 == null || (recyclerView2 = hISPj7KHQ7.BsUTWEAMAI) == null)) {
                recyclerView2.setLayoutManager(appLanguageActivity.languageLayoutManager);
            }
            C7214HISPj7KHQ7 hISPj7KHQ72 = appLanguageActivity.mBinding;
            if (!(hISPj7KHQ72 == null || (recyclerView = hISPj7KHQ72.BsUTWEAMAI) == null)) {
                recyclerView.setAdapter(appLanguageActivity.languageAdapter);
            }
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AppLanguageActivity$scrollRecyclerViewToSelectedLanguage$1(arrayList, str, appLanguageActivity, (C9872eyd3OXAZgV<? super AppLanguageActivity$scrollRecyclerViewToSelectedLanguage$1>) null), 3);
        } else {
            cwbn6pumkk.R7N8DF4OVS(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static void OooO0oO(AppLanguageActivity appLanguageActivity) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        C7214HISPj7KHQ7 hISPj7KHQ7 = appLanguageActivity.mBinding;
        if (!(hISPj7KHQ7 == null || (lottieAnimationView2 = hISPj7KHQ7.eyd3OXAZgV) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(lottieAnimationView2);
        }
        C7214HISPj7KHQ7 hISPj7KHQ72 = appLanguageActivity.mBinding;
        if (hISPj7KHQ72 != null && (lottieAnimationView = hISPj7KHQ72.eyd3OXAZgV) != null) {
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, appLanguageActivity, "hand", 0, true);
        }
    }

    public static Unit OooO0oo(AppLanguageActivity appLanguageActivity, String str) {
        C7229OooOoOO oooOoOO;
        AppCompatTextView appCompatTextView;
        String str2;
        C8255OooO0o0.OooOOO0(str, "it");
        Handler handler = appLanguageActivity.animationHandlerOnList;
        if (handler != null) {
            handler.removeCallbacks(appLanguageActivity.animationRunnableOnList);
        }
        appLanguageActivity.animationHandlerOnList = null;
        if (appLanguageActivity.OooOOO0() && (str2 = appLanguageActivity.appLanguageScreenAdType) != null && oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(str2, "native", true) && !appLanguageActivity.isAdInProgress && appLanguageActivity.adCallCount < 2) {
            appLanguageActivity.OooOOOO(appLanguageActivity);
        }
        C7214HISPj7KHQ7 hISPj7KHQ7 = appLanguageActivity.mBinding;
        if (!(hISPj7KHQ7 == null || (oooOoOO = hISPj7KHQ7.R7N8DF4OVS) == null || (appCompatTextView = oooOoOO.DxDJysLV5r) == null)) {
            appCompatTextView.setText(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.DxDJysLV5r(appLanguageActivity, str, R.string.toolbar_tittle_choose_language, new Object[0]));
        }
        return Unit.INSTANCE;
    }

    public static void OooOOO(AppLanguageActivity appLanguageActivity) {
        cWbN6pumKk cwbn6pumkk = appLanguageActivity.languageAdapter;
        String str = null;
        AppLanguageModel DxDJysLV5r = cwbn6pumkk != null ? cwbn6pumkk.DxDJysLV5r() : null;
        String languageCode = DxDJysLV5r != null ? DxDJysLV5r.getLanguageCode() : null;
        if (!C3595DxDJysLV5r.OooOOO0(languageCode)) {
            languageCode = null;
        }
        if (languageCode == null) {
            languageCode = C3607eyd3OXAZgV.OooOo0o(R.string.default_app_language_code, appLanguageActivity);
        }
        String languageTranslatedName = DxDJysLV5r != null ? DxDJysLV5r.getLanguageTranslatedName() : null;
        if (C3595DxDJysLV5r.OooOOO0(languageTranslatedName)) {
            str = languageTranslatedName;
        }
        if (str == null) {
            str = C3607eyd3OXAZgV.OooOo0o(R.string.default_app_language_name, appLanguageActivity);
        }
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        preferenceHolder.setSelectedAppLanguageCode(appLanguageActivity, languageCode);
        preferenceHolder.setSelectedAppLanguageTranslatedName(appLanguageActivity, str);
        C7033HISPj7KHQ7.BsUTWEAMAI(true);
        C0621OooO0oO.OooOO0O(C1456BsUTWEAMAI.HISPj7KHQ7(languageCode));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel} */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.DxDJysLV5r();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0(boolean r7) {
        /*
            r6 = this;
            oOOO0O0O.oO000oo0.cWbN6pumKk r0 = r6.languageAdapter
            r1 = 0
            if (r0 == 0) goto L_0x0010
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel r0 = r0.DxDJysLV5r()
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getLanguageCode()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder.INSTANCE
            java.lang.String r2 = r2.getSelectedAppLanguageCode(r6)
            r3 = 2131953739(0x7f13084b, float:1.9543957E38)
            if (r7 == 0) goto L_0x00b0
            boolean r7 = r6.OooOOO0()
            if (r7 == 0) goto L_0x00a2
            java.lang.String r7 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.R7N8DF4OVS(r6)
            oOOO0O0O.oO000oo0.cWbN6pumKk r0 = r6.languageAdapter
            if (r0 == 0) goto L_0x002f
            java.util.ArrayList r0 = r0.eyd3OXAZgV()
            goto L_0x0030
        L_0x002f:
            r0 = r1
        L_0x0030:
            if (r0 == 0) goto L_0x0063
            java.util.Iterator r2 = r0.iterator()
        L_0x0036:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x005f
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel r4 = (com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel) r4
            java.lang.String r5 = r4.getLanguageCode()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r7)
            if (r5 == 0) goto L_0x0036
            java.lang.String r4 = r4.getLanguageName()
            r5 = 2131953733(0x7f130845, float:1.9543945E38)
            java.lang.String r5 = r6.getString(r5)
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0036
            goto L_0x0060
        L_0x005f:
            r3 = r1
        L_0x0060:
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel) r3
            goto L_0x0064
        L_0x0063:
            r3 = r1
        L_0x0064:
            if (r3 == 0) goto L_0x006e
            oOOO0O0O.oO000oo0.cWbN6pumKk r7 = r6.languageAdapter
            if (r7 == 0) goto L_0x009e
            r7.cWbN6pumKk(r3)
            goto L_0x009e
        L_0x006e:
            r7 = 2131952072(0x7f1301c8, float:1.9540576E38)
            java.lang.String r7 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r7, r6)
            if (r0 == 0) goto L_0x0095
            java.util.Iterator r0 = r0.iterator()
        L_0x007b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0093
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel) r3
            java.lang.String r3 = r3.getLanguageCode()
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r7)
            if (r3 == 0) goto L_0x007b
            r1 = r2
        L_0x0093:
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel r1 = (com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel) r1
        L_0x0095:
            if (r1 == 0) goto L_0x009e
            oOOO0O0O.oO000oo0.cWbN6pumKk r7 = r6.languageAdapter
            if (r7 == 0) goto L_0x009e
            r7.cWbN6pumKk(r1)
        L_0x009e:
            r6.OooOO0O()
            return
        L_0x00a2:
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            if (r7 == 0) goto L_0x00ac
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooOOO(r3, r6)
            goto L_0x00af
        L_0x00ac:
            r6.OooOO0O()
        L_0x00af:
            return
        L_0x00b0:
            if (r0 != 0) goto L_0x00b9
            r7 = 2131953189(0x7f130625, float:1.9542842E38)
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooOOO(r7, r6)
            return
        L_0x00b9:
            boolean r7 = r0.equals(r2)
            if (r7 == 0) goto L_0x00c3
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooOOO(r3, r6)
            return
        L_0x00c3:
            r6.OooOO0O()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity.OooOO0(boolean):void");
    }

    public final void OooOO0O() {
        String str;
        AppLanguageModel DxDJysLV5r;
        String languageName;
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(OooOOO0() ? R.string.screen_splash_app_language : R.string.screen_app_lang, this);
        Bundle bundle = new Bundle();
        String OooOo0o2 = C3607eyd3OXAZgV.OooOo0o(R.string.event_name_tag, this);
        cWbN6pumKk cwbn6pumkk = this.languageAdapter;
        if (cwbn6pumkk == null || (DxDJysLV5r = cwbn6pumkk.DxDJysLV5r()) == null || (languageName = DxDJysLV5r.getLanguageName()) == null) {
            str = null;
        } else {
            str = languageName.toLowerCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(str, "toLowerCase(...)");
        }
        bundle.putString(OooOo0o2, str);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(bundle, OooOo0o);
        if (OooOOO0()) {
            OooOOO(this);
            Intent intent = new Intent(this, OnBoardingOneActivity.class);
            Unit unit = Unit.INSTANCE;
            startActivity(intent, (Bundle) null);
            finish();
            return;
        }
        finish();
        OooOOO(this);
    }

    public final void OooOO0o(boolean z) {
        C7229OooOoOO oooOoOO;
        AppCompatImageView appCompatImageView;
        LottieAnimationView lottieAnimationView;
        C7214HISPj7KHQ7 hISPj7KHQ7 = this.mBinding;
        if (hISPj7KHQ7 != null && (oooOoOO = hISPj7KHQ7.R7N8DF4OVS) != null && (appCompatImageView = oooOoOO.Wja3o2vx62) != null) {
            if (z && OooOOO0()) {
                if (appCompatImageView.getVisibility() != 0) {
                    appCompatImageView.setVisibility(0);
                }
                Handler handler = this.animationHandlerOnList;
                if (handler != null) {
                    handler.removeCallbacks(this.animationRunnableOnList);
                }
                this.animationHandlerOnList = null;
                C7214HISPj7KHQ7 hISPj7KHQ72 = this.mBinding;
                if (!(hISPj7KHQ72 == null || (lottieAnimationView = hISPj7KHQ72.DxDJysLV5r) == null)) {
                    lottieAnimationView.setVisibility(8);
                }
                if (this.animationHandler == null) {
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    this.animationHandler = handler2;
                    handler2.postDelayed(this.animationRunnable, 1000);
                }
            } else if (appCompatImageView.getVisibility() == 0) {
                appCompatImageView.setVisibility(0);
            }
        }
    }

    public final boolean OooOOO0() {
        return getIntent().getBooleanExtra("isFromSplash", false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOO(android.app.Activity r20) {
        /*
            r19 = this;
            r0 = r19
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel r1 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7()
            boolean r2 = r19.OooOOO0()
            r3 = 1
            java.lang.String r4 = "app_lang"
            if (r2 == 0) goto L_0x0028
            java.lang.String r2 = r0.appLanguageScreenAdType
            if (r2 == 0) goto L_0x0022
            java.lang.String r5 = "native"
            boolean r2 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r2, r5, r3)
            if (r2 != r3) goto L_0x0022
            int r2 = r0.adCallCount
            int r2 = r2 + r3
            r0.adCallCount = r2
            if (r2 != r3) goto L_0x0024
        L_0x0022:
            r13 = r4
            goto L_0x002b
        L_0x0024:
            java.lang.String r2 = "app_lang2"
        L_0x0026:
            r13 = r2
            goto L_0x002b
        L_0x0028:
            java.lang.String r2 = "gen"
            goto L_0x0026
        L_0x002b:
            r2 = 2131953131(0x7f1305eb, float:1.9542724E38)
            java.lang.String r6 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Type r2 = r1.getType()
            java.lang.String r7 = r2.getAppLanguage()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control r2 = r1.getControl()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppLanguage r2 = r2.getAppLanguage()
            boolean r8 = r2.getNativeBannerEnabled()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Type r1 = r1.getType()
            java.lang.String r1 = r1.getAppLanguage()
            oOOO0O0O.oO000oo0.HISPj7KHQ7 r2 = new oOOO0O0O.oO000oo0.HISPj7KHQ7
            r5 = 0
            r2.<init>(r0, r5)
            android.view.ViewGroup r9 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt.HISPj7KHQ7(r0, r1, r4, r2)
            oOOO0O0O.oO000Ooo.HISPj7KHQ7 r1 = r0.mBinding
            if (r1 == 0) goto L_0x0060
            android.widget.FrameLayout r1 = r1.Wja3o2vx62
        L_0x005e:
            r10 = r1
            goto L_0x0062
        L_0x0060:
            r1 = 0
            goto L_0x005e
        L_0x0062:
            boolean r1 = r19.OooOOO0()
            r11 = r1 ^ 1
            oOOO0O0O.o0ooooO0.DxDJysLV5r r14 = new oOOO0O0O.o0ooooO0.DxDJysLV5r
            r1 = 15
            r14.<init>(r1)
            oOOO0O0O.o0ooooO0.DxDJysLV5r r15 = new oOOO0O0O.o0ooooO0.DxDJysLV5r
            r1 = 16
            r15.<init>(r1)
            r16 = 0
            r17 = 0
            r18 = 819408(0xc80d0, float:1.148235E-39)
            r5 = r20
            r12 = r13
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0oO(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity.OooOOOO(android.app.Activity):void");
    }

    public final void OooOOOo(C7254Wja3o2vx62 wja3o2vx62) {
        if (!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this)) {
            OooOO0 oooOO0 = new OooOO0(this, this.permissionManager, true, (Function0) null, 8);
            this.noInternetDialog = oooOO0;
            oooOO0.setCanceledOnTouchOutside(false);
            OooOO0 oooOO02 = this.noInternetDialog;
            if (oooOO02 != null) {
                oooOO02.setCancelable(false);
            }
            OooOO0 oooOO03 = this.noInternetDialog;
            if (oooOO03 != null) {
                oooOO03.show();
                return;
            }
            return;
        }
        wja3o2vx62.invoke();
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        oOOO0O0O.oO0000oO.cWbN6pumKk cwbn6pumkk;
        LiveData R7N8DF4OVS;
        C7229OooOoOO oooOoOO;
        AppCompatImageView appCompatImageView;
        C7229OooOoOO oooOoOO2;
        AppCompatTextView appCompatTextView;
        C7229OooOoOO oooOoOO3;
        ConstraintLayout constraintLayout;
        String str;
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_app_languages, (ViewGroup) null, false);
        int i = R.id.divider;
        View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.divider, inflate);
        if (OooOO0o != null) {
            i = R.id.fl_banner;
            FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fl_banner, inflate);
            if (frameLayout != null) {
                i = R.id.lottieHintView;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.lottieHintView, inflate);
                if (lottieAnimationView != null) {
                    i = R.id.lottieHintViewOnList;
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.lottieHintViewOnList, inflate);
                    if (lottieAnimationView2 != null) {
                        i = R.id.rv_language;
                        RecyclerView recyclerView = (RecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rv_language, inflate);
                        if (recyclerView != null) {
                            i = R.id.toolbar;
                            View OooOO0o2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar, inflate);
                            if (OooOO0o2 != null) {
                                int i2 = R.id.backBtn;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.backBtn, OooOO0o2);
                                if (appCompatImageView2 != null) {
                                    i2 = R.id.btnApply;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnApply, OooOO0o2);
                                    if (appCompatImageView3 != null) {
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) OooOO0o2;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar, OooOO0o2);
                                        if (constraintLayout3 != null) {
                                            i = R.id.tv_title;
                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_title, OooOO0o2);
                                            if (appCompatTextView2 != null) {
                                                C7214HISPj7KHQ7 hISPj7KHQ7 = new C7214HISPj7KHQ7((ConstraintLayout) inflate, OooOO0o, frameLayout, lottieAnimationView, lottieAnimationView2, recyclerView, new C7229OooOoOO(constraintLayout2, appCompatImageView2, appCompatImageView3, constraintLayout3, appCompatTextView2));
                                                this.mBinding = hISPj7KHQ7;
                                                setContentView((View) hISPj7KHQ7.HISPj7KHQ7());
                                                if (!C7033HISPj7KHQ7.DxDJysLV5r()) {
                                                    boolean OooOOO0 = OooOOO0();
                                                    int i3 = R.string.screen_app_lang;
                                                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(OooOOO0 ? R.string.screen_splash_app_language : R.string.screen_app_lang, this);
                                                    if (OooOOO0()) {
                                                        i3 = R.string.screen_splash_app_language;
                                                    }
                                                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0OO(i3, this);
                                                    AdsControlModel.Type type = eyd3OXAZgV.HISPj7KHQ7().getType();
                                                    if (type == null || (str = type.getAppLanguage()) == null) {
                                                        str = "big_native";
                                                    }
                                                    this.appLanguageScreenAdType = str;
                                                }
                                                if (!C7033HISPj7KHQ7.DxDJysLV5r()) {
                                                    OooOOOO(this);
                                                }
                                                C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7252HISPj7KHQ7(this, 1), 3);
                                                C7214HISPj7KHQ7 hISPj7KHQ72 = this.mBinding;
                                                if (!(hISPj7KHQ72 == null || (oooOoOO3 = hISPj7KHQ72.R7N8DF4OVS) == null || (constraintLayout = oooOoOO3.eyd3OXAZgV) == null)) {
                                                    constraintLayout.setVisibility(0);
                                                }
                                                C7214HISPj7KHQ7 hISPj7KHQ73 = this.mBinding;
                                                if (!(hISPj7KHQ73 == null || (oooOoOO2 = hISPj7KHQ73.R7N8DF4OVS) == null || (appCompatTextView = oooOoOO2.DxDJysLV5r) == null)) {
                                                    appCompatTextView.setText(getString(R.string.toolbar_tittle_choose_language));
                                                }
                                                C7214HISPj7KHQ7 hISPj7KHQ74 = this.mBinding;
                                                if (!(hISPj7KHQ74 == null || (oooOoOO = hISPj7KHQ74.R7N8DF4OVS) == null || (appCompatImageView = oooOoOO.Wja3o2vx62) == null)) {
                                                    appCompatImageView.setVisibility(0);
                                                }
                                                C7214HISPj7KHQ7 hISPj7KHQ75 = this.mBinding;
                                                if (hISPj7KHQ75 != null) {
                                                    boolean OooOOO02 = OooOOO0();
                                                    View view = hISPj7KHQ75.HISPj7KHQ7;
                                                    LottieAnimationView lottieAnimationView3 = hISPj7KHQ75.DxDJysLV5r;
                                                    LottieAnimationView lottieAnimationView4 = hISPj7KHQ75.eyd3OXAZgV;
                                                    C7229OooOoOO oooOoOO4 = hISPj7KHQ75.R7N8DF4OVS;
                                                    if (OooOOO02) {
                                                        AppCompatImageView appCompatImageView4 = oooOoOO4.HISPj7KHQ7;
                                                        C8255OooO0o0.OooOO0o(appCompatImageView4, "backBtn");
                                                        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatImageView4);
                                                        StatusbarColorUpdate(getColor(R.color.app_color));
                                                        C8255OooO0o0.OooOO0o(lottieAnimationView4, "lottieHintView");
                                                        float f = 0.0f;
                                                        lottieAnimationView4.setRotationY(lottieAnimationView4.getResources().getConfiguration().getLayoutDirection() == 1 ? 180.0f : 0.0f);
                                                        C8255OooO0o0.OooOO0o(lottieAnimationView3, "lottieHintViewOnList");
                                                        if (lottieAnimationView3.getResources().getConfiguration().getLayoutDirection() == 1) {
                                                            f = 180.0f;
                                                        }
                                                        lottieAnimationView3.setRotationY(f);
                                                        OooOO0o(false);
                                                        C8255OooO0o0.OooOO0o(view, "divider");
                                                        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(view);
                                                    } else {
                                                        C8255OooO0o0.OooOO0o(lottieAnimationView4, "lottieHintView");
                                                        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(lottieAnimationView4);
                                                        lottieAnimationView4.OyIbF7L6XB();
                                                        C8255OooO0o0.OooOO0o(lottieAnimationView3, "lottieHintViewOnList");
                                                        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(lottieAnimationView3);
                                                        lottieAnimationView3.OyIbF7L6XB();
                                                        oooOoOO4.DxDJysLV5r.setTextColor(Wja3o2vx62.getColor(this, R.color.lang_text));
                                                        AppCompatImageView appCompatImageView5 = oooOoOO4.Wja3o2vx62;
                                                        appCompatImageView5.getBackground().setTint(Wja3o2vx62.getColor(this, R.color.app_color));
                                                        AppCompatImageView appCompatImageView6 = oooOoOO4.HISPj7KHQ7;
                                                        C8255OooO0o0.OooOO0o(appCompatImageView6, "backBtn");
                                                        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatImageView6);
                                                        oooOoOO4.eyd3OXAZgV.setBackgroundColor(Wja3o2vx62.getColor(this, R.color.app_background_color));
                                                        StatusbarColorUpdate(Wja3o2vx62.getColor(this, R.color.common_background_color));
                                                        appCompatImageView5.setColorFilter(Wja3o2vx62.getColor(this, R.color.onlyWhite), PorterDuff.Mode.SRC_IN);
                                                        C8255OooO0o0.OooOO0o(view, "divider");
                                                        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(view);
                                                    }
                                                }
                                                C7214HISPj7KHQ7 hISPj7KHQ76 = this.mBinding;
                                                if (hISPj7KHQ76 != null) {
                                                    C7229OooOoOO oooOoOO5 = hISPj7KHQ76.R7N8DF4OVS;
                                                    AppCompatImageView appCompatImageView7 = oooOoOO5.HISPj7KHQ7;
                                                    C8255OooO0o0.OooOO0o(appCompatImageView7, "backBtn");
                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView7, new C7252HISPj7KHQ7(this, 2));
                                                    AppCompatImageView appCompatImageView8 = oooOoOO5.Wja3o2vx62;
                                                    C8255OooO0o0.OooOO0o(appCompatImageView8, "btnApply");
                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView8, new C7252HISPj7KHQ7(this, 3));
                                                }
                                                AppLanguageViewModel appLanguageViewModel = (AppLanguageViewModel) this.mViewModel$delegate.getValue();
                                                if (!(appLanguageViewModel == null || (R7N8DF4OVS = appLanguageViewModel.R7N8DF4OVS()) == null)) {
                                                    R7N8DF4OVS.observe(this, new C7250BsUTWEAMAI(new C7252HISPj7KHQ7(this, 4)));
                                                }
                                                AppLanguageViewModel appLanguageViewModel2 = (AppLanguageViewModel) this.mViewModel$delegate.getValue();
                                                if (appLanguageViewModel2 != null) {
                                                    kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(appLanguageViewModel2, (C9869SJowARcXwM) null, (CoroutineStart) null, new AppLanguageViewModel$getCountryWiseLanguages$1(appLanguageViewModel2, this, (C9872eyd3OXAZgV<? super AppLanguageViewModel$getCountryWiseLanguages$1>) null), 3);
                                                }
                                                ? obj = new Object();
                                                this.permissionManager = obj;
                                                obj.cWbN6pumKk(this);
                                                if (OooOOO0()) {
                                                    if (DeviceExtKt.cWbN6pumKk() && !checkRuntimePermission("android.permission.POST_NOTIFICATIONS") && (cwbn6pumkk = this.permissionManager) != null) {
                                                        cwbn6pumkk.OooO0o(this, new C6668Wja3o2vx62(23));
                                                    }
                                                    OooOO0o(true);
                                                }
                                                if (!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this)) {
                                                    OooOO0 oooOO0 = new OooOO0(this, this.permissionManager, true, (Function0) null, 8);
                                                    this.noInternetDialog = oooOO0;
                                                    oooOO0.setCanceledOnTouchOutside(false);
                                                    OooOO0 oooOO02 = this.noInternetDialog;
                                                    if (oooOO02 != null) {
                                                        oooOO02.setCancelable(false);
                                                    }
                                                    OooOO0 oooOO03 = this.noInternetDialog;
                                                    if (oooOO03 != null) {
                                                        oooOO03.show();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                Unit unit = Unit.INSTANCE;
                                                return;
                                            }
                                        }
                                        throw new NullPointerException("Missing required view with ID: ".concat(OooOO0o2.getResources().getResourceName(i)));
                                    }
                                }
                                i = i2;
                                throw new NullPointerException("Missing required view with ID: ".concat(OooOO0o2.getResources().getResourceName(i)));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        Handler handler = this.animationHandlerOnList;
        if (handler != null) {
            handler.removeCallbacks(this.animationRunnableOnList);
        }
        this.animationHandlerOnList = null;
        Handler handler2 = this.animationHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
        super.onDestroy();
    }

    public final void onNetworkAvailable() {
        FrameLayout frameLayout;
        super.onNetworkAvailable();
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        C7214HISPj7KHQ7 hISPj7KHQ7 = this.mBinding;
        if (!(hISPj7KHQ7 == null || (frameLayout = hISPj7KHQ7.Wja3o2vx62) == null || frameLayout.getVisibility() == 0)) {
            OooOOOO(this);
        }
        String string = getResources().getString(R.string.screen_splash_app_language);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        if (OooOOO0()) {
            SplashAdController.INSTANCE.preloadSplashFullScreenAds(this, false);
            String str = string;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(this, str, EventKeys.ob1, HISPj7KHQ7.getType().getOnBoarding(), false, HISPj7KHQ7.getControl().getOnBoarding().getNativeBanner01Enabled(), PsExtractor.AUDIO_STREAM);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(this, str, EventKeys.ob2, HISPj7KHQ7.getType().getOnBoarding(), false, HISPj7KHQ7.getControl().getOnBoarding().getNativeBanner02Enabled(), PsExtractor.AUDIO_STREAM);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(this, str, EventKeys.ob3, HISPj7KHQ7.getType().getOnBoarding(), false, HISPj7KHQ7.getControl().getOnBoarding().getNativeBanner03Enabled(), PsExtractor.AUDIO_STREAM);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(this, str, EventKeys.ob_full_screen, "big_native", false, HISPj7KHQ7.getControl().getOnBoarding().getFullScreenNativeEnabled(), PsExtractor.AUDIO_STREAM);
            if (!PreferenceHolder.INSTANCE.isSubscribed(this)) {
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(this, string, EventKeys.ob_paywall, HISPj7KHQ7.getType().getOnBoardingPaywall(), false, HISPj7KHQ7.getControl().getOnBoarding().getPaywallNativeEnabled(), PsExtractor.AUDIO_STREAM);
            }
        }
    }

    public final void onResume() {
        C7214HISPj7KHQ7 hISPj7KHQ7;
        FrameLayout frameLayout;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (hISPj7KHQ7 = this.mBinding) != null && (frameLayout = hISPj7KHQ7.Wja3o2vx62) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout);
        }
    }
}
