package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5722OoooOOo;
import java.util.Collections;
import java.util.List;

public final class o0OoOo0 extends o00O0O {
    private static final Class<?> UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private o0OoOo0() {
        super();
    }

    public static <E> List<E> getList(Object obj, long j) {
        return (List) C5722OoooOOo.getObject(obj, j);
    }

    public void makeImmutableListAt(Object obj, long j) {
        Object obj2;
        List list = (List) C5722OoooOOo.getObject(obj, j);
        if (list instanceof C6158OoooooO) {
            obj2 = ((C6158OoooooO) list).getUnmodifiableView();
        } else if (!UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
            if (!(list instanceof o00000OO) || !(list instanceof C6147OoooOOo)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                C6147OoooOOo ooooOOo = (C6147OoooOOo) list;
                if (ooooOOo.isModifiable()) {
                    ((C6110BsUTWEAMAI) ooooOOo).makeImmutable();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        C5722OoooOOo.putObject(obj, j, obj2);
    }

    public <E> void mergeListsAt(Object obj, Object obj2, long j) {
        List list = getList(obj2, j);
        List mutableListAt = mutableListAt(obj, j, list.size());
        int size = mutableListAt.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            mutableListAt.addAll(list);
        }
        if (size > 0) {
            list = mutableListAt;
        }
        C5722OoooOOo.putObject(obj, j, (Object) list);
    }

    public <L> List<L> mutableListAt(Object obj, long j) {
        return mutableListAt(obj, j, 10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: oOOO0O0O.o0o00oo0.Oooooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: oOOO0O0O.o0o00oo0.Oooooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: oOOO0O0O.o0o00oo0.Oooooo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <L> java.util.List<L> mutableListAt(java.lang.Object r3, long r4, int r6) {
        /*
            java.util.List r0 = getList(r3, r4)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x002d
            boolean r1 = r0 instanceof oOOO0O0O.o0o00oo0.C6158OoooooO
            if (r1 == 0) goto L_0x0014
            oOOO0O0O.o0o00oo0.Oooooo r0 = new oOOO0O0O.o0o00oo0.Oooooo
            r0.<init>((int) r6)
            goto L_0x0029
        L_0x0014:
            boolean r1 = r0 instanceof oOOO0O0O.o0o00oo0.o00000OO
            if (r1 == 0) goto L_0x0024
            boolean r1 = r0 instanceof oOOO0O0O.o0o00oo0.C6147OoooOOo
            if (r1 == 0) goto L_0x0024
            oOOO0O0O.o0o00oo0.OoooOOo r0 = (oOOO0O0O.o0o00oo0.C6147OoooOOo) r0
            oOOO0O0O.o0o00oo0.OoooOOo r6 = r0.mutableCopyWithCapacity(r6)
            r0 = r6
            goto L_0x0029
        L_0x0024:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r6)
        L_0x0029:
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r3, (long) r4, (java.lang.Object) r0)
            goto L_0x007f
        L_0x002d:
            java.lang.Class<?> r1 = UNMODIFIABLE_LIST_CLASS
            java.lang.Class r2 = r0.getClass()
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L_0x004b
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            int r2 = r2 + r6
            r1.<init>(r2)
            r1.addAll(r0)
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r3, (long) r4, (java.lang.Object) r1)
        L_0x0049:
            r0 = r1
            goto L_0x007f
        L_0x004b:
            boolean r1 = r0 instanceof oOOO0O0O.o0o00oo0.C6183o0000oo0
            if (r1 == 0) goto L_0x0062
            oOOO0O0O.o0o00oo0.Oooooo r1 = new oOOO0O0O.o0o00oo0.Oooooo
            int r2 = r0.size()
            int r2 = r2 + r6
            r1.<init>((int) r2)
            oOOO0O0O.o0o00oo0.o0000oo0 r0 = (oOOO0O0O.o0o00oo0.C6183o0000oo0) r0
            r1.addAll(r0)
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r3, (long) r4, (java.lang.Object) r1)
            goto L_0x0049
        L_0x0062:
            boolean r1 = r0 instanceof oOOO0O0O.o0o00oo0.o00000OO
            if (r1 == 0) goto L_0x007f
            boolean r1 = r0 instanceof oOOO0O0O.o0o00oo0.C6147OoooOOo
            if (r1 == 0) goto L_0x007f
            r1 = r0
            oOOO0O0O.o0o00oo0.OoooOOo r1 = (oOOO0O0O.o0o00oo0.C6147OoooOOo) r1
            boolean r2 = r1.isModifiable()
            if (r2 != 0) goto L_0x007f
            int r0 = r0.size()
            int r0 = r0 + r6
            oOOO0O0O.o0o00oo0.OoooOOo r0 = r1.mutableCopyWithCapacity(r0)
            com.google.protobuf.C5722OoooOOo.putObject((java.lang.Object) r3, (long) r4, (java.lang.Object) r0)
        L_0x007f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o00oo0.o0OoOo0.mutableListAt(java.lang.Object, long, int):java.util.List");
    }
}
