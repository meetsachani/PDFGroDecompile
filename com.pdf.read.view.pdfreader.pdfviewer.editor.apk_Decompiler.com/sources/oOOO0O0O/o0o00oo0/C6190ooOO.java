package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5722OoooOOo;
import java.util.List;

/* renamed from: oOOO0O0O.o0o00oo0.ooOO  reason: case insensitive filesystem */
public final class C6190ooOO extends o00O0O {
    private C6190ooOO() {
        super();
    }

    public static <E> C6147OoooOOo getProtobufList(Object obj, long j) {
        return (C6147OoooOOo) C5722OoooOOo.getObject(obj, j);
    }

    public void makeImmutableListAt(Object obj, long j) {
        ((C6110BsUTWEAMAI) getProtobufList(obj, j)).makeImmutable();
    }

    public <E> void mergeListsAt(Object obj, Object obj2, long j) {
        C6147OoooOOo protobufList = getProtobufList(obj, j);
        C6147OoooOOo protobufList2 = getProtobufList(obj2, j);
        int size = protobufList.size();
        int size2 = protobufList2.size();
        if (size > 0 && size2 > 0) {
            if (!protobufList.isModifiable()) {
                protobufList = protobufList.mutableCopyWithCapacity(size2 + size);
            }
            protobufList.addAll(protobufList2);
        }
        if (size > 0) {
            protobufList2 = protobufList;
        }
        C5722OoooOOo.putObject(obj, j, (Object) protobufList2);
    }

    public <L> List<L> mutableListAt(Object obj, long j) {
        C6147OoooOOo protobufList = getProtobufList(obj, j);
        if (protobufList.isModifiable()) {
            return protobufList;
        }
        int size = protobufList.size();
        C6147OoooOOo mutableCopyWithCapacity = protobufList.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        C5722OoooOOo.putObject(obj, j, (Object) mutableCopyWithCapacity);
        return mutableCopyWithCapacity;
    }
}
