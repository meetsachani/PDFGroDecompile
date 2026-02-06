package oOOO0O0O.o0OOOoOo;

import com.google.android.datatransport.Priority;

/* renamed from: oOOO0O0O.o0OOOoOo.OooO0Oo  reason: case insensitive filesystem */
public final class C4094OooO0Oo {
    private String backendName;
    private byte[] extras;
    private Priority priority;

    public final void DxDJysLV5r(Priority priority2) {
        if (priority2 != null) {
            this.priority = priority2;
            return;
        }
        throw new NullPointerException("Null priority");
    }

    public final C4095OooO0o0 HISPj7KHQ7() {
        String str = this.backendName == null ? " backendName" : "";
        if (this.priority == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new C4095OooO0o0(this.backendName, this.extras, this.priority);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void Wja3o2vx62(String str) {
        if (str != null) {
            this.backendName = str;
            return;
        }
        throw new NullPointerException("Null backendName");
    }

    public final void eyd3OXAZgV(byte[] bArr) {
        this.extras = bArr;
    }
}
