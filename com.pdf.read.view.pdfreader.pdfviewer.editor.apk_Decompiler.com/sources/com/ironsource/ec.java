package com.ironsource;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface ec<T> {

    public static final class a<T> implements ec<T> {
        @NotNull
        private final ArrayList<T> a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<T> f4728b;

        public a(@NotNull ArrayList<T> arrayList, @NotNull ArrayList<T> arrayList2) {
            C8255OooO0o0.OooOOO0(arrayList, "a");
            C8255OooO0o0.OooOOO0(arrayList2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
            this.a = arrayList;
            this.f4728b = arrayList2;
        }

        public boolean contains(T t) {
            return this.a.contains(t) || this.f4728b.contains(t);
        }

        public int size() {
            return this.f4728b.size() + this.a.size();
        }

        @NotNull
        public List<T> value() {
            return OooOO0.o0000OOo(this.f4728b, this.a);
        }
    }

    public static final class b<T> implements ec<T> {
        @NotNull
        private final ec<T> a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Comparator<T> f4729b;

        public b(@NotNull ec<T> ecVar, @NotNull Comparator<T> comparator) {
            C8255OooO0o0.OooOOO0(ecVar, "collection");
            C8255OooO0o0.OooOOO0(comparator, "comparator");
            this.a = ecVar;
            this.f4729b = comparator;
        }

        public boolean contains(T t) {
            return this.a.contains(t);
        }

        public int size() {
            return this.a.size();
        }

        @NotNull
        public List<T> value() {
            return OooOO0.o0000o0o(this.a.value(), this.f4729b);
        }
    }

    public static final class c<T> implements ec<T> {
        private final int a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<T> f4730b;

        public c(@NotNull ec<T> ecVar, int i) {
            C8255OooO0o0.OooOOO0(ecVar, "collection");
            this.a = i;
            this.f4730b = ecVar.value();
        }

        @NotNull
        public final List<T> a() {
            int size = this.f4730b.size();
            int i = this.a;
            if (size <= i) {
                return EmptyList.INSTANCE;
            }
            List<T> list = this.f4730b;
            return list.subList(i, list.size());
        }

        @NotNull
        public final List<T> b() {
            List<T> list = this.f4730b;
            int size = list.size();
            int i = this.a;
            if (size > i) {
                size = i;
            }
            return list.subList(0, size);
        }

        public boolean contains(T t) {
            return this.f4730b.contains(t);
        }

        public int size() {
            return this.f4730b.size();
        }

        @NotNull
        public List<T> value() {
            return this.f4730b;
        }
    }

    boolean contains(T t);

    int size();

    @NotNull
    List<T> value();
}
