package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xa2 extends q0 {
    public final pu4 a;
    public final String b;
    public final Object c;

    public xa2(pu4 pu4Var, e91 e91Var, int i) {
        String str = pu4Var.l;
        e91Var = (i & 4) != 0 ? null : e91Var;
        str.getClass();
        this.a = pu4Var;
        this.b = str;
        this.c = e91Var;
    }

    @Override // com.aibrowser.runtime.q0
    public final pu4 a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.q0
    public final Object b() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.q0
    public final String c() {
        return this.b;
    }
}
