package oOOO0O0O.o0Ooo0oo;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOoOO  reason: case insensitive filesystem */
public interface C5426OooOoOO {
    long getAccessTime();

    int getHash();

    Object getKey();

    C5426OooOoOO getNext();

    C5426OooOoOO getNextInAccessQueue();

    C5426OooOoOO getNextInWriteQueue();

    C5426OooOoOO getPreviousInAccessQueue();

    C5426OooOoOO getPreviousInWriteQueue();

    C5417OooOOo0 getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(C5426OooOoOO oooOoOO);

    void setNextInWriteQueue(C5426OooOoOO oooOoOO);

    void setPreviousInAccessQueue(C5426OooOoOO oooOoOO);

    void setPreviousInWriteQueue(C5426OooOoOO oooOoOO);

    void setValueReference(C5417OooOOo0 oooOOo0);

    void setWriteTime(long j);
}
