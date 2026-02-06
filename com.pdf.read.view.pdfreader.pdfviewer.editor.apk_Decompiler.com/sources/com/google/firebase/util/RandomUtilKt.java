package com.google.firebase.util;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.random.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

public final class RandomUtilKt {
    @NotNull
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }

    @NotNull
    public static final String nextAlphanumericString(@NotNull HISPj7KHQ7 hISPj7KHQ7, int i) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        if (i >= 0) {
            C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, i);
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000oo, 10));
            C8304cWbN6pumKk R7N8DF4OVS = o0000oo.iterator();
            while (R7N8DF4OVS.hasNext()) {
                R7N8DF4OVS.HISPj7KHQ7();
                if (ALPHANUMERIC_ALPHABET.length() != 0) {
                    arrayList.add(Character.valueOf(ALPHANUMERIC_ALPHABET.charAt(hISPj7KHQ7.nextInt(ALPHANUMERIC_ALPHABET.length()))));
                } else {
                    throw new NoSuchElementException("Char sequence is empty.");
                }
            }
            return OooOO0.o0000O0O(arrayList, "", (String) null, (String) null, (Function1) null, 62);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "invalid length: ").toString());
    }
}
