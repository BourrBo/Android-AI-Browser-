package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class y33 implements z72 {
    public final /* synthetic */ byte k = 0;
    public final z33 l;
    public final yy2 m;

    public y33(yy2 yy2Var, z33 z33Var) {
        this.m = yy2Var;
        this.l = z33Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        yy2 yy2Var = this.m;
        z33 z33Var = this.l;
        switch (b) {
            case 0:
                oy2 oy2Var = yy2Var instanceof oy2 ? (oy2) yy2Var : null;
                xj6 xj6VarD = oy2Var != null ? ((ky2) oy2Var.m.getValue()).d() : null;
                xj6 xj6Var = xj6.d;
                return m98.a(z33Var.t.c, xj6VarD, z33Var, p15.d(yy2Var.a()));
            default:
                n23 n23Var = z33Var.t.h;
                if (n23Var != null) {
                    return wd8.g(n23Var, p15.d(yy2Var.a()), z33Var.Z(), new nz2(z33Var, (byte) 4), 4);
                }
                qp2.m0("returnType");
                throw null;
        }
    }

    public y33(z33 z33Var, yy2 yy2Var) {
        this.l = z33Var;
        this.m = yy2Var;
    }
}
