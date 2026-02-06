package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper;

import android.util.Log;
import androidx.annotation.Keep;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Triple;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Keep
public final class AdsCacheController {
    /* access modifiers changed from: private */
    public static final String allTogetherRequested$lambda$0() {
        return JsonUtils.EMPTY_JSON;
    }

    /* access modifiers changed from: private */
    public static final String getAdMobMainID$lambda$3() {
        return JsonUtils.EMPTY_JSON;
    }

    /* access modifiers changed from: private */
    public static final String getAdmobBackUpID$lambda$6() {
        return JsonUtils.EMPTY_JSON;
    }

    /* access modifiers changed from: private */
    public static final String getExpireTime$lambda$1() {
        return JsonUtils.EMPTY_JSON;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ba, code lost:
        return "onboarding";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String getJSONFromValue(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            switch(r0) {
                case -1669477924: goto L_0x00f9;
                case -1253548464: goto L_0x00ed;
                case -1252997409: goto L_0x00e1;
                case -486630755: goto L_0x00d5;
                case -172305542: goto L_0x00c9;
                case 102224: goto L_0x00bd;
                case 109758: goto L_0x00b1;
                case 109759: goto L_0x00a8;
                case 109760: goto L_0x009e;
                case 114095: goto L_0x0090;
                case 3026084: goto L_0x0082;
                case 3208415: goto L_0x0078;
                case 3404036: goto L_0x006a;
                case 3536995: goto L_0x005c;
                case 105524921: goto L_0x004e;
                case 105525259: goto L_0x0040;
                case 1167588684: goto L_0x0032;
                case 1835510886: goto L_0x0024;
                case 1918101743: goto L_0x0016;
                case 1957885779: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x0104
        L_0x0009:
            java.lang.String r0 = "int_tap"
            boolean r1 = r3.equals(r0)
            if (r1 != 0) goto L_0x0013
            goto L_0x0104
        L_0x0013:
            r3 = r0
            goto L_0x0104
        L_0x0016:
            java.lang.String r0 = "call_end_t"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0020
            goto L_0x0104
        L_0x0020:
            java.lang.String r3 = "callEndTop"
            goto L_0x0104
        L_0x0024:
            java.lang.String r0 = "app_lang2"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x002e
            goto L_0x0104
        L_0x002e:
            java.lang.String r3 = "appLanguage2"
            goto L_0x0104
        L_0x0032:
            java.lang.String r0 = "app_lang"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x003c
            goto L_0x0104
        L_0x003c:
            java.lang.String r3 = "appLanguage"
            goto L_0x0104
        L_0x0040:
            java.lang.String r0 = "ob_s2"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x004a
            goto L_0x0104
        L_0x004a:
            java.lang.String r3 = "onboardingSess02"
            goto L_0x0104
        L_0x004e:
            java.lang.String r0 = "ob_fs"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0058
            goto L_0x0104
        L_0x0058:
            java.lang.String r3 = "onboardingFullScreen"
            goto L_0x0104
        L_0x005c:
            java.lang.String r0 = "spl2"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0066
            goto L_0x0104
        L_0x0066:
            java.lang.String r3 = "splashSession2"
            goto L_0x0104
        L_0x006a:
            java.lang.String r0 = "ob_p"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0074
            goto L_0x0104
        L_0x0074:
            java.lang.String r3 = "onboardingPaywall"
            goto L_0x0104
        L_0x0078:
            java.lang.String r0 = "home"
            boolean r1 = r3.equals(r0)
            if (r1 != 0) goto L_0x0013
            goto L_0x0104
        L_0x0082:
            java.lang.String r0 = "bkup"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x008c
            goto L_0x0104
        L_0x008c:
            java.lang.String r3 = "backupIds"
            goto L_0x0104
        L_0x0090:
            java.lang.String r0 = "spl"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x009a
            goto L_0x0104
        L_0x009a:
            java.lang.String r3 = "splash"
            goto L_0x0104
        L_0x009e:
            java.lang.String r0 = "ob3"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00ba
            goto L_0x0104
        L_0x00a8:
            java.lang.String r0 = "ob2"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00ba
            goto L_0x0104
        L_0x00b1:
            java.lang.String r0 = "ob1"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00ba
            goto L_0x0104
        L_0x00ba:
            java.lang.String r3 = "onboarding"
            goto L_0x0104
        L_0x00bd:
            java.lang.String r0 = "gen"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00c6
            goto L_0x0104
        L_0x00c6:
            java.lang.String r3 = "general"
            goto L_0x0104
        L_0x00c9:
            java.lang.String r0 = "call_end"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00d2
            goto L_0x0104
        L_0x00d2:
            java.lang.String r3 = "callEnd"
            goto L_0x0104
        L_0x00d5:
            java.lang.String r0 = "homeExit"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x0104
        L_0x00de:
            java.lang.String r3 = "home_exit"
            goto L_0x0104
        L_0x00e1:
            java.lang.String r0 = "iu_screen"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00ea
            goto L_0x0104
        L_0x00ea:
            java.lang.String r3 = "IUScreen"
            goto L_0x0104
        L_0x00ed:
            java.lang.String r0 = "iu_sc_two"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x00f6
            goto L_0x0104
        L_0x00f6:
            java.lang.String r3 = "IUScreenTwo"
            goto L_0x0104
        L_0x00f9:
            java.lang.String r0 = "ob_perm"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0102
            goto L_0x0104
        L_0x0102:
            java.lang.String r3 = "onboardingPermission"
        L_0x0104:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController.getJSONFromValue(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.String] */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x004b, code lost:
        if (r2 == null) goto L_0x00b9;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean allTogetherRequested() {
        /*
            r5 = this;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.FirebaseJsonArrayHelper r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.FirebaseJsonArrayHelper.INSTANCE
            oOOO0O0O.oO00000.Wja3o2vx62 r1 = oOOO0O0O.o.eyd3OXAZgV.BsUTWEAMAI()
            java.lang.String r2 = "adid_controller"
            java.lang.String r1 = r1.OooO0oo(r2)
            oOOO0O0O.o0ooooO0.DxDJysLV5r r2 = new oOOO0O0O.o0ooooO0.DxDJysLV5r
            r3 = 1
            r2.<init>(r3)
            java.lang.String r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Oooo0(r1, r2)
            java.lang.String r2 = "request_type"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>(r1)
            r1 = 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String[] r1 = (java.lang.String[]) r1
            java.lang.Object r0 = r0.get(r3, r1)
            java.lang.String r1 = "loop"
            r2 = 0
            if (r0 == 0) goto L_0x00ba
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r4 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r3)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r3)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x004f
            java.lang.String r0 = r0.toString()
            boolean r3 = r0 instanceof java.lang.String
            if (r3 != 0) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r2 = r0
        L_0x004b:
            if (r2 != 0) goto L_0x00ba
            goto L_0x00b9
        L_0x004f:
            java.lang.Class r3 = java.lang.Integer.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r3)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0068
            boolean r3 = r0 instanceof java.lang.Number
            if (r3 == 0) goto L_0x0062
            r2 = r0
            java.lang.Number r2 = (java.lang.Number) r2
        L_0x0062:
            if (r2 == 0) goto L_0x00b9
            r2.intValue()
            goto L_0x00b9
        L_0x0068:
            java.lang.Class r3 = java.lang.Double.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r3)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x0081
            boolean r3 = r0 instanceof java.lang.Number
            if (r3 == 0) goto L_0x007b
            r2 = r0
            java.lang.Number r2 = (java.lang.Number) r2
        L_0x007b:
            if (r2 == 0) goto L_0x00b9
            r2.doubleValue()
            goto L_0x00b9
        L_0x0081:
            java.lang.Class r2 = java.lang.Boolean.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r2)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x0094
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L_0x00b9
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L_0x00b9
        L_0x0094:
            java.lang.Class<org.json.JSONArray> r2 = org.json.JSONArray.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r2)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x00a7
            boolean r2 = r0 instanceof org.json.JSONArray
            if (r2 == 0) goto L_0x00b9
            org.json.JSONArray r0 = (org.json.JSONArray) r0
            goto L_0x00b9
        L_0x00a7:
            java.lang.Class<org.json.JSONObject> r2 = org.json.JSONObject.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r2)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x00b9
            boolean r2 = r0 instanceof org.json.JSONObject
            if (r2 == 0) goto L_0x00b9
            org.json.JSONObject r0 = (org.json.JSONObject) r0
        L_0x00b9:
            r2 = r1
        L_0x00ba:
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController.allTogetherRequested():boolean");
    }

    @NotNull
    public final String getAdID(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "adType");
        C8255OooO0o0.OooOOO0(str2, "adid");
        return str2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r0v4 */
    /* JADX WARNING: type inference failed for: r0v10 */
    /* JADX WARNING: type inference failed for: r0v23, types: [java.lang.Number] */
    /* JADX WARNING: type inference failed for: r0v26, types: [java.lang.Number] */
    /* JADX WARNING: type inference failed for: r0v29 */
    /* JADX WARNING: type inference failed for: r0v30 */
    /* JADX WARNING: type inference failed for: r0v31 */
    /* JADX WARNING: type inference failed for: r0v32 */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x005c, code lost:
        if (r0 == 0) goto L_0x00ca;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel getAdMobMainID(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r4 = this;
            java.lang.String r0 = "adType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "adFrom"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "defaultValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.FirebaseJsonArrayHelper r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.FirebaseJsonArrayHelper.INSTANCE
            oOOO0O0O.oO00000.Wja3o2vx62 r1 = oOOO0O0O.o.eyd3OXAZgV.BsUTWEAMAI()
            java.lang.String r2 = "adid_controller"
            java.lang.String r1 = r1.OooO0oo(r2)
            oOOO0O0O.o0ooooO0.DxDJysLV5r r2 = new oOOO0O0O.o0ooooO0.DxDJysLV5r
            r3 = 2
            r2.<init>(r3)
            java.lang.String r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Oooo0(r1, r2)
            java.lang.String r2 = "mainIds"
            java.lang.String r3 = r4.getJSONFromValue(r6)
            java.lang.String[] r5 = new java.lang.String[]{r2, r3, r5}
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r1)
            r1 = 3
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String[] r5 = (java.lang.String[]) r5
            java.lang.Object r5 = r0.get(r2, r5)
            r0 = 0
            if (r5 == 0) goto L_0x00cb
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0060
            java.lang.String r5 = r5.toString()
            boolean r1 = r5 instanceof java.lang.String
            if (r1 != 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r0 = r5
        L_0x005c:
            if (r0 != 0) goto L_0x00cb
            goto L_0x00ca
        L_0x0060:
            java.lang.Class r1 = java.lang.Integer.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0079
            boolean r1 = r5 instanceof java.lang.Number
            if (r1 == 0) goto L_0x0073
            r0 = r5
            java.lang.Number r0 = (java.lang.Number) r0
        L_0x0073:
            if (r0 == 0) goto L_0x00ca
            r0.intValue()
            goto L_0x00ca
        L_0x0079:
            java.lang.Class r1 = java.lang.Double.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0092
            boolean r1 = r5 instanceof java.lang.Number
            if (r1 == 0) goto L_0x008c
            r0 = r5
            java.lang.Number r0 = (java.lang.Number) r0
        L_0x008c:
            if (r0 == 0) goto L_0x00ca
            r0.doubleValue()
            goto L_0x00ca
        L_0x0092:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x00a5
            boolean r0 = r5 instanceof java.lang.Boolean
            if (r0 == 0) goto L_0x00ca
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            goto L_0x00ca
        L_0x00a5:
            java.lang.Class<org.json.JSONArray> r0 = org.json.JSONArray.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x00b8
            boolean r0 = r5 instanceof org.json.JSONArray
            if (r0 == 0) goto L_0x00ca
            org.json.JSONArray r5 = (org.json.JSONArray) r5
            goto L_0x00ca
        L_0x00b8:
            java.lang.Class<org.json.JSONObject> r0 = org.json.JSONObject.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x00ca
            boolean r0 = r5 instanceof org.json.JSONObject
            if (r0 == 0) goto L_0x00ca
            org.json.JSONObject r5 = (org.json.JSONObject) r5
        L_0x00ca:
            r0 = r7
        L_0x00cb:
            if (r0 == 0) goto L_0x00ee
            int r5 = r0.length()
            if (r5 != 0) goto L_0x00d4
            goto L_0x00ee
        L_0x00d4:
            com.google.gson.Gson r5 = new com.google.gson.Gson
            r5.<init>()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController$getAdMobMainID$rcModel$1 r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController$getAdMobMainID$rcModel$1
            r1.<init>()
            java.lang.reflect.Type r1 = r1.getType()
            java.lang.Object r5 = r5.fromJson((java.lang.String) r0, (java.lang.reflect.Type) r1)
            java.lang.String r0 = "fromJson(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel r5 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel) r5
            goto L_0x00f4
        L_0x00ee:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel r5 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel
            r0 = 1
            r5.<init>(r7, r0)
        L_0x00f4:
            java.lang.String r0 = r5.getAdid()
            int r1 = r0.length()
            if (r1 != 0) goto L_0x00ff
            goto L_0x0100
        L_0x00ff:
            r7 = r0
        L_0x0100:
            int r5 = r5.getVolume()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel
            r0.<init>(r7, r5)
            r0.setKeyFrom(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController.getAdMobMainID(java.lang.String, java.lang.String, java.lang.String):com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel");
    }

    @NotNull
    public final RCBackupAdAdIdDataModel getAdMobMainIDForBanner(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "mAdFrom");
        C8255OooO0o0.OooOOO0(str2, "bannerAdControl");
        C8255OooO0o0.OooOOO0(str3, "defaultValue");
        int hashCode = str.hashCode();
        String str4 = EventKeys.gen_lb;
        if (hashCode == -1249517371 ? str.equals(str4) : hashCode == -1249517154 ? str.equals(EventKeys.gen_sb) : !(hashCode != 98240307 || !str.equals(EventKeys.gen_b))) {
            str = "gen";
        }
        RCBackupAdAdIdDataModel adMobMainID = getAdMobMainID(str.equals("gen") ? str2.equals("square_banner") ? "square_banner" : str2.equals("large_banner") ? "large_banner" : "adaptive_banner" : "banner", str, str3);
        if (!str.equals("gen")) {
            str4 = str;
        } else if (str2.equals("square_banner")) {
            str4 = EventKeys.gen_sb;
        } else if (!str2.equals("large_banner")) {
            str4 = EventKeys.gen_b;
        }
        adMobMainID.setKeyFrom(str4);
        return adMobMainID;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x004d, code lost:
        if (r7 == null) goto L_0x00bd;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList<com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel> getAdmobBackUpID(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "adType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.FirebaseJsonArrayHelper r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.FirebaseJsonArrayHelper.INSTANCE
            oOOO0O0O.oO00000.Wja3o2vx62 r1 = oOOO0O0O.o.eyd3OXAZgV.BsUTWEAMAI()
            java.lang.String r2 = "adid_controller"
            java.lang.String r1 = r1.OooO0oo(r2)
            oOOO0O0O.o0ooooO0.DxDJysLV5r r2 = new oOOO0O0O.o0ooooO0.DxDJysLV5r
            r3 = 4
            r2.<init>(r3)
            java.lang.String r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Oooo0(r1, r2)
            java.lang.String r2 = "backupIds"
            java.lang.String[] r7 = new java.lang.String[]{r2, r7}
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r1)
            r1 = 2
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r1)
            java.lang.String[] r7 = (java.lang.String[]) r7
            java.lang.Object r7 = r0.get(r2, r7)
            r0 = 0
            if (r7 == 0) goto L_0x00c0
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0051
            java.lang.String r7 = r7.toString()
            boolean r1 = r7 instanceof java.lang.String
            if (r1 != 0) goto L_0x004d
            r7 = r0
        L_0x004d:
            if (r7 != 0) goto L_0x00c1
            goto L_0x00bd
        L_0x0051:
            java.lang.Class r1 = java.lang.Integer.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x006b
            boolean r1 = r7 instanceof java.lang.Number
            if (r1 == 0) goto L_0x0064
            java.lang.Number r7 = (java.lang.Number) r7
            goto L_0x0065
        L_0x0064:
            r7 = r0
        L_0x0065:
            if (r7 == 0) goto L_0x00bd
            r7.intValue()
            goto L_0x00bd
        L_0x006b:
            java.lang.Class r1 = java.lang.Double.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0085
            boolean r1 = r7 instanceof java.lang.Number
            if (r1 == 0) goto L_0x007e
            java.lang.Number r7 = (java.lang.Number) r7
            goto L_0x007f
        L_0x007e:
            r7 = r0
        L_0x007f:
            if (r7 == 0) goto L_0x00bd
            r7.doubleValue()
            goto L_0x00bd
        L_0x0085:
            java.lang.Class r1 = java.lang.Boolean.TYPE
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0098
            boolean r1 = r7 instanceof java.lang.Boolean
            if (r1 == 0) goto L_0x00bd
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            goto L_0x00bd
        L_0x0098:
            java.lang.Class<org.json.JSONArray> r1 = org.json.JSONArray.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x00ab
            boolean r1 = r7 instanceof org.json.JSONArray
            if (r1 == 0) goto L_0x00bd
            org.json.JSONArray r7 = (org.json.JSONArray) r7
            goto L_0x00bd
        L_0x00ab:
            java.lang.Class<org.json.JSONObject> r1 = org.json.JSONObject.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x00bd
            boolean r1 = r7 instanceof org.json.JSONObject
            if (r1 == 0) goto L_0x00bd
            org.json.JSONObject r7 = (org.json.JSONObject) r7
        L_0x00bd:
            java.lang.String r7 = "[]"
            goto L_0x00c1
        L_0x00c0:
            r7 = r0
        L_0x00c1:
            if (r7 == 0) goto L_0x00e4
            int r1 = r7.length()
            if (r1 != 0) goto L_0x00ca
            goto L_0x00e4
        L_0x00ca:
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController$getAdmobBackUpID$arrayList$1 r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController$getAdmobBackUpID$arrayList$1
            r2.<init>()
            java.lang.reflect.Type r2 = r2.getType()
            java.lang.Object r7 = r1.fromJson((java.lang.String) r7, (java.lang.reflect.Type) r2)
            java.lang.String r1 = "fromJson(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r1)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            goto L_0x00e9
        L_0x00e4:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x00e9:
            boolean r1 = r7.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == 0) goto L_0x012d
            int r1 = r7.size()
            java.lang.String r3 = "bkup"
            r4 = 0
            if (r1 != r2) goto L_0x0104
            java.lang.Object r0 = r7.get(r4)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel) r0
            r0.setKeyFrom(r3)
            goto L_0x012d
        L_0x0104:
            java.util.Iterator r1 = r7.iterator()
        L_0x0108:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x012d
            java.lang.Object r2 = r1.next()
            int r5 = r4 + 1
            if (r4 < 0) goto L_0x0129
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel r2 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel) r2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r2.setKeyFrom(r4)
            r4 = r5
            goto L_0x0108
        L_0x0129:
            oOOO0O0O.oO0oO0.OooOO0O.o00oO0O()
            throw r0
        L_0x012d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController.getAdmobBackUpID(java.lang.String):java.util.ArrayList");
    }

    @NotNull
    public final ArrayList<RCBackupAdAdIdDataModel> getAdmobBackUpIDForBanner(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "bannerAdControl");
        ArrayList<RCBackupAdAdIdDataModel> admobBackUpID = getAdmobBackUpID(str.equals("square_banner") ? "square_banner" : str.equals("large_banner") ? "large_banner" : "adaptive_banner");
        if (!admobBackUpID.isEmpty()) {
            int size = admobBackUpID.size();
            String str2 = EventKeys.backUpID_b;
            int i = 0;
            if (size == 1) {
                RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = admobBackUpID.get(0);
                if (str.equals("square_banner")) {
                    str2 = EventKeys.backUpID_sb;
                } else if (str.equals("large_banner")) {
                    str2 = EventKeys.backUpID_lb;
                }
                rCBackupAdAdIdDataModel.setKeyFrom(str2);
            } else {
                for (T next : admobBackUpID) {
                    int i2 = i + 1;
                    if (i >= 0) {
                        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel2 = (RCBackupAdAdIdDataModel) next;
                        String str3 = str.equals("square_banner") ? EventKeys.backUpID_sb : str.equals("large_banner") ? EventKeys.backUpID_lb : str2;
                        rCBackupAdAdIdDataModel2.setKeyFrom(str3 + i2);
                        i = i2;
                    } else {
                        OooOO0O.o00oO0O();
                        throw null;
                    }
                }
            }
        }
        return admobBackUpID;
    }

    @NotNull
    public final Triple<Pair<Long, Long>, Pair<Long, Long>, Long> getExpireTime() {
        String Oooo0 = C6887OooO0oo.Oooo0(eyd3OXAZgV.BsUTWEAMAI().OooO0oo("adid_controller"), new C7139DxDJysLV5r(3));
        FirebaseJsonArrayHelper firebaseJsonArrayHelper = FirebaseJsonArrayHelper.INSTANCE;
        long j = 1;
        Long l = 1L;
        Object obj = firebaseJsonArrayHelper.get(new JSONObject(Oooo0), (String[]) Arrays.copyOf(new String[]{"int_expire_time"}, 1));
        Class<JSONObject> cls = JSONObject.class;
        Class<JSONArray> cls2 = JSONArray.class;
        Class<String> cls3 = String.class;
        Class<Long> cls4 = Long.class;
        if (obj != null) {
            C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(cls4);
            if (Wja3o2vx62.equals(C8256OooO0oO.Wja3o2vx62(cls3))) {
                obj.toString();
            } else if (Wja3o2vx62.equals(C8256OooO0oO.Wja3o2vx62(Integer.TYPE))) {
                Number number = obj instanceof Number ? (Number) obj : null;
                if (number != null) {
                    number.intValue();
                }
            } else if (Wja3o2vx62.equals(C8256OooO0oO.Wja3o2vx62(Double.TYPE))) {
                Number number2 = obj instanceof Number ? (Number) obj : null;
                if (number2 != null) {
                    number2.doubleValue();
                }
            } else if (Wja3o2vx62.equals(C8256OooO0oO.Wja3o2vx62(Boolean.TYPE))) {
                if (obj instanceof Boolean) {
                    Boolean bool = (Boolean) obj;
                }
            } else if (Wja3o2vx62.equals(C8256OooO0oO.Wja3o2vx62(cls2))) {
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj;
                }
            } else if (Wja3o2vx62.equals(C8256OooO0oO.Wja3o2vx62(cls)) && (obj instanceof JSONObject)) {
                JSONObject jSONObject = (JSONObject) obj;
            }
        } else {
            l = null;
        }
        Long l2 = 1L;
        Object obj2 = firebaseJsonArrayHelper.get(new JSONObject(Oooo0), (String[]) Arrays.copyOf(new String[]{"native_expire_time"}, 1));
        if (obj2 != null) {
            C8267cWbN6pumKk Wja3o2vx622 = C8256OooO0oO.Wja3o2vx62(cls4);
            if (Wja3o2vx622.equals(C8256OooO0oO.Wja3o2vx62(cls3))) {
                obj2.toString();
            } else if (Wja3o2vx622.equals(C8256OooO0oO.Wja3o2vx62(Integer.TYPE))) {
                Number number3 = obj2 instanceof Number ? (Number) obj2 : null;
                if (number3 != null) {
                    number3.intValue();
                }
            } else if (Wja3o2vx622.equals(C8256OooO0oO.Wja3o2vx62(Double.TYPE))) {
                Number number4 = obj2 instanceof Number ? (Number) obj2 : null;
                if (number4 != null) {
                    number4.doubleValue();
                }
            } else if (Wja3o2vx622.equals(C8256OooO0oO.Wja3o2vx62(Boolean.TYPE))) {
                if (obj2 instanceof Boolean) {
                    Boolean bool2 = (Boolean) obj2;
                }
            } else if (Wja3o2vx622.equals(C8256OooO0oO.Wja3o2vx62(cls2))) {
                if (obj2 instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj2;
                }
            } else if (Wja3o2vx622.equals(C8256OooO0oO.Wja3o2vx62(cls)) && (obj2 instanceof JSONObject)) {
                JSONObject jSONObject2 = (JSONObject) obj2;
            }
        } else {
            l2 = null;
        }
        Long l3 = 1L;
        Object obj3 = firebaseJsonArrayHelper.get(new JSONObject(Oooo0), (String[]) Arrays.copyOf(new String[]{"banner_expire_time"}, 1));
        if (obj3 != null) {
            C8267cWbN6pumKk Wja3o2vx623 = C8256OooO0oO.Wja3o2vx62(cls4);
            if (Wja3o2vx623.equals(C8256OooO0oO.Wja3o2vx62(cls3))) {
                obj3.toString();
            } else if (Wja3o2vx623.equals(C8256OooO0oO.Wja3o2vx62(Integer.TYPE))) {
                Number number5 = obj3 instanceof Number ? (Number) obj3 : null;
                if (number5 != null) {
                    number5.intValue();
                }
            } else if (Wja3o2vx623.equals(C8256OooO0oO.Wja3o2vx62(Double.TYPE))) {
                Number number6 = obj3 instanceof Number ? (Number) obj3 : null;
                if (number6 != null) {
                    number6.doubleValue();
                }
            } else if (Wja3o2vx623.equals(C8256OooO0oO.Wja3o2vx62(Boolean.TYPE))) {
                if (obj3 instanceof Boolean) {
                    Boolean bool3 = (Boolean) obj3;
                }
            } else if (Wja3o2vx623.equals(C8256OooO0oO.Wja3o2vx62(cls2))) {
                if (obj3 instanceof JSONArray) {
                    JSONArray jSONArray3 = (JSONArray) obj3;
                }
            } else if (Wja3o2vx623.equals(C8256OooO0oO.Wja3o2vx62(cls)) && (obj3 instanceof JSONObject)) {
                JSONObject jSONObject3 = (JSONObject) obj3;
            }
        } else {
            l3 = null;
        }
        Long l4 = 1L;
        Object obj4 = firebaseJsonArrayHelper.get(new JSONObject(Oooo0), (String[]) Arrays.copyOf(new String[]{"reward_expire_time"}, 1));
        if (obj4 != null) {
            C8267cWbN6pumKk Wja3o2vx624 = C8256OooO0oO.Wja3o2vx62(cls4);
            if (Wja3o2vx624.equals(C8256OooO0oO.Wja3o2vx62(cls3))) {
                obj4.toString();
            } else if (Wja3o2vx624.equals(C8256OooO0oO.Wja3o2vx62(Integer.TYPE))) {
                Number number7 = obj4 instanceof Number ? (Number) obj4 : null;
                if (number7 != null) {
                    number7.intValue();
                }
            } else if (Wja3o2vx624.equals(C8256OooO0oO.Wja3o2vx62(Double.TYPE))) {
                Number number8 = obj4 instanceof Number ? (Number) obj4 : null;
                if (number8 != null) {
                    number8.doubleValue();
                }
            } else if (Wja3o2vx624.equals(C8256OooO0oO.Wja3o2vx62(Boolean.TYPE))) {
                if (obj4 instanceof Boolean) {
                    Boolean bool4 = (Boolean) obj4;
                }
            } else if (Wja3o2vx624.equals(C8256OooO0oO.Wja3o2vx62(cls2))) {
                if (obj4 instanceof JSONArray) {
                    JSONArray jSONArray4 = (JSONArray) obj4;
                }
            } else if (Wja3o2vx624.equals(C8256OooO0oO.Wja3o2vx62(cls)) && (obj4 instanceof JSONObject)) {
                JSONObject jSONObject4 = (JSONObject) obj4;
            }
        } else {
            l4 = null;
        }
        Long l5 = 1L;
        Object obj5 = firebaseJsonArrayHelper.get(new JSONObject(Oooo0), (String[]) Arrays.copyOf(new String[]{"appopen_expire_time"}, 1));
        if (obj5 != null) {
            C8267cWbN6pumKk Wja3o2vx625 = C8256OooO0oO.Wja3o2vx62(cls4);
            if (Wja3o2vx625.equals(C8256OooO0oO.Wja3o2vx62(cls3))) {
                obj5.toString();
            } else if (Wja3o2vx625.equals(C8256OooO0oO.Wja3o2vx62(Integer.TYPE))) {
                Number number9 = obj5 instanceof Number ? (Number) obj5 : null;
                if (number9 != null) {
                    number9.intValue();
                }
            } else if (Wja3o2vx625.equals(C8256OooO0oO.Wja3o2vx62(Double.TYPE))) {
                Number number10 = obj5 instanceof Number ? (Number) obj5 : null;
                if (number10 != null) {
                    number10.doubleValue();
                }
            } else if (Wja3o2vx625.equals(C8256OooO0oO.Wja3o2vx62(Boolean.TYPE))) {
                if (obj5 instanceof Boolean) {
                    Boolean bool5 = (Boolean) obj5;
                }
            } else if (Wja3o2vx625.equals(C8256OooO0oO.Wja3o2vx62(cls2))) {
                if (obj5 instanceof JSONArray) {
                    JSONArray jSONArray5 = (JSONArray) obj5;
                }
            } else if (Wja3o2vx625.equals(C8256OooO0oO.Wja3o2vx62(cls)) && (obj5 instanceof JSONObject)) {
                JSONObject jSONObject5 = (JSONObject) obj5;
            }
        } else {
            l5 = null;
        }
        Pair pair = new Pair(Long.valueOf(l != null ? l.longValue() : 1), Long.valueOf(l2 != null ? l2.longValue() : 1));
        Long valueOf = Long.valueOf(l3 != null ? l3.longValue() : 1);
        if (l4 != null) {
            j = l4.longValue();
        }
        Triple<Pair<Long, Long>, Pair<Long, Long>, Long> triple = new Triple<>(pair, new Pair(valueOf, Long.valueOf(j)), Long.valueOf(l5 != null ? l5.longValue() : 4));
        Log.d("AdCacheController", "getExpireTime: " + triple);
        return triple;
    }
}
