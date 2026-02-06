package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.l5  reason: case insensitive filesystem */
public final class C5900l5 implements Runnable {
    public final Oc a;

    /* renamed from: b  reason: collision with root package name */
    public final Rc f4526b;

    public C5900l5(Oc oc, Rc rc) {
        C8255OooO0o0.OooOOO0(rc, "request");
        this.a = oc;
        this.f4526b = rc;
    }

    public final void run() {
        Class<JSONObject> cls = JSONObject.class;
        int i = 0;
        while (true) {
            Rc rc = this.f4526b;
            if (i <= rc.y) {
                C5919m9 b2 = rc.b();
                if (!this.f4526b.A.get()) {
                    if (b2.b()) {
                        C5859i9 i9Var = b2.c;
                        if (i == this.f4526b.y) {
                            this.a.a(i9Var);
                            return;
                        }
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(b2.a());
                            if (cls.equals(cls)) {
                                this.a.a((Object) jSONObject);
                                return;
                            }
                            this.a.a(new U5().a(jSONObject, (Class<Object>) cls));
                            return;
                        } catch (Exception e) {
                            if (i == this.f4526b.y) {
                                Oc oc = this.a;
                                C5764c4 c4Var = C5764c4.l;
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "Exception while parsing the response";
                                }
                                oc.a(new C5859i9(c4Var, message));
                                return;
                            }
                        }
                    }
                    try {
                        Thread.sleep((long) (this.f4526b.z * 1000));
                    } catch (InterruptedException unused) {
                    }
                    if (!this.f4526b.A.get()) {
                        i++;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
