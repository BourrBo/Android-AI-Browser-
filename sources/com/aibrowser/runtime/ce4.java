package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ce4 extends fa4 {
    private final be4 l;

    public ce4(be4 be4Var) {
        this.l = be4Var;
    }

    private boolean g(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 != null;
        }
        return true ^ obj.equals(obj2);
    }

    private void i(Object obj, Object obj2) {
        if (g(obj, obj2)) {
            this.l.u(this);
        }
    }

    public String d() {
        return G().v0(ci0.C1);
    }

    public String e() {
        return G().u0(ci0.n3);
    }

    @Override // com.aibrowser.runtime.fa4
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        be4 be4Var = this.l;
        be4 be4Var2 = ((ce4) obj).l;
        if (be4Var == null) {
            if (be4Var2 != null) {
                return false;
            }
        } else if (!be4Var.equals(be4Var2)) {
            return false;
        }
        return true;
    }

    public th0 f() {
        return G().l0(ci0.f5);
    }

    public boolean h() {
        return G().g0(ci0.e2, null, false);
    }

    @Override // com.aibrowser.runtime.fa4
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        be4 be4Var = this.l;
        return iHashCode + (be4Var == null ? 0 : be4Var.hashCode());
    }

    public void k(String str) {
        i(d(), str);
        G().D0(ci0.C1, str);
    }

    public void l(boolean z) {
        i(Boolean.valueOf(h()), Boolean.valueOf(z));
        vh0 vh0VarG = G();
        ci0 ci0Var = ci0.e2;
        vh0VarG.getClass();
        vh0VarG.z0(ci0Var, z ? uh0.n : uh0.o);
    }

    public void n(String str) {
        i(e(), str);
        G().B0(ci0.n3, str);
    }

    public void o(th0 th0Var) {
        i(f(), th0Var);
        G().z0(ci0.f5, th0Var);
    }

    public String toString() {
        return "Name=" + e() + ", Value=" + f() + ", FormattedValue=" + d() + ", Hidden=" + h();
    }

    public ce4(vh0 vh0Var, be4 be4Var) {
        super(vh0Var);
        this.l = be4Var;
    }
}
