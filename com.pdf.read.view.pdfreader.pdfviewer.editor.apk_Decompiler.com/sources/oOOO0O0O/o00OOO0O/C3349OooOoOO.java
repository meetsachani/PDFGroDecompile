package oOOO0O0O.o00ooO0O;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzhl;
import com.google.android.gms.internal.play_billing.zzr;
import com.google.android.gms.internal.play_billing.zzs;
import com.inmobi.commons.core.configs.CrashConfig;
import com.moloco.sdk.acm.db.R7N8DF4OVS;
import oOOO0O0O.OooOO0.C0404OooO0Oo;

/* renamed from: oOOO0O0O.o00ooO0O.OooOoOO  reason: case insensitive filesystem */
public final class C3349OooOoOO implements ServiceConnection {
    public final /* synthetic */ C3327BsUTWEAMAI o0000OO0;
    private final Object zzb = new Object();
    private boolean zzc = false;
    private C3367R7N8DF4OVS zzd;

    public /* synthetic */ C3349OooOoOO(C3327BsUTWEAMAI bsUTWEAMAI, C3367R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO0 = bsUTWEAMAI;
        this.zzd = r7n8df4ovs;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x019d, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x019e, code lost:
        r1.zzm = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01a7, code lost:
        if (r1.zzk < 6) goto L_0x01aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01aa, code lost:
        r11 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01ab, code lost:
        r1.zzl = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01b4, code lost:
        if (r14.o0000OO0.zzk >= 3) goto L_0x01bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x01b6, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzk("BillingClient", "In-app billing API version 3 is not supported on this device.");
        r7 = 36;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01bf, code lost:
        if (r8 != 0) goto L_0x01df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01c1, code lost:
        r14.o0000OO0.zza = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000e, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01cd, code lost:
        if (r14.o0000OO0.zzd == null) goto L_0x023d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x01cf, code lost:
        r14.o0000OO0.zzd.BsUTWEAMAI(r14.o0000OO0.zzx);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x01df, code lost:
        r14.o0000OO0.zza = 0;
        r14.o0000OO0.zzg = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x01ea, code lost:
        r1 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01eb, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzl("BillingClient", "Exception while checking if billing is supported; try to reconnect", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01f6, code lost:
        if ((r1 instanceof android.os.DeadObjectException) == false) goto L_0x01fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01f8, code lost:
        r5 = 101;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x01fa, code lost:
        r7 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01fe, code lost:
        if ((r1 instanceof android.os.RemoteException) != false) goto L_0x0200;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (android.text.TextUtils.isEmpty((java.lang.CharSequence) null) != false) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0200, code lost:
        r5 = 100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0205, code lost:
        if ((r1 instanceof java.lang.SecurityException) != false) goto L_0x0207;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0207, code lost:
        r5 = 102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x020a, code lost:
        r7 = 42;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x020b, code lost:
        if (r7 == 42) goto L_0x020d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x020d, code lost:
        r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r1.getClass().getSimpleName(), ": ", com.google.android.gms.internal.play_billing.zzab.zzb(r1.getMessage()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0229, code lost:
        if (r1.length() > 70) goto L_0x022b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x022b, code lost:
        r1 = r1.substring(0, 70);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0230, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        r1 = oOOO0O0O.o00oO0o.C3038OoooO.DxDJysLV5r("accountName", (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0231, code lost:
        r14.o0000OO0.zza = 0;
        r14.o0000OO0.zzg = null;
        r0 = r1;
        r8 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x023d, code lost:
        if (r8 == 0) goto L_0x023f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x023f, code lost:
        r14.o0000OO0.OooOoO(oOOO0O0O.o00ooO0O.C3350OooOoo.eyd3OXAZgV(6));
        eyd3OXAZgV(oOOO0O0O.o00ooO0O.C3353OooOooo.OyIbF7L6XB);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x024e, code lost:
        r1 = r14.o0000OO0;
        r3 = oOOO0O0O.o00ooO0O.C3353OooOooo.HISPj7KHQ7;
        r1.OooOoO0(oOOO0O0O.o00ooO0O.C3350OooOoo.Wja3o2vx62(r7, 6, r3, r0));
        eyd3OXAZgV(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001d, code lost:
        r3 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r5 = r14.o0000OO0.zze.getPackageName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        r8 = 3;
        r7 = 22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
        if (r7 < 3) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0030, code lost:
        if (r1 != null) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r8 = r14.o0000OO0.zzg.zzy(r7, r5, "subs");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003f, code lost:
        r8 = r14.o0000OO0.zzg.zzc(r7, r5, "subs", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004b, code lost:
        if (r8 != 0) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004d, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzj("BillingClient", "highestLevelSupportedForSubs: " + r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0064, code lost:
        r1 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0065, code lost:
        r3 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0068, code lost:
        r7 = r7 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006b, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006c, code lost:
        r9 = r14.o0000OO0;
        r11 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0070, code lost:
        if (r7 < 5) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0072, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0074, code lost:
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0075, code lost:
        r9.zzj = r10;
        r9 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007a, code lost:
        if (r7 < 3) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007c, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x007e, code lost:
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x007f, code lost:
        r9.zzi = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0084, code lost:
        if (r7 >= 3) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0086, code lost:
        com.google.android.gms.internal.play_billing.zzb.zzj("BillingClient", "In-app billing API does not support subscription on this device.");
        r7 = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x008f, code lost:
        r7 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0090, code lost:
        r10 = 22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0091, code lost:
        if (r10 < 3) goto L_0x00d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0093, code lost:
        if (r1 != null) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0095, code lost:
        r8 = r14.o0000OO0.zzg.zzy(r10, r5, "inapp");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a2, code lost:
        r8 = r14.o0000OO0.zzg.zzc(r10, r5, "inapp", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ae, code lost:
        if (r8 != 0) goto L_0x00d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b0, code lost:
        r14.o0000OO0.zzk = r10;
        com.google.android.gms.internal.play_billing.zzb.zzj("BillingClient", "mHighestLevelSupportedForInApp: " + r14.o0000OO0.zzk);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d2, code lost:
        r10 = r10 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d5, code lost:
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00db, code lost:
        if (r1.zzk < 22) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00dd, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00df, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e0, code lost:
        r1.zzy = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00eb, code lost:
        if (r1.zzk < 21) goto L_0x00ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ed, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ef, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00f0, code lost:
        r1.zzx = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00fb, code lost:
        if (r1.zzk < 20) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00fd, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00ff, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0100, code lost:
        r1.zzw = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x010b, code lost:
        if (r1.zzk < 19) goto L_0x010f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x010d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x010f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0110, code lost:
        r1.zzv = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x011b, code lost:
        if (r1.zzk < 18) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x011d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x011f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0120, code lost:
        r1.zzu = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x012b, code lost:
        if (r1.zzk < 17) goto L_0x012f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x012d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x012f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0130, code lost:
        r1.zzt = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x013b, code lost:
        if (r1.zzk < 16) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x013d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x013f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0140, code lost:
        r1.zzs = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x014b, code lost:
        if (r1.zzk < 15) goto L_0x014f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x014d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x014f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0150, code lost:
        r1.zzr = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x015b, code lost:
        if (r1.zzk < 14) goto L_0x015f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x015d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x015f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0160, code lost:
        r1.zzq = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x016b, code lost:
        if (r1.zzk < 12) goto L_0x016f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x016d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x016f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0170, code lost:
        r1.zzp = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x017b, code lost:
        if (r1.zzk < 10) goto L_0x017f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x017d, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x017f, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0180, code lost:
        r1.zzo = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0189, code lost:
        if (r1.zzk < 9) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x018b, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x018d, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x018e, code lost:
        r1.zzn = r5;
        r1 = r14.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0199, code lost:
        if (r1.zzk < 8) goto L_0x019d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x019b, code lost:
        r5 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01f8  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x024e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ void HISPj7KHQ7() {
        /*
            r14 = this;
            java.lang.Object r0 = r14.zzb
            monitor-enter(r0)
            boolean r1 = r14.zzc     // Catch:{ all -> 0x000a }
            if (r1 == 0) goto L_0x000d
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            goto L_0x025c
        L_0x000a:
            r1 = move-exception
            goto L_0x025d
        L_0x000d:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            r0 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x001c
            java.lang.String r1 = "accountName"
            android.os.Bundle r1 = oOOO0O0O.o00oO0o.C3038OoooO.DxDJysLV5r(r1, r0)
            goto L_0x001d
        L_0x001c:
            r1 = r0
        L_0x001d:
            r2 = 6
            r3 = 3
            r4 = 0
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r5 = r14.o0000OO0     // Catch:{ Exception -> 0x01ea }
            android.content.Context r5 = r5.zze     // Catch:{ Exception -> 0x01ea }
            java.lang.String r5 = r5.getPackageName()     // Catch:{ Exception -> 0x01ea }
            r6 = 22
            r8 = r3
            r7 = r6
        L_0x002e:
            if (r7 < r3) goto L_0x006b
            if (r1 != 0) goto L_0x003f
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r9 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            com.google.android.gms.internal.play_billing.zzs r9 = r9.zzg     // Catch:{ Exception -> 0x0064 }
            java.lang.String r10 = "subs"
            int r8 = r9.zzy(r7, r5, r10)     // Catch:{ Exception -> 0x0064 }
            goto L_0x004b
        L_0x003f:
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r9 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            com.google.android.gms.internal.play_billing.zzs r9 = r9.zzg     // Catch:{ Exception -> 0x0064 }
            java.lang.String r10 = "subs"
            int r8 = r9.zzc(r7, r5, r10, r1)     // Catch:{ Exception -> 0x0064 }
        L_0x004b:
            if (r8 != 0) goto L_0x0068
            java.lang.String r9 = "BillingClient"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0064 }
            r10.<init>()     // Catch:{ Exception -> 0x0064 }
            java.lang.String r11 = "highestLevelSupportedForSubs: "
            r10.append(r11)     // Catch:{ Exception -> 0x0064 }
            r10.append(r7)     // Catch:{ Exception -> 0x0064 }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x0064 }
            com.google.android.gms.internal.play_billing.zzb.zzj(r9, r10)     // Catch:{ Exception -> 0x0064 }
            goto L_0x006c
        L_0x0064:
            r1 = move-exception
            r3 = r8
            goto L_0x01eb
        L_0x0068:
            int r7 = r7 + -1
            goto L_0x002e
        L_0x006b:
            r7 = r4
        L_0x006c:
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r9 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            r10 = 5
            r11 = 1
            if (r7 < r10) goto L_0x0074
            r10 = r11
            goto L_0x0075
        L_0x0074:
            r10 = r4
        L_0x0075:
            r9.zzj = r10     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r9 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            if (r7 < r3) goto L_0x007e
            r10 = r11
            goto L_0x007f
        L_0x007e:
            r10 = r4
        L_0x007f:
            r9.zzi = r10     // Catch:{ Exception -> 0x0064 }
            r9 = 9
            if (r7 >= r3) goto L_0x008f
            java.lang.String r7 = "BillingClient"
            java.lang.String r10 = "In-app billing API does not support subscription on this device."
            com.google.android.gms.internal.play_billing.zzb.zzj(r7, r10)     // Catch:{ Exception -> 0x0064 }
            r7 = r9
            goto L_0x0090
        L_0x008f:
            r7 = r11
        L_0x0090:
            r10 = r6
        L_0x0091:
            if (r10 < r3) goto L_0x00d5
            if (r1 != 0) goto L_0x00a2
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r12 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            com.google.android.gms.internal.play_billing.zzs r12 = r12.zzg     // Catch:{ Exception -> 0x0064 }
            java.lang.String r13 = "inapp"
            int r8 = r12.zzy(r10, r5, r13)     // Catch:{ Exception -> 0x0064 }
            goto L_0x00ae
        L_0x00a2:
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r12 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            com.google.android.gms.internal.play_billing.zzs r12 = r12.zzg     // Catch:{ Exception -> 0x0064 }
            java.lang.String r13 = "inapp"
            int r8 = r12.zzc(r10, r5, r13, r1)     // Catch:{ Exception -> 0x0064 }
        L_0x00ae:
            if (r8 != 0) goto L_0x00d2
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            r1.zzk = r10     // Catch:{ Exception -> 0x0064 }
            java.lang.String r1 = "BillingClient"
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r5 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r5.zzk     // Catch:{ Exception -> 0x0064 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0064 }
            r10.<init>()     // Catch:{ Exception -> 0x0064 }
            java.lang.String r12 = "mHighestLevelSupportedForInApp: "
            r10.append(r12)     // Catch:{ Exception -> 0x0064 }
            r10.append(r5)     // Catch:{ Exception -> 0x0064 }
            java.lang.String r5 = r10.toString()     // Catch:{ Exception -> 0x0064 }
            com.google.android.gms.internal.play_billing.zzb.zzj(r1, r5)     // Catch:{ Exception -> 0x0064 }
            goto L_0x00d5
        L_0x00d2:
            int r10 = r10 + -1
            goto L_0x0091
        L_0x00d5:
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            if (r5 < r6) goto L_0x00df
            r5 = r11
            goto L_0x00e0
        L_0x00df:
            r5 = r4
        L_0x00e0:
            r1.zzy = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 21
            if (r5 < r6) goto L_0x00ef
            r5 = r11
            goto L_0x00f0
        L_0x00ef:
            r5 = r4
        L_0x00f0:
            r1.zzx = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 20
            if (r5 < r6) goto L_0x00ff
            r5 = r11
            goto L_0x0100
        L_0x00ff:
            r5 = r4
        L_0x0100:
            r1.zzw = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 19
            if (r5 < r6) goto L_0x010f
            r5 = r11
            goto L_0x0110
        L_0x010f:
            r5 = r4
        L_0x0110:
            r1.zzv = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 18
            if (r5 < r6) goto L_0x011f
            r5 = r11
            goto L_0x0120
        L_0x011f:
            r5 = r4
        L_0x0120:
            r1.zzu = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 17
            if (r5 < r6) goto L_0x012f
            r5 = r11
            goto L_0x0130
        L_0x012f:
            r5 = r4
        L_0x0130:
            r1.zzt = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 16
            if (r5 < r6) goto L_0x013f
            r5 = r11
            goto L_0x0140
        L_0x013f:
            r5 = r4
        L_0x0140:
            r1.zzs = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 15
            if (r5 < r6) goto L_0x014f
            r5 = r11
            goto L_0x0150
        L_0x014f:
            r5 = r4
        L_0x0150:
            r1.zzr = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 14
            if (r5 < r6) goto L_0x015f
            r5 = r11
            goto L_0x0160
        L_0x015f:
            r5 = r4
        L_0x0160:
            r1.zzq = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 12
            if (r5 < r6) goto L_0x016f
            r5 = r11
            goto L_0x0170
        L_0x016f:
            r5 = r4
        L_0x0170:
            r1.zzp = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 10
            if (r5 < r6) goto L_0x017f
            r5 = r11
            goto L_0x0180
        L_0x017f:
            r5 = r4
        L_0x0180:
            r1.zzo = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            if (r5 < r9) goto L_0x018d
            r5 = r11
            goto L_0x018e
        L_0x018d:
            r5 = r4
        L_0x018e:
            r1.zzn = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            r6 = 8
            if (r5 < r6) goto L_0x019d
            r5 = r11
            goto L_0x019e
        L_0x019d:
            r5 = r4
        L_0x019e:
            r1.zzm = r5     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r5 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            if (r5 < r2) goto L_0x01aa
            goto L_0x01ab
        L_0x01aa:
            r11 = r4
        L_0x01ab:
            r1.zzl = r11     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            int r1 = r1.zzk     // Catch:{ Exception -> 0x0064 }
            if (r1 >= r3) goto L_0x01bf
            java.lang.String r1 = "BillingClient"
            java.lang.String r3 = "In-app billing API version 3 is not supported on this device."
            com.google.android.gms.internal.play_billing.zzb.zzk(r1, r3)     // Catch:{ Exception -> 0x0064 }
            r7 = 36
        L_0x01bf:
            if (r8 != 0) goto L_0x01df
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            r3 = 2
            r1.zza = r3     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.OoooO0O r1 = r1.zzd     // Catch:{ Exception -> 0x0064 }
            if (r1 == 0) goto L_0x023d
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.OoooO0O r1 = r1.zzd     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r3 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            boolean r3 = r3.zzx     // Catch:{ Exception -> 0x0064 }
            r1.BsUTWEAMAI(r3)     // Catch:{ Exception -> 0x0064 }
            goto L_0x023d
        L_0x01df:
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            r1.zza = r4     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0     // Catch:{ Exception -> 0x0064 }
            r1.zzg = r0     // Catch:{ Exception -> 0x0064 }
            goto L_0x023d
        L_0x01ea:
            r1 = move-exception
        L_0x01eb:
            java.lang.String r5 = "BillingClient"
            java.lang.String r6 = "Exception while checking if billing is supported; try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzl(r5, r6, r1)
            boolean r5 = r1 instanceof android.os.DeadObjectException
            r6 = 42
            if (r5 == 0) goto L_0x01fc
            r5 = 101(0x65, float:1.42E-43)
        L_0x01fa:
            r7 = r5
            goto L_0x020b
        L_0x01fc:
            boolean r5 = r1 instanceof android.os.RemoteException
            if (r5 == 0) goto L_0x0203
            r5 = 100
            goto L_0x01fa
        L_0x0203:
            boolean r5 = r1 instanceof java.lang.SecurityException
            if (r5 == 0) goto L_0x020a
            r5 = 102(0x66, float:1.43E-43)
            goto L_0x01fa
        L_0x020a:
            r7 = r6
        L_0x020b:
            if (r7 != r6) goto L_0x0230
            java.lang.Class r5 = r1.getClass()
            java.lang.String r5 = r5.getSimpleName()
            java.lang.String r1 = r1.getMessage()
            java.lang.String r1 = com.google.android.gms.internal.play_billing.zzab.zzb(r1)
            java.lang.String r6 = ": "
            java.lang.String r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r5, r6, r1)
            int r5 = r1.length()
            r6 = 70
            if (r5 <= r6) goto L_0x0231
            java.lang.String r1 = r1.substring(r4, r6)
            goto L_0x0231
        L_0x0230:
            r1 = r0
        L_0x0231:
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r5 = r14.o0000OO0
            r5.zza = r4
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r4 = r14.o0000OO0
            r4.zzg = r0
            r0 = r1
            r8 = r3
        L_0x023d:
            if (r8 != 0) goto L_0x024e
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r0 = r14.o0000OO0
            com.google.android.gms.internal.play_billing.zzge r1 = oOOO0O0O.o00ooO0O.C3350OooOoo.eyd3OXAZgV(r2)
            r0.OooOoO(r1)
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = oOOO0O0O.o00ooO0O.C3353OooOooo.OyIbF7L6XB
            r14.eyd3OXAZgV(r0)
            goto L_0x025c
        L_0x024e:
            oOOO0O0O.o00ooO0O.BsUTWEAMAI r1 = r14.o0000OO0
            oOOO0O0O.o00ooO0O.OooO0o0 r3 = oOOO0O0O.o00ooO0O.C3353OooOooo.HISPj7KHQ7
            com.google.android.gms.internal.play_billing.zzga r0 = oOOO0O0O.o00ooO0O.C3350OooOoo.Wja3o2vx62(r7, r2, r3, r0)
            r1.OooOoO0(r0)
            r14.eyd3OXAZgV(r3)
        L_0x025c:
            return
        L_0x025d:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00ooO0O.C3349OooOoOO.HISPj7KHQ7():void");
    }

    public final void Wja3o2vx62() {
        synchronized (this.zzb) {
            this.zzd = null;
            this.zzc = true;
        }
    }

    public final void eyd3OXAZgV(C3336OooO0o0 oooO0o0) {
        synchronized (this.zzb) {
            try {
                C3367R7N8DF4OVS r7n8df4ovs = this.zzd;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.onBillingSetupFinished(oooO0o0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzb.zzj("BillingClient", "Billing service connected.");
        zzs zzu = zzr.zzu(iBinder);
        C3327BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        bsUTWEAMAI.zzg = zzu;
        if (bsUTWEAMAI.OooOo(new R7N8DF4OVS(this, 2), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new C0404OooO0Oo((Object) this, 23), bsUTWEAMAI.OooOo00()) == null) {
            C3336OooO0o0 OooOo0O = bsUTWEAMAI.OooOo0O();
            bsUTWEAMAI.OooOoO0(C3350OooOoo.HISPj7KHQ7(25, 6, OooOo0O));
            eyd3OXAZgV(OooOo0O);
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        zzb.zzk("BillingClient", "Billing service disconnected.");
        ((Oooo000) this.o0000OO0.zzf).BsUTWEAMAI(zzhl.zzz());
        this.o0000OO0.zzg = null;
        this.o0000OO0.zza = 0;
        synchronized (this.zzb) {
            try {
                C3367R7N8DF4OVS r7n8df4ovs = this.zzd;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.onBillingServiceDisconnected();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
