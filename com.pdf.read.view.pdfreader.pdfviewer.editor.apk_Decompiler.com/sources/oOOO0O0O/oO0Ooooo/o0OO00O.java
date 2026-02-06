package oOOO0O0O.oO0oooOo;

public final class o0OO00O {
    private int index = 0;
    private String oid;

    public o0OO00O(String str) {
        this.oid = str;
    }

    public final boolean HISPj7KHQ7() {
        return this.index != -1;
    }

    public final String Wja3o2vx62() {
        int i = this.index;
        if (i == -1) {
            return null;
        }
        int indexOf = this.oid.indexOf(46, i);
        if (indexOf == -1) {
            String substring = this.oid.substring(this.index);
            this.index = -1;
            return substring;
        }
        String substring2 = this.oid.substring(this.index, indexOf);
        this.index = indexOf + 1;
        return substring2;
    }
}
