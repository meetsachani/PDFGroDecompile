package oOOO0O0O.oOo00Oo0;

public interface o0000 {
    long getExpirationTime();

    int getHash();

    Object getKey();

    o0000 getNext();

    o0000 getNextEvictable();

    o0000 getNextExpirable();

    o0000 getPreviousEvictable();

    o0000 getPreviousExpirable();

    o0000O0O getValueReference();

    void setExpirationTime(long j);

    void setNextEvictable(o0000 o0000);

    void setNextExpirable(o0000 o0000);

    void setPreviousEvictable(o0000 o0000);

    void setPreviousExpirable(o0000 o0000);

    void setValueReference(o0000O0O o0000o0o);
}
