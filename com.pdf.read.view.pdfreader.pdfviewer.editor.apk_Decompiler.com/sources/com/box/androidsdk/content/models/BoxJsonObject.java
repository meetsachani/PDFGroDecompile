package com.box.androidsdk.content.models;

import com.d.a.a;
import com.d.a.d;
import com.d.a.g;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import oOOO0O0O.o0O000o.C3585OooO0oO;
import oOOO0O0O.o0O000o.OooO0o;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0OoOoOO.C4747eyd3OXAZgV;

public abstract class BoxJsonObject extends BoxObject {
    private static final long serialVersionUID = 7174936367401884790L;
    private CacheMap mCacheMap;

    public class CacheMap implements Serializable {
        private transient HashMap<String, Object> a = new LinkedHashMap();
        private d mJsonObject;

        public CacheMap(d dVar) {
            this.mJsonObject = dVar;
        }

        public String a() {
            return this.mJsonObject.toString();
        }

        public <T extends BoxJsonObject> T b(C4747eyd3OXAZgV eyd3oxazgv, String str) {
            if (this.a.get(str) != null) {
                return (BoxJsonObject) this.a.get(str);
            }
            g f = f(str);
            if (f == null || f.a() || !f.f()) {
                return null;
            }
            d g = f.g();
            ((C4456OooO0O0) eyd3oxazgv).getClass();
            T a2 = BoxEntity.a(g);
            this.a.put(str, a2);
            return a2;
        }

        public Double c(String str) {
            g f = f(str);
            if (f == null || f.a()) {
                return null;
            }
            return Double.valueOf(f.d());
        }

        public a d(String str) {
            g f = f(str);
            if (f == null || f.a()) {
                return null;
            }
            return f.c();
        }

        public boolean e(String str) {
            boolean z = f(str) != null;
            this.mJsonObject.b(str);
            if (this.a.containsKey(str)) {
                this.a.remove(str);
            }
            return z;
        }

        public boolean equals(Object obj) {
            return this.mJsonObject.equals(((CacheMap) obj).mJsonObject);
        }

        public g f(String str) {
            return this.mJsonObject.c(str);
        }

        public int hashCode() {
            return this.mJsonObject.hashCode();
        }

        public String a(String str) {
            g f = f(str);
            if (f == null || f.a()) {
                return null;
            }
            return f.h();
        }

        public <T extends BoxJsonObject> ArrayList<T> a(C4747eyd3OXAZgV eyd3oxazgv, String str) {
            ArrayList<T> arrayList;
            if (this.a.get(str) != null) {
                return (ArrayList) this.a.get(str);
            }
            g f = f(str);
            if (f == null || f.b() || !f.f()) {
                a d = d(str);
                if (d == null) {
                    return null;
                }
                arrayList = new ArrayList<>(d.a_());
                Iterator<g> it2 = d.iterator();
                while (it2.hasNext()) {
                    d g = it2.next().g();
                    ((C4456OooO0O0) eyd3oxazgv).getClass();
                    arrayList.add(BoxEntity.a(g));
                }
            } else {
                arrayList = new ArrayList<>(1);
                d g2 = f.g();
                ((C4456OooO0O0) eyd3oxazgv).getClass();
                arrayList.add(BoxEntity.a(g2));
            }
            this.a.put(str, arrayList);
            return arrayList;
        }

        public Date b(String str) {
            g f = f(str);
            if (f == null || f.a()) {
                return null;
            }
            Date date = (Date) this.a.get(str);
            if (date != null) {
                return date;
            }
            try {
                Date Wja3o2vx62 = OooO0o.Wja3o2vx62(f.h());
                this.a.put(str, Wja3o2vx62);
                return Wja3o2vx62;
            } catch (ParseException unused) {
                C3585OooO0oO.Wja3o2vx62();
                return null;
            }
        }

        public List<String> b() {
            return this.mJsonObject.b_();
        }

        public void a(Writer writer) throws IOException {
            this.mJsonObject.a(writer);
        }

        public void a(String str, BoxJsonObject boxJsonObject) {
            this.mJsonObject.b(str, (g) boxJsonObject.i());
            if (this.a.containsKey(str)) {
                this.a.remove(str);
            }
        }

        public void a(String str, Long l) {
            this.mJsonObject.a(str, l.longValue());
            if (this.a.containsKey(str)) {
                this.a.remove(str);
            }
        }

        public void a(String str, String str2) {
            this.mJsonObject.b(str, str2);
            if (this.a.containsKey(str)) {
                this.a.remove(str);
            }
        }
    }

    public BoxJsonObject() {
        a_(new d());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        a_(d.a((Reader) new BufferedReader(new InputStreamReader(objectInputStream))));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(objectOutputStream));
        this.mCacheMap.a((Writer) bufferedWriter);
        bufferedWriter.flush();
    }

    public <T extends BoxJsonObject> ArrayList<T> a(C4747eyd3OXAZgV eyd3oxazgv, String str) {
        return this.mCacheMap.a(eyd3oxazgv, str);
    }

    public void a_(d dVar) {
        this.mCacheMap = new CacheMap(dVar);
    }

    public <T extends BoxJsonObject> T b(C4747eyd3OXAZgV eyd3oxazgv, String str) {
        return this.mCacheMap.b(eyd3oxazgv, str);
    }

    public void e(String str) {
        a_(d.a(str));
    }

    public boolean equals(Object obj) {
        if (obj instanceof BoxJsonObject) {
            return this.mCacheMap.equals(((BoxJsonObject) obj).mCacheMap);
        }
        return false;
    }

    public g f(String str) {
        g f = this.mCacheMap.f(str);
        if (f == null) {
            return null;
        }
        return g.e(f.toString());
    }

    public String g(String str) {
        return this.mCacheMap.a(str);
    }

    public Date h(String str) {
        return this.mCacheMap.b(str);
    }

    public int hashCode() {
        return this.mCacheMap.hashCode();
    }

    public d i() {
        return d.a(j());
    }

    public String j() {
        return this.mCacheMap.a();
    }

    public List<String> k() {
        return this.mCacheMap.b();
    }

    public BoxJsonObject(d dVar) {
        a_(dVar);
    }

    public void a(String str, BoxJsonObject boxJsonObject) {
        this.mCacheMap.a(str, boxJsonObject);
    }

    public Long i(String str) {
        if (this.mCacheMap.c(str) == null) {
            return null;
        }
        return Long.valueOf(this.mCacheMap.c(str).longValue());
    }

    public boolean j(String str) {
        return this.mCacheMap.e(str);
    }

    public void a(String str, Long l) {
        this.mCacheMap.a(str, l);
    }

    public void a(String str, String str2) {
        this.mCacheMap.a(str, str2);
    }
}
