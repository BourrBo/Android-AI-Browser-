package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sl6 extends ft4 {
    public static final sl6 c = new sl6(tl6.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        return ((ql6) obj).k.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        rl6 rl6Var = (rl6) obj;
        rl6Var.getClass();
        long jP = kx0Var.E(this.b, i).p();
        rl6Var.b(rl6Var.d() + 1);
        long[] jArr = rl6Var.a;
        int i2 = rl6Var.b;
        rl6Var.b = i2 + 1;
        jArr[i2] = jP;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        long[] jArr = ((ql6) obj).k;
        rl6 rl6Var = new rl6();
        rl6Var.a = jArr;
        rl6Var.b = jArr.length;
        rl6Var.b(10);
        return rl6Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new ql6(new long[0]);
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        long[] jArr = ((ql6) obj).k;
        heVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            heVar.I(this.b, i2).L(jArr[i2]);
        }
    }
}
