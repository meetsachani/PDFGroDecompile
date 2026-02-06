package com.moloco.sdk.internal.publisher.nativead;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.five_corp.ad.internal.context.g;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.grow.common.utilities.subscription_module.data.ProductDetailsModel;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseHandleListener;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6916OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.Oooo.C0584cWbN6pumKk;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.OoooO00.C0752OooOOoo;
import oOOO0O0O.OoooO00.OooOO0O;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000Oo0o.C1453HISPj7KHQ7;
import oOOO0O0O.o000Oo0o.C1454Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0o0OO0O.C6272R7N8DF4OVS;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

public final class BsUTWEAMAI implements OooO0O0, C0583Wja3o2vx62, NativeAdListener, BannerAdListener, C6412SJowARcXwM, ProductPurchaseHandleListener {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Object o0000OOO;
    public Object o0000OOo;
    public final Object o0000Oo0;

    public BsUTWEAMAI() {
        this.o0000OO0 = 16;
        this.o0000OO = new int[10];
        this.o0000OOO = new int[10];
        this.o0000OOo = new int[10];
        this.o0000Oo0 = new int[10];
    }

    public boolean DxDJysLV5r(C0585eyd3OXAZgV eyd3oxazgv, Menu menu) {
        C0584cWbN6pumKk OooO0O0 = OooO0O0(eyd3oxazgv);
        C0787OooOOo oooOOo = (C0787OooOOo) this.o0000Oo0;
        Menu menu2 = (Menu) oooOOo.get(menu);
        if (menu2 == null) {
            menu2 = new C0752OooOOoo((Context) this.o0000OOO, (C1453HISPj7KHQ7) menu);
            oooOOo.put(menu, menu2);
        }
        return ((ActionMode.Callback) this.o0000OO).onPrepareActionMode(OooO0O0, menu2);
    }

    public boolean HISPj7KHQ7(C0585eyd3OXAZgV eyd3oxazgv, MenuItem menuItem) {
        return ((ActionMode.Callback) this.o0000OO).onActionItemClicked(OooO0O0(eyd3oxazgv), new OooOO0O((Context) this.o0000OOO, (C1454Wja3o2vx62) menuItem));
    }

    public void OooO00o(eyd3OXAZgV eyd3oxazgv, g gVar, cWbN6pumKk cwbn6pumkk) {
        ((Handler) this.o0000OO).post(new C3377HISPj7KHQ7((Object) this, (Object) eyd3oxazgv, (Object) gVar, (Object) cwbn6pumkk, 18));
    }

    public C0584cWbN6pumKk OooO0O0(C0585eyd3OXAZgV eyd3oxazgv) {
        ArrayList arrayList = (ArrayList) this.o0000OOo;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0584cWbN6pumKk cwbn6pumkk = (C0584cWbN6pumKk) arrayList.get(i);
            if (cwbn6pumkk != null && cwbn6pumkk.Wja3o2vx62 == eyd3oxazgv) {
                return cwbn6pumkk;
            }
        }
        C0584cWbN6pumKk cwbn6pumkk2 = new C0584cWbN6pumKk((Context) this.o0000OOO, eyd3oxazgv);
        arrayList.add(cwbn6pumkk2);
        return cwbn6pumkk2;
    }

    public boolean OooO0OO(String str) {
        String str2 = (String) this.o0000OO;
        if (str2 == null) {
            this.o0000OO = str;
            return false;
        } else if (str.equals(str2)) {
            return true;
        } else {
            String str3 = (String) this.o0000OOO;
            if (str3 == null) {
                this.o0000OOO = str;
                return false;
            } else if (str.equals(str3)) {
                return true;
            } else {
                if (((HashSet) this.o0000OOo) == null) {
                    HashSet hashSet = new HashSet(16);
                    this.o0000OOo = hashSet;
                    hashSet.add((String) this.o0000OO);
                    ((HashSet) this.o0000OOo).add((String) this.o0000OOO);
                }
                return !((HashSet) this.o0000OOo).add(str);
            }
        }
    }

    public void OyIbF7L6XB(String str) {
        Object obj = this.o0000Oo0;
        switch (this.o0000OO0) {
            case 12:
                int i = C6378HISPj7KHQ7.HISPj7KHQ7;
                PdfViewActivity pdfViewActivity = (PdfViewActivity) this.o0000OO;
                if (C6378HISPj7KHQ7.OooOOo(pdfViewActivity, (String) this.o0000OOO, str)) {
                    ((Function2) this.o0000OOo).invoke((MasterDocsEntity) obj, str);
                    return;
                } else {
                    HISPj7KHQ7.OooO0OO(R.string.incorrect_password, pdfViewActivity);
                    return;
                }
            case 13:
                int i2 = C6378HISPj7KHQ7.HISPj7KHQ7;
                Activity activity = (Activity) this.o0000OO;
                String str2 = (String) this.o0000OOO;
                if (C6378HISPj7KHQ7.OooOOo(activity, str2, str)) {
                    ((Function3) this.o0000OOo).invoke(activity, str2, str);
                    return;
                } else {
                    C8255OooO0o0.OooooO0((ChooseFileActivity) obj, R.string.incorrect_password, 0);
                    return;
                }
            default:
                int i3 = C6378HISPj7KHQ7.HISPj7KHQ7;
                String file = ((File) this.o0000OOO).toString();
                C8255OooO0o0.OooOO0o(file, "toString(...)");
                Activity activity2 = (Activity) this.o0000OO;
                if (C6378HISPj7KHQ7.OooOOo(activity2, file, str)) {
                    String str3 = str;
                    C5505OooOOO0.o00000O0((Activity) this.o0000OO, (File) this.o0000OOO, str3, ((MasterDocsEntity) this.o0000OOo).getId(), (DxDJysLV5r) obj);
                    return;
                }
                C4651Wja3o2vx62.OoooOOO(R.string.incorrect_password, activity2);
                return;
        }
    }

    public void SJowARcXwM() {
        List list = (List) this.o0000OO;
        if (list != null) {
            C6938OooO0o0.cWbN6pumKk((C6940OooO0oo) this.o0000Oo0, list, (x) null, 14);
            this.o0000OO = null;
        }
    }

    public void Wja3o2vx62(C0585eyd3OXAZgV eyd3oxazgv) {
        ((ActionMode.Callback) this.o0000OO).onDestroyActionMode(OooO0O0(eyd3oxazgv));
    }

    public void a(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        ((Context) this.o0000OO).startActivity(intent);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0032, code lost:
        if (r4 != 4) goto L_0x0142;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void cWbN6pumKk(int r22, double r23) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = 1
            java.lang.Object r3 = r1.o0000OOO
            oOOO0O0O.o0OO0o00.OooO0Oo r3 = (oOOO0O0O.o0OO0o00.C3981OooO0Oo) r3
            android.os.Handler r4 = r3.HISPj7KHQ7
            oOOO0O0O.o0OO0o00.OooO00o r5 = new oOOO0O0O.o0OO0o00.OooO00o
            r5.<init>(r3, r2)
            r4.post(r5)
            java.lang.Object r4 = r1.o0000OOo
            r10 = r4
            oOOO0O0O.o00OOO.Oooo0OO r10 = (oOOO0O0O.o00OOO.C2318Oooo0OO) r10
            int r4 = r10.HISPj7KHQ7
            int r4 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r4)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r11 = r3.SJowARcXwM
            oOOO0O0O.o0OO0o00.OooO0o r12 = r3.eyd3OXAZgV
            if (r4 == 0) goto L_0x00fd
            java.lang.Object r5 = r1.o0000Oo0
            r13 = r5
            oOOO0O0O.o0OOO0Oo.HISPj7KHQ7 r13 = (oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7) r13
            r5 = 4
            if (r4 == r2) goto L_0x00cc
            r6 = 2
            if (r4 == r6) goto L_0x00be
            r6 = 3
            if (r4 == r6) goto L_0x0036
            if (r4 == r5) goto L_0x00be
            goto L_0x0142
        L_0x0036:
            java.lang.Object r4 = r10.DxDJysLV5r
            r10 = r4
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L_0x004b
            long r5 = (long) r0
            r9 = 0
            r4 = r3
            r7 = r23
            oOOO0O0O.o0OO0oo0.HISPj7KHQ7 r0 = r4.HISPj7KHQ7(r5, r7, r9)
            java.lang.String r0 = r12.Wja3o2vx62(r0)
            goto L_0x00b9
        L_0x004b:
            long r14 = (long) r0
            r9 = 1
            r4 = r3
            r5 = r14
            r7 = r23
            oOOO0O0O.o0OO0oo0.HISPj7KHQ7 r0 = r4.HISPj7KHQ7(r5, r7, r9)
            r11.cWbN6pumKk(r0)
            android.content.Intent r0 = android.content.Intent.parseUri(r10, r2)     // Catch:{ Exception -> 0x0065 }
            java.lang.Object r2 = r1.o0000OO     // Catch:{ Exception -> 0x0065 }
            android.content.Context r2 = (android.content.Context) r2     // Catch:{ Exception -> 0x0065 }
            r2.startActivity(r0)     // Catch:{ Exception -> 0x0065 }
            goto L_0x0142
        L_0x0065:
            r0 = move-exception
            com.five_corp.ad.internal.n r2 = com.five_corp.ad.internal.n.ASSERTION_ERROR
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "failed to open appUrl: "
            r2.<init>(r4)
            r2.append(r10)
            java.lang.String r4 = ", fallback to redirect in browser..."
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            java.lang.String r4 = "DetailedErrorCode: AD_CONTROLLER_FAIL_TO_OPEN_APP_URL, information: "
            java.lang.String r5 = ", exception: "
            java.lang.String r6 = ", cause: null"
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO00o(r4, r2, r5, r0, r6)
            oOOO0O0O.o0OOOOOo.HISPj7KHQ7 r2 = r13.OooO0O0
            java.util.ArrayList r2 = r2.OooOOOo()
            java.util.Iterator r2 = r2.iterator()
        L_0x0097:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00ac
            java.lang.Object r4 = r2.next()
            oOOO0O0O.o0OO0o00.HISPj7KHQ7 r4 = (oOOO0O0O.o0OO0o00.HISPj7KHQ7) r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r5 = r4.HISPj7KHQ7
            oOOO0O0O.o0OO0oo0.Wja3o2vx62 r4 = r4.Wja3o2vx62
            r6 = 5
            oOOO0O0O.o0OO0Ooo.C3968OooO0oO.Wja3o2vx62(r6, r4, r0, r5)
            goto L_0x0097
        L_0x00ac:
            r9 = 0
            r4 = r3
            r5 = r14
            r7 = r23
            oOOO0O0O.o0OO0oo0.HISPj7KHQ7 r0 = r4.HISPj7KHQ7(r5, r7, r9)
            java.lang.String r0 = r12.Wja3o2vx62(r0)
        L_0x00b9:
            r1.a(r0)
            goto L_0x0142
        L_0x00be:
            long r5 = (long) r0
            r9 = 1
            r4 = r3
            r7 = r23
            oOOO0O0O.o0OO0oo0.HISPj7KHQ7 r0 = r4.HISPj7KHQ7(r5, r7, r9)
            r11.cWbN6pumKk(r0)
            goto L_0x0142
        L_0x00cc:
            oOOO0O0O.o0OOOOOo.HISPj7KHQ7 r2 = r13.OooO0O0
            java.util.ArrayList r2 = r2.OooOOOo()
            java.util.Iterator r2 = r2.iterator()
        L_0x00d6:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00ec
            java.lang.Object r4 = r2.next()
            oOOO0O0O.o0OO0o00.HISPj7KHQ7 r4 = (oOOO0O0O.o0OO0o00.HISPj7KHQ7) r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r6 = r4.HISPj7KHQ7
            oOOO0O0O.o0OO0oo0.Wja3o2vx62 r4 = r4.Wja3o2vx62
            java.lang.String r7 = "REDIRECT_IN_WEBVIEW feature is no more supported."
            oOOO0O0O.o0OO0Ooo.C3968OooO0oO.Wja3o2vx62(r5, r4, r7, r6)
            goto L_0x00d6
        L_0x00ec:
            long r5 = (long) r0
            r9 = 0
            r4 = r3
            r7 = r23
            oOOO0O0O.o0OO0oo0.HISPj7KHQ7 r0 = r4.HISPj7KHQ7(r5, r7, r9)
            java.lang.String r0 = r12.Wja3o2vx62(r0)
            r1.a(r0)
            goto L_0x0142
        L_0x00fd:
            java.lang.String r2 = r10.Wja3o2vx62
            if (r2 == 0) goto L_0x0132
            long r14 = (long) r0
            r9 = 1
            r4 = r3
            r5 = r14
            r7 = r23
            oOOO0O0O.o0OO0oo0.HISPj7KHQ7 r0 = r4.HISPj7KHQ7(r5, r7, r9)
            r11.cWbN6pumKk(r0)
            r1.a(r2)     // Catch:{ ActivityNotFoundException -> 0x0112 }
            goto L_0x0142
        L_0x0112:
            r0 = move-exception
            r2 = r0
            java.lang.Object r0 = r10.eyd3OXAZgV
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0131
            java.lang.Object r2 = r1.o0000OOO
            r13 = r2
            oOOO0O0O.o0OO0o00.OooO0Oo r13 = (oOOO0O0O.o0OO0o00.C3981OooO0Oo) r13
            r2 = 21
            r19 = 0
            r20 = 0
            r4 = r14
            r14 = r2
            r15 = r4
            r17 = r23
            r13.Wja3o2vx62(r14, r15, r17, r19, r20)
            r1.a(r0)
            goto L_0x0142
        L_0x0131:
            throw r2
        L_0x0132:
            long r5 = (long) r0
            r9 = 0
            r4 = r3
            r7 = r23
            oOOO0O0O.o0OO0oo0.HISPj7KHQ7 r0 = r4.HISPj7KHQ7(r5, r7, r9)
            java.lang.String r0 = r12.Wja3o2vx62(r0)
            r1.a(r0)
        L_0x0142:
            android.os.Handler r0 = r3.HISPj7KHQ7
            oOOO0O0O.o0OO0o00.OooO00o r2 = new oOOO0O0O.o0OO0o00.OooO00o
            r4 = 0
            r2.<init>(r3, r4)
            r0.post(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI.cWbN6pumKk(int, double):void");
    }

    public void destroy() {
        Integer num = (Integer) this.o0000OO;
        if (num != null) {
            OooOOO.HISPj7KHQ7.remove(Integer.valueOf(num.intValue()));
        }
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.o0000OOO;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0O0 oooO0O0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO0O0) ref$ObjectRef.element;
        if (oooO0O0 != null) {
            oooO0O0.destroy();
        }
        ref$ObjectRef.element = null;
        Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.o0000OOo;
        C6916OooO0o0 oooO0o0 = (C6916OooO0o0) ref$ObjectRef2.element;
        if (oooO0o0 != null) {
            oooO0o0.destroy();
        }
        ref$ObjectRef2.element = null;
        Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.o0000Oo0;
        C8365OooOo0 oooOo0 = (C8365OooOo0) ref$ObjectRef3.element;
        if (oooOo0 != null) {
            C6887OooO0oo.OooO0oo(oooOo0, (CancellationException) null);
        }
        ref$ObjectRef3.element = null;
    }

    public boolean eyd3OXAZgV(C0585eyd3OXAZgV eyd3oxazgv, Menu menu) {
        C0584cWbN6pumKk OooO0O0 = OooO0O0(eyd3oxazgv);
        C0787OooOOo oooOOo = (C0787OooOOo) this.o0000Oo0;
        Menu menu2 = (Menu) oooOOo.get(menu);
        if (menu2 == null) {
            menu2 = new C0752OooOOoo((Context) this.o0000OOO, (C1453HISPj7KHQ7) menu);
            oooOOo.put(menu, menu2);
        }
        return ((ActionMode.Callback) this.o0000OO).onCreateActionMode(OooO0O0, menu2);
    }

    public void onAdClick() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdClick();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdClick();
                    return;
                }
                return;
        }
    }

    public void onAdClosed() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdClosed();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdClosed();
                    return;
                }
                return;
        }
    }

    public void onAdDisable() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdDisable();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdDisable();
                    return;
                }
                return;
        }
    }

    public void onAdException() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdException();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdException();
                    return;
                }
                return;
        }
    }

    public void onAdFailToLoad() {
        switch (this.o0000OO0) {
            case 10:
                ((Function1) this.o0000OO).invoke(((Ref$ObjectRef) this.o0000OOO).element);
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdFailToLoad();
                    return;
                }
                return;
        }
    }

    public void onAdFree() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdFree();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdFree();
                    return;
                }
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003d, code lost:
        if (r1 != null) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b5, code lost:
        if (r5 != null) goto L_0x00bd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onAdImpression(java.lang.Boolean r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.o0000Oo0
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "keyForAdIDFromNativeAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.util.Map r1 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r2 = "native"
            java.lang.Object r1 = r1.get(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r3 = 0
            if (r1 == 0) goto L_0x0040
            java.util.Iterator r1 = r1.iterator()
        L_0x001c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0034
            java.lang.Object r4 = r1.next()
            r5 = r4
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            java.lang.String r5 = r5.getKeyFrom()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r0)
            if (r5 == 0) goto L_0x001c
            goto L_0x0035
        L_0x0034:
            r4 = r3
        L_0x0035:
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            if (r4 == 0) goto L_0x0040
            java.util.ArrayList r1 = r4.getCachedAdList()
            if (r1 == 0) goto L_0x0040
            goto L_0x0045
        L_0x0040:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0045:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x004e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x006f
            java.lang.Object r5 = r1.next()
            r6 = r5
            com.grow.common.utilities.ads.model.AdDataModel r6 = (com.grow.common.utilities.ads.model.AdDataModel) r6
            long r6 = r6.getLoadedTime()
            long r8 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.SJowARcXwM()
            boolean r6 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(r6, r8)
            r6 = r6 ^ 1
            if (r6 == 0) goto L_0x004e
            r4.add(r5)
            goto L_0x004e
        L_0x006f:
            java.util.Iterator r1 = r4.iterator()
            r4 = 0
        L_0x0074:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x00d4
            java.lang.Object r5 = r1.next()
            int r6 = r4 + 1
            if (r4 < 0) goto L_0x00d0
            com.grow.common.utilities.ads.model.AdDataModel r5 = (com.grow.common.utilities.ads.model.AdDataModel) r5
            java.util.Map r5 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r5 = r5.get(r2)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L_0x00b8
            java.util.Iterator r5 = r5.iterator()
        L_0x0094:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x00ac
            java.lang.Object r7 = r5.next()
            r8 = r7
            com.grow.common.utilities.ads.model.AdsCachedModel r8 = (com.grow.common.utilities.ads.model.AdsCachedModel) r8
            java.lang.String r8 = r8.getKeyFrom()
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r0)
            if (r8 == 0) goto L_0x0094
            goto L_0x00ad
        L_0x00ac:
            r7 = r3
        L_0x00ad:
            com.grow.common.utilities.ads.model.AdsCachedModel r7 = (com.grow.common.utilities.ads.model.AdsCachedModel) r7
            if (r7 == 0) goto L_0x00b8
            java.util.ArrayList r5 = r7.getCachedAdList()
            if (r5 == 0) goto L_0x00b8
            goto L_0x00bd
        L_0x00b8:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x00bd:
            boolean r7 = r5.isEmpty()
            r7 = r7 ^ 1
            if (r7 == 0) goto L_0x00ce
            int r7 = r5.size()
            if (r4 >= r7) goto L_0x00ce
            r5.remove(r4)
        L_0x00ce:
            r4 = r6
            goto L_0x0074
        L_0x00d0:
            oOOO0O0O.oO0oO0.OooOO0O.o00oO0O()
            throw r3
        L_0x00d4:
            java.lang.Object r0 = r10.o0000OOo
            com.grow.common.utilities.ads.NativeAdListener r0 = (com.grow.common.utilities.ads.NativeAdListener) r0
            if (r0 == 0) goto L_0x00dd
            r0.onAdImpression(r11)
        L_0x00dd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI.onAdImpression(java.lang.Boolean):void");
    }

    public void onAdLoad() {
        String str;
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        switch (this.o0000OO0) {
            case 10:
                ((Function1) this.o0000OO).invoke(((Ref$ObjectRef) this.o0000OOO).element);
                return;
            default:
                ArrayList arrayList = (ArrayList) oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62().get("banner");
                T t = null;
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        str = (String) this.o0000OOO;
                        if (hasNext) {
                            obj = it2.next();
                            if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
                    if (!(adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null)) {
                        Iterator<T> it3 = cachedAdList.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                T next = it3.next();
                                AdDataModel adDataModel = (AdDataModel) next;
                                if (C6272R7N8DF4OVS.DxDJysLV5r(str, (String) this.o0000OOo)) {
                                    t = next;
                                }
                            }
                        }
                        t = (AdDataModel) t;
                    }
                }
                ((Function1) this.o0000OO).invoke(t);
                return;
        }
    }

    public void onAdNoIDFound() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdNoIDFound();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdNoIDFound();
                    return;
                }
                return;
        }
    }

    public void onAdNoInternet() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdNoInternet();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdNoInternet();
                    return;
                }
                return;
        }
    }

    public void onAdOpened() {
        switch (this.o0000OO0) {
            case 10:
                NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
                if (nativeAdListener != null) {
                    nativeAdListener.onAdOpened();
                    return;
                }
                return;
            default:
                BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
                if (bannerAdListener != null) {
                    bannerAdListener.onAdOpened();
                    return;
                }
                return;
        }
    }

    public void onPurchaseFailed(int i, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "billingCodeString");
        C8255OooO0o0.OooOOO0(str2, "billingResult");
        boolean isUserCancel = ((oOOO0O0O.oO0000O.HISPj7KHQ7) this.o0000OOO).DxDJysLV5r().isUserCancel(i);
        String str3 = "";
        PaywallModel paywallModel = (PaywallModel) this.o0000Oo0;
        Activity activity = (Activity) this.o0000OO;
        String str4 = null;
        if (isUserCancel) {
            ProductDetailsModel productDetailsModel = paywallModel.getProductDetailsModel();
            if (C3595DxDJysLV5r.OooOOO0(productDetailsModel != null ? productDetailsModel.getSubscriptionPlanId() : null)) {
                StringBuilder sb = new StringBuilder("_");
                ProductDetailsModel productDetailsModel2 = paywallModel.getProductDetailsModel();
                sb.append(productDetailsModel2 != null ? productDetailsModel2.getSubscriptionPlanId() : null);
                str3 = sb.toString();
            }
            C8255OooO0o0.OooooO0(activity, R.string.you_ve_cancelled_the_google_play_billing_process, 0);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_paywall_d_, activity));
            ProductDetailsModel productDetailsModel3 = paywallModel.getProductDetailsModel();
            sb2.append(productDetailsModel3 != null ? productDetailsModel3.getPurchaseProductId() : null);
            sb2.append(str3);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, sb2.toString());
        } else {
            ProductDetailsModel productDetailsModel4 = paywallModel.getProductDetailsModel();
            if (C3595DxDJysLV5r.OooOOO0(productDetailsModel4 != null ? productDetailsModel4.getSubscriptionPlanId() : null)) {
                StringBuilder sb3 = new StringBuilder("_");
                ProductDetailsModel productDetailsModel5 = paywallModel.getProductDetailsModel();
                sb3.append(productDetailsModel5 != null ? productDetailsModel5.getSubscriptionPlanId() : null);
                str3 = sb3.toString();
            }
            C8255OooO0o0.OooooO0(activity, R.string.item_not_found_or_google_play_billing_error, 0);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_paywall_f_, activity));
            ProductDetailsModel productDetailsModel6 = paywallModel.getProductDetailsModel();
            if (productDetailsModel6 != null) {
                str4 = productDetailsModel6.getPurchaseProductId();
            }
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(C8258OooOO0.OooO00o(new Pair(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_failed_code, activity), String.valueOf(i)), new Pair(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_failed_reason, activity), str2)), C2371HISPj7KHQ7.OooO0oO(sb4, str4, str3));
        }
        PreferenceHolder.INSTANCE.setSubscribed(activity, false);
        ((Function1) this.o0000OOo).invoke(Boolean.FALSE);
    }

    public void onPurchaseSuccess(String str, String str2, String str3) {
        String str4;
        C8255OooO0o0.OooOOO0(str, "billingCodeString");
        String str5 = "";
        if (str3 == null) {
            str4 = str5;
            str3 = str4;
        } else if (str3.length() > 80) {
            String substring = str3.substring(0, 81);
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            String substring2 = str3.substring(81);
            C8255OooO0o0.OooOO0o(substring2, "substring(...)");
            String str6 = substring2;
            str3 = substring;
            str4 = str6;
        } else {
            str4 = str5;
        }
        PaywallModel paywallModel = (PaywallModel) this.o0000Oo0;
        ProductDetailsModel productDetailsModel = paywallModel.getProductDetailsModel();
        String str7 = null;
        if (C3595DxDJysLV5r.OooOOO0(productDetailsModel != null ? productDetailsModel.getSubscriptionPlanId() : null)) {
            StringBuilder sb = new StringBuilder("_");
            ProductDetailsModel productDetailsModel2 = paywallModel.getProductDetailsModel();
            sb.append(productDetailsModel2 != null ? productDetailsModel2.getSubscriptionPlanId() : null);
            str5 = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("day_");
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        Activity activity = (Activity) this.o0000OO;
        sb2.append(preferenceHolder.getAppOpenDayCount(activity));
        sb2.append("_session_");
        sb2.append(preferenceHolder.getSessionCount(activity));
        String sb3 = sb2.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(C3607eyd3OXAZgV.OooOo0o(R.string.event_paywall_s_, activity));
        ProductDetailsModel productDetailsModel3 = paywallModel.getProductDetailsModel();
        if (productDetailsModel3 != null) {
            str7 = productDetailsModel3.getPurchaseProductId();
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(C8258OooOO0.OooO00o(new Pair(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_purchase_token_1, activity), str3), new Pair(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_purchase_token_2, activity), str4), new Pair(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_session, activity), sb3.toString())), C2371HISPj7KHQ7.OooO0oO(sb4, str7, str5));
        preferenceHolder.setSubscribed(activity, true);
        ((oOOO0O0O.oO0000O.HISPj7KHQ7) this.o0000OOO).getClass();
        ((Function1) this.o0000OOo).invoke(Boolean.TRUE);
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 7:
                StringBuilder sb = new StringBuilder("CustomLayoutObjectCountCircle{circleRemainingColorArgb=");
                sb.append((String) this.o0000OO);
                sb.append(", circleBackgroundColorArgb=");
                sb.append((String) this.o0000OOO);
                sb.append(", circleProgressColorArgb=");
                sb.append((String) this.o0000OOo);
                sb.append(", countTextColorArgb=");
                return OooOOO0.OooO0OO(sb, (String) this.o0000Oo0, '}');
            default:
                return super.toString();
        }
    }

    public BsUTWEAMAI(Context context, SJowARcXwM sJowARcXwM, Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = 9;
        this.o0000OO = context;
        this.o0000OOO = (ConnectivityManager) context.getSystemService("connectivity");
        this.o0000OOo = sJowARcXwM;
        this.o0000Oo0 = wja3o2vx62;
    }

    public BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, Wja3o2vx62 wja3o2vx62, C4017HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = 6;
        this.o0000OO = new Handler(Looper.getMainLooper());
        this.o0000OOO = r7n8df4ovs;
        this.o0000OOo = wja3o2vx62;
        this.o0000Oo0 = hISPj7KHQ7;
    }

    public BsUTWEAMAI(Object obj) {
        this.o0000OO0 = 5;
        this.o0000Oo0 = obj;
    }

    public /* synthetic */ BsUTWEAMAI(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
        this.o0000Oo0 = obj4;
    }

    public BsUTWEAMAI(List list, List list2, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO0 = 0;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "persistentHttpRequest");
        this.o0000OO = list;
        this.o0000OOO = list2;
        this.o0000OOo = r7n8df4ovs;
        this.o0000Oo0 = new LinkedHashSet();
    }

    public BsUTWEAMAI(List list, List list2, List list3) {
        this.o0000OO0 = 1;
        C6940OooO0oo HISPj7KHQ7 = OooO.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "vastTracker");
        this.o0000OO = list;
        this.o0000OOO = list2;
        this.o0000OOo = list3;
        this.o0000Oo0 = HISPj7KHQ7;
    }

    public void onAdImpression() {
        BannerAdListener bannerAdListener = (BannerAdListener) this.o0000Oo0;
        if (bannerAdListener != null) {
            bannerAdListener.onAdImpression();
        }
    }

    public BsUTWEAMAI(Context context, ActionMode.Callback callback) {
        this.o0000OO0 = 3;
        this.o0000OOO = context;
        this.o0000OO = callback;
        this.o0000OOo = new ArrayList();
        this.o0000Oo0 = new C0787OooOOo();
    }
}
