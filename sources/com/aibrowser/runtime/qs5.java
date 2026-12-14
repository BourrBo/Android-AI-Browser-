package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qs5 implements ml5 {
    public final boolean a;
    public final int b;
    public final int c;
    public final qk5 d;
    public final jk5 e;

    public qs5(boolean z, int i, int i2, qk5 qk5Var, jk5 jk5Var) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = qk5Var;
        this.e = jk5Var;
    }

    @Override // com.aibrowser.runtime.ml5
    public final boolean a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 b() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.ml5
    public final int c() {
        return 1;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 d(long j) {
        jk5 jk5Var = this.e;
        if (j == jk5Var.a) {
            return jk5Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.ml5
    public final qk5 e() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.ml5
    public final boolean f(ml5 ml5Var) {
        if (this.d == null || ml5Var == null || !(ml5Var instanceof qs5)) {
            return true;
        }
        qs5 qs5Var = (qs5) ml5Var;
        if (this.b != qs5Var.b || this.c != qs5Var.c || this.a != qs5Var.a) {
            return true;
        }
        jk5 jk5Var = qs5Var.e;
        jk5 jk5Var2 = this.e;
        return (jk5Var2.a == jk5Var.a && jk5Var2.c == jk5Var.c && jk5Var2.d == jk5Var.d) ? false : true;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 g() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.ml5
    public final int h() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 i() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.ml5
    public final q31 j() {
        int i = this.b;
        int i2 = this.c;
        if (i < i2) {
            return q31.l;
        }
        return i > i2 ? q31.k : this.e.b();
    }

    @Override // com.aibrowser.runtime.ml5
    public final lt3 k(qk5 qk5Var) {
        boolean z = qk5Var.c;
        pk5 pk5Var = qk5Var.b;
        pk5 pk5Var2 = qk5Var.a;
        if ((!z && pk5Var2.b > pk5Var.b) || (z && pk5Var2.b <= pk5Var.b)) {
            qk5Var = qk5.a(qk5Var, null, null, !z, 3);
        }
        long j = this.e.a;
        lt3 lt3Var = pi3.a;
        lt3 lt3Var2 = new lt3();
        lt3Var2.i(j, qk5Var);
        return lt3Var2;
    }

    @Override // com.aibrowser.runtime.ml5
    public final jk5 l() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.ml5
    public final int m() {
        return this.b;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.a + ", crossed=" + j() + ", info=\n\t" + this.e + ")";
    }

    @Override // com.aibrowser.runtime.ml5
    public final void n(pg2 pg2Var) {
    }
}
