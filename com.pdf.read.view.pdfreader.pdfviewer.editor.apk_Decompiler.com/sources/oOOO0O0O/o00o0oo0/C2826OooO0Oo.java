package oOOO0O0O.o00o0Oo0;

/* renamed from: oOOO0O0O.o00o0Oo0.OooO0Oo  reason: case insensitive filesystem */
public final class C2826OooO0Oo extends C2828OooO0o0 {
    private final C2847cWbN6pumKk mOutputData;

    public C2826OooO0Oo(C2847cWbN6pumKk cwbn6pumkk) {
        this.mOutputData = cwbn6pumkk;
    }

    public final C2847cWbN6pumKk Wja3o2vx62() {
        return this.mOutputData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2826OooO0Oo.class != obj.getClass()) {
            return false;
        }
        return this.mOutputData.equals(((C2826OooO0Oo) obj).mOutputData);
    }

    public final int hashCode() {
        return this.mOutputData.hashCode() + (C2826OooO0Oo.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.mOutputData + '}';
    }
}
