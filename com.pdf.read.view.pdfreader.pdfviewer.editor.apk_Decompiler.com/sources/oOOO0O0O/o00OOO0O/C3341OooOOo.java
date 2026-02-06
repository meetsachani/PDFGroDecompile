package oOOO0O0O.o00ooO0O;

/* renamed from: oOOO0O0O.o00ooO0O.OooOOo  reason: case insensitive filesystem */
public final class C3341OooOOo {
    /* access modifiers changed from: private */
    public String zza;
    /* access modifiers changed from: private */
    public String zzb;

    public final C3343OooOOoo HISPj7KHQ7() {
        if ("first_party".equals(this.zzb)) {
            throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
        } else if (this.zza == null) {
            throw new IllegalArgumentException("Product id must be provided.");
        } else if (this.zzb != null) {
            return new C3343OooOOoo(this);
        } else {
            throw new IllegalArgumentException("Product type must be provided.");
        }
    }

    public final void Wja3o2vx62(String str) {
        this.zza = str;
    }

    public final void eyd3OXAZgV(String str) {
        this.zzb = str;
    }
}
