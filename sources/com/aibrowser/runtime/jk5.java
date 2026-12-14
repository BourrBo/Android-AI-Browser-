package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jk5 {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final pb6 f;

    public jk5(long j, int i, int i2, int i3, int i4, pb6 pb6Var) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = pb6Var;
    }

    public final pk5 a(int i) {
        return new pk5(xt7.a(this.f, i), i, this.a);
    }

    public final q31 b() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return q31.l;
        }
        return i > i2 ? q31.k : q31.m;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.c;
    }

    public final qk5 e(int i, int i2) {
        return new qk5(a(i), a(i2), i > i2);
    }

    public final String toString() {
        pb6 pb6Var = this.f;
        int i = this.c;
        i55 i55VarA = xt7.a(pb6Var, i);
        int i2 = this.d;
        return "SelectionInfo(id=" + this.a + ", range=(" + i + "-" + i55VarA + "," + i2 + "-" + xt7.a(pb6Var, i2) + "), prevOffset=" + this.e + ")";
    }
}
