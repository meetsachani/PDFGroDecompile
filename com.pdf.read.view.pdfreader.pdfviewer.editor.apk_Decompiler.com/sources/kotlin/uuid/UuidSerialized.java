package kotlin.uuid;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0O.C8339HISPj7KHQ7;
import oOOO0O0O.oO0oOo0O.C8340Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

final class UuidSerialized implements Externalizable {
    @NotNull
    public static final C8340Wja3o2vx62 Companion = new Object();
    private static final long serialVersionUID = 0;
    private long leastSignificantBits;
    private long mostSignificantBits;

    public UuidSerialized(long j, long j2) {
        this.mostSignificantBits = j;
        this.leastSignificantBits = j2;
    }

    private final Object readResolve() {
        C8339HISPj7KHQ7 hISPj7KHQ7 = Uuid.Companion;
        long j = this.mostSignificantBits;
        long j2 = this.leastSignificantBits;
        hISPj7KHQ7.getClass();
        return (j == 0 && j2 == 0) ? Uuid.NIL : new Uuid(j, j2);
    }

    public final long getLeastSignificantBits() {
        return this.leastSignificantBits;
    }

    public final long getMostSignificantBits() {
        return this.mostSignificantBits;
    }

    public void readExternal(@NotNull ObjectInput objectInput) {
        C8255OooO0o0.OooOOO0(objectInput, "input");
        this.mostSignificantBits = objectInput.readLong();
        this.leastSignificantBits = objectInput.readLong();
    }

    public final void setLeastSignificantBits(long j) {
        this.leastSignificantBits = j;
    }

    public final void setMostSignificantBits(long j) {
        this.mostSignificantBits = j;
    }

    public void writeExternal(@NotNull ObjectOutput objectOutput) {
        C8255OooO0o0.OooOOO0(objectOutput, "output");
        objectOutput.writeLong(this.mostSignificantBits);
        objectOutput.writeLong(this.leastSignificantBits);
    }

    public UuidSerialized() {
        this(0, 0);
    }
}
