package oOOO0O0O.o0OOOoO;

/* renamed from: oOOO0O0O.o0OOOoO.OooOOOo  reason: case insensitive filesystem */
public final class C4070OooOOOo extends C4080OooOoo {
    private final C4081OooOoo0 prequest;

    public C4070OooOOOo(C4081OooOoo0 oooOoo0) {
        this.prequest = oooOoo0;
    }

    public final C4081OooOoo0 HISPj7KHQ7() {
        return this.prequest;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4080OooOoo)) {
            return false;
        }
        C4081OooOoo0 oooOoo0 = this.prequest;
        C4070OooOOOo oooOOOo = (C4070OooOOOo) ((C4080OooOoo) obj);
        return oooOoo0 == null ? oooOOOo.prequest == null : oooOoo0.equals(oooOOOo.prequest);
    }

    public final int hashCode() {
        C4081OooOoo0 oooOoo0 = this.prequest;
        return (oooOoo0 == null ? 0 : oooOoo0.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.prequest + "}";
    }
}
