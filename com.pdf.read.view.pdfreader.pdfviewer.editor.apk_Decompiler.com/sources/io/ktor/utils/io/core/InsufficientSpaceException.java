package io.ktor.utils.io.core;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class InsufficientSpaceException extends Exception {
    public InsufficientSpaceException() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InsufficientSpaceException(@NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "message");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InsufficientSpaceException(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "Not enough free space" : str);
    }

    public InsufficientSpaceException(int i, int i2) {
        this(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Not enough free space to write ", " bytes, available ", " bytes."));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public InsufficientSpaceException(@NotNull String str, int i, int i2) {
        this("Not enough free space to write " + str + " of " + i + " bytes, available " + i2 + " bytes.");
        C8255OooO0o0.OooOOO0(str, "name");
    }

    public InsufficientSpaceException(long j, long j2) {
        this(C2371HISPj7KHQ7.OooO0o(C0810OooO0o.OooOO0o("Not enough free space to write ", " bytes, available ", j), j2, " bytes."));
    }
}
