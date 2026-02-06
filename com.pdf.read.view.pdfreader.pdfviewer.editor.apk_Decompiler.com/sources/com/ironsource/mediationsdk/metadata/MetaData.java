package com.ironsource.mediationsdk.metadata;

import java.util.ArrayList;
import java.util.List;

public class MetaData {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f4965b;
    private List<MetaDataValueTypes> c;

    public enum MetaDataValueTypes {
        META_DATA_VALUE_STRING,
        META_DATA_VALUE_BOOLEAN,
        META_DATA_VALUE_INT,
        META_DATA_VALUE_LONG,
        META_DATA_VALUE_DOUBLE,
        META_DATA_VALUE_FLOAT
    }

    public MetaData(String str, List<String> list) {
        this.a = str;
        this.f4965b = list;
        this.c = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            this.c.add(MetaDataValueTypes.META_DATA_VALUE_STRING);
        }
    }

    public String getMetaDataKey() {
        return this.a;
    }

    public List<String> getMetaDataValue() {
        return this.f4965b;
    }

    public List<MetaDataValueTypes> getMetaDataValueType() {
        return this.c;
    }

    public MetaData(String str, List<String> list, List<MetaDataValueTypes> list2) {
        this.a = str;
        this.f4965b = list;
        this.c = list2;
    }
}
