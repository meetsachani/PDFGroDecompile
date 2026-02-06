package oOOO0O0O.o0oOOOoo;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.internal.zzy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.OooO;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0Ooo0O.C5332OooO0Oo;

/* renamed from: oOOO0O0O.o0oOOOoo.OooOO0  reason: case insensitive filesystem */
public final class C5615OooOO0 {
    private static final Map zza = new HashMap();
    /* access modifiers changed from: private */
    public final Context zzb;
    /* access modifiers changed from: private */
    public final C5612OooO0o0 zzc;
    private final String zzd;
    /* access modifiers changed from: private */
    public final List zze = new ArrayList();
    private final Set zzf = new HashSet();
    /* access modifiers changed from: private */
    public final Object zzg = new Object();
    /* access modifiers changed from: private */
    public boolean zzh;
    private final Intent zzi;
    private final WeakReference zzj;
    private final IBinder.DeathRecipient zzk = new C5613OooO0oO(this);
    /* access modifiers changed from: private */
    public final AtomicInteger zzl = new AtomicInteger(0);
    /* access modifiers changed from: private */
    @Nullable
    public ServiceConnection zzm;
    /* access modifiers changed from: private */
    @Nullable
    public IInterface zzn;
    private final C5332OooO0Oo zzo;

    public C5615OooOO0(Context context, C5612OooO0o0 oooO0o0, Intent intent) {
        C5332OooO0Oo oooO0Oo = C5332OooO0Oo.HISPj7KHQ7;
        this.zzb = context;
        this.zzc = oooO0o0;
        this.zzd = "AppUpdateService";
        this.zzi = intent;
        this.zzo = oooO0Oo;
        this.zzj = new WeakReference((Object) null);
    }

    public static void OooO00o(C5615OooOO0 oooOO0) {
        oooOO0.zzc.DxDJysLV5r("reportBinderDeath", new Object[0]);
        C2371HISPj7KHQ7.OooOo00(oooOO0.zzj.get());
        oooOO0.zzc.DxDJysLV5r("%s : Binder has died.", oooOO0.zzd);
        for (C5611OooO0o eyd3OXAZgV : oooOO0.zze) {
            eyd3OXAZgV.eyd3OXAZgV(new RemoteException(String.valueOf(oooOO0.zzd).concat(" : Binder has died.")));
        }
        oooOO0.zze.clear();
        synchronized (oooOO0.zzg) {
            oooOO0.OooOO0O();
        }
    }

    public static /* bridge */ /* synthetic */ void OooO0o(C5615OooOO0 oooOO0, C5611OooO0o oooO0o) {
        if (oooOO0.zzn == null && !oooOO0.zzh) {
            oooOO0.zzc.DxDJysLV5r("Initiate binding to the service.", new Object[0]);
            oooOO0.zze.add(oooO0o);
            OooO oooO = new OooO(oooOO0, 1);
            oooOO0.zzm = oooO;
            oooOO0.zzh = true;
            if (!oooOO0.zzb.bindService(oooOO0.zzi, oooO, 1)) {
                oooOO0.zzc.DxDJysLV5r("Failed to bind to the service.", new Object[0]);
                oooOO0.zzh = false;
                for (C5611OooO0o eyd3OXAZgV : oooOO0.zze) {
                    eyd3OXAZgV.eyd3OXAZgV(new zzy());
                }
                oooOO0.zze.clear();
            }
        } else if (oooOO0.zzh) {
            oooOO0.zzc.DxDJysLV5r("Waiting to bind to the service.", new Object[0]);
            oooOO0.zze.add(oooO0o);
        } else {
            oooO0o.run();
        }
    }

    public static /* bridge */ /* synthetic */ void OooO0o0(C5615OooOO0 oooOO0, TaskCompletionSource taskCompletionSource) {
        oooOO0.zzf.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new C4022HISPj7KHQ7(4, oooOO0, taskCompletionSource));
    }

    public static /* bridge */ /* synthetic */ void OooO0oO(C5615OooOO0 oooOO0) {
        oooOO0.zzc.DxDJysLV5r("linkToDeath", new Object[0]);
        try {
            oooOO0.zzn.asBinder().linkToDeath(oooOO0.zzk, 0);
        } catch (RemoteException e) {
            oooOO0.zzc.eyd3OXAZgV(e, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void OooO0oo(C5615OooOO0 oooOO0) {
        oooOO0.zzc.DxDJysLV5r("unlinkToDeath", new Object[0]);
        oooOO0.zzn.asBinder().unlinkToDeath(oooOO0.zzk, 0);
    }

    public final IInterface BsUTWEAMAI() {
        return this.zzn;
    }

    public final /* synthetic */ void OooO(TaskCompletionSource taskCompletionSource) {
        synchronized (this.zzg) {
            this.zzf.remove(taskCompletionSource);
        }
    }

    public final void OooOO0(TaskCompletionSource taskCompletionSource) {
        synchronized (this.zzg) {
            this.zzf.remove(taskCompletionSource);
        }
        eyd3OXAZgV().post(new C5614OooO0oo(this, 0));
    }

    public final void OooOO0O() {
        for (TaskCompletionSource trySetException : this.zzf) {
            trySetException.trySetException(new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died.")));
        }
        this.zzf.clear();
    }

    public final Handler eyd3OXAZgV() {
        Handler handler;
        Map map = zza;
        synchronized (map) {
            try {
                if (!map.containsKey(this.zzd)) {
                    HandlerThread handlerThread = new HandlerThread(this.zzd, 10);
                    handlerThread.start();
                    map.put(this.zzd, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.zzd);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }
}
