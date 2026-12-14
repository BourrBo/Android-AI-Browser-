package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bu1 extends rz0 {
    public final aq0 b;
    public final cv3 c;

    public bu1(aq0 aq0Var, cv3 cv3Var) {
        super(new gh4(aq0Var, cv3Var));
        this.b = aq0Var;
        this.c = cv3Var;
    }

    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        zr5 zr5VarZ;
        xq3Var.getClass();
        aq0 aq0Var = this.b;
        uq3 uq3VarA = yi8.a(xq3Var, aq0Var);
        if (uq3VarA != null) {
            int i = rf1.a;
            if (!rf1.l(uq3VarA, cq0.m)) {
                uq3VarA = null;
            }
            if (uq3VarA != null && (zr5VarZ = uq3VarA.Z()) != null) {
                return zr5VarZ;
            }
        }
        String string = aq0Var.toString();
        String str = this.c.k;
        str.getClass();
        return xu1.c(vu1.K, string, str);
    }

    @Override // com.aibrowser.runtime.rz0
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.f());
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }
}
