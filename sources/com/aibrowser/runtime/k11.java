package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class k11 implements o82 {
    public final ClassLoader k;
    public final xj6 l;
    public final z72 m;
    public final m15 n;

    public k11(ClassLoader classLoader, xj6 xj6Var, z72 z72Var, m15 m15Var) {
        this.k = classLoader;
        this.l = xj6Var;
        this.m = z72Var;
        this.n = m15Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        v0 v0VarF;
        int iIntValue = ((Number) obj).intValue();
        q23 q23Var = (q23) obj2;
        q23Var.getClass();
        if (q23Var.equals(q23.c)) {
            return f03.c;
        }
        n23 n23Var = q23Var.b;
        if (n23Var != null) {
            v0VarF = wd8.f(n23Var, this.k, this.l, true, this.m == null ? null : new l11(new d2(this.n, (byte) 7), iIntValue, (byte) 0));
        } else {
            v0VarF = null;
        }
        s23 s23Var = q23Var.a;
        return new f03(v0VarF, s23Var != null ? wd8.h(s23Var) : null);
    }
}
