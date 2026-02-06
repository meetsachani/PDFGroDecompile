package oOOO0O0O.oOOOOo0o;

import okhttp3.Call;

public abstract class OooO extends C9293OoooO0 {
    private final Call.Factory callFactory;
    private final C9288Oooo0o requestFactory;
    private final C9265OooO0o0 responseConverter;

    public OooO(C9288Oooo0o oooo0o, Call.Factory factory, C9265OooO0o0 oooO0o0) {
        this.requestFactory = oooo0o;
        this.callFactory = factory;
        this.responseConverter = oooO0o0;
    }

    public final Object HISPj7KHQ7(Object[] objArr) {
        return eyd3OXAZgV(new OooOOO(this.requestFactory, objArr, this.callFactory, this.responseConverter), objArr);
    }

    public abstract Object eyd3OXAZgV(OooOOO oooOOO, Object[] objArr);
}
