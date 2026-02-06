package io.ktor.util.converters;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public class DataConversionException extends Exception {
    public DataConversionException() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataConversionException(@NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "message");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataConversionException(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "Invalid data format" : str);
    }
}
