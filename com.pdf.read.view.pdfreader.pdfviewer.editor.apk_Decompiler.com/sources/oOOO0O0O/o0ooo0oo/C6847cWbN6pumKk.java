package oOOO0O0O.o0ooo0oo;

/* renamed from: oOOO0O0O.o0ooo0oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6847cWbN6pumKk {
    private String localName;
    private String prefix;

    public C6847cWbN6pumKk(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf >= 0) {
            this.prefix = str.substring(0, indexOf);
            this.localName = str.substring(indexOf + 1);
            return;
        }
        this.prefix = "";
        this.localName = str;
    }

    public final String HISPj7KHQ7() {
        return this.prefix;
    }

    public final boolean Wja3o2vx62() {
        String str = this.prefix;
        return str != null && str.length() > 0;
    }
}
