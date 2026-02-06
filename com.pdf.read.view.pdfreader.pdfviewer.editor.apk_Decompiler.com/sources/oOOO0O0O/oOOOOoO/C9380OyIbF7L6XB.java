package oOOO0O0O.oOOOOoo;

/* renamed from: oOOO0O0O.oOOOOoo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C9380OyIbF7L6XB implements C9353Oooo00O {
    private String email;
    private String name;
    private String sdkGuid;

    public C9380OyIbF7L6XB(C9382SJowARcXwM sJowARcXwM) {
        this.email = sJowARcXwM.email;
        this.name = sJowARcXwM.name;
    }

    public final String HISPj7KHQ7() {
        return this.email;
    }

    public final String Wja3o2vx62() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9380OyIbF7L6XB.class != obj.getClass()) {
            return false;
        }
        C9380OyIbF7L6XB oyIbF7L6XB = (C9380OyIbF7L6XB) obj;
        String str = this.email;
        if (str == null ? oyIbF7L6XB.email != null : !str.equals(oyIbF7L6XB.email)) {
            return false;
        }
        String str2 = this.name;
        String str3 = oyIbF7L6XB.name;
        return str2 == null ? str3 == null : str2.equals(str3);
    }

    public final void eyd3OXAZgV(String str) {
        this.sdkGuid = str;
    }

    public final int hashCode() {
        String str = this.email;
        int i = 0;
        int hashCode = str != null ? str.hashCode() : 0;
        String str2 = this.name;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return (hashCode * 31) + i;
    }
}
