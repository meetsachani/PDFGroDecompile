package com.bytedance.sdk.component.Is;

public abstract class EM<P, R> extends vDE<P, R> {
    private rJU Eq;
    private boolean Is = true;
    private Is vDE;

    public interface Is {
        void Is(Object obj);

        void Is(Throwable th);
    }

    public interface vDE {
        EM Is();
    }

    private boolean rJU() {
        if (this.Is) {
            return true;
        }
        VH.Is(new IllegalStateException("Jsb async call already finished: " + Is() + ", hashcode: " + hashCode()));
        return false;
    }

    public void EM() {
        this.Is = false;
        this.Eq = null;
    }

    public final void Eq() {
        Is((Throwable) null);
    }

    public /* bridge */ /* synthetic */ String Is() {
        return super.Is();
    }

    public abstract void Is(P p, rJU rju) throws Exception;

    public void eV() {
        EM();
    }

    public final void Is(R r) {
        if (rJU()) {
            this.vDE.Is((Object) r);
            EM();
        }
    }

    public final void Is(Throwable th) {
        if (rJU()) {
            this.vDE.Is(th);
            EM();
        }
    }

    public void Is(P p, rJU rju, Is is) throws Exception {
        this.Eq = rju;
        this.vDE = is;
        Is(p, rju);
    }
}
