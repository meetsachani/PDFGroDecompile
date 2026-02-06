package com.ironsource;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

public class sx {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private Context f5226b;
    private g9 c;
    private wa d;
    private int e;
    private gb f;
    private int g;
    private int h;
    private final String i = "sx";
    private a j;

    public enum a {
        NOT_RECOVERED,
        RECOVERED,
        IN_RECOVERING,
        NOT_ALLOWED
    }

    public sx(Context context, g9 g9Var, wa waVar, int i2, gb gbVar, String str) {
        a h2 = h();
        this.j = h2;
        if (h2 != a.NOT_ALLOWED) {
            this.f5226b = context;
            this.c = g9Var;
            this.d = waVar;
            this.e = i2;
            this.f = gbVar;
            this.g = 0;
        }
        this.a = str;
    }

    private a h() {
        this.h = FeaturesManager.getInstance().getInitRecoverTrials();
        String str = this.i;
        Logger.i(str, "getInitialState mMaxAllowedTrials: " + this.h);
        if (this.h > 0) {
            return a.NOT_RECOVERED;
        }
        Logger.i(this.i, "recovery is not allowed by config");
        return a.NOT_ALLOWED;
    }

    private void j() {
        if (this.g == this.h) {
            Logger.i(this.i, "handleRecoveringEndedFailed | Reached max trials");
            this.j = a.NOT_ALLOWED;
            a();
            return;
        }
        this.j = a.NOT_RECOVERED;
    }

    private void k() {
        a();
        this.j = a.RECOVERED;
    }

    public void a() {
        this.f5226b = null;
        this.c = null;
        this.d = null;
        this.f = null;
    }

    public Context b() {
        return this.f5226b;
    }

    public String c() {
        return this.a;
    }

    public g9 d() {
        return this.c;
    }

    public int e() {
        return this.e;
    }

    public wa f() {
        return this.d;
    }

    public gb g() {
        return this.f;
    }

    public JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(d9.h.A0, m());
            jSONObject.put(d9.h.B0, this.g);
            jSONObject.put(d9.h.C0, this.h);
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        return jSONObject;
    }

    public boolean l() {
        return this.j == a.IN_RECOVERING;
    }

    public boolean m() {
        return this.j == a.RECOVERED;
    }

    public void n() {
        a aVar = this.j;
        a aVar2 = a.IN_RECOVERING;
        if (aVar != aVar2) {
            this.g++;
            Logger.i(this.i, "recoveringStarted - trial number " + this.g);
            this.j = aVar2;
        }
    }

    public void a(boolean z) {
        if (this.j == a.IN_RECOVERING) {
            if (z) {
                k();
            } else {
                j();
            }
        }
    }

    public boolean a(mh.c cVar, mh.b bVar) {
        Logger.i(this.i, "shouldRecoverWebController: ");
        a aVar = this.j;
        if (aVar == a.NOT_ALLOWED) {
            Logger.i(this.i, "shouldRecoverWebController: false | recover is not allowed");
            return false;
        } else if (cVar != mh.c.f4997b) {
            String str = this.i;
            Logger.i(str, "shouldRecoverWebController: false | current controller type is: " + cVar);
            return false;
        } else if (bVar == mh.b.Loading || bVar == mh.b.None) {
            Logger.i(this.i, "shouldRecoverWebController: false | a Controller is currently loading");
            return false;
        } else if (aVar == a.RECOVERED) {
            Logger.i(this.i, "shouldRecoverWebController: false | already recovered");
            return false;
        } else if (aVar == a.IN_RECOVERING) {
            Logger.i(this.i, "shouldRecoverWebController: false | currently in recovering");
            return false;
        } else if (this.f5226b == null || this.c == null || this.d == null) {
            Logger.i(this.i, "shouldRecoverWebController: false | missing mandatory param");
            return false;
        } else {
            Logger.i(this.i, "shouldRecoverWebController: true | allow recovering ");
            return true;
        }
    }
}
