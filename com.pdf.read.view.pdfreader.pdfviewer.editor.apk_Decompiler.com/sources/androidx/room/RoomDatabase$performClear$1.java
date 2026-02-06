package androidx.room;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2473OooOOo;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.RoomDatabase$performClear$1", f = "RoomDatabase.android.kt", l = {502}, m = "invokeSuspend")
final class RoomDatabase$performClear$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $hasForeignKeys;
    final /* synthetic */ String[] $tableNames;
    int label;
    final /* synthetic */ BsUTWEAMAI this$0;

    @C8241eyd3OXAZgV(c = "androidx.room.RoomDatabase$performClear$1$1", f = "RoomDatabase.android.kt", l = {503, 504, 506, 512, 513, 514}, m = "invokeSuspend")
    /* renamed from: androidx.room.RoomDatabase$performClear$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C2489Oooo0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(bsUTWEAMAI, z, strArr, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x005a, code lost:
            if (((java.lang.Boolean) r8).booleanValue() != false) goto L_0x006e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x005c, code lost:
            r8 = r4.OooO0o0();
            r7.L$0 = r1;
            r7.label = 2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x006b, code lost:
            if (r8.OooOO0O(r7) != r0) goto L_0x006e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x006d, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
            r8 = androidx.room.Transactor$SQLiteTransactionType.IMMEDIATE;
            r4 = r5;
            r5 = r6;
            r3 = new androidx.room.RoomDatabase$performClear$1.AnonymousClass1.AnonymousClass1((oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super androidx.room.RoomDatabase$performClear$1.AnonymousClass1.AnonymousClass1>) null);
            r7.L$0 = r1;
            r7.label = 3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0082, code lost:
            if (r1.HISPj7KHQ7(r8, r3, r7) != r0) goto L_0x0085;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0084, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0085, code lost:
            r7.L$0 = r1;
            r7.label = 4;
            r8 = r1.DxDJysLV5r(r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x008e, code lost:
            if (r8 != r0) goto L_0x0091;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0090, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0097, code lost:
            if (((java.lang.Boolean) r8).booleanValue() != false) goto L_0x00be;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0099, code lost:
            r7.L$0 = r1;
            r7.label = 5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a4, code lost:
            if (oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r1, "PRAGMA wal_checkpoint(FULL)", r7) != r0) goto L_0x00a7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a6, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a7, code lost:
            r7.L$0 = null;
            r7.label = 6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b2, code lost:
            if (oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r1, "VACUUM", r7) != r0) goto L_0x00b5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b4, code lost:
            return r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b5, code lost:
            r4.OooO0o0().OooO0o();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00c0, code lost:
            return kotlin.Unit.INSTANCE;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 0
                switch(r1) {
                    case 0: goto L_0x003e;
                    case 1: goto L_0x0036;
                    case 2: goto L_0x002e;
                    case 3: goto L_0x0026;
                    case 4: goto L_0x001e;
                    case 5: goto L_0x0015;
                    case 6: goto L_0x0010;
                    default: goto L_0x0008;
                }
            L_0x0008:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L_0x0010:
                kotlin.Wja3o2vx62.Wja3o2vx62(r8)
                goto L_0x00b5
            L_0x0015:
                java.lang.Object r1 = r7.L$0
                oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r8)
                goto L_0x00a7
            L_0x001e:
                java.lang.Object r1 = r7.L$0
                oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r8)
                goto L_0x0091
            L_0x0026:
                java.lang.Object r1 = r7.L$0
                oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r8)
                goto L_0x0085
            L_0x002e:
                java.lang.Object r1 = r7.L$0
                oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r8)
                goto L_0x006e
            L_0x0036:
                java.lang.Object r1 = r7.L$0
                oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r8)
                goto L_0x0054
            L_0x003e:
                kotlin.Wja3o2vx62.Wja3o2vx62(r8)
                java.lang.Object r8 = r7.L$0
                oOOO0O0O.o00OoOO0.Oooo0OO r8 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r8
                r7.L$0 = r8
                r1 = 1
                r7.label = r1
                java.lang.Object r1 = r8.DxDJysLV5r(r7)
                if (r1 != r0) goto L_0x0051
                return r0
            L_0x0051:
                r6 = r1
                r1 = r8
                r8 = r6
            L_0x0054:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L_0x006e
                androidx.room.BsUTWEAMAI r8 = r4
                androidx.room.Wja3o2vx62 r8 = r8.OooO0o0()
                r7.L$0 = r1
                r3 = 2
                r7.label = r3
                java.lang.Object r8 = r8.OooOO0O(r7)
                if (r8 != r0) goto L_0x006e
                return r0
            L_0x006e:
                androidx.room.Transactor$SQLiteTransactionType r8 = androidx.room.Transactor$SQLiteTransactionType.IMMEDIATE
                androidx.room.RoomDatabase$performClear$1$1$1 r3 = new androidx.room.RoomDatabase$performClear$1$1$1
                boolean r4 = r5
                java.lang.String[] r5 = r6
                r3.<init>(r4, r5, r2)
                r7.L$0 = r1
                r4 = 3
                r7.label = r4
                java.lang.Object r8 = r1.HISPj7KHQ7(r8, r3, r7)
                if (r8 != r0) goto L_0x0085
                return r0
            L_0x0085:
                r7.L$0 = r1
                r8 = 4
                r7.label = r8
                java.lang.Object r8 = r1.DxDJysLV5r(r7)
                if (r8 != r0) goto L_0x0091
                return r0
            L_0x0091:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L_0x00be
                r7.L$0 = r1
                r8 = 5
                r7.label = r8
                java.lang.String r8 = "PRAGMA wal_checkpoint(FULL)"
                java.lang.Object r8 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r1, r8, r7)
                if (r8 != r0) goto L_0x00a7
                return r0
            L_0x00a7:
                r7.L$0 = r2
                r8 = 6
                r7.label = r8
                java.lang.String r8 = "VACUUM"
                java.lang.Object r8 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.Wja3o2vx62(r1, r8, r7)
                if (r8 != r0) goto L_0x00b5
                return r0
            L_0x00b5:
                androidx.room.BsUTWEAMAI r8 = r4
                androidx.room.Wja3o2vx62 r8 = r8.OooO0o0()
                r8.OooO0o()
            L_0x00be:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase$performClear$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(C2489Oooo0OO oooo0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooo0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomDatabase$performClear$1(BsUTWEAMAI bsUTWEAMAI, boolean z, String[] strArr, C9872eyd3OXAZgV<? super RoomDatabase$performClear$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = bsUTWEAMAI;
        this.$hasForeignKeys = z;
        this.$tableNames = strArr;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RoomDatabase$performClear$1(this.this$0, this.$hasForeignKeys, this.$tableNames, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C2473OooOOo HISPj7KHQ7 = this.this$0.connectionManager;
            if (HISPj7KHQ7 != null) {
                final BsUTWEAMAI bsUTWEAMAI = this.this$0;
                final boolean z = this.$hasForeignKeys;
                final String[] strArr = this.$tableNames;
                AnonymousClass1 r3 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                this.label = 1;
                if (HISPj7KHQ7.BsUTWEAMAI(false, r3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                C8255OooO0o0.Ooooo00("connectionManager");
                throw null;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((RoomDatabase$performClear$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
