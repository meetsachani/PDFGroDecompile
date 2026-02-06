package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

public class t8 {
    private boolean a = true;

    /* renamed from: b  reason: collision with root package name */
    private IronSourceError f5246b = null;

    public IronSourceError a() {
        return this.f5246b;
    }

    public boolean b() {
        return this.a;
    }

    public void c() {
        this.a = true;
        this.f5246b = null;
    }

    public String toString() {
        StringBuilder sb;
        if (b()) {
            sb = new StringBuilder("valid:");
            sb.append(this.a);
        } else {
            sb = new StringBuilder("valid:");
            sb.append(this.a);
            sb.append(", IronSourceError:");
            sb.append(this.f5246b);
        }
        return sb.toString();
    }

    public void a(IronSourceError ironSourceError) {
        this.a = false;
        this.f5246b = ironSourceError;
    }
}
