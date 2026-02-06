package oOOO0O0O.oOooo0o;

import android.content.Intent;
import android.net.Uri;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooO0o  reason: case insensitive filesystem */
public final class C3491OooO0o {
    private final String action;
    private final String mimeType;
    private final Uri uri;

    public C3491OooO0o(Intent intent) {
        Uri data = intent.getData();
        String action2 = intent.getAction();
        String type = intent.getType();
        this.uri = data;
        this.action = action2;
        this.mimeType = type;
    }

    public final String HISPj7KHQ7() {
        return this.action;
    }

    public final String Wja3o2vx62() {
        return this.mimeType;
    }

    public final Uri eyd3OXAZgV() {
        return this.uri;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
        if (this.uri != null) {
            sb.append(" uri=");
            sb.append(String.valueOf(this.uri));
        }
        if (this.action != null) {
            sb.append(" action=");
            sb.append(this.action);
        }
        if (this.mimeType != null) {
            sb.append(" mimetype=");
            sb.append(this.mimeType);
        }
        sb.append(" }");
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
