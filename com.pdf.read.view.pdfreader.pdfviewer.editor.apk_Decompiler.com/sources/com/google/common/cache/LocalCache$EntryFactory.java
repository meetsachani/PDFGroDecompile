package com.google.common.cache;

import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oo.C5413OooOOO0;
import oOOO0O0O.o0Ooo0oo.C5414OooOOOO;
import oOOO0O0O.o0Ooo0oo.C5416OooOOo;
import oOOO0O0O.o0Ooo0oo.C5421OooOo00;
import oOOO0O0O.o0Ooo0oo.C5426OooOoOO;

enum LocalCache$EntryFactory {
    STRONG {
        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            return new C5414OooOOOO(k, i, oooOoOO);
        }
    },
    STRONG_ACCESS {
        public <K, V> C5426OooOoOO copyEntry(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k) {
            C5426OooOoOO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooOoOO, oooOoOO2, k);
            copyAccessEntry(oooOoOO, copyEntry);
            return copyEntry;
        }

        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            C5413OooOOO0 oooOOO0 = new C5413OooOOO0(k, i, oooOoOO, 0);
            oooOOO0.o0000Oo = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOO0.o0000OoO = localCache$NullEntry;
            oooOOO0.o0000o0 = localCache$NullEntry;
            return oooOOO0;
        }
    },
    STRONG_WRITE {
        public <K, V> C5426OooOoOO copyEntry(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k) {
            C5426OooOoOO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooOoOO, oooOoOO2, k);
            copyWriteEntry(oooOoOO, copyEntry);
            return copyEntry;
        }

        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            C5413OooOOO0 oooOOO0 = new C5413OooOOO0(k, i, oooOoOO, 1);
            oooOOO0.o0000Oo = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOO0.o0000OoO = localCache$NullEntry;
            oooOOO0.o0000o0 = localCache$NullEntry;
            return oooOOO0;
        }
    },
    STRONG_ACCESS_WRITE {
        public <K, V> C5426OooOoOO copyEntry(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k) {
            C5426OooOoOO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooOoOO, oooOoOO2, k);
            copyAccessEntry(oooOoOO, copyEntry);
            copyWriteEntry(oooOoOO, copyEntry);
            return copyEntry;
        }

        /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0Ooo0oo.OooOOO, oOOO0O0O.o0Ooo0oo.OooOoOO, oOOO0O0O.o0Ooo0oo.OooOOOO] */
        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            ? oooOOOO = new C5414OooOOOO(k, i, oooOoOO);
            oooOOOO.o0000Oo0 = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOOO.o0000Oo = localCache$NullEntry;
            oooOOOO.o0000OoO = localCache$NullEntry;
            oooOOOO.o0000o0 = Long.MAX_VALUE;
            oooOOOO.o0000o0O = localCache$NullEntry;
            oooOOOO.o0000o0o = localCache$NullEntry;
            return oooOOOO;
        }
    },
    WEAK {
        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            return new C5421OooOo00(i, k, localCache$Segment.keyReferenceQueue, oooOoOO);
        }
    },
    WEAK_ACCESS {
        public <K, V> C5426OooOoOO copyEntry(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k) {
            C5426OooOoOO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooOoOO, oooOoOO2, k);
            copyAccessEntry(oooOoOO, copyEntry);
            return copyEntry;
        }

        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            C5416OooOOo oooOOo = new C5416OooOOo(localCache$Segment.keyReferenceQueue, k, i, oooOoOO, 0);
            oooOOo.o0000Oo0 = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOo.o0000Oo = localCache$NullEntry;
            oooOOo.o0000OoO = localCache$NullEntry;
            return oooOOo;
        }
    },
    WEAK_WRITE {
        public <K, V> C5426OooOoOO copyEntry(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k) {
            C5426OooOoOO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooOoOO, oooOoOO2, k);
            copyWriteEntry(oooOoOO, copyEntry);
            return copyEntry;
        }

        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            C5416OooOOo oooOOo = new C5416OooOOo(localCache$Segment.keyReferenceQueue, k, i, oooOoOO, 1);
            oooOOo.o0000Oo0 = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOOo.o0000Oo = localCache$NullEntry;
            oooOOo.o0000OoO = localCache$NullEntry;
            return oooOOo;
        }
    },
    WEAK_ACCESS_WRITE {
        public <K, V> C5426OooOoOO copyEntry(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k) {
            C5426OooOoOO copyEntry = LocalCache$EntryFactory.super.copyEntry(localCache$Segment, oooOoOO, oooOoOO2, k);
            copyAccessEntry(oooOoOO, copyEntry);
            copyWriteEntry(oooOoOO, copyEntry);
            return copyEntry;
        }

        /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo0oo.OooOo00, oOOO0O0O.o0Ooo0oo.OooOoOO, oOOO0O0O.o0Ooo0oo.OooOOoo] */
        public <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO) {
            ? oooOo00 = new C5421OooOo00(i, k, localCache$Segment.keyReferenceQueue, oooOoOO);
            oooOo00.o0000OOo = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            oooOo00.o0000Oo0 = localCache$NullEntry;
            oooOo00.o0000Oo = localCache$NullEntry;
            oooOo00.o0000OoO = Long.MAX_VALUE;
            oooOo00.o0000o0 = localCache$NullEntry;
            oooOo00.o0000o0O = localCache$NullEntry;
            return oooOo00;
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
        boolean z3 = (localCache$Strength == LocalCache$Strength.WEAK ? (char) 4 : 0) | z;
        if (z2) {
            c = 2;
        }
        return factories[z3 | c];
    }

    public <K, V> void copyAccessEntry(C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2) {
        oooOoOO2.setAccessTime(oooOoOO.getAccessTime());
        C5426OooOoOO previousInAccessQueue = oooOoOO.getPreviousInAccessQueue();
        Logger logger = R7N8DF4OVS.o000O0O;
        previousInAccessQueue.setNextInAccessQueue(oooOoOO2);
        oooOoOO2.setPreviousInAccessQueue(previousInAccessQueue);
        C5426OooOoOO nextInAccessQueue = oooOoOO.getNextInAccessQueue();
        oooOoOO2.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(oooOoOO2);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        oooOoOO.setNextInAccessQueue(localCache$NullEntry);
        oooOoOO.setPreviousInAccessQueue(localCache$NullEntry);
    }

    public <K, V> C5426OooOoOO copyEntry(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k) {
        return newEntry(localCache$Segment, k, oooOoOO.getHash(), oooOoOO2);
    }

    public <K, V> void copyWriteEntry(C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2) {
        oooOoOO2.setWriteTime(oooOoOO.getWriteTime());
        C5426OooOoOO previousInWriteQueue = oooOoOO.getPreviousInWriteQueue();
        Logger logger = R7N8DF4OVS.o000O0O;
        previousInWriteQueue.setNextInWriteQueue(oooOoOO2);
        oooOoOO2.setPreviousInWriteQueue(previousInWriteQueue);
        C5426OooOoOO nextInWriteQueue = oooOoOO.getNextInWriteQueue();
        oooOoOO2.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(oooOoOO2);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        oooOoOO.setNextInWriteQueue(localCache$NullEntry);
        oooOoOO.setPreviousInWriteQueue(localCache$NullEntry);
    }

    public abstract <K, V> C5426OooOoOO newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i, C5426OooOoOO oooOoOO);
}
