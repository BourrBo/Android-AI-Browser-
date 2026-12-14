package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gg3 extends hg3 implements ld3 {
    public final l62 o;
    public final /* synthetic */ it3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg3(it3 it3Var, l62 l62Var, c24 c24Var) {
        super(it3Var, c24Var);
        this.p = it3Var;
        this.o = l62Var;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        l62 l62Var = this.o;
        cd3 cd3Var = l62Var.X.i;
        if (cd3Var == cd3.k) {
            it3.a("removeObserver");
            hg3 hg3Var = (hg3) this.p.b.c(this.k);
            if (hg3Var == null) {
                return;
            }
            hg3Var.c();
            hg3Var.a(false);
            return;
        }
        cd3 cd3Var2 = null;
        while (cd3Var2 != cd3Var) {
            a(e());
            cd3Var2 = cd3Var;
            cd3Var = l62Var.X.i;
        }
    }

    @Override // com.aibrowser.runtime.hg3
    public final void c() {
        this.o.X.f(this);
    }

    @Override // com.aibrowser.runtime.hg3
    public final boolean d(l62 l62Var) {
        return this.o == l62Var;
    }

    @Override // com.aibrowser.runtime.hg3
    public final boolean e() {
        return this.o.X.i.compareTo(cd3.n) >= 0;
    }
}
