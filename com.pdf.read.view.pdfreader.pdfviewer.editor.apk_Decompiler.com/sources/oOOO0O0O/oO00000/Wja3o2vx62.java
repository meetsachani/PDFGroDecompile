package oOOO0O0O.oO00000;

import android.content.Context;
import com.facebook.login.R7N8DF4OVS;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.RemoteConfigKt;
import com.google.gson.Gson;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.RcManager$wasPaywallCounterMatched$$inlined$convertToList$1;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.RcAppUpdateModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.RcInAppRedirector;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RcDocumentFunctionManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

public final class Wja3o2vx62 {
    /* access modifiers changed from: private */
    @Nullable
    public static volatile Wja3o2vx62 instance;
    /* access modifiers changed from: private */
    @Nullable
    public PaywallAllDataModel.PaywallDetailsModel paywallUIModel;
    /* access modifiers changed from: private */
    @Nullable
    public RcAppUpdateModel rcAppUpdateModel;
    @Nullable
    private RCCommonDetailsModel rcCommonDetailsDataModel;
    @Nullable
    private RcInAppRedirector rcInAppRedirector;
    /* access modifiers changed from: private */
    @Nullable
    public FirebaseRemoteConfig remoteConfig;

    public static void OooO0oO(Wja3o2vx62 wja3o2vx62) {
        Task<Boolean> fetchAndActivate;
        C7098Wja3o2vx62 wja3o2vx622 = new C7098Wja3o2vx62(14);
        wja3o2vx62.getClass();
        try {
            FirebaseRemoteConfig instance2 = FirebaseRemoteConfig.getInstance();
            wja3o2vx62.remoteConfig = instance2;
            if (instance2 != null) {
                instance2.setConfigSettingsAsync(RemoteConfigKt.remoteConfigSettings(new C7098Wja3o2vx62(15)));
            }
            FirebaseRemoteConfig firebaseRemoteConfig = wja3o2vx62.remoteConfig;
            if (firebaseRemoteConfig != null) {
                firebaseRemoteConfig.setDefaultsAsync((int) R.xml.remote_config_defaults);
            }
            FirebaseRemoteConfig firebaseRemoteConfig2 = wja3o2vx62.remoteConfig;
            if (firebaseRemoteConfig2 != null) {
                firebaseRemoteConfig2.addOnConfigUpdateListener(new HISPj7KHQ7(wja3o2vx62));
            }
            FirebaseRemoteConfig firebaseRemoteConfig3 = wja3o2vx62.remoteConfig;
            if (firebaseRemoteConfig3 != null && (fetchAndActivate = firebaseRemoteConfig3.fetchAndActivate()) != null) {
                fetchAndActivate.addOnCompleteListener(new R7N8DF4OVS(wja3o2vx622));
            }
        } catch (Exception | IllegalStateException | RuntimeException unused) {
        }
    }

    public final boolean OooO(Integer num) {
        List list;
        String Oooo0 = C6887OooO0oo.Oooo0(OooO0oo("splash_paywall_count"), new C7139DxDJysLV5r(7));
        try {
            if (C3595DxDJysLV5r.OooOOO0(Oooo0)) {
                Object fromJson = new Gson().fromJson(Oooo0, new RcManager$wasPaywallCounterMatched$$inlined$convertToList$1().getType());
                C8255OooO0o0.OooOO0(fromJson);
                list = (List) fromJson;
            } else {
                list = EmptyList.INSTANCE;
            }
        } catch (Exception unused) {
            list = EmptyList.INSTANCE;
        }
        return list.contains(Integer.valueOf(num.intValue()));
    }

    public final int OooO00o() {
        FirebaseRemoteConfigInfo info;
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig == null || (info = firebaseRemoteConfig.getInfo()) == null) {
            return -2;
        }
        return info.getLastFetchStatus();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v4, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel OooO0O0() {
        /*
            r19 = this;
            java.lang.String r0 = "configuration_base_data"
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel r18 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel
            r1 = r18
            r16 = 16383(0x3fff, float:2.2957E-41)
            r17 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1 = r19
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r2 = r1.remoteConfig     // Catch:{ Exception -> 0x0026 }
            if (r2 == 0) goto L_0x0028
            java.lang.String r0 = r2.getString(r0)     // Catch:{ Exception -> 0x0026 }
            goto L_0x0029
        L_0x0026:
            r0 = move-exception
            goto L_0x0038
        L_0x0028:
            r0 = 0
        L_0x0029:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0026 }
            com.google.gson.Gson r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.R7N8DF4OVS()     // Catch:{ Exception -> 0x0026 }
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel> r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel.class
            java.lang.Object r18 = r2.fromJson((java.lang.String) r0, r3)     // Catch:{ Exception -> 0x0026 }
            goto L_0x003b
        L_0x0038:
            r0.printStackTrace()
        L_0x003b:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel r18 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel) r18
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00000.Wja3o2vx62.OooO0O0():com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel");
    }

    public final RcInAppRedirector OooO0OO(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (this.rcInAppRedirector == null) {
            if (this.remoteConfig == null) {
                OooO0oO(this);
            }
            FirebaseRemoteConfig firebaseRemoteConfig = C8255OooO0o0.Oooo00O().remoteConfig;
            String string = firebaseRemoteConfig != null ? firebaseRemoteConfig.getString(C3607eyd3OXAZgV.OooOo0o(R.string.const_rc_in_app_redirector, context)) : null;
            if ((string == null ? "" : string).length() > 0) {
                this.rcInAppRedirector = (RcInAppRedirector) new Gson().fromJson(string, RcInAppRedirector.class);
            }
        }
        return this.rcInAppRedirector;
    }

    public final RcAppUpdateModel OooO0Oo(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (this.rcAppUpdateModel == null) {
            if (this.remoteConfig == null) {
                OooO0oO(this);
            }
            FirebaseRemoteConfig firebaseRemoteConfig = C8255OooO0o0.Oooo00O().remoteConfig;
            String string = firebaseRemoteConfig != null ? firebaseRemoteConfig.getString(C3607eyd3OXAZgV.OooOo0o(R.string.const_rc_in_app_update, context)) : null;
            if ((string == null ? "" : string).length() > 0) {
                this.rcAppUpdateModel = (RcAppUpdateModel) new Gson().fromJson(string, RcAppUpdateModel.class);
            }
        }
        return this.rcAppUpdateModel;
    }

    public final FirebaseRemoteConfig OooO0o() {
        return this.remoteConfig;
    }

    public final PaywallAllDataModel.PaywallDetailsModel OooO0o0(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (this.paywallUIModel == null) {
            if (this.remoteConfig == null) {
                OooO0oO(this);
            }
            FirebaseRemoteConfig firebaseRemoteConfig = C8255OooO0o0.Oooo00O().remoteConfig;
            String string = firebaseRemoteConfig != null ? firebaseRemoteConfig.getString(C3607eyd3OXAZgV.OooOo0o(R.string.const_rc_paywall_data, context)) : null;
            if ((string == null ? "" : string).length() > 0) {
                this.paywallUIModel = (PaywallAllDataModel.PaywallDetailsModel) new Gson().fromJson(string, PaywallAllDataModel.PaywallDetailsModel.class);
            }
        }
        return this.paywallUIModel;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = r0.getString(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String OooO0oo(java.lang.String r2) {
        /*
            r1 = this;
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r0 = r1.remoteConfig
            if (r0 == 0) goto L_0x000a
            java.lang.String r2 = r0.getString(r2)
            if (r2 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r2 = ""
        L_0x000c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00000.Wja3o2vx62.OooO0oo(java.lang.String):java.lang.String");
    }

    public final boolean OooOO0(Integer num) {
        String Oooo0 = C6887OooO0oo.Oooo0(OooO0oo("home_rateus_visibility_counter"), new C7139DxDJysLV5r(5));
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(Oooo0);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String optString = jSONArray.getJSONObject(i).optString("value");
                C8255OooO0o0.OooOO0o(optString, "optString(...)");
                Integer o0ooOoO = C8337OooOOo0.o0ooOoO(optString);
                if (o0ooOoO != null) {
                    arrayList.add(Integer.valueOf(o0ooOoO.intValue()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList.contains(Integer.valueOf(num.intValue()));
    }

    public final RcDocumentFunctionManager OyIbF7L6XB() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        return (RcDocumentFunctionManager) new Gson().fromJson(C6887OooO0oo.Oooo0(firebaseRemoteConfig != null ? firebaseRemoteConfig.getString("pdf_edit_manager") : null, new C7139DxDJysLV5r(6)), RcDocumentFunctionManager.class);
    }

    public final AdsControlModel R7N8DF4OVS() {
        String str = null;
        Object adsControlModel = new AdsControlModel((AdsControlModel.Type) null, (AdsControlModel.Control) null, 3, (C8263OyIbF7L6XB) null);
        try {
            FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
            if (firebaseRemoteConfig != null) {
                str = firebaseRemoteConfig.getString("ads_control");
            }
            adsControlModel = HISPj7KHQ7.R7N8DF4OVS().fromJson(String.valueOf(str), AdsControlModel.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return (AdsControlModel) adsControlModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager SJowARcXwM() {
        /*
            r8 = this;
            java.lang.String r0 = "call_sdk_manager"
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager r7 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r8.remoteConfig     // Catch:{ Exception -> 0x0016 }
            if (r1 == 0) goto L_0x0018
            java.lang.String r0 = r1.getString(r0)     // Catch:{ Exception -> 0x0016 }
            goto L_0x0019
        L_0x0016:
            r0 = move-exception
            goto L_0x0028
        L_0x0018:
            r0 = 0
        L_0x0019:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0016 }
            com.google.gson.Gson r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.R7N8DF4OVS()     // Catch:{ Exception -> 0x0016 }
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager> r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager.class
            java.lang.Object r7 = r1.fromJson((java.lang.String) r0, r2)     // Catch:{ Exception -> 0x0016 }
            goto L_0x002b
        L_0x0028:
            r0.printStackTrace()
        L_0x002b:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager r7 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00000.Wja3o2vx62.SJowARcXwM():com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.CallerManager");
    }

    public final String cWbN6pumKk() {
        RCCommonDetailsModel OooO0O0 = OooO0O0();
        String OooOo0 = C8253OooO0Oo.OooOo0(C3595DxDJysLV5r.OooOO0o(OooO0O0 != null ? OooO0O0.getBase_url() : null, "gVaa3oPu11010001110100111010011100001110011011101001011110101111110000111100001101001111000011001001100110111001011001011100001110010011001011110010010111011000011110000111000011100111110011111000011001011100011110100111000011101100111001101011101100011110111111011010101111111011001100010101111"));
        C8255OooO0o0.OooOO0(OooOo0);
        return OooOo0;
    }
}
