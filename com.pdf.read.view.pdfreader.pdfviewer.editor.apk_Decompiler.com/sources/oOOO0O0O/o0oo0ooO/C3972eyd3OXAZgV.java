package oOOO0O0O.o0OO0Ooo;

import com.five_corp.ad.i;
import com.five_corp.ad.internal.context.e;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.context.r;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.Date;
import java.util.Map;
import oOOO0O0O.o00ooOo.C3416Wja3o2vx62;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o0.C3978Wja3o2vx62;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0o00OOO.C4776OooO00o;
import oOOO0O0O.o0o00OOO.C4777OooO0O0;
import oOOO0O0O.o0o00OOO.C4781OooO0o0;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;

/* renamed from: oOOO0O0O.o0OO0Ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C3972eyd3OXAZgV implements r, e, C7867SJowARcXwM, Continuation {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C3972eyd3OXAZgV(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000Oo0 = obj2;
        this.o0000Oo = obj3;
        this.o0000OOO = obj4;
        this.o0000OOo = obj5;
    }

    public void a(cWbN6pumKk cwbn6pumkk) {
        switch (this.o0000OO0) {
            case 0:
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.o0000OO;
                bsUTWEAMAI.getClass();
                cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
                bsUTWEAMAI.SJowARcXwM.post(new C3416Wja3o2vx62(bsUTWEAMAI, (i) this.o0000OOo, cwbn6pumkk2, ((C3978Wja3o2vx62) this.o0000Oo0).eyd3OXAZgV, (eyd3OXAZgV) this.o0000Oo, (g) this.o0000OOO, 4));
                return;
            default:
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) this.o0000OO;
                bsUTWEAMAI2.getClass();
                cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk;
                bsUTWEAMAI2.SJowARcXwM.post(new C3416Wja3o2vx62(bsUTWEAMAI2, (i) this.o0000OOo, cwbn6pumkk3, (C3975HISPj7KHQ7) this.o0000Oo0, ((OooO0OO) this.o0000Oo).HISPj7KHQ7, (g) this.o0000OOO, 4));
                return;
        }
    }

    public Object apply(Object obj) {
        C4777OooO0O0 oooO0O0 = (C4777OooO0O0) ((C7867SJowARcXwM) this.o0000Oo);
        C4781OooO0o0 oooO0o0 = (C4781OooO0o0) ((C7867SJowARcXwM) this.o0000OOO);
        C4776OooO00o oooO00o = (C4776OooO00o) ((C7867SJowARcXwM) this.o0000OOo);
        return ((InAppMessageStreamManager) this.o0000OO).lambda$createFirebaseInAppMessageStream$14((String) this.o0000Oo0, oooO0O0, oooO0o0, oooO00o, (C5567OooO0o) obj);
    }

    public Object then(Task task) {
        return ((ConfigFetchHandler) this.o0000OO).lambda$fetchIfCacheExpiredAndNotThrottled$2((Task) this.o0000Oo0, (Task) this.o0000Oo, (Date) this.o0000OOO, (Map) this.o0000OOo, task);
    }
}
