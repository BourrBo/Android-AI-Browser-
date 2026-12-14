package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hg6 implements uy5 {
    public final mg6 k;
    public k82 l;
    public k82 m;
    public final /* synthetic */ ig6 n;

    public hg6(ig6 ig6Var, mg6 mg6Var, k82 k82Var, k82 k82Var2) {
        this.n = ig6Var;
        this.k = mg6Var;
        this.l = k82Var;
        this.m = k82Var2;
    }

    public final void a(kg6 kg6Var, Object obj, tm tmVar) {
        Object objA = this.m.A(kg6Var.c());
        boolean zG = this.n.c.g();
        mg6 mg6Var = this.k;
        if (zG) {
            mg6Var.f(this.m.A(kg6Var.a()), objA, (mz1) this.l.A(kg6Var));
        } else {
            mg6Var.g(objA, (mz1) this.l.A(kg6Var), obj, tmVar);
        }
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        a(this.n.c.f(), null, null);
        return this.k.t.getValue();
    }
}
