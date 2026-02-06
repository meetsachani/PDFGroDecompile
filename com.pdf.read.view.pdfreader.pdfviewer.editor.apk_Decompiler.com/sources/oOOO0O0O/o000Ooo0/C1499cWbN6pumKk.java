package oOOO0O0O.o000Ooo0;

/* renamed from: oOOO0O0O.o000Ooo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1499cWbN6pumKk implements SJowARcXwM {
    public static final C1499cWbN6pumKk HISPj7KHQ7 = new Object();

    public final int HISPj7KHQ7(CharSequence charSequence, int i) {
        int i2 = 2;
        for (int i3 = 0; i3 < i && i2 == 2; i3++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i3));
            OooO00o oooO00o = OooO0O0.HISPj7KHQ7;
            if (directionality != 0) {
                if (!(directionality == 1 || directionality == 2)) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            i2 = 2;
                            break;
                    }
                }
                i2 = 0;
            }
            i2 = 1;
        }
        return i2;
    }
}
