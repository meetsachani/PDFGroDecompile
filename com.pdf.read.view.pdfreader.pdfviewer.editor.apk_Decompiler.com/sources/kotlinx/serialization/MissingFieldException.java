package kotlinx.serialization;

import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MissingFieldException extends SerializationException {
    @NotNull
    private final List<String> missingFields;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MissingFieldException(@NotNull List<String> list, @Nullable String str, @Nullable Throwable th) {
        super(str, th);
        C8255OooO0o0.OooOOO0(list, "missingFields");
        this.missingFields = list;
    }

    @NotNull
    public final List<String> getMissingFields() {
        return this.missingFields;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MissingFieldException(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r5, @org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "missingFields"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "serialName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            int r0 = r5.size()
            r1 = 1
            if (r0 != r1) goto L_0x0028
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Field '"
            r0.<init>(r1)
            r1 = 0
            java.lang.Object r1 = r5.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "' is required for type with serial name '"
            java.lang.String r3 = "', but it was missing"
            java.lang.String r6 = oOOO0O0O.o000ooo0.OooOOO0.OooO0Oo(r0, r1, r2, r6, r3)
            goto L_0x0043
        L_0x0028:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Fields "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = " are required for type with serial name '"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = "', but they were missing"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
        L_0x0043:
            r0 = 0
            r4.<init>(r5, r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.MissingFieldException.<init>(java.util.List, java.lang.String):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MissingFieldException(@NotNull String str, @NotNull String str2) {
        this(C8368OooOo0o.Oooo0o0(str), C2371HISPj7KHQ7.OooO00o("Field '", str, "' is required for type with serial name '", str2, "', but it was missing"), (Throwable) null);
        C8255OooO0o0.OooOOO0(str, "missingField");
        C8255OooO0o0.OooOOO0(str2, "serialName");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MissingFieldException(@NotNull String str) {
        this(C8368OooOo0o.Oooo0o0(str), OooOOO0.OooO00o("Field '", str, "' is required, but it was missing"), (Throwable) null);
        C8255OooO0o0.OooOOO0(str, "missingField");
    }
}
