package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.io.SerializedString;
import java.io.IOException;
import java.io.Serializable;
import oOOO0O0O.o0OOooO0.C4496eyd3OXAZgV;
import oOOO0O0O.o0OoOoO.C4738R7N8DF4OVS;
import oOOO0O0O.o0OoOoO.C4740cWbN6pumKk;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

public class DefaultPrettyPrinter implements C4738R7N8DF4OVS, Serializable {
    public static final SerializedString DEFAULT_ROOT_VALUE_SEPARATOR = new SerializedString(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    private static final long serialVersionUID = 1;
    protected C4496eyd3OXAZgV _arrayIndenter;
    protected transient int _nesting;
    protected C4496eyd3OXAZgV _objectIndenter;
    protected final C4740cWbN6pumKk _rootSeparator;
    protected boolean _spacesInObjectEntries;

    public static class FixedSpaceIndenter extends NopIndenter {
        public static final FixedSpaceIndenter instance = new FixedSpaceIndenter();

        public boolean isInline() {
            return true;
        }

        public void writeIndentation(C4741eyd3OXAZgV eyd3oxazgv, int i) throws IOException {
            eyd3oxazgv.OooOOoo(' ');
        }
    }

    public static class NopIndenter implements C4496eyd3OXAZgV, Serializable {
        public static final NopIndenter instance = new NopIndenter();

        public boolean isInline() {
            return true;
        }

        public void writeIndentation(C4741eyd3OXAZgV eyd3oxazgv, int i) throws IOException {
        }
    }

    public DefaultPrettyPrinter() {
        this((C4740cWbN6pumKk) DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    public DefaultPrettyPrinter _withSpaces(boolean z) {
        if (this._spacesInObjectEntries == z) {
            return this;
        }
        DefaultPrettyPrinter defaultPrettyPrinter = new DefaultPrettyPrinter(this);
        defaultPrettyPrinter._spacesInObjectEntries = z;
        return defaultPrettyPrinter;
    }

    public void beforeArrayValues(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        this._arrayIndenter.writeIndentation(eyd3oxazgv, this._nesting);
    }

    public void beforeObjectEntries(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        this._objectIndenter.writeIndentation(eyd3oxazgv, this._nesting);
    }

    public DefaultPrettyPrinter createInstance() {
        return new DefaultPrettyPrinter(this);
    }

    public void indentArraysWith(C4496eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            eyd3oxazgv = NopIndenter.instance;
        }
        this._arrayIndenter = eyd3oxazgv;
    }

    public void indentObjectsWith(C4496eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            eyd3oxazgv = NopIndenter.instance;
        }
        this._objectIndenter = eyd3oxazgv;
    }

    @Deprecated
    public void spacesInObjectEntries(boolean z) {
        this._spacesInObjectEntries = z;
    }

    public DefaultPrettyPrinter withArrayIndenter(C4496eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            eyd3oxazgv = NopIndenter.instance;
        }
        if (this._arrayIndenter == eyd3oxazgv) {
            return this;
        }
        DefaultPrettyPrinter defaultPrettyPrinter = new DefaultPrettyPrinter(this);
        defaultPrettyPrinter._arrayIndenter = eyd3oxazgv;
        return defaultPrettyPrinter;
    }

    public DefaultPrettyPrinter withObjectIndenter(C4496eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            eyd3oxazgv = NopIndenter.instance;
        }
        if (this._objectIndenter == eyd3oxazgv) {
            return this;
        }
        DefaultPrettyPrinter defaultPrettyPrinter = new DefaultPrettyPrinter(this);
        defaultPrettyPrinter._objectIndenter = eyd3oxazgv;
        return defaultPrettyPrinter;
    }

    public DefaultPrettyPrinter withRootSeparator(String str) {
        return withRootSeparator((C4740cWbN6pumKk) str == null ? null : new SerializedString(str));
    }

    public DefaultPrettyPrinter withSpacesInObjectEntries() {
        return _withSpaces(true);
    }

    public DefaultPrettyPrinter withoutSpacesInObjectEntries() {
        return _withSpaces(false);
    }

    public void writeArrayValueSeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        eyd3oxazgv.OooOOoo(',');
        this._arrayIndenter.writeIndentation(eyd3oxazgv, this._nesting);
    }

    public void writeEndArray(C4741eyd3OXAZgV eyd3oxazgv, int i) throws IOException {
        if (!this._arrayIndenter.isInline()) {
            this._nesting--;
        }
        if (i > 0) {
            this._arrayIndenter.writeIndentation(eyd3oxazgv, this._nesting);
        } else {
            eyd3oxazgv.OooOOoo(' ');
        }
        eyd3oxazgv.OooOOoo(']');
    }

    public void writeEndObject(C4741eyd3OXAZgV eyd3oxazgv, int i) throws IOException {
        if (!this._objectIndenter.isInline()) {
            this._nesting--;
        }
        if (i > 0) {
            this._objectIndenter.writeIndentation(eyd3oxazgv, this._nesting);
        } else {
            eyd3oxazgv.OooOOoo(' ');
        }
        eyd3oxazgv.OooOOoo('}');
    }

    public void writeObjectEntrySeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        eyd3oxazgv.OooOOoo(',');
        this._objectIndenter.writeIndentation(eyd3oxazgv, this._nesting);
    }

    public void writeObjectFieldValueSeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        if (this._spacesInObjectEntries) {
            eyd3oxazgv.OooOo0o(" : ");
        } else {
            eyd3oxazgv.OooOOoo(':');
        }
    }

    public void writeRootValueSeparator(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        C4740cWbN6pumKk cwbn6pumkk = this._rootSeparator;
        if (cwbn6pumkk != null) {
            eyd3oxazgv.OooOoOO(cwbn6pumkk);
        }
    }

    public void writeStartArray(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        if (!this._arrayIndenter.isInline()) {
            this._nesting++;
        }
        eyd3oxazgv.OooOOoo('[');
    }

    public void writeStartObject(C4741eyd3OXAZgV eyd3oxazgv) throws IOException {
        eyd3oxazgv.OooOOoo('{');
        if (!this._objectIndenter.isInline()) {
            this._nesting++;
        }
    }

    public DefaultPrettyPrinter(DefaultPrettyPrinter defaultPrettyPrinter) {
        this(defaultPrettyPrinter, defaultPrettyPrinter._rootSeparator);
    }

    public DefaultPrettyPrinter withRootSeparator(C4740cWbN6pumKk cwbn6pumkk) {
        C4740cWbN6pumKk cwbn6pumkk2 = this._rootSeparator;
        return (cwbn6pumkk2 == cwbn6pumkk || (cwbn6pumkk != null && cwbn6pumkk.equals(cwbn6pumkk2))) ? this : new DefaultPrettyPrinter(this, cwbn6pumkk);
    }

    public DefaultPrettyPrinter(DefaultPrettyPrinter defaultPrettyPrinter, C4740cWbN6pumKk cwbn6pumkk) {
        this._arrayIndenter = FixedSpaceIndenter.instance;
        this._objectIndenter = DefaultIndenter.SYSTEM_LINEFEED_INSTANCE;
        this._spacesInObjectEntries = true;
        this._arrayIndenter = defaultPrettyPrinter._arrayIndenter;
        this._objectIndenter = defaultPrettyPrinter._objectIndenter;
        this._spacesInObjectEntries = defaultPrettyPrinter._spacesInObjectEntries;
        this._nesting = defaultPrettyPrinter._nesting;
        this._rootSeparator = cwbn6pumkk;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DefaultPrettyPrinter(String str) {
        this((C4740cWbN6pumKk) str == null ? null : new SerializedString(str));
    }

    public DefaultPrettyPrinter(C4740cWbN6pumKk cwbn6pumkk) {
        this._arrayIndenter = FixedSpaceIndenter.instance;
        this._objectIndenter = DefaultIndenter.SYSTEM_LINEFEED_INSTANCE;
        this._spacesInObjectEntries = true;
        this._rootSeparator = cwbn6pumkk;
    }
}
