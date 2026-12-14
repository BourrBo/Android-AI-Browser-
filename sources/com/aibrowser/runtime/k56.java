package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k56 {
    public tx1[] a;
    public boolean b;
    public short c;
    public Object d;

    public k56 a() {
        if (!(((a45) this.d) != null)) {
            lw.n("execute parameter required");
            return null;
        }
        tx1[] tx1VarArr = this.a;
        boolean z = this.b;
        short s = this.c;
        k56 k56Var = new k56();
        k56Var.d = this;
        k56Var.a = tx1VarArr;
        boolean z2 = false;
        if (tx1VarArr != null && z) {
            z2 = true;
        }
        k56Var.b = z2;
        k56Var.c = s;
        return k56Var;
    }
}
