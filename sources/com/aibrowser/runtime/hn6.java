package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hn6 extends q0 {
    public final pu4 a;
    public final boolean b;
    public final byte c;
    public final String d;
    public final Integer e;
    public final g34 f;
    public final int g;

    /* JADX WARN: Multi-variable type inference failed */
    public hn6(pu4 pu4Var, int i, int i2, g34 g34Var, int i3) {
        int i4;
        String str = pu4Var.l;
        Integer num = (i3 & 16) != 0 ? null : 0;
        g34Var = (i3 & 32) != 0 ? null : g34Var;
        str.getClass();
        this.a = pu4Var;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = num;
        this.f = g34Var;
        if (i2 < 10) {
            i4 = 1;
        } else if (i2 < 100) {
            i4 = 2;
        } else {
            if (i2 >= 1000) {
                lw.n(ps4.i("Max value ", i2, " is too large"));
                throw null;
            }
            i4 = 3;
        }
        this.g = i4;
    }

    @Override // com.aibrowser.runtime.q0
    public final pu4 a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.q0
    public final Object b() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.q0
    public final String c() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.q0
    public final g34 d() {
        return this.f;
    }
}
