package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qb5 implements w35 {
    public nc5 k;
    public ub5 l;
    public String m;
    public Object n;
    public Object[] o;
    public tb5 p;
    public final ai q = new ai(this, 26);

    public qb5(nc5 nc5Var, ub5 ub5Var, String str, Object obj, Object[] objArr) {
        this.k = nc5Var;
        this.l = ub5Var;
        this.m = str;
        this.n = obj;
        this.o = objArr;
    }

    public final void a() {
        String strP;
        ub5 ub5Var = this.l;
        tb5 tb5Var = this.p;
        if (tb5Var != null) {
            zu3.h("entry(", tb5Var, ") is not null");
            return;
        }
        if (ub5Var != null) {
            ai aiVar = this.q;
            Object objA = aiVar.a();
            if (objA == null || ub5Var.c(objA)) {
                this.p = ub5Var.b(aiVar, this.m);
                return;
            }
            if (objA instanceof wv5) {
                wv5 wv5Var = (wv5) objA;
                if (wv5Var.c() == lr0.H || wv5Var.c() == hq3.q || wv5Var.c() == es3.q) {
                    strP = "MutableState containing " + wv5Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strP = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strP = ip2.p(objA);
            }
            throw new IllegalArgumentException(strP);
        }
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
        tb5 tb5Var = this.p;
        if (tb5Var != null) {
            ((kr) tb5Var).M();
        }
    }

    @Override // com.aibrowser.runtime.w35
    public final void e() {
        tb5 tb5Var = this.p;
        if (tb5Var != null) {
            ((kr) tb5Var).M();
        }
    }

    @Override // com.aibrowser.runtime.w35
    public final void f() {
        a();
    }
}
