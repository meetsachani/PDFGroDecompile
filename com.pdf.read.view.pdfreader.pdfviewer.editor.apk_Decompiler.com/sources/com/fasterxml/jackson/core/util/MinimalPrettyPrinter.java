package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerationException;
import java.io.IOException;
import java.io.Serializable;
import oOOO0O0O.o0OoOoO.C4738R7N8DF4OVS;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

public class MinimalPrettyPrinter implements C4738R7N8DF4OVS, Serializable {
    public static final String DEFAULT_ROOT_VALUE_SEPARATOR = " ";
    private static final long serialVersionUID = 1;
    protected String _rootValueSeparator;

    public MinimalPrettyPrinter() {
        this(DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    public void beforeArrayValues(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
    }

    public void beforeObjectEntries(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
    }

    public void setRootValueSeparator(String str) {
        this._rootValueSeparator = str;
    }

    public void writeArrayValueSeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
        eyd3oxazgv.OooOOoo(',');
    }

    public void writeEndArray(C4741eyd3OXAZgV eyd3oxazgv, int i) throws IOException, JsonGenerationException {
        eyd3oxazgv.OooOOoo(']');
    }

    public void writeEndObject(C4741eyd3OXAZgV eyd3oxazgv, int i) throws IOException, JsonGenerationException {
        eyd3oxazgv.OooOOoo('}');
    }

    public void writeObjectEntrySeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
        eyd3oxazgv.OooOOoo(',');
    }

    public void writeObjectFieldValueSeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
        eyd3oxazgv.OooOOoo(':');
    }

    public void writeRootValueSeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
        String str = this._rootValueSeparator;
        if (str != null) {
            eyd3oxazgv.OooOo0o(str);
        }
    }

    public void writeStartArray(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
        eyd3oxazgv.OooOOoo('[');
    }

    public void writeStartObject(C4741eyd3OXAZgV eyd3oxazgv) throws IOException, JsonGenerationException {
        eyd3oxazgv.OooOOoo('{');
    }

    public MinimalPrettyPrinter(String str) {
        this._rootValueSeparator = str;
    }
}
