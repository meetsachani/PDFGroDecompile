package oOOO0O0O.o0Ooo0O;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.install.InstallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import oOOO0O0O.o0oOOOoo.C5608OooO0O0;
import oOOO0O0O.o0oOOOoo.C5612OooO0o0;
import oOOO0O0O.o0oOOOoo.C5615OooOO0;
import oOOO0O0O.o0oOOOoo.C5619Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooo0O.OooO  reason: case insensitive filesystem */
public final class C5328OooO {
    /* access modifiers changed from: private */
    public static final C5612OooO0o0 zzb = new C5612OooO0o0("AppUpdateService");
    private static final Intent zzc = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");
    public final C5615OooOO0 HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final String zzd;
    private final Context zze;
    private final C5338OooOO0O zzf;

    public C5328OooO(Context context, C5338OooOO0O oooOO0O) {
        this.zzd = context.getPackageName();
        this.zze = context;
        this.zzf = oooOO0O;
        if (C5619Wja3o2vx62.HISPj7KHQ7(context)) {
            Context applicationContext = context.getApplicationContext();
            this.HISPj7KHQ7 = new C5615OooOO0(applicationContext != null ? applicationContext : context, zzb, zzc);
        }
    }

    public static C5327HISPj7KHQ7 DxDJysLV5r(C5328OooO oooO, Bundle bundle, String str) {
        Bundle bundle2 = bundle;
        int i = bundle2.getInt("version.code", -1);
        int i2 = bundle2.getInt("update.availability");
        int i3 = bundle2.getInt("install.status", 0);
        Integer valueOf = bundle2.getInt("client.version.staleness", -1) == -1 ? null : Integer.valueOf(bundle2.getInt("client.version.staleness"));
        int i4 = bundle2.getInt("in.app.update.priority", 0);
        long j = bundle2.getLong("bytes.downloaded");
        long j2 = bundle2.getLong("total.bytes.to.download");
        long j3 = bundle2.getLong("additional.size.required");
        long HISPj7KHQ72 = oooO.zzf.HISPj7KHQ7();
        PendingIntent pendingIntent = (PendingIntent) bundle2.getParcelable("blocking.intent");
        PendingIntent pendingIntent2 = (PendingIntent) bundle2.getParcelable("nonblocking.intent");
        PendingIntent pendingIntent3 = (PendingIntent) bundle2.getParcelable("blocking.destructive.intent");
        PendingIntent pendingIntent4 = (PendingIntent) bundle2.getParcelable("nonblocking.destructive.intent");
        long j4 = j3;
        HashMap hashMap = new HashMap();
        ArrayList<Integer> integerArrayList = bundle2.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent");
        long j5 = j2;
        HashSet hashSet = new HashSet();
        if (integerArrayList != null) {
            hashSet.addAll(integerArrayList);
        }
        hashMap.put("blocking.destructive.intent", hashSet);
        ArrayList<Integer> integerArrayList2 = bundle2.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent");
        HashSet hashSet2 = new HashSet();
        if (integerArrayList2 != null) {
            hashSet2.addAll(integerArrayList2);
        }
        hashMap.put("nonblocking.destructive.intent", hashSet2);
        ArrayList<Integer> integerArrayList3 = bundle2.getIntegerArrayList("update.precondition.failures:blocking.intent");
        HashSet hashSet3 = new HashSet();
        if (integerArrayList3 != null) {
            hashSet3.addAll(integerArrayList3);
        }
        hashMap.put("blocking.intent", hashSet3);
        ArrayList<Integer> integerArrayList4 = bundle2.getIntegerArrayList("update.precondition.failures:nonblocking.intent");
        HashSet hashSet4 = new HashSet();
        if (integerArrayList4 != null) {
            hashSet4.addAll(integerArrayList4);
        }
        hashMap.put("nonblocking.intent", hashSet4);
        return new C5327HISPj7KHQ7(str, i, i2, i3, valueOf, i4, j, j5, j4, HISPj7KHQ72, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, hashMap);
    }

    public static /* bridge */ /* synthetic */ Bundle HISPj7KHQ7(C5328OooO oooO, String str) {
        Integer num;
        Bundle bundle = new Bundle();
        bundle.putAll(cWbN6pumKk());
        bundle.putString("package.name", str);
        try {
            num = Integer.valueOf(oooO.zze.getPackageManager().getPackageInfo(oooO.zze.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            zzb.Wja3o2vx62("The current version of the app could not be retrieved", new Object[0]);
            num = null;
        }
        if (num != null) {
            bundle.putInt("app.version.code", num.intValue());
        }
        return bundle;
    }

    public static Bundle cWbN6pumKk() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Map HISPj7KHQ72 = C5608OooO0O0.HISPj7KHQ7();
        bundle2.putInt("playcore_version_code", ((Integer) HISPj7KHQ72.get("java")).intValue());
        if (HISPj7KHQ72.containsKey("native")) {
            bundle2.putInt("playcore_native_version", ((Integer) HISPj7KHQ72.get("native")).intValue());
        }
        if (HISPj7KHQ72.containsKey("unity")) {
            bundle2.putInt("playcore_unity_version", ((Integer) HISPj7KHQ72.get("unity")).intValue());
        }
        bundle.putAll(bundle2);
        bundle.putInt("playcore.version.code", 11004);
        return bundle;
    }

    public final Task Wja3o2vx62(String str) {
        C5615OooOO0 oooOO0 = this.HISPj7KHQ7;
        if (oooOO0 == null) {
            zzb.Wja3o2vx62("onError(%d)", -9);
            return Tasks.forException(new InstallException(-9));
        }
        zzb.DxDJysLV5r("completeUpdate(%s)", str);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C5334OooO0o0 oooO0o0 = new C5334OooO0o0(this, taskCompletionSource, taskCompletionSource, str, 1);
        oooOO0.eyd3OXAZgV().post(new C5334OooO0o0(oooOO0, oooO0o0.Wja3o2vx62(), taskCompletionSource, oooO0o0, 2));
        return taskCompletionSource.getTask();
    }

    public final Task eyd3OXAZgV(String str) {
        C5615OooOO0 oooOO0 = this.HISPj7KHQ7;
        if (oooOO0 == null) {
            zzb.Wja3o2vx62("onError(%d)", -9);
            return Tasks.forException(new InstallException(-9));
        }
        zzb.DxDJysLV5r("requestUpdateInfo(%s)", str);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C5334OooO0o0 oooO0o0 = new C5334OooO0o0(this, taskCompletionSource, str, taskCompletionSource);
        oooOO0.eyd3OXAZgV().post(new C5334OooO0o0(oooOO0, oooO0o0.Wja3o2vx62(), taskCompletionSource, oooO0o0, 2));
        return taskCompletionSource.getTask();
    }
}
