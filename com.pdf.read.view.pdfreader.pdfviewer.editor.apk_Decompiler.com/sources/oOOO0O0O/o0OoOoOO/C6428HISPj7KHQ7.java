package oOOO0O0O.o0oOooOO;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6428HISPj7KHQ7 {
    @NotNull
    private final String contactId;
    @NotNull
    private final String contactName;
    private final boolean isContactSaved;
    private final boolean isSuccess;
    @NotNull
    private final String phoneNumber;

    public C6428HISPj7KHQ7(String str, String str2, String str3, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(str, "contactId");
        C8255OooO0o0.OooOOO0(str3, "contactName");
        this.contactId = str;
        this.phoneNumber = str2;
        this.contactName = str3;
        this.isContactSaved = z;
        this.isSuccess = z2;
    }

    public final String HISPj7KHQ7() {
        return this.contactName;
    }

    public final String Wja3o2vx62() {
        return this.phoneNumber;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6428HISPj7KHQ7)) {
            return false;
        }
        C6428HISPj7KHQ7 hISPj7KHQ7 = (C6428HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.contactId, hISPj7KHQ7.contactId) && C8255OooO0o0.OooO0o(this.phoneNumber, hISPj7KHQ7.phoneNumber) && C8255OooO0o0.OooO0o(this.contactName, hISPj7KHQ7.contactName) && this.isContactSaved == hISPj7KHQ7.isContactSaved && this.isSuccess == hISPj7KHQ7.isSuccess;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSuccess) + C0810OooO0o.R7N8DF4OVS(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.contactId.hashCode() * 31, 31, this.phoneNumber), 31, this.contactName), 31, this.isContactSaved);
    }

    public final String toString() {
        String str = this.contactId;
        String str2 = this.phoneNumber;
        String str3 = this.contactName;
        boolean z = this.isContactSaved;
        boolean z2 = this.isSuccess;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("CallerInfo(contactId=", str, ", phoneNumber=", str2, ", contactName=");
        OooO0oo.append(str3);
        OooO0oo.append(", isContactSaved=");
        OooO0oo.append(z);
        OooO0oo.append(", isSuccess=");
        return C2371HISPj7KHQ7.OooO0O0(")", OooO0oo, z2);
    }
}
