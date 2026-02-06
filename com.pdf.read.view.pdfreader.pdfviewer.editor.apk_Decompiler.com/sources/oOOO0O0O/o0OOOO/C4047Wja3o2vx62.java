package oOOO0O0O.o0OOOo;

/* renamed from: oOOO0O0O.o0OOOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4047Wja3o2vx62 extends C4045R7N8DF4OVS {
    private final Integer productId;

    public C4047Wja3o2vx62(Integer num) {
        this.productId = num;
    }

    public final Integer HISPj7KHQ7() {
        return this.productId;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4045R7N8DF4OVS)) {
            return false;
        }
        Integer num = this.productId;
        C4047Wja3o2vx62 wja3o2vx62 = (C4047Wja3o2vx62) ((C4045R7N8DF4OVS) obj);
        return num == null ? wja3o2vx62.productId == null : num.equals(wja3o2vx62.productId);
    }

    public final int hashCode() {
        Integer num = this.productId;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.productId + "}";
    }
}
