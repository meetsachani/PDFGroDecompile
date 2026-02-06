package com.fasterxml.jackson.core.io;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.o0OO0O0.HISPj7KHQ7;
import oOOO0O0O.o0OoOoO.C4740cWbN6pumKk;

public abstract class CharacterEscapes implements Serializable {
    public static final int ESCAPE_CUSTOM = -2;
    public static final int ESCAPE_NONE = 0;
    public static final int ESCAPE_STANDARD = -1;

    public static int[] standardAsciiEscapesForJSON() {
        int[] BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI();
        return Arrays.copyOf(BsUTWEAMAI, BsUTWEAMAI.length);
    }

    public abstract int[] getEscapeCodesForAscii();

    public abstract C4740cWbN6pumKk getEscapeSequence(int i);
}
