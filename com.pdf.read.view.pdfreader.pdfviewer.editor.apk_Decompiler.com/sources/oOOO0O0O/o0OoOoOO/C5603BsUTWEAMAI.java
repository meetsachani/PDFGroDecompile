package oOOO0O0O.o0oOOOoo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: oOOO0O0O.o0oOOOoo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C5603BsUTWEAMAI extends Binder implements IInterface {
    public final IBinder asBinder() {
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: android.os.Parcelable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: android.os.Parcelable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) {
        /*
            r3 = this;
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = 1
            if (r4 <= r0) goto L_0x000d
            boolean r6 = super.onTransact(r4, r5, r6, r7)
            if (r6 == 0) goto L_0x0014
            return r1
        L_0x000d:
            java.lang.String r6 = r3.getInterfaceDescriptor()
            r5.enforceInterface(r6)
        L_0x0014:
            r6 = r3
            oOOO0O0O.o0Ooo0O.OooO0o r6 = (oOOO0O0O.o0Ooo0O.C5333OooO0o) r6
            r7 = 2
            java.lang.String r0 = "Parcel data not fully consumed, unread size: "
            r2 = 0
            if (r4 == r7) goto L_0x004a
            r7 = 3
            if (r4 == r7) goto L_0x0022
            r1 = 0
            goto L_0x0067
        L_0x0022:
            android.os.Parcelable$Creator r4 = android.os.Bundle.CREATOR
            int r7 = oOOO0O0O.o0oOOOoo.C5617R7N8DF4OVS.HISPj7KHQ7
            int r7 = r5.readInt()
            if (r7 != 0) goto L_0x002d
            goto L_0x0034
        L_0x002d:
            java.lang.Object r4 = r4.createFromParcel(r5)
            r2 = r4
            android.os.Parcelable r2 = (android.os.Parcelable) r2
        L_0x0034:
            android.os.Bundle r2 = (android.os.Bundle) r2
            int r4 = r5.dataAvail()
            if (r4 > 0) goto L_0x0040
            r6.zzb(r2)
            goto L_0x0067
        L_0x0040:
            android.os.BadParcelableException r5 = new android.os.BadParcelableException
            java.lang.String r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r4, r0)
            r5.<init>(r4)
            throw r5
        L_0x004a:
            android.os.Parcelable$Creator r4 = android.os.Bundle.CREATOR
            int r7 = oOOO0O0O.o0oOOOoo.C5617R7N8DF4OVS.HISPj7KHQ7
            int r7 = r5.readInt()
            if (r7 != 0) goto L_0x0055
            goto L_0x005c
        L_0x0055:
            java.lang.Object r4 = r4.createFromParcel(r5)
            r2 = r4
            android.os.Parcelable r2 = (android.os.Parcelable) r2
        L_0x005c:
            android.os.Bundle r2 = (android.os.Bundle) r2
            int r4 = r5.dataAvail()
            if (r4 > 0) goto L_0x0068
            r6.R7N8DF4OVS(r2)
        L_0x0067:
            return r1
        L_0x0068:
            android.os.BadParcelableException r5 = new android.os.BadParcelableException
            java.lang.String r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r4, r0)
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOOOoo.C5603BsUTWEAMAI.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }
}
