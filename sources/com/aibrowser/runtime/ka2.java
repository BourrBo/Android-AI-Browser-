package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ka2 implements Cloneable {
    public final ra2 k;
    public ra2 l;

    public ka2(ra2 ra2Var) {
        this.k = ra2Var;
        if (ra2Var.g()) {
            lw.n("Default instance must be immutable.");
            throw null;
        }
        this.l = ra2Var.i();
    }

    public final ra2 a() {
        ra2 ra2VarC = c();
        ra2VarC.getClass();
        if (ra2.f(ra2VarC, true)) {
            return ra2VarC;
        }
        throw new jm6();
    }

    public final ra2 c() {
        boolean zG = this.l.g();
        ra2 ra2Var = this.l;
        if (!zG) {
            return ra2Var;
        }
        ra2Var.getClass();
        lx4 lx4Var = lx4.c;
        lx4Var.getClass();
        lx4Var.a(ra2Var.getClass()).c(ra2Var);
        ra2Var.h();
        return this.l;
    }

    public final Object clone() {
        ka2 ka2Var = (ka2) this.k.c(5);
        ka2Var.l = c();
        return ka2Var;
    }

    public final void d() {
        if (this.l.g()) {
            return;
        }
        ra2 ra2VarI = this.k.i();
        ra2 ra2Var = this.l;
        lx4 lx4Var = lx4.c;
        lx4Var.getClass();
        lx4Var.a(ra2VarI.getClass()).b(ra2VarI, ra2Var);
        this.l = ra2VarI;
    }
}
