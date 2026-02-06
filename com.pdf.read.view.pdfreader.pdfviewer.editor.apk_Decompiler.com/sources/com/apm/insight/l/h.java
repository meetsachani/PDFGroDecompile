package com.apm.insight.l;

import com.ironsource.d9;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class h {
    private Writer a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f3215b = new ArrayList();

    public enum a {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL;

        static {
            EMPTY_ARRAY = new a("EMPTY_ARRAY", 0);
            NONEMPTY_ARRAY = new a("NONEMPTY_ARRAY", 1);
            EMPTY_OBJECT = new a("EMPTY_OBJECT", 2);
            DANGLING_KEY = new a("DANGLING_KEY", 3);
            NONEMPTY_OBJECT = new a("NONEMPTY_OBJECT", 4);
            NULL = new a("NULL", 5);
        }
    }

    private h(Writer writer) {
        this.a = writer;
    }

    private h a() throws JSONException, IOException {
        return a(a.EMPTY_ARRAY, d9.i.d);
    }

    private h b() throws JSONException, IOException {
        a aVar = a.EMPTY_ARRAY;
        return a(d9.i.e);
    }

    private h c() throws JSONException, IOException {
        return a(a.EMPTY_OBJECT, "{");
    }

    private h d() throws JSONException, IOException {
        a aVar = a.EMPTY_ARRAY;
        return a("}");
    }

    private a e() throws JSONException {
        return (a) C3038OoooO.OooO00o(1, this.f3215b);
    }

    private void f() throws JSONException, IOException {
        if (!this.f3215b.isEmpty()) {
            a e = e();
            if (e == a.EMPTY_ARRAY) {
                a(a.NONEMPTY_ARRAY);
            } else if (e == a.NONEMPTY_ARRAY) {
                this.a.write(44);
            } else if (e == a.DANGLING_KEY) {
                this.a.write(":");
                a(a.NONEMPTY_OBJECT);
            } else if (e != a.NULL) {
                throw new JSONException("Nesting problem");
            }
        }
    }

    public final String toString() {
        return "";
    }

    private h a(a aVar, String str) throws JSONException, IOException {
        f();
        this.f3215b.add(aVar);
        this.a.write(str);
        return this;
    }

    private void b(String str) throws IOException {
        this.a.write("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == 12) {
                this.a.write("\\f");
            } else if (charAt != 13) {
                if (charAt != '\"' && charAt != '/' && charAt != '\\') {
                    switch (charAt) {
                        case 8:
                            this.a.write("\\b");
                            continue;
                        case 9:
                            this.a.write("\\t");
                            continue;
                        case 10:
                            this.a.write("\\n");
                            continue;
                        default:
                            if (charAt <= 31) {
                                this.a.write(String.format("\\u%04x", new Object[]{Integer.valueOf(charAt)}));
                                continue;
                            }
                            break;
                    }
                } else {
                    this.a.write(92);
                }
                this.a.write(charAt);
            } else {
                this.a.write("\\r");
            }
        }
        this.a.write("\"");
    }

    private h c(String str) throws JSONException, IOException {
        a e = e();
        if (e == a.NONEMPTY_OBJECT) {
            this.a.write(44);
        } else if (e != a.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        a(a.DANGLING_KEY);
        b(str);
        return this;
    }

    private h a(String str) throws JSONException, IOException {
        e();
        List<a> list = this.f3215b;
        list.remove(list.size() - 1);
        this.a.write(str);
        return this;
    }

    private void a(a aVar) {
        List<a> list = this.f3215b;
        list.set(list.size() - 1, aVar);
    }

    private h a(Object obj) throws JSONException, IOException {
        if (obj instanceof JSONArray) {
            a((JSONArray) obj);
            return this;
        } else if (obj instanceof JSONObject) {
            a((JSONObject) obj);
            return this;
        } else {
            f();
            if (obj == null || obj == JSONObject.NULL) {
                this.a.write("null");
            } else if (obj instanceof Boolean) {
                this.a.write(String.valueOf(obj));
            } else if (obj instanceof Number) {
                this.a.write(JSONObject.numberToString((Number) obj));
            } else {
                b(obj.toString());
            }
            return this;
        }
    }

    public static void a(JSONObject jSONObject, Writer writer) throws Throwable {
        new h(writer).a(jSONObject);
        writer.flush();
    }

    public static void a(JSONArray jSONArray, Writer writer) throws Throwable {
        new h(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) throws JSONException, IOException {
        c();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            c(next).a(jSONObject.get(next));
        }
        d();
    }

    private void a(JSONArray jSONArray) throws JSONException, IOException {
        a();
        for (int i = 0; i < jSONArray.length(); i++) {
            a(jSONArray.get(i));
        }
        b();
    }
}
