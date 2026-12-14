package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kw1 extends l1 {
    public final ak0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw1(ak0 ak0Var, s43 s43Var) {
        super(s43Var);
        if (s43Var == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.l = ak0Var;
    }

    public final String toString() {
        return getType() + ": Ext {" + this.l + "}";
    }
}
