package oOOO0O0O.oOOOOooO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOooO.OooOoO  reason: case insensitive filesystem */
public final class C9482OooOoO {
    private final int commentCount;
    private final String id;
    private int readCommentCount = 0;

    public C9482OooOoO(String str, int i) {
        this.commentCount = i;
        this.id = str;
    }

    public final String HISPj7KHQ7() {
        return this.id;
    }

    public final int Wja3o2vx62() {
        return this.commentCount - this.readCommentCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9482OooOoO.class != obj.getClass()) {
            return false;
        }
        String str = this.id;
        String str2 = ((C9482OooOoO) obj).id;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public final int hashCode() {
        String str = this.id;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RequestData{commentCount=");
        sb.append(this.commentCount);
        sb.append("readCommentCount=");
        sb.append(this.readCommentCount);
        sb.append(", id='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.id, "'}");
    }
}
