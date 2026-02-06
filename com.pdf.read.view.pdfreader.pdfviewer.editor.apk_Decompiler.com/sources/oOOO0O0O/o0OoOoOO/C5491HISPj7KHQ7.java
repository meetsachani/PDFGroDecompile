package oOOO0O0O.o0OoooOo;

import com.google.common.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

/* renamed from: oOOO0O0O.o0OoooOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5491HISPj7KHQ7 implements AnnotatedElement, Member {
    private static final boolean ANNOTATED_TYPE_EXISTS;
    private final AccessibleObject accessibleObject;
    private final Member member;

    static {
        boolean z;
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        ANNOTATED_TYPE_EXISTS = z;
    }

    public C5491HISPj7KHQ7(AccessibleObject accessibleObject2) {
        accessibleObject2.getClass();
        this.accessibleObject = accessibleObject2;
        this.member = (Member) accessibleObject2;
    }

    public abstract TypeToken HISPj7KHQ7();

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5491HISPj7KHQ7)) {
            return false;
        }
        C5491HISPj7KHQ7 hISPj7KHQ7 = (C5491HISPj7KHQ7) obj;
        return HISPj7KHQ7().equals(hISPj7KHQ7.HISPj7KHQ7()) && this.member.equals(hISPj7KHQ7.member);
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

    public final Class getDeclaringClass() {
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

    public final boolean isAnnotationPresent(Class cls) {
        return this.accessibleObject.isAnnotationPresent(cls);
    }

    public final boolean isSynthetic() {
        return this.member.isSynthetic();
    }

    public String toString() {
        return this.member.toString();
    }
}
