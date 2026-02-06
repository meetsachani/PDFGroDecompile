package oOOO0O0O.o00o0Oo0;

import androidx.work.impl.model.WorkSpec;
import java.util.Set;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0Oo0.OooOOo  reason: case insensitive filesystem */
public abstract class C2838OooOOo {
    private final UUID id;
    private final Set<String> tags;
    private final WorkSpec workSpec;

    public C2838OooOOo(UUID uuid, WorkSpec workSpec2, Set set) {
        C8255OooO0o0.OooOOO0(uuid, "id");
        C8255OooO0o0.OooOOO0(workSpec2, "workSpec");
        C8255OooO0o0.OooOOO0(set, "tags");
        this.id = uuid;
        this.workSpec = workSpec2;
        this.tags = set;
    }

    public final String HISPj7KHQ7() {
        String uuid = this.id.toString();
        C8255OooO0o0.OooOO0o(uuid, "id.toString()");
        return uuid;
    }

    public final Set Wja3o2vx62() {
        return this.tags;
    }

    public final WorkSpec eyd3OXAZgV() {
        return this.workSpec;
    }
}
