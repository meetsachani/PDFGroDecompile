package oOOO0O0O.oOOOOo0o;

import java.io.IOException;
import java.util.Objects;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public final class OooOOO implements C9300eyd3OXAZgV {
    private final Object[] args;
    private final Call.Factory callFactory;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private Call rawCall;
    private final C9288Oooo0o requestFactory;
    private final C9265OooO0o0 responseConverter;

    public OooOOO(C9288Oooo0o oooo0o, Object[] objArr, Call.Factory factory, C9265OooO0o0 oooO0o0) {
        this.requestFactory = oooo0o;
        this.args = objArr;
        this.callFactory = factory;
        this.responseConverter = oooO0o0;
    }

    public final Call HISPj7KHQ7() {
        Call call = this.rawCall;
        if (call != null) {
            return call;
        }
        Throwable th = this.creationFailure;
        if (th == null) {
            try {
                Call newCall = this.callFactory.newCall(this.requestFactory.HISPj7KHQ7(this.args));
                if (newCall != null) {
                    this.rawCall = newCall;
                    return newCall;
                }
                throw new NullPointerException("Call.Factory returned null.");
            } catch (RuntimeException e) {
                e = e;
                C9298OoooOOo.OooO0Oo(e);
                this.creationFailure = e;
                throw e;
            } catch (Error e2) {
                e = e2;
                C9298OoooOOo.OooO0Oo(e);
                this.creationFailure = e;
                throw e;
            } catch (IOException e3) {
                e = e3;
                C9298OoooOOo.OooO0Oo(e);
                this.creationFailure = e;
                throw e;
            }
        } else if (th instanceof IOException) {
            throw ((IOException) th);
        } else if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else {
            throw ((Error) th);
        }
    }

    public final void Oooo000(R7N8DF4OVS r7n8df4ovs) {
        Call call;
        Throwable th;
        synchronized (this) {
            try {
                if (!this.executed) {
                    this.executed = true;
                    call = this.rawCall;
                    th = this.creationFailure;
                    if (call == null && th == null) {
                        Call newCall = this.callFactory.newCall(this.requestFactory.HISPj7KHQ7(this.args));
                        if (newCall != null) {
                            this.rawCall = newCall;
                            call = newCall;
                        } else {
                            throw new NullPointerException("Call.Factory returned null.");
                        }
                    }
                } else {
                    throw new IllegalStateException("Already executed.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (th != null) {
            r7n8df4ovs.OooO0oO(this, th);
            return;
        }
        if (this.canceled) {
            call.cancel();
        }
        call.enqueue(new C4022HISPj7KHQ7(this, 16, r7n8df4ovs, false));
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object, oOOO0O0O.oO0oooOO.OooO00o] */
    public final C9290Oooo0oO Wja3o2vx62(Response response) {
        ResponseBody body = response.body();
        Response build = response.newBuilder().body(new OooOOO0(body.contentType(), body.contentLength())).build();
        int code = build.code();
        if (code < 200 || code >= 300) {
            try {
                ? obj = new Object();
                body.source().OooO0o(obj);
                ResponseBody create = ResponseBody.create(body.contentType(), body.contentLength(), (C8770OooO0O0) obj);
                Objects.requireNonNull(create, "body == null");
                if (!build.isSuccessful()) {
                    return new C9290Oooo0oO(build, (Object) null, create);
                }
                throw new IllegalArgumentException("rawResponse should not be successful response");
            } finally {
                body.close();
            }
        } else if (code == 204 || code == 205) {
            body.close();
            if (build.isSuccessful()) {
                return new C9290Oooo0oO(build, (Object) null, (ResponseBody) null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } else {
            C9268OooOO0o oooOO0o = new C9268OooOO0o(body);
            try {
                Object convert = this.responseConverter.convert(oooOO0o);
                if (build.isSuccessful()) {
                    return new C9290Oooo0oO(build, convert, (ResponseBody) null);
                }
                throw new IllegalArgumentException("rawResponse must be successful response");
            } catch (RuntimeException e) {
                IOException iOException = oooOO0o.o0000OO0;
                if (iOException == null) {
                    throw e;
                }
                throw iOException;
            }
        }
    }

    public final void cancel() {
        Call call;
        this.canceled = true;
        synchronized (this) {
            call = this.rawCall;
        }
        if (call != null) {
            call.cancel();
        }
    }

    public final Object clone() {
        return new OooOOO(this.requestFactory, this.args, this.callFactory, this.responseConverter);
    }

    public final C9290Oooo0oO execute() {
        Call HISPj7KHQ7;
        synchronized (this) {
            if (!this.executed) {
                this.executed = true;
                HISPj7KHQ7 = HISPj7KHQ7();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.canceled) {
            HISPj7KHQ7.cancel();
        }
        return Wja3o2vx62(HISPj7KHQ7.execute());
    }

    public final boolean isCanceled() {
        boolean z = true;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.rawCall;
                if (call == null || !call.isCanceled()) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final synchronized Request request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return HISPj7KHQ7().request();
    }

    /* renamed from: clone  reason: collision with other method in class */
    public final C9300eyd3OXAZgV m4430clone() {
        return new OooOOO(this.requestFactory, this.args, this.callFactory, this.responseConverter);
    }
}
