package oOOO0O0O.o0Ooo0O;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import oOOO0O0O.o0oOOOoo.C5611OooO0o;
import oOOO0O0O.o0oOOOoo.C5612OooO0o0;
import oOOO0O0O.o0oOOOoo.C5615OooOO0;

/* renamed from: oOOO0O0O.o0Ooo0O.OooO0o0  reason: case insensitive filesystem */
public final class C5334OooO0o0 extends C5611OooO0o {
    public final /* synthetic */ TaskCompletionSource o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5334OooO0o0(Object obj, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, Object obj2, int i) {
        super(taskCompletionSource);
        this.o0000OO0 = i;
        this.o0000OOo = obj;
        this.o0000OO = taskCompletionSource2;
        this.o0000OOO = obj2;
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.o0oOOOoo.OyIbF7L6XB, android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r2v6, types: [oOOO0O0O.o0oOOOoo.OyIbF7L6XB, android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r5v1, types: [oOOO0O0O.o0Ooo0O.OooO0o, oOOO0O0O.o0Ooo0O.OooO0oO] */
    public final void HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                TaskCompletionSource taskCompletionSource = this.o0000OO;
                String str = (String) this.o0000OOO;
                C5328OooO oooO = (C5328OooO) this.o0000OOo;
                try {
                    oooO.HISPj7KHQ7.BsUTWEAMAI().Wja3o2vx62(oooO.zzd, C5328OooO.HISPj7KHQ7(oooO, str), new C5336OooO0oo(oooO, taskCompletionSource, str));
                    return;
                } catch (RemoteException e) {
                    C5328OooO.zzb.eyd3OXAZgV(e, "requestUpdateInfo(%s)", str);
                    taskCompletionSource.trySetException(new RuntimeException(e));
                    return;
                }
            case 1:
                TaskCompletionSource taskCompletionSource2 = this.o0000OO;
                C5328OooO oooO2 = (C5328OooO) this.o0000OOo;
                try {
                    oooO2.HISPj7KHQ7.BsUTWEAMAI().DxDJysLV5r(oooO2.zzd, C5328OooO.cWbN6pumKk(), new C5333OooO0o(oooO2, new C5612OooO0o0("OnCompleteUpdateCallback"), taskCompletionSource2));
                    return;
                } catch (RemoteException e2) {
                    C5328OooO.zzb.eyd3OXAZgV(e2, "completeUpdate(%s)", (String) this.o0000OOO);
                    taskCompletionSource2.trySetException(new RuntimeException(e2));
                    return;
                }
            default:
                synchronized (((C5615OooOO0) this.o0000OOo).zzg) {
                    try {
                        C5615OooOO0.OooO0o0((C5615OooOO0) this.o0000OOo, this.o0000OO);
                        if (((C5615OooOO0) this.o0000OOo).zzl.getAndIncrement() > 0) {
                            ((C5615OooOO0) this.o0000OOo).zzc.DxDJysLV5r("Already connected to the service.", new Object[0]);
                        }
                        C5615OooOO0.OooO0o((C5615OooOO0) this.o0000OOo, (C5611OooO0o) this.o0000OOO);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5334OooO0o0(C5328OooO oooO, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.o0000OO0 = 0;
        this.o0000OOo = oooO;
        this.o0000OOO = str;
        this.o0000OO = taskCompletionSource2;
    }
}
