package oOOO0O0O.oOOOOoo;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.zendesk.service.ZendeskDateTypeAdapter;
import java.util.Date;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

public final class o0OO00O implements C2954HISPj7KHQ7 {
    private static final o0OO00O INSTANCE = new Object();

    public static o0OO00O HISPj7KHQ7() {
        return INSTANCE;
    }

    public final Object get() {
        Gson create = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).excludeFieldsWithModifiers(128, 8).registerTypeAdapter(Date.class, new ZendeskDateTypeAdapter()).create();
        HISPj7KHQ7.OooO0Oo(create);
        return create;
    }
}
