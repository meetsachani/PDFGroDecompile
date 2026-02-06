package com.ping.comed.cache;

import oOOO0O0O.o0Ooo0oo.C5403OooO0OO;
import oOOO0O0O.oO00OOOo.C7302OooOOo0;
import oOOO0O0O.oO00OOOo.C7303OooOOoo;
import oOOO0O0O.oO00OOOo.OooO;
import oOOO0O0O.oO00OOOo.OooOO0O;
import oOOO0O0O.oO00OOOo.OooOOO0;

enum LocalCache$EntryFactory {
    STRONG {
        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            return new OooOOO0(k, i, oooO);
        }
    },
    STRONG_ACCESS {
        public <K, V> OooO copyEntry(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, OooO oooO2) {
            OooO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooO, oooO2);
            copyAccessEntry(oooO, copyEntry);
            return copyEntry;
        }

        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            OooOO0O oooOO0O = new OooOO0O(k, i, oooO, 0);
            oooOO0O.o0000o0 = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOO0O.o0000Oo = localCache$NullEntry;
            oooOO0O.o0000OoO = localCache$NullEntry;
            return oooOO0O;
        }
    },
    STRONG_WRITE {
        public <K, V> OooO copyEntry(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, OooO oooO2) {
            OooO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooO, oooO2);
            copyWriteEntry(oooO, copyEntry);
            return copyEntry;
        }

        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            OooOO0O oooOO0O = new OooOO0O(k, i, oooO, 1);
            oooOO0O.o0000o0 = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOO0O.o0000Oo = localCache$NullEntry;
            oooOO0O.o0000OoO = localCache$NullEntry;
            return oooOO0O;
        }
    },
    STRONG_ACCESS_WRITE {
        public <K, V> OooO copyEntry(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, OooO oooO2) {
            OooO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooO, oooO2);
            copyAccessEntry(oooO, copyEntry);
            copyWriteEntry(oooO, copyEntry);
            return copyEntry;
        }

        /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO00OOOo.OooOO0o, oOOO0O0O.oO00OOOo.OooOOO0, oOOO0O0O.oO00OOOo.OooO] */
        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            ? oooOOO0 = new OooOOO0(k, i, oooO);
            oooOOO0.o0000Oo0 = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOO0.o0000Oo = localCache$NullEntry;
            oooOOO0.o0000o0 = localCache$NullEntry;
            oooOOO0.o0000o0o = Long.MAX_VALUE;
            oooOOO0.o0000OoO = localCache$NullEntry;
            oooOOO0.o0000o0O = localCache$NullEntry;
            return oooOOO0;
        }
    },
    WEAK {
        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            return new C7303OooOOoo(i, k, localCache$Segment.keyReferenceQueue, oooO);
        }
    },
    WEAK_ACCESS {
        public <K, V> OooO copyEntry(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, OooO oooO2) {
            OooO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooO, oooO2);
            copyAccessEntry(oooO, copyEntry);
            return copyEntry;
        }

        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            C7302OooOOo0 oooOOo0 = new C7302OooOOo0(localCache$Segment.keyReferenceQueue, k, i, oooO, 0);
            oooOOo0.o0000OoO = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOo0.o0000Oo0 = localCache$NullEntry;
            oooOOo0.o0000Oo = localCache$NullEntry;
            return oooOOo0;
        }
    },
    WEAK_WRITE {
        public <K, V> OooO copyEntry(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, OooO oooO2) {
            OooO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooO, oooO2);
            copyWriteEntry(oooO, copyEntry);
            return copyEntry;
        }

        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            C7302OooOOo0 oooOOo0 = new C7302OooOOo0(localCache$Segment.keyReferenceQueue, k, i, oooO, 1);
            oooOOo0.o0000OoO = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOo0.o0000Oo0 = localCache$NullEntry;
            oooOOo0.o0000Oo = localCache$NullEntry;
            return oooOOo0;
        }
    },
    WEAK_ACCESS_WRITE {
        public <K, V> OooO copyEntry(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, OooO oooO2) {
            OooO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooO, oooO2);
            copyAccessEntry(oooO, copyEntry);
            copyWriteEntry(oooO, copyEntry);
            return copyEntry;
        }

        /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00OOOo.OooOOoo, oOOO0O0O.oO00OOOo.OooO, oOOO0O0O.oO00OOOo.OooOOo] */
        public <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO) {
            ? oooOOoo = new C7303OooOOoo(i, k, localCache$Segment.keyReferenceQueue, oooO);
            oooOOoo.o0000OOo = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOoo.o0000Oo0 = localCache$NullEntry;
            oooOOoo.o0000OoO = localCache$NullEntry;
            oooOOoo.o0000o0O = Long.MAX_VALUE;
            oooOOoo.o0000Oo = localCache$NullEntry;
            oooOOoo.o0000o0 = localCache$NullEntry;
            return oooOOoo;
        }
    };
    
    static final int ACCESS_MASK = 1;
    static final int WEAK_MASK = 4;
    static final int WRITE_MASK = 2;
    static final LocalCache$EntryFactory[] factories = null;

    static {
        AnonymousClass1 r0;
        AnonymousClass2 r1;
        AnonymousClass3 r3;
        AnonymousClass4 r5;
        AnonymousClass5 r7;
        AnonymousClass6 r9;
        AnonymousClass7 r11;
        AnonymousClass8 r13;
        factories = new LocalCache$EntryFactory[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    public static LocalCache$EntryFactory getFactory(LocalCache$Strength localCache$Strength, boolean z, boolean z2) {
        char c = 0;
        char c2 = localCache$Strength == LocalCache$Strength.WEAK ? (char) 4 : 0;
        if (z2) {
            c = 2;
        }
        return factories[c2 | z | c];
    }

    public <K, V> void copyAccessEntry(OooO oooO, OooO oooO2) {
        oooO2.setAccessTime(oooO.getAccessTime());
        OooO previousInAccessQueue = oooO.getPreviousInAccessQueue();
        C5403OooO0OO oooO0OO = R7N8DF4OVS.o000O0O;
        previousInAccessQueue.setNextInAccessQueue(oooO2);
        oooO2.setPreviousInAccessQueue(previousInAccessQueue);
        OooO nextInAccessQueue = oooO.getNextInAccessQueue();
        oooO2.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(oooO2);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        oooO.setNextInAccessQueue(localCache$NullEntry);
        oooO.setPreviousInAccessQueue(localCache$NullEntry);
    }

    public <K, V> OooO copyEntry(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, OooO oooO2) {
        return newEntry(localCache$Segment, oooO.getKey(), oooO.getHash(), oooO2);
    }

    public <K, V> void copyWriteEntry(OooO oooO, OooO oooO2) {
        oooO2.setWriteTime(oooO.getWriteTime());
        OooO previousInWriteQueue = oooO.getPreviousInWriteQueue();
        C5403OooO0OO oooO0OO = R7N8DF4OVS.o000O0O;
        previousInWriteQueue.setNextInWriteQueue(oooO2);
        oooO2.setPreviousInWriteQueue(previousInWriteQueue);
        OooO nextInWriteQueue = oooO.getNextInWriteQueue();
        oooO2.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(oooO2);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        oooO.setNextInWriteQueue(localCache$NullEntry);
        oooO.setPreviousInWriteQueue(localCache$NullEntry);
    }

    public abstract <K, V> OooO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, OooO oooO);
}
