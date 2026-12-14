package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class j50 extends kq3 implements z53, km5 {
    public k82 y;

    public j50(k82 k82Var) {
        this.y = k82Var;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        bq5 bq5Var;
        boolean z;
        qz3 qz3VarO = t60.O(this, 2);
        if (qz3VarO.X) {
            bq5Var = qz3VarO.T;
            z = qz3VarO.W;
        } else {
            p65 p65Var = y75.F;
            if (p65Var == null) {
                y75.F = new p65();
            } else {
                p65Var.b();
            }
            p65 p65Var2 = y75.F;
            p65Var2.getClass();
            p65Var2.D = qz3VarO.E.I;
            p65Var2.B = fo2.D(qz3VarO.m);
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                this.y.A(p65Var2);
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                bq5Var = p65Var2.y;
                z = p65Var2.z;
            } catch (Throwable th) {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                throw th;
            }
        }
        if (z) {
            sm5.o(um5Var, bq5Var);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF = vl3Var.F(j);
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new i50(um4VarF, this, (byte) 0));
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean k() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.y + ")";
    }
}
