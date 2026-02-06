package oOOO0O0O.oOOoOoOO;

import com.ping.comed.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;

/* renamed from: oOOO0O0O.oOOoOoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9579HISPj7KHQ7 extends AccessibleObject implements Member {
    private final AccessibleObject accessibleObject;
    private final Member member;

    public C9579HISPj7KHQ7(AccessibleObject accessibleObject2) {
        accessibleObject2.getClass();
        this.accessibleObject = accessibleObject2;
        this.member = (Member) accessibleObject2;
    }

    public abstract TypeToken HISPj7KHQ7();

    public final boolean equals(Object obj) {
        if (obj instanceof C9579HISPj7KHQ7) {
            C9579HISPj7KHQ7 hISPj7KHQ7 = (C9579HISPj7KHQ7) obj;
            return HISPj7KHQ7().equals(hISPj7KHQ7.HISPj7KHQ7()) && this.member.equals(hISPj7KHQ7.member);
        }
    }

    public final Annotation getAnnotation(Class cls) {
        return this.accessibleObject.getAnnotation(cls);
    }

    public final Annotation[] getAnnotations() {
        return this.accessibleObject.getAnnotations();
    }

    public final Annotation[] getDeclaredAnnotations() {
        return this.accessibleObject.getDeclaredAnnotations();
    }

    public Class getDeclaringClass() {
        return this.member.getDeclaringClass();
    }

    public final int getModifiers() {
        return this.member.getModifiers();
    }

    public final String getName() {
        return this.member.getName();
    }

    public final int hashCode() {
        return this.member.hashCode();
    }

    public final boolean isAccessible() {
        return this.accessibleObject.isAccessible();
    }

    public final boolean isAnnotationPresent(Class cls) {
        return this.accessibleObject.isAnnotationPresent(cls);
    }

    public final boolean isSynthetic() {
        return this.member.isSynthetic();
    }

    public final void setAccessible(boolean z) {
        this.accessibleObject.setAccessible(z);
    }

    public String toString() {
        return this.member.toString();
    }
}
