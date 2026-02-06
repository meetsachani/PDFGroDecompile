package androidx.room.support;

import com.facebook.internal.ServerProtocol;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;

final /* synthetic */ class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1 extends MutablePropertyReference1Impl {
    public static final AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1 INSTANCE = new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1();

    public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1() {
        super(C2628Wja3o2vx62.class, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "getVersion()I", 0);
    }

    public Object get(Object obj) {
        return Integer.valueOf(((C2628Wja3o2vx62) obj).getVersion());
    }

    public void set(Object obj, Object obj2) {
        ((C2628Wja3o2vx62) obj).OoooOOo(((Number) obj2).intValue());
    }
}
