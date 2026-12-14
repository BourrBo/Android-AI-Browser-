package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class sn implements k82 {
    public final /* synthetic */ byte k;
    public final y23 l;

    public /* synthetic */ sn(y23 y23Var, byte b) {
        this.k = b;
        this.l = y23Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        y23 y23Var = this.l;
        switch (b) {
            case 0:
                xq3 xq3Var = (xq3) obj;
                xq3Var.getClass();
                return xq3Var.f().h(y23Var.v());
            default:
                cv3 cv3Var = (cv3) obj;
                yq3 yq3VarL = y23Var.l();
                c62 c62Var = ey5.k;
                xb3 xb3Var = yq3VarL.N(c62Var).q;
                if (xb3Var == null) {
                    y23.a(11);
                    throw null;
                }
                pq0 pq0VarB = xb3Var.b(cv3Var, ez3.k);
                if (pq0VarB == null) {
                    lw.x("Built-in class ", c62Var.a(cv3Var), " is not found");
                    return null;
                }
                if (pq0VarB instanceof uq3) {
                    return (uq3) pq0VarB;
                }
                throw new AssertionError("Must be a class descriptor " + cv3Var + ", but was " + pq0VarB);
        }
    }
}
