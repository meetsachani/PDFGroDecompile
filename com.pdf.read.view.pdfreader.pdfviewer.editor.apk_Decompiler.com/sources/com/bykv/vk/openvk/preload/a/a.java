package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.d;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

final class a extends r<Date> {
    private final Class<? extends Date> a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DateFormat> f3980b;

    public a(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f3980b = arrayList;
        this.a = a(cls);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(new SimpleDateFormat(str));
        }
    }

    public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
        Date date = (Date) obj;
        if (date == null) {
            cVar.h();
            return;
        }
        synchronized (this.f3980b) {
            cVar.b(this.f3980b.get(0).format(date));
        }
    }

    public final String toString() {
        DateFormat dateFormat = this.f3980b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public a(Class<? extends Date> cls, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f3980b = arrayList;
        this.a = a(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (d.b()) {
            arrayList.add(com.bykv.vk.openvk.preload.falconx.a.a.a(i, i2));
        }
    }

    private static Class<? extends Date> a(Class<? extends Date> cls) {
        Class cls2;
        Class cls3;
        Class<Date> cls4 = Date.class;
        if (cls == cls4 || cls == (cls2 = java.sql.Date.class) || cls == (cls3 = Timestamp.class)) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + cls4 + ", " + cls3 + ", or " + cls2 + " but was " + cls);
    }

    private Date a(String str) {
        synchronized (this.f3980b) {
            for (DateFormat parse : this.f3980b) {
                try {
                    Date parse2 = parse.parse(str);
                    return parse2;
                } catch (ParseException unused) {
                }
            }
            try {
                Date a2 = com.bykv.vk.openvk.preload.a.b.a.a.a.a(str, new ParsePosition(0));
                return a2;
            } catch (ParseException e) {
                throw new p(str, e);
            }
        }
    }

    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
        if (aVar.f() == b.NULL) {
            aVar.j();
            return null;
        }
        Date a2 = a(aVar.h());
        Class<? extends Date> cls = this.a;
        if (cls == Date.class) {
            return a2;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(a2.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(a2.getTime());
        }
        throw new AssertionError();
    }
}
