package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v54 extends l64 {
    public static final v54 c = new v54(0, 3, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        d14 d14VarB;
        bu5 bu5Var = (bu5) zr0Var.c(1);
        t92 t92Var = (t92) zr0Var.c(0);
        rz1 rz1Var = (rz1) zr0Var.c(2);
        eu5 eu5VarE = bu5Var.e();
        if (m64Var != null) {
            try {
                d14VarB = be0.b(m64Var, eu5Var);
            } catch (Throwable th) {
                eu5VarE.e(false);
                throw th;
            }
        } else {
            d14VarB = null;
        }
        if (!rz1Var.c.U()) {
            ix0.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        rz1Var.b.T(dwVar, eu5VarE, v35Var, d14VarB);
        eu5VarE.e(true);
        eu5Var.d();
        t92Var.getClass();
        eu5Var.z(bu5Var, bu5Var.a(t92Var));
        eu5Var.j();
    }
}
