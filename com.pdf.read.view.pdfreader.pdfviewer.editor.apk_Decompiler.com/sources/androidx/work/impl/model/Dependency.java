package androidx.work.impl.model;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Dependency {
    private final String prerequisiteId;
    private final String workSpecId;

    public Dependency(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "prerequisiteId");
        this.workSpecId = str;
        this.prerequisiteId = str2;
    }

    public final String HISPj7KHQ7() {
        return this.prerequisiteId;
    }

    public final String Wja3o2vx62() {
        return this.workSpecId;
    }
}
