package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qd3 {
    public cd3 a;
    public ld3 b;

    public final void a(od3 od3Var, bd3 bd3Var) {
        cd3 cd3VarA = bd3Var.a();
        cd3 cd3Var = this.a;
        if (cd3VarA.compareTo(cd3Var) < 0) {
            cd3Var = cd3VarA;
        }
        this.a = cd3Var;
        this.b.b(od3Var, bd3Var);
        this.a = cd3VarA;
    }
}
