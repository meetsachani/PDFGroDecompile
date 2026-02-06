package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;

/* renamed from: oOOO0O0O.oOOOOo0o.OoooO  reason: case insensitive filesystem */
public final class C9292OoooO implements C9295OoooO0O {
    private static final C9295OoooO0O INSTANCE = new Object();

    public static Annotation[] HISPj7KHQ7(Annotation[] annotationArr) {
        if (C9298OoooOOo.SJowARcXwM(C9295OoooO0O.class, annotationArr)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[(annotationArr.length + 1)];
        annotationArr2[0] = INSTANCE;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    public final Class annotationType() {
        return C9295OoooO0O.class;
    }

    public final boolean equals(Object obj) {
        return obj instanceof C9295OoooO0O;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "@" + C9295OoooO0O.class.getName() + "()";
    }
}
