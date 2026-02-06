package com.inmobi.media;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: com.inmobi.media.eb  reason: case insensitive filesystem */
public final class C5801eb {
    public final int a;

    public C5801eb(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5801eb) && this.a == ((C5801eb) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("RenderViewTelemetryData(maxTemplateEvents="), this.a, ')');
    }
}
