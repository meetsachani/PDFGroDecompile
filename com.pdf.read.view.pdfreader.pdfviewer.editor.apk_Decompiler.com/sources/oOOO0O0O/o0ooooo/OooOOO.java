package oOOO0O0O.o0OOOoO;

public final class OooOOO extends C4081OooOoo0 {
    private final Integer originAssociatedProductId;

    public OooOOO(Integer num) {
        this.originAssociatedProductId = num;
    }

    public final Integer HISPj7KHQ7() {
        return this.originAssociatedProductId;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4081OooOoo0)) {
            return false;
        }
        Integer num = this.originAssociatedProductId;
        OooOOO oooOOO = (OooOOO) ((C4081OooOoo0) obj);
        return num == null ? oooOOO.originAssociatedProductId == null : num.equals(oooOOO.originAssociatedProductId);
    }

    public final int hashCode() {
        Integer num = this.originAssociatedProductId;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.originAssociatedProductId + "}";
    }
}
