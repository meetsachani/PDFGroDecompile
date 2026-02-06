package oOOO0O0O.o0000oo0;

import oOOO0O0O.oO0OooOO.C8023BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0000oo0.OooO0o0  reason: case insensitive filesystem */
public abstract class C1376OooO0o0 {
    /* access modifiers changed from: private */
    public static final int Ascii = 2;
    /* access modifiers changed from: private */
    public static final int Decimal = 9;
    /* access modifiers changed from: private */
    public static final int Email = 6;
    /* access modifiers changed from: private */
    public static final int Number = 3;
    /* access modifiers changed from: private */
    public static final int NumberPassword = 8;
    /* access modifiers changed from: private */
    public static final int Password = 7;
    /* access modifiers changed from: private */
    public static final int Phone = 4;
    /* access modifiers changed from: private */
    public static final int Text = 1;
    /* access modifiers changed from: private */
    public static final int Uri = 5;

    public static final boolean OooO00o(int i, int i2) {
        return i == i2;
    }

    public static String OooO0O0(int i) {
        return OooO00o(i, Text) ? "Text" : OooO00o(i, Ascii) ? "Ascii" : OooO00o(i, Number) ? "Number" : OooO00o(i, Phone) ? "Phone" : OooO00o(i, Uri) ? "Uri" : OooO00o(i, Email) ? "Email" : OooO00o(i, Password) ? "Password" : OooO00o(i, NumberPassword) ? "NumberPassword" : OooO00o(i, Decimal) ? C8023BsUTWEAMAI.o0000Oo0 : "Invalid";
    }
}
