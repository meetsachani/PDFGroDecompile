package oOOO0O0O.o00ooO0O;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.internal.play_billing.zzai;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzga;
import com.google.android.gms.internal.play_billing.zzge;
import com.google.android.gms.internal.play_billing.zzgt;
import com.google.android.gms.internal.play_billing.zzgu;
import com.google.android.gms.internal.play_billing.zzs;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.o0oOoO.C6366BsUTWEAMAI;
import org.json.JSONException;

/* renamed from: oOOO0O0O.o00ooO0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3327BsUTWEAMAI extends C3328DxDJysLV5r {
    private boolean zzA;
    private ExecutorService zzB;
    /* access modifiers changed from: private */
    public volatile int zza;
    private final String zzb;
    private final Handler zzc;
    /* access modifiers changed from: private */
    public volatile C3365OoooO0O zzd;
    /* access modifiers changed from: private */
    public Context zze;
    /* access modifiers changed from: private */
    public C3352OooOooO zzf;
    /* access modifiers changed from: private */
    public volatile zzs zzg;
    private volatile C3349OooOoOO zzh;
    /* access modifiers changed from: private */
    public boolean zzi;
    /* access modifiers changed from: private */
    public boolean zzj;
    /* access modifiers changed from: private */
    public int zzk;
    /* access modifiers changed from: private */
    public boolean zzl;
    /* access modifiers changed from: private */
    public boolean zzm;
    /* access modifiers changed from: private */
    public boolean zzn;
    /* access modifiers changed from: private */
    public boolean zzo;
    /* access modifiers changed from: private */
    public boolean zzp;
    /* access modifiers changed from: private */
    public boolean zzq;
    /* access modifiers changed from: private */
    public boolean zzr;
    /* access modifiers changed from: private */
    public boolean zzs;
    /* access modifiers changed from: private */
    public boolean zzt;
    /* access modifiers changed from: private */
    public boolean zzu;
    /* access modifiers changed from: private */
    public boolean zzv;
    /* access modifiers changed from: private */
    public boolean zzw;
    /* access modifiers changed from: private */
    public boolean zzx;
    /* access modifiers changed from: private */
    public boolean zzy;
    private C3338OooO0oo zzz;

    public C3327BsUTWEAMAI(Context context) {
        this.zza = 0;
        this.zzc = new Handler(Looper.getMainLooper());
        this.zzk = 0;
        String OooOo0o = OooOo0o();
        this.zzb = OooOo0o;
        this.zze = context.getApplicationContext();
        zzgt zzy2 = zzgu.zzy();
        zzy2.zzn(OooOo0o);
        zzy2.zzm(this.zze.getPackageName());
        this.zzf = new Oooo000(this.zze, (zzgu) zzy2.zzf());
        this.zze.getPackageName();
    }

    public static C3354Oooo OooOOoo(C3327BsUTWEAMAI bsUTWEAMAI, String str) {
        Bundle bundle;
        C3364OoooO00 ooooO00;
        C3354Oooo oooo;
        C3327BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        zzb.zzj("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        Bundle zzc2 = zzb.zzc(bsUTWEAMAI2.zzn, bsUTWEAMAI2.zzv, bsUTWEAMAI2.zzz.HISPj7KHQ7(), bsUTWEAMAI2.zzz.Wja3o2vx62(), bsUTWEAMAI2.zzb);
        ArrayList arrayList2 = null;
        String str2 = null;
        while (true) {
            try {
                if (bsUTWEAMAI2.zzn) {
                    bundle = bsUTWEAMAI2.zzg.zzj(true != bsUTWEAMAI2.zzv ? 9 : 19, bsUTWEAMAI2.zze.getPackageName(), str, str2, zzc2);
                    String str3 = str;
                } else {
                    bundle = bsUTWEAMAI2.zzg.zzi(3, bsUTWEAMAI2.zze.getPackageName(), str, str2);
                }
                C3336OooO0o0 oooO0o0 = C3353OooOooo.SJowARcXwM;
                if (bundle == null) {
                    zzb.zzk("BillingClient", "getPurchase() got null owned items list");
                    ooooO00 = new C3364OoooO00(oooO0o0, 54);
                } else {
                    int zzb2 = zzb.zzb(bundle, "BillingClient");
                    String zzg2 = zzb.zzg(bundle, "BillingClient");
                    C3334OooO0Oo oooO0Oo = new C3334OooO0Oo();
                    oooO0Oo.eyd3OXAZgV(zzb2);
                    oooO0Oo.Wja3o2vx62(zzg2);
                    C3336OooO0o0 HISPj7KHQ7 = oooO0Oo.HISPj7KHQ7();
                    if (zzb2 != 0) {
                        zzb.zzk("BillingClient", "getPurchase() failed. Response code: " + zzb2);
                        ooooO00 = new C3364OoooO00(HISPj7KHQ7, 23);
                    } else if (!bundle.containsKey("INAPP_PURCHASE_ITEM_LIST") || !bundle.containsKey("INAPP_PURCHASE_DATA_LIST") || !bundle.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        zzb.zzk("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        ooooO00 = new C3364OoooO00(oooO0o0, 55);
                    } else {
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            zzb.zzk("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            ooooO00 = new C3364OoooO00(oooO0o0, 56);
                        } else if (stringArrayList2 == null) {
                            zzb.zzk("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            ooooO00 = new C3364OoooO00(oooO0o0, 57);
                        } else if (stringArrayList3 == null) {
                            zzb.zzk("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            ooooO00 = new C3364OoooO00(oooO0o0, 58);
                        } else {
                            ooooO00 = new C3364OoooO00(C3353OooOooo.OyIbF7L6XB, 1);
                        }
                    }
                }
                C3336OooO0o0 HISPj7KHQ72 = ooooO00.HISPj7KHQ7();
                if (HISPj7KHQ72 != C3353OooOooo.OyIbF7L6XB) {
                    bsUTWEAMAI2.OooOoO0(C3350OooOoo.HISPj7KHQ7(ooooO00.Wja3o2vx62(), 9, HISPj7KHQ72));
                    return new C3354Oooo(HISPj7KHQ72, arrayList2);
                }
                ArrayList<String> stringArrayList4 = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList5 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList6 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                int i = 0;
                boolean z = false;
                while (i < stringArrayList5.size()) {
                    String str4 = stringArrayList5.get(i);
                    String str5 = stringArrayList6.get(i);
                    zzb.zzj("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i))));
                    try {
                        Purchase purchase = new Purchase(str4, str5);
                        if (TextUtils.isEmpty(purchase.DxDJysLV5r())) {
                            zzb.zzk("BillingClient", "BUG: empty/null token!");
                            z = true;
                        }
                        arrayList.add(purchase);
                        i++;
                    } catch (JSONException e) {
                        zzb.zzl("BillingClient", "Got an exception trying to decode the purchase!", e);
                        C3336OooO0o0 oooO0o02 = C3353OooOooo.SJowARcXwM;
                        bsUTWEAMAI2.OooOoO0(C3350OooOoo.HISPj7KHQ7(51, 9, oooO0o02));
                        oooo = new C3354Oooo(oooO0o02, (ArrayList) null);
                    }
                }
                if (z) {
                    bsUTWEAMAI2.OooOoO0(C3350OooOoo.HISPj7KHQ7(26, 9, C3353OooOooo.SJowARcXwM));
                }
                str2 = bundle.getString("INAPP_CONTINUATION_TOKEN");
                zzb.zzj("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                if (TextUtils.isEmpty(str2)) {
                    oooo = new C3354Oooo(C3353OooOooo.OyIbF7L6XB, arrayList);
                    break;
                }
                arrayList2 = null;
            } catch (Exception e2) {
                C3336OooO0o0 oooO0o03 = C3353OooOooo.OooO00o;
                bsUTWEAMAI2.OooOoO0(C3350OooOoo.HISPj7KHQ7(52, 9, oooO0o03));
                zzb.zzl("BillingClient", "Got exception trying to get purchasesm try to reconnect", e2);
                return new C3354Oooo(oooO0o03, (ArrayList) null);
            }
        }
        return oooo;
    }

    public static String OooOo0o() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get((Object) null);
        } catch (Exception unused) {
            return "7.0.0";
        }
    }

    public final void BsUTWEAMAI(OooOo00 oooOo00, C4784OyIbF7L6XB oyIbF7L6XB) {
        boolean SJowARcXwM = SJowARcXwM();
        C6366BsUTWEAMAI bsUTWEAMAI = (C6366BsUTWEAMAI) oyIbF7L6XB.o0000OOO;
        Function1 function1 = (Function1) oyIbF7L6XB.o0000OO;
        if (!SJowARcXwM) {
            C3336OooO0o0 oooO0o0 = C3353OooOooo.OooO00o;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(2, 7, oooO0o0));
            C6366BsUTWEAMAI.R7N8DF4OVS(function1, bsUTWEAMAI, oooO0o0, new ArrayList());
        } else if (!this.zzt) {
            zzb.zzk("BillingClient", "Querying product details is not supported.");
            C3336OooO0o0 oooO0o02 = C3353OooOooo.OooO0o;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(20, 7, oooO0o02));
            C6366BsUTWEAMAI.R7N8DF4OVS(function1, bsUTWEAMAI, oooO0o02, new ArrayList());
        } else {
            if (OooOo(new OooOo(this, 0, oooOo00, oyIbF7L6XB), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new R7N8DF4OVS(14, (Object) this, (Object) oyIbF7L6XB), OooOo00()) == null) {
                C3336OooO0o0 OooOo0O = OooOo0O();
                OooOoO0(C3350OooOoo.HISPj7KHQ7(25, 7, OooOo0O));
                C6366BsUTWEAMAI.R7N8DF4OVS(function1, bsUTWEAMAI, OooOo0O, new ArrayList());
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:141:0x036a  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x036e  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x03be A[SYNTHETIC, Splitter:B:154:0x03be] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03d4 A[Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00ooO0O.C3336OooO0o0 DxDJysLV5r(android.app.Activity r25, oOOO0O0O.o00ooO0O.C3333OooO0OO r26) {
        /*
            r24 = this;
            r8 = r24
            r0 = r25
            java.lang.String r9 = "BUY_INTENT"
            java.lang.String r1 = "proxyPackageVersion"
            oOOO0O0O.o00ooO0O.OoooO0O r2 = r8.zzd
            r10 = 2
            if (r2 == 0) goto L_0x0452
            oOOO0O0O.o00ooO0O.OoooO0O r2 = r8.zzd
            oOOO0O0O.o00ooO0O.OooOOOo r2 = r2.eyd3OXAZgV()
            if (r2 == 0) goto L_0x0452
            boolean r2 = r24.SJowARcXwM()
            if (r2 != 0) goto L_0x0028
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO00o
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r10, r10, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x0028:
            java.util.ArrayList r2 = r26.R7N8DF4OVS()
            com.google.android.gms.internal.play_billing.zzai r3 = r26.cWbN6pumKk()
            r4 = 0
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.zzan.zza(r2, r4)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r5)
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.zzan.zza(r3, r4)
            oOOO0O0O.o00ooO0O.OyIbF7L6XB r5 = (oOOO0O0O.o00ooO0O.C3366OyIbF7L6XB) r5
            oOOO0O0O.o00ooO0O.OooOOO r6 = r5.HISPj7KHQ7()
            java.lang.String r6 = r6.DxDJysLV5r()
            oOOO0O0O.o00ooO0O.OooOOO r7 = r5.HISPj7KHQ7()
            java.lang.String r7 = r7.BsUTWEAMAI()
            java.lang.String r11 = "subs"
            boolean r11 = r7.equals(r11)
            r12 = 9
            java.lang.String r13 = "BillingClient"
            if (r11 == 0) goto L_0x0071
            boolean r11 = r8.zzi
            if (r11 == 0) goto L_0x005f
            goto L_0x0071
        L_0x005f:
            java.lang.String r0 = "Current client doesn't support subscriptions."
            com.google.android.gms.internal.play_billing.zzb.zzk(r13, r0)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0OO
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r12, r10, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x0071:
            boolean r11 = r26.OooO0oO()
            if (r11 == 0) goto L_0x0090
            boolean r11 = r8.zzl
            if (r11 == 0) goto L_0x007c
            goto L_0x0090
        L_0x007c:
            java.lang.String r0 = "Current client doesn't support extra params for buy intent."
            com.google.android.gms.internal.play_billing.zzb.zzk(r13, r0)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.R7N8DF4OVS
            r1 = 18
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r10, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x0090:
            int r11 = r2.size()
            r14 = 1
            if (r11 <= r14) goto L_0x00b0
            boolean r11 = r8.zzs
            if (r11 == 0) goto L_0x009c
            goto L_0x00b0
        L_0x009c:
            java.lang.String r0 = "Current client doesn't support multi-item purchases."
            com.google.android.gms.internal.play_billing.zzb.zzk(r13, r0)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0Oo
            r1 = 19
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r10, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x00b0:
            boolean r11 = r3.isEmpty()
            if (r11 != 0) goto L_0x00cf
            boolean r11 = r8.zzt
            if (r11 == 0) goto L_0x00bb
            goto L_0x00cf
        L_0x00bb:
            java.lang.String r0 = "Current client doesn't support purchases with ProductDetails."
            com.google.android.gms.internal.play_billing.zzb.zzk(r13, r0)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0o
            r1 = 20
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r10, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x00cf:
            boolean r11 = r8.zzl
            if (r11 == 0) goto L_0x039e
            boolean r11 = r8.zzn
            boolean r15 = r8.zzv
            oOOO0O0O.o00ooO0O.OooO0oo r12 = r8.zzz
            boolean r12 = r12.HISPj7KHQ7()
            oOOO0O0O.o00ooO0O.OooO0oo r10 = r8.zzz
            boolean r10 = r10.Wja3o2vx62()
            boolean r4 = r8.zzA
            java.lang.String r14 = r8.zzb
            r17 = r9
            java.lang.String r9 = "playBillingLibraryVersion"
            android.os.Bundle r9 = oOOO0O0O.o00oO0o.C3038OoooO.DxDJysLV5r(r9, r14)
            int r14 = r26.HISPj7KHQ7()
            if (r14 == 0) goto L_0x00fe
            int r14 = r26.HISPj7KHQ7()
            java.lang.String r0 = "prorationMode"
            r9.putInt(r0, r14)
        L_0x00fe:
            java.lang.String r0 = r26.Wja3o2vx62()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0111
            java.lang.String r0 = r26.Wja3o2vx62()
            java.lang.String r14 = "accountId"
            r9.putString(r14, r0)
        L_0x0111:
            java.lang.String r0 = r26.eyd3OXAZgV()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0124
            java.lang.String r0 = r26.eyd3OXAZgV()
            java.lang.String r14 = "obfuscatedProfileId"
            r9.putString(r14, r0)
        L_0x0124:
            boolean r0 = r26.OooO0o()
            if (r0 == 0) goto L_0x0130
            java.lang.String r0 = "isOfferPersonalizedByDeveloper"
            r14 = 1
            r9.putBoolean(r0, r14)
        L_0x0130:
            r0 = 0
            boolean r14 = android.text.TextUtils.isEmpty(r0)
            if (r14 != 0) goto L_0x0149
            java.util.ArrayList r14 = new java.util.ArrayList
            java.lang.String[] r18 = new java.lang.String[]{r0}
            java.util.List r0 = java.util.Arrays.asList(r18)
            r14.<init>(r0)
            java.lang.String r0 = "skusToReplace"
            r9.putStringArrayList(r0, r14)
        L_0x0149:
            java.lang.String r0 = r26.DxDJysLV5r()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x015c
            java.lang.String r0 = r26.DxDJysLV5r()
            java.lang.String r14 = "oldSkuPurchaseToken"
            r9.putString(r14, r0)
        L_0x015c:
            r0 = 0
            boolean r14 = android.text.TextUtils.isEmpty(r0)
            if (r14 != 0) goto L_0x0168
            java.lang.String r14 = "oldSkuPurchaseId"
            r9.putString(r14, r0)
        L_0x0168:
            java.lang.String r14 = r26.BsUTWEAMAI()
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 != 0) goto L_0x017c
            java.lang.String r14 = r26.BsUTWEAMAI()
            java.lang.String r0 = "originalExternalTransactionId"
            r9.putString(r0, r14)
            r0 = 0
        L_0x017c:
            boolean r14 = android.text.TextUtils.isEmpty(r0)
            if (r14 != 0) goto L_0x0187
            java.lang.String r14 = "paymentsPurchaseParams"
            r9.putString(r14, r0)
        L_0x0187:
            if (r11 == 0) goto L_0x0192
            if (r12 == 0) goto L_0x0192
            java.lang.String r0 = "enablePendingPurchases"
            r11 = 1
            r9.putBoolean(r0, r11)
            goto L_0x0193
        L_0x0192:
            r11 = 1
        L_0x0193:
            if (r15 == 0) goto L_0x019c
            if (r10 == 0) goto L_0x019c
            java.lang.String r0 = "enablePendingPurchaseForSubscriptions"
            r9.putBoolean(r0, r11)
        L_0x019c:
            if (r4 == 0) goto L_0x01a3
            java.lang.String r0 = "enableAlternativeBilling"
            r9.putBoolean(r0, r11)
        L_0x01a3:
            boolean r0 = r2.isEmpty()
            java.lang.String r4 = "SKU_OFFER_ID_TOKEN_LIST"
            java.lang.String r10 = "additionalSkuTypes"
            java.lang.String r11 = "additionalSkus"
            java.lang.String r12 = "skuDetailsTokens"
            if (r0 != 0) goto L_0x0222
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r15 = r2.iterator()
            boolean r18 = r15.hasNext()
            if (r18 != 0) goto L_0x0219
            boolean r15 = r0.isEmpty()
            if (r15 != 0) goto L_0x01dd
            r9.putStringArrayList(r12, r0)
        L_0x01dd:
            int r0 = r2.size()
            r12 = 1
            if (r0 <= r12) goto L_0x0206
            java.util.ArrayList r0 = new java.util.ArrayList
            int r15 = r2.size()
            int r15 = r15 + -1
            r0.<init>(r15)
            java.util.ArrayList r15 = new java.util.ArrayList
            int r16 = r2.size()
            int r14 = r16 + -1
            r15.<init>(r14)
            int r14 = r2.size()
            if (r12 < r14) goto L_0x0210
            r9.putStringArrayList(r11, r0)
            r9.putStringArrayList(r10, r15)
        L_0x0206:
            r21 = r1
            r20 = r6
            r19 = r7
            r23 = r13
            goto L_0x02db
        L_0x0210:
            java.lang.Object r0 = r2.get(r12)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r0)
            r0 = 0
            throw r0
        L_0x0219:
            r0 = 0
            java.lang.Object r1 = r15.next()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r1)
            throw r0
        L_0x0222:
            r0 = 1
            java.util.ArrayList r2 = new java.util.ArrayList
            int r14 = r3.size()
            int r14 = r14 + -1
            r2.<init>(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            int r15 = r3.size()
            int r15 = r15 + -1
            r14.<init>(r15)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r19 = r7
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r21 = r1
            r20 = r6
            r6 = 0
        L_0x024f:
            int r1 = r3.size()
            if (r6 >= r1) goto L_0x02b6
            java.lang.Object r1 = r3.get(r6)
            oOOO0O0O.o00ooO0O.OyIbF7L6XB r1 = (oOOO0O0O.o00ooO0O.C3366OyIbF7L6XB) r1
            oOOO0O0O.o00ooO0O.OooOOO r22 = r1.HISPj7KHQ7()
            java.lang.String r23 = r22.OyIbF7L6XB()
            boolean r23 = r23.isEmpty()
            if (r23 != 0) goto L_0x0273
            r23 = r13
            java.lang.String r13 = r22.OyIbF7L6XB()
            r15.add(r13)
            goto L_0x0275
        L_0x0273:
            r23 = r13
        L_0x0275:
            java.lang.String r1 = r1.Wja3o2vx62()
            r0.add(r1)
            java.lang.String r1 = r22.OooO00o()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x028d
            java.lang.String r1 = r22.OooO00o()
            r7.add(r1)
        L_0x028d:
            if (r6 <= 0) goto L_0x02b1
            java.lang.Object r1 = r3.get(r6)
            oOOO0O0O.o00ooO0O.OyIbF7L6XB r1 = (oOOO0O0O.o00ooO0O.C3366OyIbF7L6XB) r1
            oOOO0O0O.o00ooO0O.OooOOO r1 = r1.HISPj7KHQ7()
            java.lang.String r1 = r1.DxDJysLV5r()
            r2.add(r1)
            java.lang.Object r1 = r3.get(r6)
            oOOO0O0O.o00ooO0O.OyIbF7L6XB r1 = (oOOO0O0O.o00ooO0O.C3366OyIbF7L6XB) r1
            oOOO0O0O.o00ooO0O.OooOOO r1 = r1.HISPj7KHQ7()
            java.lang.String r1 = r1.BsUTWEAMAI()
            r14.add(r1)
        L_0x02b1:
            int r6 = r6 + 1
            r13 = r23
            goto L_0x024f
        L_0x02b6:
            r23 = r13
            r9.putStringArrayList(r4, r0)
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto L_0x02c4
            r9.putStringArrayList(r12, r15)
        L_0x02c4:
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L_0x02cf
            java.lang.String r0 = "SKU_SERIALIZED_DOCID_LIST"
            r9.putStringArrayList(r0, r7)
        L_0x02cf:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L_0x02db
            r9.putStringArrayList(r11, r2)
            r9.putStringArrayList(r10, r14)
        L_0x02db:
            boolean r0 = r9.containsKey(r4)
            if (r0 == 0) goto L_0x02f6
            boolean r0 = r8.zzq
            if (r0 == 0) goto L_0x02e6
            goto L_0x02f6
        L_0x02e6:
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0o0
            r1 = 21
            r2 = 2
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r2, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x02f6:
            oOOO0O0O.o00ooO0O.OooOOO r0 = r5.HISPj7KHQ7()
            java.lang.String r0 = r0.SJowARcXwM()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0314
            oOOO0O0O.o00ooO0O.OooOOO r0 = r5.HISPj7KHQ7()
            java.lang.String r0 = r0.SJowARcXwM()
            java.lang.String r1 = "skuPackageName"
            r9.putString(r1, r0)
            r0 = 0
            r14 = 1
            goto L_0x0316
        L_0x0314:
            r0 = 0
            r14 = 0
        L_0x0316:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x0321
            java.lang.String r1 = "accountName"
            r9.putString(r1, r0)
        L_0x0321:
            android.content.Intent r0 = r25.getIntent()
            if (r0 != 0) goto L_0x032f
            java.lang.String r0 = "Activity's intent is null."
            r10 = r23
            com.google.android.gms.internal.play_billing.zzb.zzk(r10, r0)
            goto L_0x0360
        L_0x032f:
            r10 = r23
            java.lang.String r1 = "PROXY_PACKAGE"
            java.lang.String r2 = r0.getStringExtra(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x0360
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.String r1 = "proxyPackage"
            r9.putString(r1, r0)
            android.content.Context r1 = r8.zze     // Catch:{ NameNotFoundException -> 0x0359 }
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0359 }
            r2 = 0
            android.content.pm.PackageInfo r0 = r1.getPackageInfo(r0, r2)     // Catch:{ NameNotFoundException -> 0x0359 }
            java.lang.String r0 = r0.versionName     // Catch:{ NameNotFoundException -> 0x0359 }
            r1 = r21
            r9.putString(r1, r0)     // Catch:{ NameNotFoundException -> 0x035b }
            goto L_0x0360
        L_0x0359:
            r1 = r21
        L_0x035b:
            java.lang.String r0 = "package not found"
            r9.putString(r1, r0)
        L_0x0360:
            boolean r0 = r8.zzt
            if (r0 == 0) goto L_0x036e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x036e
            r0 = 17
        L_0x036c:
            r3 = r0
            goto L_0x0380
        L_0x036e:
            boolean r0 = r8.zzr
            if (r0 == 0) goto L_0x0377
            if (r14 == 0) goto L_0x0377
            r0 = 15
            goto L_0x036c
        L_0x0377:
            boolean r0 = r8.zzn
            if (r0 == 0) goto L_0x037e
            r3 = 9
            goto L_0x0380
        L_0x037e:
            r0 = 6
            goto L_0x036c
        L_0x0380:
            oOOO0O0O.o00ooO0O.OooOoO0 r0 = new oOOO0O0O.o00ooO0O.OooOoO0
            r1 = r0
            r2 = r24
            r4 = r20
            r5 = r19
            r6 = r26
            r7 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            android.os.Handler r6 = r8.zzc
            r3 = 5000(0x1388, double:2.4703E-320)
            r5 = 0
            r1 = r24
            r2 = r0
            java.util.concurrent.Future r0 = r1.OooOo(r2, r3, r5, r6)
            r1 = 78
            goto L_0x03bc
        L_0x039e:
            r20 = r6
            r19 = r7
            r17 = r9
            r10 = r13
            oOOO0O0O.o00ooO0O.OooOo r2 = new oOOO0O0O.o00ooO0O.OooOo
            r0 = 2
            r3 = r19
            r1 = r20
            r2.<init>(r8, r0, r1, r3)
            android.os.Handler r6 = r8.zzc
            r3 = 5000(0x1388, double:2.4703E-320)
            r5 = 0
            r1 = r24
            java.util.concurrent.Future r0 = r1.OooOo(r2, r3, r5, r6)
            r1 = 80
        L_0x03bc:
            if (r0 != 0) goto L_0x03d4
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO00o     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r1 = 25
            r2 = 2
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r2, r0)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r8.OooOoO0(r1)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r8.OooOo0(r0)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            return r0
        L_0x03ce:
            r0 = move-exception
            goto L_0x042a
        L_0x03d0:
            r0 = move-exception
            goto L_0x043e
        L_0x03d2:
            r0 = move-exception
            goto L_0x043e
        L_0x03d4:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r3 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r0 = r0.get(r3, r2)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            android.os.Bundle r0 = (android.os.Bundle) r0     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            int r2 = com.google.android.gms.internal.play_billing.zzb.zzb(r0, r10)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            java.lang.String r3 = com.google.android.gms.internal.play_billing.zzb.zzg(r0, r10)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            if (r2 == 0) goto L_0x0410
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r4.<init>()     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            java.lang.String r5 = "Unable to buy item, Error response code: "
            r4.append(r5)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r4.append(r2)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            java.lang.String r4 = r4.toString()     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            com.google.android.gms.internal.play_billing.zzb.zzk(r10, r4)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            oOOO0O0O.o00ooO0O.OooO0o0 r2 = oOOO0O0O.o00ooO0O.C3353OooOooo.HISPj7KHQ7(r2, r3)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            if (r0 == 0) goto L_0x0404
            r1 = 23
        L_0x0404:
            r3 = 2
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r3, r2)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r8.OooOoO0(r0)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r8.OooOo0(r2)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            return r2
        L_0x0410:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            java.lang.Class<com.android.billingclient.api.ProxyBillingActivity> r2 = com.android.billingclient.api.ProxyBillingActivity.class
            r3 = r25
            r1.<init>(r3, r2)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r2 = r17
            android.os.Parcelable r0 = r0.getParcelable(r2)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r1.putExtra(r2, r0)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            r3.startActivity(r1)     // Catch:{ TimeoutException -> 0x03d2, CancellationException -> 0x03d0, Exception -> 0x03ce }
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OyIbF7L6XB
            return r0
        L_0x042a:
            java.lang.String r1 = "Exception while launching billing flow. Try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzl(r10, r1, r0)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO00o
            r1 = 5
            r2 = 2
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r2, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x043e:
            java.lang.String r1 = "Time out while launching billing flow. Try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzl(r10, r1, r0)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0O0
            r1 = 4
            r2 = 2
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r2, r0)
            r8.OooOoO0(r1)
            r8.OooOo0(r0)
            return r0
        L_0x0452:
            r2 = r10
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0oo
            r1 = 12
            com.google.android.gms.internal.play_billing.zzga r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r1, r2, r0)
            r8.OooOoO0(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00ooO0O.C3327BsUTWEAMAI.DxDJysLV5r(android.app.Activity, oOOO0O0O.o00ooO0O.OooO0OO):oOOO0O0O.o00ooO0O.OooO0o0");
    }

    public final void HISPj7KHQ7(C3369Wja3o2vx62 wja3o2vx62, C4784OyIbF7L6XB oyIbF7L6XB) {
        if (!SJowARcXwM()) {
            C3336OooO0o0 oooO0o0 = C3353OooOooo.OooO00o;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(2, 3, oooO0o0));
            oyIbF7L6XB.DxDJysLV5r(oooO0o0);
        } else if (TextUtils.isEmpty(wja3o2vx62.HISPj7KHQ7())) {
            zzb.zzk("BillingClient", "Please provide a valid purchase token.");
            C3336OooO0o0 oooO0o02 = C3353OooOooo.cWbN6pumKk;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(26, 3, oooO0o02));
            oyIbF7L6XB.DxDJysLV5r(oooO0o02);
        } else if (!this.zzn) {
            C3336OooO0o0 oooO0o03 = C3353OooOooo.Wja3o2vx62;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(27, 3, oooO0o03));
            oyIbF7L6XB.DxDJysLV5r(oooO0o03);
        } else {
            if (OooOo(new OooOo(this, 3, wja3o2vx62, oyIbF7L6XB), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new R7N8DF4OVS(16, (Object) this, (Object) oyIbF7L6XB), OooOo00()) == null) {
                C3336OooO0o0 OooOo0O = OooOo0O();
                OooOoO0(C3350OooOoo.HISPj7KHQ7(25, 3, OooOo0O));
                oyIbF7L6XB.DxDJysLV5r(OooOo0O);
            }
        }
    }

    public final /* synthetic */ void OooOOOo(C3336OooO0o0 oooO0o0) {
        if (this.zzd.eyd3OXAZgV() != null) {
            this.zzd.eyd3OXAZgV().HISPj7KHQ7(oooO0o0, (List) null);
        } else {
            zzb.zzk("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    public final Future OooOo(Callable callable, long j, Runnable runnable, Handler handler) {
        if (this.zzB == null) {
            this.zzB = Executors.newFixedThreadPool(zzb.zza, new C3347OooOoO());
        }
        try {
            Future submit = this.zzB.submit(callable);
            handler.postDelayed(new R7N8DF4OVS(17, (Object) submit, (Object) runnable), (long) (((double) j) * 0.95d));
            return submit;
        } catch (Exception e) {
            zzb.zzl("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public final void OooOo0(C3336OooO0o0 oooO0o0) {
        if (!Thread.interrupted()) {
            this.zzc.post(new R7N8DF4OVS(15, (Object) this, (Object) oooO0o0));
        }
    }

    public final Handler OooOo00() {
        return Looper.myLooper() == null ? this.zzc : new Handler(Looper.myLooper());
    }

    public final C3336OooO0o0 OooOo0O() {
        return (this.zza == 0 || this.zza == 3) ? C3353OooOooo.OooO00o : C3353OooOooo.SJowARcXwM;
    }

    public final void OooOoO(zzge zzge) {
        ((Oooo000) this.zzf).DxDJysLV5r(zzge, this.zzk);
    }

    public final void OooOoO0(zzga zzga) {
        ((Oooo000) this.zzf).Wja3o2vx62(zzga, this.zzk);
    }

    public final /* synthetic */ Bundle OooOoo(String str, String str2) {
        return this.zzg.zzf(3, this.zze.getPackageName(), str, str2, (String) null);
    }

    public final /* synthetic */ Bundle OooOoo0(int i, String str, String str2, Bundle bundle) {
        return this.zzg.zzg(i, this.zze.getPackageName(), str, str2, (String) null, bundle);
    }

    public final void Oooo00O(C3369Wja3o2vx62 wja3o2vx62, C4784OyIbF7L6XB oyIbF7L6XB) {
        try {
            zzs zzs2 = this.zzg;
            String packageName = this.zze.getPackageName();
            String HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
            String str = this.zzb;
            Bundle bundle = new Bundle();
            bundle.putString("playBillingLibraryVersion", str);
            Bundle zzd2 = zzs2.zzd(9, packageName, HISPj7KHQ7, bundle);
            C6366BsUTWEAMAI.cWbN6pumKk((C6366BsUTWEAMAI) oyIbF7L6XB.o0000OO, (Purchase) oyIbF7L6XB.o0000OOO, C3353OooOooo.HISPj7KHQ7(zzb.zzb(zzd2, "BillingClient"), zzb.zzg(zzd2, "BillingClient")));
        } catch (Exception e) {
            zzb.zzl("BillingClient", "Error acknowledge purchase!", e);
            C3336OooO0o0 oooO0o0 = C3353OooOooo.OooO00o;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(28, 3, oooO0o0));
            oyIbF7L6XB.DxDJysLV5r(oooO0o0);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0152, code lost:
        r13 = 4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo00o(oOOO0O0O.o00ooO0O.OooOo00 r26, oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB r27) {
        /*
            r25 = this;
            r1 = r25
            r2 = r27
            java.lang.String r3 = "BillingClient"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r0 = r26.Wja3o2vx62()
            com.google.android.gms.internal.play_billing.zzai r11 = r26.HISPj7KHQ7()
            int r12 = r11.size()
            r5 = 0
        L_0x0018:
            if (r5 >= r12) goto L_0x020e
            int r14 = r5 + 20
            if (r14 <= r12) goto L_0x0020
            r6 = r12
            goto L_0x0021
        L_0x0020:
            r6 = r14
        L_0x0021:
            java.util.ArrayList r7 = new java.util.ArrayList
            java.util.List r5 = r11.subList(r5, r6)
            r7.<init>(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r7.size()
            r8 = 0
        L_0x0034:
            if (r8 >= r6) goto L_0x0046
            java.lang.Object r9 = r7.get(r8)
            oOOO0O0O.o00ooO0O.OooOOoo r9 = (oOOO0O0O.o00ooO0O.C3343OooOOoo) r9
            java.lang.String r9 = r9.HISPj7KHQ7()
            r5.add(r9)
            int r8 = r8 + 1
            goto L_0x0034
        L_0x0046:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r6 = "ITEM_ID_LIST"
            r9.putStringArrayList(r6, r5)
            java.lang.String r5 = r1.zzb
            java.lang.String r6 = "playBillingLibraryVersion"
            r9.putString(r6, r5)
            com.google.android.gms.internal.play_billing.zzs r5 = r1.zzg     // Catch:{ Exception -> 0x00c1 }
            boolean r8 = r1.zzw     // Catch:{ Exception -> 0x00c1 }
            r10 = 1
            if (r10 == r8) goto L_0x0061
            r8 = 17
            goto L_0x0063
        L_0x0061:
            r8 = 20
        L_0x0063:
            android.content.Context r13 = r1.zze     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r13 = r13.getPackageName()     // Catch:{ Exception -> 0x00c1 }
            boolean r15 = r1.zzv     // Catch:{ Exception -> 0x00c1 }
            if (r15 == 0) goto L_0x0077
            oOOO0O0O.o00ooO0O.OooO0oo r15 = r1.zzz     // Catch:{ Exception -> 0x00c1 }
            boolean r15 = r15.Wja3o2vx62()     // Catch:{ Exception -> 0x00c1 }
            if (r15 == 0) goto L_0x0077
            r15 = r10
            goto L_0x0078
        L_0x0077:
            r15 = 0
        L_0x0078:
            java.lang.String r10 = r1.zzb     // Catch:{ Exception -> 0x00c1 }
            r17 = r11
            r11 = 0
            boolean r18 = android.text.TextUtils.isEmpty(r11)     // Catch:{ Exception -> 0x00c1 }
            if (r18 != 0) goto L_0x0084
            goto L_0x008a
        L_0x0084:
            android.content.Context r11 = r1.zze     // Catch:{ Exception -> 0x00c1 }
            r11.getPackageName()     // Catch:{ Exception -> 0x00c1 }
            r11 = 0
        L_0x008a:
            boolean r18 = android.text.TextUtils.isEmpty(r11)     // Catch:{ Exception -> 0x00c1 }
            if (r18 != 0) goto L_0x0091
            goto L_0x0097
        L_0x0091:
            android.content.Context r11 = r1.zze     // Catch:{ Exception -> 0x00c1 }
            r11.getPackageName()     // Catch:{ Exception -> 0x00c1 }
            r11 = 0
        L_0x0097:
            boolean r19 = android.text.TextUtils.isEmpty(r11)     // Catch:{ Exception -> 0x00c1 }
            if (r19 != 0) goto L_0x009e
            goto L_0x00a3
        L_0x009e:
            android.content.Context r11 = r1.zze     // Catch:{ Exception -> 0x00c1 }
            r11.getPackageName()     // Catch:{ Exception -> 0x00c1 }
        L_0x00a3:
            android.os.Bundle r11 = new android.os.Bundle     // Catch:{ Exception -> 0x00c1 }
            r11.<init>()     // Catch:{ Exception -> 0x00c1 }
            r11.putString(r6, r10)     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r6 = "enablePendingPurchases"
            r10 = 1
            r11.putBoolean(r6, r10)     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r6 = "SKU_DETAILS_RESPONSE_FORMAT"
            java.lang.String r10 = "PRODUCT_DETAILS"
            r11.putString(r6, r10)     // Catch:{ Exception -> 0x00c1 }
            if (r15 == 0) goto L_0x00c6
            java.lang.String r6 = "enablePendingPurchaseForSubscriptions"
            r10 = 1
            r11.putBoolean(r6, r10)     // Catch:{ Exception -> 0x00c1 }
            goto L_0x00c6
        L_0x00c1:
            r0 = move-exception
            r5 = 6
            r12 = 7
            goto L_0x01fb
        L_0x00c6:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x00c1 }
            r6.<init>()     // Catch:{ Exception -> 0x00c1 }
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ Exception -> 0x00c1 }
            r10.<init>()     // Catch:{ Exception -> 0x00c1 }
            int r15 = r7.size()     // Catch:{ Exception -> 0x00c1 }
            r20 = r12
            r12 = 0
            r19 = 0
            r21 = 0
        L_0x00db:
            if (r12 >= r15) goto L_0x0112
            java.lang.Object r22 = r7.get(r12)     // Catch:{ Exception -> 0x00c1 }
            oOOO0O0O.o00ooO0O.OooOOoo r22 = (oOOO0O0O.o00ooO0O.C3343OooOOoo) r22     // Catch:{ Exception -> 0x00c1 }
            r23 = r7
            r7 = 0
            r6.add(r7)     // Catch:{ Exception -> 0x00c1 }
            boolean r24 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x00c1 }
            r7 = 1
            r16 = r24 ^ 1
            r21 = r21 | r16
            java.lang.String r7 = r22.Wja3o2vx62()     // Catch:{ Exception -> 0x00c1 }
            r22 = r14
            java.lang.String r14 = "first_party"
            boolean r7 = r7.equals(r14)     // Catch:{ Exception -> 0x00c1 }
            if (r7 == 0) goto L_0x010b
            java.lang.String r7 = "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products."
            r14 = 0
            com.google.android.gms.internal.play_billing.zzaa.zzc(r14, r7)     // Catch:{ Exception -> 0x00c1 }
            r10.add(r14)     // Catch:{ Exception -> 0x00c1 }
            r19 = 1
        L_0x010b:
            int r12 = r12 + 1
            r14 = r22
            r7 = r23
            goto L_0x00db
        L_0x0112:
            r22 = r14
            if (r21 == 0) goto L_0x011b
            java.lang.String r7 = "SKU_OFFER_ID_TOKEN_LIST"
            r11.putStringArrayList(r7, r6)     // Catch:{ Exception -> 0x00c1 }
        L_0x011b:
            boolean r6 = r10.isEmpty()     // Catch:{ Exception -> 0x00c1 }
            if (r6 != 0) goto L_0x0126
            java.lang.String r6 = "SKU_SERIALIZED_DOCID_LIST"
            r11.putStringArrayList(r6, r10)     // Catch:{ Exception -> 0x00c1 }
        L_0x0126:
            if (r19 == 0) goto L_0x0134
            r6 = 0
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x00c1 }
            if (r7 != 0) goto L_0x0134
            java.lang.String r7 = "accountName"
            r11.putString(r7, r6)     // Catch:{ Exception -> 0x00c1 }
        L_0x0134:
            r6 = r8
            r7 = r13
            r8 = r0
            r12 = 7
            r10 = r11
            android.os.Bundle r5 = r5.zzl(r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x01f9 }
            r6 = 4
            java.lang.String r7 = "Item is unavailable for purchase."
            if (r5 != 0) goto L_0x0155
            java.lang.String r0 = "queryProductDetailsAsync got empty product details response."
            com.google.android.gms.internal.play_billing.zzb.zzk(r3, r0)
            r0 = 44
            oOOO0O0O.o00ooO0O.OooO0o0 r3 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0oO
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r0, r12, r3)
            r1.OooOoO0(r0)
        L_0x0152:
            r13 = r6
            goto L_0x0211
        L_0x0155:
            java.lang.String r8 = "DETAILS_LIST"
            boolean r9 = r5.containsKey(r8)
            if (r9 != 0) goto L_0x019d
            int r13 = com.google.android.gms.internal.play_billing.zzb.zzb(r5, r3)
            java.lang.String r7 = com.google.android.gms.internal.play_billing.zzb.zzg(r5, r3)
            if (r13 == 0) goto L_0x0187
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "getSkuDetails() failed for queryProductDetailsAsync. Response code: "
            r0.<init>(r5)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            com.google.android.gms.internal.play_billing.zzb.zzk(r3, r0)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.HISPj7KHQ7(r13, r7)
            r3 = 23
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r3, r12, r0)
            r1.OooOoO0(r0)
            goto L_0x0211
        L_0x0187:
            java.lang.String r0 = "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."
            com.google.android.gms.internal.play_billing.zzb.zzk(r3, r0)
            r3 = 6
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.HISPj7KHQ7(r3, r7)
            r3 = 45
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r3, r12, r0)
            r1.OooOoO0(r0)
            r13 = 6
            goto L_0x0211
        L_0x019d:
            java.util.ArrayList r5 = r5.getStringArrayList(r8)
            if (r5 != 0) goto L_0x01b4
            java.lang.String r0 = "queryProductDetailsAsync got null response list"
            com.google.android.gms.internal.play_billing.zzb.zzk(r3, r0)
            r0 = 46
            oOOO0O0O.o00ooO0O.OooO0o0 r3 = oOOO0O0O.o00ooO0O.C3353OooOooo.OooO0oO
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r0, r12, r3)
            r1.OooOoO0(r0)
            goto L_0x0152
        L_0x01b4:
            r6 = 0
        L_0x01b5:
            int r7 = r5.size()
            if (r6 >= r7) goto L_0x01f1
            java.lang.Object r7 = r5.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            oOOO0O0O.o00ooO0O.OooOOO r8 = new oOOO0O0O.o00ooO0O.OooOOO     // Catch:{ JSONException -> 0x01d9 }
            r8.<init>(r7)     // Catch:{ JSONException -> 0x01d9 }
            java.lang.String r7 = r8.toString()
            java.lang.String r9 = "Got product details: "
            java.lang.String r7 = r9.concat(r7)
            com.google.android.gms.internal.play_billing.zzb.zzj(r3, r7)
            r4.add(r8)
            int r6 = r6 + 1
            goto L_0x01b5
        L_0x01d9:
            r0 = move-exception
            java.lang.String r5 = "Got a JSON exception trying to decode ProductDetails. \n Exception: "
            com.google.android.gms.internal.play_billing.zzb.zzl(r3, r5, r0)
            java.lang.String r7 = "Error trying to decode SkuDetails."
            r5 = 6
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.HISPj7KHQ7(r5, r7)
            r3 = 47
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r3, r12, r0)
            r1.OooOoO0(r0)
        L_0x01ef:
            r13 = r5
            goto L_0x0211
        L_0x01f1:
            r11 = r17
            r12 = r20
            r5 = r22
            goto L_0x0018
        L_0x01f9:
            r0 = move-exception
            r5 = 6
        L_0x01fb:
            java.lang.String r6 = "queryProductDetailsAsync got a remote exception (try to reconnect)."
            com.google.android.gms.internal.play_billing.zzb.zzl(r3, r6, r0)
            r0 = 43
            oOOO0O0O.o00ooO0O.OooO0o0 r3 = oOOO0O0O.o00ooO0O.C3353OooOooo.SJowARcXwM
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r0, r12, r3)
            r1.OooOoO0(r0)
            java.lang.String r7 = "An internal error occurred."
            goto L_0x01ef
        L_0x020e:
            java.lang.String r7 = ""
            r13 = 0
        L_0x0211:
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.HISPj7KHQ7(r13, r7)
            java.lang.Object r3 = r2.o0000OO
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r2 = r2.o0000OOO
            oOOO0O0O.o0oOoO.BsUTWEAMAI r2 = (oOOO0O0O.o0oOoO.C6366BsUTWEAMAI) r2
            oOOO0O0O.o0oOoO.C6366BsUTWEAMAI.R7N8DF4OVS(r3, r2, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00ooO0O.C3327BsUTWEAMAI.Oooo00o(oOOO0O0O.o00ooO0O.OooOo00, oOOO0O0O.o0o00OOO.OyIbF7L6XB):void");
    }

    public final void R7N8DF4OVS(C3345OooOo0O oooOo0O, OooOOOO oooOOOO) {
        String HISPj7KHQ7 = oooOo0O.HISPj7KHQ7();
        if (!SJowARcXwM()) {
            C3336OooO0o0 oooO0o0 = C3353OooOooo.OooO00o;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(2, 9, oooO0o0));
            oooOOOO.HISPj7KHQ7(oooO0o0, zzai.zzk());
        } else if (TextUtils.isEmpty(HISPj7KHQ7)) {
            zzb.zzk("BillingClient", "Please provide a valid product type.");
            C3336OooO0o0 oooO0o02 = C3353OooOooo.BsUTWEAMAI;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(50, 9, oooO0o02));
            oooOOOO.HISPj7KHQ7(oooO0o02, zzai.zzk());
        } else {
            if (OooOo(new OooOo(this, 1, HISPj7KHQ7, oooOOOO), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new R7N8DF4OVS(13, (Object) this, (Object) oooOOOO), OooOo00()) == null) {
                C3336OooO0o0 OooOo0O = OooOo0O();
                OooOoO0(C3350OooOoo.HISPj7KHQ7(25, 9, OooOo0O));
                oooOOOO.HISPj7KHQ7(OooOo0O, zzai.zzk());
            }
        }
    }

    public final boolean SJowARcXwM() {
        return (this.zza != 2 || this.zzg == null || this.zzh == null) ? false : true;
    }

    public final void Wja3o2vx62() {
        OooOoO(C3350OooOoo.eyd3OXAZgV(12));
        try {
            if (this.zzd != null) {
                this.zzd.DxDJysLV5r();
            }
            if (this.zzh != null) {
                this.zzh.Wja3o2vx62();
            }
            if (!(this.zzh == null || this.zzg == null)) {
                zzb.zzj("BillingClient", "Unbinding from service.");
                this.zze.unbindService(this.zzh);
                this.zzh = null;
            }
            this.zzg = null;
            ExecutorService executorService = this.zzB;
            if (executorService != null) {
                executorService.shutdownNow();
                this.zzB = null;
            }
        } catch (Exception e) {
            zzb.zzl("BillingClient", "There was an exception while ending connection!", e);
        } catch (Throwable th) {
            this.zza = 3;
            throw th;
        }
        this.zza = 3;
    }

    public final void cWbN6pumKk(C3367R7N8DF4OVS r7n8df4ovs) {
        if (SJowARcXwM()) {
            zzb.zzj("BillingClient", "Service connection is valid. No need to re-initialize.");
            OooOoO(C3350OooOoo.eyd3OXAZgV(6));
            r7n8df4ovs.onBillingSetupFinished(C3353OooOooo.OyIbF7L6XB);
            return;
        }
        int i = 1;
        if (this.zza == 1) {
            zzb.zzk("BillingClient", "Client is already in the process of connecting to billing service.");
            C3336OooO0o0 oooO0o0 = C3353OooOooo.DxDJysLV5r;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(37, 6, oooO0o0));
            r7n8df4ovs.onBillingSetupFinished(oooO0o0);
        } else if (this.zza == 3) {
            zzb.zzk("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            C3336OooO0o0 oooO0o02 = C3353OooOooo.OooO00o;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(38, 6, oooO0o02));
            r7n8df4ovs.onBillingSetupFinished(oooO0o02);
        } else {
            this.zza = 1;
            zzb.zzj("BillingClient", "Starting in-app billing setup.");
            this.zzh = new C3349OooOoOO(this, r7n8df4ovs);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            List<ResolveInfo> queryIntentServices = this.zze.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                i = 41;
            } else {
                ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                if (serviceInfo != null) {
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    if (!"com.android.vending".equals(str) || str2 == null) {
                        zzb.zzk("BillingClient", "The device doesn't have valid Play Store.");
                        i = 40;
                    } else {
                        ComponentName componentName = new ComponentName(str, str2);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        intent2.putExtra("playBillingLibraryVersion", this.zzb);
                        if (this.zze.bindService(intent2, this.zzh, 1)) {
                            zzb.zzj("BillingClient", "Service was bonded successfully.");
                            return;
                        } else {
                            zzb.zzk("BillingClient", "Connection to Billing service is blocked.");
                            i = 39;
                        }
                    }
                }
            }
            this.zza = 0;
            zzb.zzj("BillingClient", "Billing service unavailable on device.");
            C3336OooO0o0 oooO0o03 = C3353OooOooo.eyd3OXAZgV;
            OooOoO0(C3350OooOoo.HISPj7KHQ7(i, 6, oooO0o03));
            r7n8df4ovs.onBillingSetupFinished(oooO0o03);
        }
    }

    public final int eyd3OXAZgV() {
        return this.zza;
    }

    public C3327BsUTWEAMAI(C3338OooO0oo oooO0oo, Context context) {
        this.zza = 0;
        this.zzc = new Handler(Looper.getMainLooper());
        this.zzk = 0;
        this.zzb = OooOo0o();
        this.zze = context.getApplicationContext();
        zzgt zzy2 = zzgu.zzy();
        zzy2.zzn(OooOo0o());
        zzy2.zzm(this.zze.getPackageName());
        this.zzf = new Oooo000(this.zze, (zzgu) zzy2.zzf());
        zzb.zzk("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.zzd = new C3365OoooO0O(this.zze, (C3340OooOOOo) null, this.zzf);
        this.zzz = oooO0oo;
        this.zze.getPackageName();
    }

    public C3327BsUTWEAMAI(C3338OooO0oo oooO0oo, Context context, C3340OooOOOo oooOOOo) {
        String OooOo0o = OooOo0o();
        this.zza = 0;
        this.zzc = new Handler(Looper.getMainLooper());
        this.zzk = 0;
        this.zzb = OooOo0o;
        this.zze = context.getApplicationContext();
        zzgt zzy2 = zzgu.zzy();
        zzy2.zzn(OooOo0o);
        zzy2.zzm(this.zze.getPackageName());
        this.zzf = new Oooo000(this.zze, (zzgu) zzy2.zzf());
        if (oooOOOo == null) {
            zzb.zzk("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.zzd = new C3365OoooO0O(this.zze, oooOOOo, this.zzf);
        this.zzz = oooO0oo;
        this.zzA = false;
        this.zze.getPackageName();
    }
}
