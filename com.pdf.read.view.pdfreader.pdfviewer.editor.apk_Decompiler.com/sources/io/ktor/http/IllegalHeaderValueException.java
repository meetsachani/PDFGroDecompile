package io.ktor.http;

import org.jetbrains.annotations.NotNull;

public final class IllegalHeaderValueException extends IllegalArgumentException {
    @NotNull
    private final String headerValue;
    private final int position;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public IllegalHeaderValueException(@org.jetbrains.annotations.NotNull java.lang.String r4, int r5) {
        /*
            r3 = this;
            java.lang.String r0 = "headerValue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Header value '"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = "' contains illegal character '"
            r0.append(r1)
            char r1 = r4.charAt(r5)
            r0.append(r1)
            java.lang.String r1 = "' (code "
            r0.append(r1)
            char r1 = r4.charAt(r5)
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 41
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0Oo(r0, r1, r2)
            r3.<init>(r0)
            r3.headerValue = r4
            r3.position = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.IllegalHeaderValueException.<init>(java.lang.String, int):void");
    }

    @NotNull
    public final String getHeaderValue() {
        return this.headerValue;
    }

    public final int getPosition() {
        return this.position;
    }
}
