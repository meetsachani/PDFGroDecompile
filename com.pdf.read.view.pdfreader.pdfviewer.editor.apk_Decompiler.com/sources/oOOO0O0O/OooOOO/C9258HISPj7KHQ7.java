package oOOO0O0O.oOOOOo;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import oOOO0O0O.oOOOOo0o.C9264OooO0Oo;
import oOOO0O0O.oOOOOo0o.C9265OooO0o0;
import oOOO0O0O.oOOOOo0o.C9294OoooO00;

/* renamed from: oOOO0O0O.oOOOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9258HISPj7KHQ7 extends C9264OooO0Oo {
    private final Gson gson;

    public C9258HISPj7KHQ7(Gson gson2) {
        this.gson = gson2;
    }

    public final C9265OooO0o0 HISPj7KHQ7(Type type) {
        return new C9259Wja3o2vx62(this.gson, this.gson.getAdapter(TypeToken.get(type)));
    }

    public final C9265OooO0o0 Wja3o2vx62(Type type, Annotation[] annotationArr, C9294OoooO00 ooooO00) {
        return new C9260eyd3OXAZgV(this.gson, this.gson.getAdapter(TypeToken.get(type)));
    }
}
