package oOOO0O0O.o0oOooOO;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOooOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6429Wja3o2vx62 {
    @NotNull
    private final String contactId;
    @NotNull
    private final String contactName;
    private final boolean isContactSaved;
    @NotNull
    private final String photoUri;

    public C6429Wja3o2vx62(String str, String str2, String str3, boolean z) {
        C8255OooO0o0.OooOOO0(str, "contactName");
        this.contactName = str;
        this.isContactSaved = z;
        this.contactId = str2;
        this.photoUri = str3;
    }

    public final String HISPj7KHQ7() {
        return this.contactId;
    }

    public final String Wja3o2vx62() {
        return this.contactName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6429Wja3o2vx62)) {
            return false;
        }
        C6429Wja3o2vx62 wja3o2vx62 = (C6429Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.contactName, wja3o2vx62.contactName) && this.isContactSaved == wja3o2vx62.isContactSaved && C8255OooO0o0.OooO0o(this.contactId, wja3o2vx62.contactId) && C8255OooO0o0.OooO0o(this.photoUri, wja3o2vx62.photoUri);
    }

    public final boolean eyd3OXAZgV() {
        return this.isContactSaved;
    }

    public final int hashCode() {
        return this.photoUri.hashCode() + OooOOO0.HISPj7KHQ7(C0810OooO0o.R7N8DF4OVS(this.contactName.hashCode() * 31, 31, this.isContactSaved), 31, this.contactId);
    }

    public final String toString() {
        String str = this.contactName;
        boolean z = this.isContactSaved;
        String str2 = this.contactId;
        String str3 = this.photoUri;
        StringBuilder sb = new StringBuilder("ContactDetails(contactName=");
        sb.append(str);
        sb.append(", isContactSaved=");
        sb.append(z);
        sb.append(", contactId=");
        return OooOOO0.OooO0Oo(sb, str2, ", photoUri=", str3, ")");
    }
}
