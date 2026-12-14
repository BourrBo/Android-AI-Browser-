package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum kn6 {
    /* JADX INFO: Fake field, exist only in values array */
    UBYTE(sc8.a("kotlin/UByte", false)),
    /* JADX INFO: Fake field, exist only in values array */
    USHORT(sc8.a("kotlin/UShort", false)),
    /* JADX INFO: Fake field, exist only in values array */
    UINT(sc8.a("kotlin/UInt", false)),
    /* JADX INFO: Fake field, exist only in values array */
    ULONG(sc8.a("kotlin/ULong", false));

    public final aq0 k;
    public final cv3 l;
    public final aq0 m;

    kn6(aq0 aq0Var) {
        this.k = aq0Var;
        cv3 cv3VarF = aq0Var.f();
        this.l = cv3VarF;
        this.m = new aq0(aq0Var.a, cv3.e(cv3VarF.b() + "Array"));
    }
}
