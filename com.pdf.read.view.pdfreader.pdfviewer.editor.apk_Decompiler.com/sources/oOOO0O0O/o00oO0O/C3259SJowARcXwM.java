package oOOO0O0O.o00oo0O;

/* renamed from: oOOO0O0O.o00oo0O.SJowARcXwM  reason: case insensitive filesystem */
public final class C3259SJowARcXwM {
    private static final String CARRIAGE_RETURN = "\r";
    public final float HISPj7KHQ7;
    public final float Wja3o2vx62;
    private final String name;

    public C3259SJowARcXwM(String str, float f, float f2) {
        this.name = str;
        this.Wja3o2vx62 = f2;
        this.HISPj7KHQ7 = f;
    }

    public final boolean HISPj7KHQ7(String str) {
        if (this.name.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.name.endsWith(CARRIAGE_RETURN)) {
            String str2 = this.name;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
