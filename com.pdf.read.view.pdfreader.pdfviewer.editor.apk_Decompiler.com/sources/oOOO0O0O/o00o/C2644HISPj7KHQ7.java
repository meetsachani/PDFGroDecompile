package oOOO0O0O.o00o;

import android.os.Parcel;
import android.util.SparseIntArray;
import java.lang.reflect.InvocationTargetException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2644HISPj7KHQ7 {
    private final SparseIntArray a;

    /* renamed from: b  reason: collision with root package name */
    private final Parcel f3639b;
    private final int c;
    private final int d;
    private final String e;
    private int f;
    private int g;

    public C2644HISPj7KHQ7(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "");
    }

    public final void HISPj7KHQ7() {
        this.f3639b.writeString((String) null);
    }

    public final C2644HISPj7KHQ7 Wja3o2vx62() {
        Parcel parcel = this.f3639b;
        int dataPosition = parcel.dataPosition();
        int i = this.g;
        if (i == this.c) {
            i = this.d;
        }
        return new C2644HISPj7KHQ7(parcel, dataPosition, i, this.e + "  ");
    }

    public final void eyd3OXAZgV() {
        String readString = this.f3639b.readString();
        if (readString != null) {
            Class<C2644HISPj7KHQ7> cls = C2644HISPj7KHQ7.class;
            try {
                C2371HISPj7KHQ7.OooOo00(Class.forName(readString, true, cls.getClassLoader()).getDeclaredMethod("read", new Class[]{cls}).invoke((Object) null, new Object[]{Wja3o2vx62()}));
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (InvocationTargetException e3) {
                if (e3.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e3.getCause());
                }
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e3);
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e4);
            } catch (ClassNotFoundException e5) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e5);
            }
        }
    }

    public C2644HISPj7KHQ7(Parcel parcel, int i, int i2, String str) {
        this.a = new SparseIntArray();
        this.f = -1;
        this.f3639b = parcel;
        this.c = i;
        this.d = i2;
        this.g = i;
        this.e = str;
    }
}
