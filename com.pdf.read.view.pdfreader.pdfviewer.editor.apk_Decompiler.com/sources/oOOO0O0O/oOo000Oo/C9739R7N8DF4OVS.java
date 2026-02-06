package oOOO0O0O.oOo000Oo;

import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo000Oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9739R7N8DF4OVS extends C9741cWbN6pumKk {
    private static final String LOG_TAG = "SafeZendeskCallback";
    private final C9741cWbN6pumKk callback;
    private boolean cancelled = false;

    public C9739R7N8DF4OVS(C9741cWbN6pumKk cwbn6pumkk) {
        this.callback = cwbn6pumkk;
    }

    public final void HISPj7KHQ7(C9738HISPj7KHQ7 hISPj7KHQ7) {
        C9741cWbN6pumKk cwbn6pumkk;
        if (this.cancelled || (cwbn6pumkk = this.callback) == null) {
            C7543eyd3OXAZgV.BsUTWEAMAI(LOG_TAG, hISPj7KHQ7);
        } else {
            cwbn6pumkk.HISPj7KHQ7(hISPj7KHQ7);
        }
    }

    public final void Wja3o2vx62(Object obj) {
        C9741cWbN6pumKk cwbn6pumkk;
        if (this.cancelled || (cwbn6pumkk = this.callback) == null) {
            C7543eyd3OXAZgV.OyIbF7L6XB(LOG_TAG, "Operation was a success but callback is null or was cancelled", new Object[0]);
        } else {
            cwbn6pumkk.Wja3o2vx62(obj);
        }
    }

    public final void eyd3OXAZgV() {
        this.cancelled = true;
    }
}
