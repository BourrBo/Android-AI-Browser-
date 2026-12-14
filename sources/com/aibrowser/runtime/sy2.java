package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sy2 extends rz0 {
    public sy2(aq0 aq0Var, int i) {
        super(new qy2(new dq0(aq0Var, i)));
    }

    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        s43 s43VarC;
        xq3Var.getClass();
        ui6.l.getClass();
        ui6 ui6Var = ui6.m;
        y23 y23VarF = xq3Var.f();
        y23VarF.getClass();
        uq3 uq3VarJ = y23VarF.j(dy5.Q.i());
        Object obj = this.a;
        ry2 ry2Var = (ry2) obj;
        if (ry2Var instanceof py2) {
            s43VarC = ((py2) obj).a;
        } else {
            if (!(ry2Var instanceof qy2)) {
                bv1.p();
                return null;
            }
            dq0 dq0Var = ((qy2) obj).a;
            aq0 aq0Var = dq0Var.a;
            int i = dq0Var.b;
            uq3 uq3VarA = yi8.a(xq3Var, aq0Var);
            if (uq3VarA == null) {
                s43VarC = xu1.c(vu1.n, aq0Var.toString(), String.valueOf(i));
            } else {
                zr5 zr5VarZ = uq3VarA.Z();
                zr5VarZ.getClass();
                s43 s43VarK = u98.k(zr5VarZ);
                for (int i2 = 0; i2 < i; i2++) {
                    s43VarK = xq3Var.f().h(s43VarK);
                }
                s43VarC = s43VarK;
            }
        }
        return yo8.b(ui6Var, uq3VarJ, qp2.V(new jy5(s43VarC)));
    }
}
