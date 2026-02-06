package okhttp3;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, C8271HISPj7KHQ7 {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final String[] namesAndValues;

    public static final class Builder {
        @NotNull
        private final List<String> namesAndValues = new ArrayList(20);

        @NotNull
        public final Builder add(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "line");
            int o00000OO = OooOO0.o00000OO(str, ':', 0, false, 6);
            if (o00000OO != -1) {
                String substring = str.substring(0, o00000OO);
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String obj = OooOO0.o0000ooO(substring).toString();
                String substring2 = str.substring(o00000OO + 1);
                C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                add(obj, substring2);
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(str, "Unexpected header: ").toString());
        }

        @NotNull
        public final Builder addAll(@NotNull Headers headers) {
            C8255OooO0o0.OooOOO0(headers, "headers");
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                addLenient$okhttp(headers.name(i), headers.value(i));
            }
            return this;
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "line");
            int o00000OO = OooOO0.o00000OO(str, ':', 1, false, 4);
            if (o00000OO != -1) {
                String substring = str.substring(0, o00000OO);
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = str.substring(o00000OO + 1);
                C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                addLenient$okhttp(substring, substring2);
            } else if (str.charAt(0) == ':') {
                String substring3 = str.substring(1);
                C8255OooO0o0.OooOO0o(substring3, "this as java.lang.String).substring(startIndex)");
                addLenient$okhttp("", substring3);
            } else {
                addLenient$okhttp("", str);
            }
            return this;
        }

        @NotNull
        public final Builder addUnsafeNonAscii(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            Headers.Companion.checkName(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @NotNull
        public final Headers build() {
            Object[] array = this.namesAndValues.toArray(new String[0]);
            if (array != null) {
                return new Headers((String[]) array, (C8263OyIbF7L6XB) null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        @Nullable
        public final String get(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "name");
            int size = this.namesAndValues.size() - 2;
            int OooOOOo = SJowARcXwM.OooOOOo(size, 0, -2);
            if (OooOOOo > size) {
                return null;
            }
            while (true) {
                int i = size - 2;
                if (str.equalsIgnoreCase(this.namesAndValues.get(size))) {
                    return this.namesAndValues.get(size + 1);
                }
                if (size == OooOOOo) {
                    return null;
                }
                size = i;
            }
        }

        @NotNull
        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        @NotNull
        public final Builder removeAll(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "name");
            int i = 0;
            while (i < getNamesAndValues$okhttp().size()) {
                if (str.equalsIgnoreCase(getNamesAndValues$okhttp().get(i))) {
                    getNamesAndValues$okhttp().remove(i);
                    getNamesAndValues$okhttp().remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        @NotNull
        public final Builder set(@NotNull String str, @NotNull Date date) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(date, "value");
            set(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @NotNull
        public final Builder set(@NotNull String str, @NotNull Instant instant) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(instant, "value");
            return set(str, new Date(instant.toEpochMilli()));
        }

        @NotNull
        public final Builder set(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            removeAll(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String str, @NotNull Date date) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(date, "value");
            add(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @NotNull
        public final Builder addLenient$okhttp(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            getNamesAndValues$okhttp().add(str);
            getNamesAndValues$okhttp().add(OooOO0.o0000ooO(str2).toString());
            return this;
        }

        @NotNull
        public final Builder add(@NotNull String str, @NotNull Instant instant) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(instant, "value");
            add(str, new Date(instant.toEpochMilli()));
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        /* access modifiers changed from: private */
        public final void checkName(String str) {
            if (str.length() > 0) {
                int length = str.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    char charAt = str.charAt(i);
                    if ('!' > charAt || charAt >= 127) {
                        throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                    }
                    i = i2;
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        /* access modifiers changed from: private */
        public final void checkValue(String str, String str2) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt == 9 || (' ' <= charAt && charAt < 127)) {
                    i = i2;
                } else {
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Util.isSensitiveHeader(str2) ? "" : C8255OooO0o0.OoooOoO(str, ": "), Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i), str2)).toString());
                }
            }
        }

        /* access modifiers changed from: private */
        public final String get(String[] strArr, String str) {
            int length = strArr.length - 2;
            int OooOOOo = SJowARcXwM.OooOOOo(length, 0, -2);
            if (OooOOOo > length) {
                return null;
            }
            while (true) {
                int i = length - 2;
                if (C8337OooOOo0.o00Oo0(str, strArr[length], true)) {
                    return strArr[length + 1];
                }
                if (length == OooOOOo) {
                    return null;
                }
                length = i;
            }
        }

        @C8197BsUTWEAMAI
        @NotNull
        /* renamed from: -deprecated_of  reason: not valid java name */
        public final Headers m4507deprecated_of(@NotNull String... strArr) {
            C8255OooO0o0.OooOOO0(strArr, "namesAndValues");
            return of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @NotNull
        public final Headers of(@NotNull String... strArr) {
            C8255OooO0o0.OooOOO0(strArr, "namesAndValues");
            if (strArr.length % 2 == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                int length = strArr2.length;
                int i = 0;
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    String str = strArr2[i2];
                    if (str != null) {
                        strArr2[i2] = OooOO0.o0000ooO(str).toString();
                        i2 = i3;
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null".toString());
                    }
                }
                int OooOOOo = SJowARcXwM.OooOOOo(0, strArr2.length - 1, 2);
                if (OooOOOo >= 0) {
                    while (true) {
                        int i4 = i + 2;
                        String str2 = strArr2[i];
                        String str3 = strArr2[i + 1];
                        checkName(str2);
                        checkValue(str3, str2);
                        if (i == OooOOOo) {
                            break;
                        }
                        i = i4;
                    }
                }
                return new Headers(strArr2, (C8263OyIbF7L6XB) null);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @C8197BsUTWEAMAI
        @NotNull
        /* renamed from: -deprecated_of  reason: not valid java name */
        public final Headers m4506deprecated_of(@NotNull Map<String, String> map) {
            C8255OooO0o0.OooOOO0(map, "headers");
            return of(map);
        }

        @NotNull
        public final Headers of(@NotNull Map<String, String> map) {
            C8255OooO0o0.OooOOO0(map, "<this>");
            String[] strArr = new String[(map.size() * 2)];
            int i = 0;
            for (Map.Entry next : map.entrySet()) {
                String obj = OooOO0.o0000ooO((String) next.getKey()).toString();
                String obj2 = OooOO0.o0000ooO((String) next.getValue()).toString();
                checkName(obj);
                checkValue(obj2, obj);
                strArr[i] = obj;
                strArr[i + 1] = obj2;
                i += 2;
            }
            return new Headers(strArr, (C8263OyIbF7L6XB) null);
        }
    }

    public /* synthetic */ Headers(String[] strArr, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(strArr);
    }

    @NotNull
    public static final Headers of(@NotNull Map<String, String> map) {
        return Companion.of(map);
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_size  reason: not valid java name */
    public final int m4505deprecated_size() {
        return size();
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = (long) (strArr.length * 2);
        int length2 = strArr.length;
        for (int i = 0; i < length2; i++) {
            length += (long) this.namesAndValues[i].length();
        }
        return length;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof Headers) && Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues);
    }

    @Nullable
    public final String get(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return Companion.get(this.namesAndValues, str);
    }

    @Nullable
    public final Date getDate(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        String str2 = get(str);
        if (str2 == null) {
            return null;
        }
        return DatesKt.toHttpDateOrNull(str2);
    }

    @Nullable
    public final Instant getInstant(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        Date date = getDate(str);
        if (date == null) {
            return null;
        }
        return date.toInstant();
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @NotNull
    public Iterator<Pair<String, String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = new Pair(name(i), value(i));
        }
        return C3595DxDJysLV5r.Oooo00o(pairArr);
    }

    @NotNull
    public final String name(int i) {
        return this.namesAndValues[i * 2];
    }

    @NotNull
    public final Set<String> names() {
        TreeSet treeSet = new TreeSet(C8337OooOOo0.o00Ooo());
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(name(i));
        }
        Set<String> unmodifiableSet = Collections.unmodifiableSet(treeSet);
        C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(result)");
        return unmodifiableSet;
    }

    @NotNull
    public final Builder newBuilder() {
        Builder builder = new Builder();
        C8182OooOOOo.o0Oo0oo(builder.getNamesAndValues$okhttp(), this.namesAndValues);
        return builder;
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    @NotNull
    public final Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(C8337OooOOo0.o00Ooo());
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String name = name(i);
            Locale locale = Locale.US;
            String OooO0o = OooOOO0.OooO0o(locale, "US", name, locale, "this as java.lang.String).toLowerCase(locale)");
            List list = (List) treeMap.get(OooO0o);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(OooO0o, list);
            }
            list.add(value(i));
            i = i2;
        }
        return treeMap;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String name = name(i);
            String value = value(i);
            sb.append(name);
            sb.append(": ");
            if (Util.isSensitiveHeader(name)) {
                value = "██";
            }
            sb.append(value);
            sb.append("\n");
            i = i2;
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @NotNull
    public final String value(int i) {
        return this.namesAndValues[(i * 2) + 1];
    }

    @NotNull
    public final List<String> values(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        int size = size();
        ArrayList arrayList = null;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (str.equalsIgnoreCase(name(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i));
            }
            i = i2;
        }
        if (arrayList == null) {
            return EmptyList.INSTANCE;
        }
        List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
        C8255OooO0o0.OooOO0o(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return unmodifiableList;
    }

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    @NotNull
    public static final Headers of(@NotNull String... strArr) {
        return Companion.of(strArr);
    }
}
