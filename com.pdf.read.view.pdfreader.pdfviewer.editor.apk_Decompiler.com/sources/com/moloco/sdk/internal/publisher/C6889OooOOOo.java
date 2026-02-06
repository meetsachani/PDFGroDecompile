package com.moloco.sdk.internal.publisher;

import android.os.Bundle;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseFoundListener;
import com.moloco.sdk.internal.services.encryption.b$a;
import com.moloco.sdk.internal.services.encryption.b$b;
import com.moloco.sdk.internal.services.encryption.b$c;
import com.moloco.sdk.internal.services.encryption.b$d;
import com.moloco.sdk.internal.services.encryption.b$e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.List;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.publisher.OooOOOo  reason: case insensitive filesystem */
public final class C6889OooOOOo implements ProductPurchaseFoundListener {
    public Object BsUTWEAMAI;
    public Object DxDJysLV5r;
    public Object HISPj7KHQ7;
    public Object Wja3o2vx62;
    public Object eyd3OXAZgV;

    public /* synthetic */ C6889OooOOOo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
        this.eyd3OXAZgV = obj3;
        this.DxDJysLV5r = obj4;
        this.BsUTWEAMAI = obj5;
    }

    public byte[] BsUTWEAMAI(byte[] bArr) {
        Cipher instance = Cipher.getInstance((String) ((C8218SJowARcXwM) this.eyd3OXAZgV).getValue());
        instance.init(1, (SecretKeySpec) this.DxDJysLV5r, (IvParameterSpec) ((C8218SJowARcXwM) this.BsUTWEAMAI).getValue());
        byte[] doFinal = instance.doFinal(bArr);
        C8255OooO0o0.OooOO0o(doFinal, "cipher.doFinal(data)");
        return doFinal;
    }

    public byte[] DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "rsaPublicKey");
        SecretKeySpec secretKeySpec = (SecretKeySpec) this.DxDJysLV5r;
        C8255OooO0o0.OooOO0o(secretKeySpec.getEncoded(), "aesSecret.encoded");
        Cipher instance = Cipher.getInstance((String) ((C8218SJowARcXwM) this.Wja3o2vx62).getValue());
        PublicKey generatePublic = KeyFactory.getInstance((String) ((C8218SJowARcXwM) this.HISPj7KHQ7).getValue()).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        C8255OooO0o0.OooOO0o(generatePublic, "keyFactory.generatePublic(keySpec)");
        instance.init(1, generatePublic);
        byte[] doFinal = instance.doFinal(secretKeySpec.getEncoded());
        C8255OooO0o0.OooOO0o(doFinal, "cipher.doFinal(aesSecret.encoded)");
        return doFinal;
    }

    public eyd3OXAZgV HISPj7KHQ7(String str) {
        String uuid = UUID.randomUUID().toString();
        String str2 = ((SJowARcXwM) this.HISPj7KHQ7).HISPj7KHQ7;
        return new eyd3OXAZgV(uuid, str);
    }

    public void Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "lastClickPosition");
        List list = (List) this.Wja3o2vx62;
        if (list != null) {
            C6938OooO0o0.SJowARcXwM((C6940OooO0oo) this.BsUTWEAMAI, list, ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM) ((cWbN6pumKk) this.DxDJysLV5r)).eyd3OXAZgV(), (OyIbF7L6XB) this.HISPj7KHQ7, r7n8df4ovs);
            this.Wja3o2vx62 = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void eyd3OXAZgV(oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7 r15, java.lang.String r16, oOOO0O0O.o0OO.OooO0OO r17, com.five_corp.ad.internal.context.g r18, com.five_corp.ad.internal.context.d r19, com.five_corp.ad.internal.context.e r20) {
        /*
            r14 = this;
            r1 = r14
            r0 = r15
            r5 = r17
            r10 = r20
            oOOO0O0O.o0OO.eyd3OXAZgV r2 = r5.HISPj7KHQ7
            java.lang.String r2 = r2.Wja3o2vx62
            oOOO0O0O.o0OO0o.HISPj7KHQ7 r6 = oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7.HISPj7KHQ7(r15, r2)
            r2 = 0
            if (r6 != 0) goto L_0x001c
            oOOO0O0O.o0OO0o00.cWbN6pumKk r0 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r3 = com.five_corp.ad.internal.n.LOAD_AD_ERROR_FAIL_TO_GET_CONFIG_FROM_AD_TOKEN
            r0.<init>(r3, r2, r2)
            r10.a(r0)
            return
        L_0x001c:
            int[] r3 = oOOO0O0O.o0OO.Wja3o2vx62.HISPj7KHQ7
            com.five_corp.ad.CreativeType r4 = r0.HISPj7KHQ7
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 1
            if (r3 == r4) goto L_0x0061
            r7 = 2
            if (r3 == r7) goto L_0x004c
            oOOO0O0O.o0OO0o00.cWbN6pumKk r3 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r4 = com.five_corp.ad.internal.n.LOAD_AD_ERROR_UNEXPECTED_CREATIVE_TYPE
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "CreativeType: "
            r7.<init>(r8)
            com.five_corp.ad.CreativeType r8 = r0.HISPj7KHQ7
            int r8 = r8.value
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r3.<init>(r4, r7, r2)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r4 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r7 = 0
            r4.<init>(r7, r3, r2)
            goto L_0x0069
        L_0x004c:
            int r3 = r0.OooOo00
            if (r3 != r4) goto L_0x0059
            com.five_corp.ad.internal.beacon.f r3 = com.five_corp.ad.internal.beacon.f.FULL_CACHE_PLAYER
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r7 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r7.<init>(r4, r2, r3)
        L_0x0057:
            r4 = r7
            goto L_0x0069
        L_0x0059:
            com.five_corp.ad.internal.beacon.f r3 = com.five_corp.ad.internal.beacon.f.STREAMING_PLAYER
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r7 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r7.<init>(r4, r2, r3)
            goto L_0x0057
        L_0x0061:
            com.five_corp.ad.internal.beacon.f r3 = com.five_corp.ad.internal.beacon.f.NOT_MOVIE
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r7 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r7.<init>(r4, r2, r3)
            goto L_0x0057
        L_0x0069:
            boolean r2 = r4.o0000OO0
            if (r2 != 0) goto L_0x0075
            java.lang.Object r0 = r4.o0000OO
            oOOO0O0O.o0OO0o00.cWbN6pumKk r0 = (oOOO0O0O.o0OO0o00.cWbN6pumKk) r0
            r10.a(r0)
            return
        L_0x0075:
            java.lang.Object r2 = r4.o0000OOO
            r9 = r2
            com.five_corp.ad.internal.beacon.f r9 = (com.five_corp.ad.internal.beacon.f) r9
            java.lang.Object r2 = r1.Wja3o2vx62
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r2 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r2
            java.util.ArrayList r3 = r0.OooOOo
            monitor-enter(r2)
            oOOO0O0O.o0OO0ooo.R7N8DF4OVS r11 = new oOOO0O0O.o0OO0ooo.R7N8DF4OVS     // Catch:{ all -> 0x0156 }
            java.lang.Object r4 = r2.o0000OO     // Catch:{ all -> 0x0156 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62) r4     // Catch:{ all -> 0x0156 }
            java.lang.Object r7 = r4.BsUTWEAMAI     // Catch:{ all -> 0x0156 }
            monitor-enter(r7)     // Catch:{ all -> 0x0156 }
            java.util.HashMap r8 = new java.util.HashMap     // Catch:{ all -> 0x00a7 }
            r8.<init>()     // Catch:{ all -> 0x00a7 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x00a7 }
        L_0x0093:
            boolean r12 = r3.hasNext()     // Catch:{ all -> 0x00a7 }
            if (r12 == 0) goto L_0x00aa
            java.lang.Object r12 = r3.next()     // Catch:{ all -> 0x00a7 }
            oOOO0O0O.o0OO0o0.cWbN6pumKk r12 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r12     // Catch:{ all -> 0x00a7 }
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r13 = r4.OyIbF7L6XB(r12)     // Catch:{ all -> 0x00a7 }
            r8.put(r12, r13)     // Catch:{ all -> 0x00a7 }
            goto L_0x0093
        L_0x00a7:
            r0 = move-exception
            goto L_0x0158
        L_0x00aa:
            monitor-exit(r7)     // Catch:{ all -> 0x00a7 }
            r11.<init>(r8)     // Catch:{ all -> 0x0156 }
            java.lang.Object r3 = r2.o0000OOO     // Catch:{ all -> 0x0156 }
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r3 = (oOOO0O0O.o0OO0oo0.R7N8DF4OVS) r3     // Catch:{ all -> 0x0156 }
            java.util.ArrayList r3 = r3.HISPj7KHQ7     // Catch:{ all -> 0x0156 }
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x0156 }
            r4.<init>(r11)     // Catch:{ all -> 0x0156 }
            r3.add(r4)     // Catch:{ all -> 0x0156 }
            monitor-exit(r2)
            oOOO0O0O.o0OO.DxDJysLV5r r12 = new oOOO0O0O.o0OO.DxDJysLV5r
            r2 = r12
            r3 = r15
            r4 = r16
            r5 = r17
            r7 = r18
            r8 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r2 = r1.BsUTWEAMAI
            oOOO0O0O.o0OOO0O0.DxDJysLV5r r2 = (oOOO0O0O.o0OOO0O0.DxDJysLV5r) r2
            android.os.Handler r3 = r2.HISPj7KHQ7
            oOOO0O0O.o0OOO0O0.HISPj7KHQ7 r4 = new oOOO0O0O.o0OOO0O0.HISPj7KHQ7
            r5 = 0
            r4.<init>(r2, r12, r5)
            r3.post(r4)
            java.lang.Object r2 = r1.eyd3OXAZgV
            oOOO0O0O.o0O00Ooo.cWbN6pumKk r2 = (oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk) r2
            java.util.ArrayList r0 = r0.OooOOo
            com.facebook.login.BsUTWEAMAI r3 = new com.facebook.login.BsUTWEAMAI
            r4 = 14
            r5 = r19
            r3.<init>(r4, r5, r12)
            com.facebook.gamingservices.Wja3o2vx62 r4 = new com.facebook.gamingservices.Wja3o2vx62
            r5 = 29
            r4.<init>(r10, r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x00f9:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0115
            java.lang.Object r6 = r0.next()
            oOOO0O0O.o0OO0o0.cWbN6pumKk r6 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r6
            boolean r7 = r6.BsUTWEAMAI
            if (r7 == 0) goto L_0x00f9
            java.util.HashMap r7 = r11.HISPj7KHQ7
            java.lang.Object r6 = r7.get(r6)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r6 = (oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI) r6
            r5.add(r6)
            goto L_0x00f9
        L_0x0115:
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x011f
            r3.a()
            goto L_0x0155
        L_0x011f:
            oOOO0O0O.o0OO.R7N8DF4OVS r0 = new oOOO0O0O.o0OO.R7N8DF4OVS
            r6 = 0
            r0.<init>(r4, r6)
            oOOO0O0O.o0OOOOO.HISPj7KHQ7 r6 = new oOOO0O0O.o0OOOOO.HISPj7KHQ7
            r6.<init>(r2, r0)
            android.os.Handler r0 = r6.HISPj7KHQ7
            oOOO0O0O.o00ooOO.OooO0Oo r2 = new oOOO0O0O.o00ooOO.OooO0Oo
            r7 = 26
            r2.<init>(r6, r7)
            long r7 = r6.DxDJysLV5r
            r0.postDelayed(r2, r7)
            oOOO0O0O.o0OO.cWbN6pumKk r0 = new oOOO0O0O.o0OO.cWbN6pumKk
            int r2 = r5.size()
            r0.<init>(r2, r3, r4, r6)
            java.util.Iterator r2 = r5.iterator()
        L_0x0145:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0155
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r3 = (oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI) r3
            r3.Wja3o2vx62(r0)
            goto L_0x0145
        L_0x0155:
            return
        L_0x0156:
            r0 = move-exception
            goto L_0x015a
        L_0x0158:
            monitor-exit(r7)     // Catch:{ all -> 0x00a7 }
            throw r0     // Catch:{ all -> 0x0156 }
        L_0x015a:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.C6889OooOOOo.eyd3OXAZgV(oOOO0O0O.o0OO0o0.HISPj7KHQ7, java.lang.String, oOOO0O0O.o0OO.OooO0OO, com.five_corp.ad.internal.context.g, com.five_corp.ad.internal.context.d, com.five_corp.ad.internal.context.e):void");
    }

    public void onPurchaseFound(String str, List list, String str2) {
        C8255OooO0o0.OooOOO0(str, "purchaseType");
        C8255OooO0o0.OooOOO0(list, "productId");
        C8255OooO0o0.OooOOO0(str2, "purchaseList");
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        boolean z = str2.length() > 0;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.HISPj7KHQ7;
        preferenceHolder.setSubscribed(appCompatActivity, z);
        preferenceHolder.isSubscribed(appCompatActivity);
        if (!preferenceHolder.isPaywallMigrationEventTriggered(appCompatActivity)) {
            preferenceHolder.setPaywallMigrationEventTriggered(appCompatActivity, true);
            String string = appCompatActivity.getString(R.string.paywall_migrated);
            Bundle bundle = new Bundle();
            bundle.putString(appCompatActivity.getString(R.string.paywall_plan_id), (String) OooOO0.o0000(list));
            HISPj7KHQ7.OooO0o(bundle, string);
        }
        if (!preferenceHolder.isSubscribed(appCompatActivity)) {
            ((oOOO0O0O.oO0000O.HISPj7KHQ7) this.Wja3o2vx62).R7N8DF4OVS((AppCompatActivity) this.eyd3OXAZgV, (Function3) this.DxDJysLV5r);
        }
        ((Function0) this.BsUTWEAMAI).invoke();
    }

    public void onPurchaseNotFound(String str) {
        C8255OooO0o0.OooOOO0(str, "purchaseType");
        PreferenceHolder.INSTANCE.setSubscribed((AppCompatActivity) this.HISPj7KHQ7, false);
        ((oOOO0O0O.oO0000O.HISPj7KHQ7) this.Wja3o2vx62).R7N8DF4OVS((AppCompatActivity) this.eyd3OXAZgV, (Function3) this.DxDJysLV5r);
        ((Function0) this.BsUTWEAMAI).invoke();
    }

    public C6889OooOOOo(int i) {
        switch (i) {
            case 1:
                this.HISPj7KHQ7 = kotlin.HISPj7KHQ7.Wja3o2vx62(b$c.a);
                this.Wja3o2vx62 = kotlin.HISPj7KHQ7.Wja3o2vx62(b$d.a);
                C8218SJowARcXwM Wja3o2vx622 = kotlin.HISPj7KHQ7.Wja3o2vx62(b$a.a);
                this.eyd3OXAZgV = kotlin.HISPj7KHQ7.Wja3o2vx62(b$b.a);
                KeyGenerator instance = KeyGenerator.getInstance((String) Wja3o2vx622.getValue());
                instance.init(256);
                this.DxDJysLV5r = new SecretKeySpec(instance.generateKey().getEncoded(), (String) Wja3o2vx622.getValue());
                this.BsUTWEAMAI = kotlin.HISPj7KHQ7.Wja3o2vx62(b$e.a);
                return;
            case 6:
                this.HISPj7KHQ7 = new int[10];
                this.Wja3o2vx62 = new int[10];
                this.eyd3OXAZgV = new int[10];
                this.DxDJysLV5r = new int[10];
                this.BsUTWEAMAI = new int[10];
                return;
            default:
                this.HISPj7KHQ7 = null;
                this.Wja3o2vx62 = null;
                this.eyd3OXAZgV = null;
                this.DxDJysLV5r = null;
                this.BsUTWEAMAI = null;
                return;
        }
    }
}
