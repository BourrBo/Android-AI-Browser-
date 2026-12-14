package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eg7 implements Cloneable {
    public final kg7 k;
    public kg7 l;

    public eg7(kg7 kg7Var) {
        this.k = kg7Var;
        if (kg7Var.g()) {
            lw.n("Default instance must be immutable.");
            throw null;
        }
        this.l = (kg7) kg7Var.i(4, null);
    }

    public final kg7 a() {
        kg7 kg7VarC = c();
        if (kg7.f(kg7VarC, true)) {
            return kg7VarC;
        }
        throw new oh7();
    }

    public kg7 c() {
        boolean zG = this.l.g();
        kg7 kg7Var = this.l;
        if (!zG) {
            return kg7Var;
        }
        kg7Var.getClass();
        gh7.c.a(kg7Var.getClass()).e(kg7Var);
        kg7Var.c();
        return this.l;
    }

    public final Object clone() {
        eg7 eg7Var = (eg7) this.k.i(5, null);
        eg7Var.l = c();
        return eg7Var;
    }

    public /* bridge */ nf7 d() {
        return c();
    }

    public final void e() {
        if (this.l.g()) {
            return;
        }
        f();
    }

    public void f() {
        kg7 kg7Var = (kg7) this.k.i(4, null);
        gh7.c.a(kg7Var.getClass()).d(kg7Var, this.l);
        this.l = kg7Var;
    }
}
