package com.itextpdf.text.pdf;

import oOOO0O0O.o0ooO0OO.C6760eyd3OXAZgV;

public enum Barcode128$Barcode128CodeSet {
    A,
    B,
    C,
    AUTO;

    public char getStartSymbol() {
        int i = C6760eyd3OXAZgV.HISPj7KHQ7[ordinal()];
        if (i != 1) {
            return i != 3 ? 'h' : 'i';
        }
        return 'g';
    }
}
