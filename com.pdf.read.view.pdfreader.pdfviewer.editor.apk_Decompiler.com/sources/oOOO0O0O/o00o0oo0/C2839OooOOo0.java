package oOOO0O0O.o00o0Oo0;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.model.WorkSpec;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0Oo0.OooOOo0  reason: case insensitive filesystem */
public abstract class C2839OooOOo0 {
    private boolean backoffCriteriaSet;
    private UUID id;
    private final Set<String> tags;
    private WorkSpec workSpec;
    private final Class<? extends C2827OooO0o> workerClass;

    public C2839OooOOo0(Class cls) {
        this.workerClass = cls;
        UUID randomUUID = UUID.randomUUID();
        C8255OooO0o0.OooOO0o(randomUUID, "randomUUID()");
        this.id = randomUUID;
        String uuid = this.id.toString();
        C8255OooO0o0.OooOO0o(uuid, "id.toString()");
        this.workSpec = new WorkSpec(uuid, (WorkInfo$State) null, cls.getName(), (String) null, (C2847cWbN6pumKk) null, (C2847cWbN6pumKk) null, 0, 0, 0, (C2819BsUTWEAMAI) null, 0, (BackoffPolicy) null, 0, 0, 0, 0, false, (OutOfQuotaPolicy) null, 0, 1048570, 0);
        this.tags = C8194OooOooO.OooooOO(cls.getName());
    }

    public final C2822OooO BsUTWEAMAI(C2819BsUTWEAMAI bsUTWEAMAI) {
        this.workSpec.OooO00o = bsUTWEAMAI;
        return (C2822OooO) this;
    }

    public final C2822OooO DxDJysLV5r(BackoffPolicy backoffPolicy, TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(backoffPolicy, "backoffPolicy");
        C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
        this.backoffCriteriaSet = true;
        WorkSpec workSpec2 = this.workSpec;
        workSpec2.OooO0OO = backoffPolicy;
        workSpec2.R7N8DF4OVS(timeUnit.toMillis(10000));
        return (C2822OooO) this;
    }

    public final C2822OooO HISPj7KHQ7(String str) {
        this.tags.add(str);
        return (C2822OooO) this;
    }

    public final C2822OooO R7N8DF4OVS(C2847cWbN6pumKk cwbn6pumkk) {
        this.workSpec.BsUTWEAMAI = cwbn6pumkk;
        return (C2822OooO) this;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o00o0Oo0.OooOO0, oOOO0O0O.o00o0Oo0.OooOOo] */
    public final C2831OooOO0 Wja3o2vx62() {
        C2822OooO oooO = (C2822OooO) this;
        if (!oooO.backoffCriteriaSet || !oooO.workSpec.OooO00o.SJowARcXwM()) {
            ? oooOOo = new C2838OooOOo(oooO.id, oooO.workSpec, oooO.tags);
            C2819BsUTWEAMAI bsUTWEAMAI = this.workSpec.OooO00o;
            boolean z = bsUTWEAMAI.BsUTWEAMAI() || bsUTWEAMAI.R7N8DF4OVS() || bsUTWEAMAI.cWbN6pumKk() || bsUTWEAMAI.SJowARcXwM();
            WorkSpec workSpec2 = this.workSpec;
            if (workSpec2.OooO0oo) {
                if (!(!z)) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
                } else if (workSpec2.cWbN6pumKk > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
                }
            }
            UUID randomUUID = UUID.randomUUID();
            C8255OooO0o0.OooOO0o(randomUUID, "randomUUID()");
            this.id = randomUUID;
            String uuid = randomUUID.toString();
            C8255OooO0o0.OooOO0o(uuid, "id.toString()");
            this.workSpec = new WorkSpec(uuid, this.workSpec);
            return oooOOo;
        }
        throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job".toString());
    }

    public final WorkSpec eyd3OXAZgV() {
        return this.workSpec;
    }
}
