package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z33 extends r33 {
    public final j23 t;
    public final b73 u;
    public final b73 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z33(yy2 yy2Var, String str, Object obj, j23 j23Var, fy2 fy2Var) {
        super(yy2Var, str, obj, fy2Var);
        yy2Var.getClass();
        str.getClass();
        j23Var.getClass();
        fy2Var.getClass();
        this.t = j23Var;
        y33 y33Var = new y33(yy2Var, this);
        fc3 fc3Var = fc3.k;
        this.u = hw2.t(fc3Var, y33Var);
        this.v = hw2.t(fc3Var, new y33(this, yy2Var));
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new z33(yy2Var, this.n, dk0.k, this.t, fy2Var);
    }

    @Override // com.aibrowser.runtime.r33
    public final List W() {
        return this.t.g;
    }

    @Override // com.aibrowser.runtime.r33
    public final n23 X() {
        return this.t.d;
    }

    @Override // com.aibrowser.runtime.r33
    public final xw2 Y() {
        j23 j23Var = this.t;
        j23Var.getClass();
        xw2 xw2Var = an8.c(j23Var).a;
        if (xw2Var != null) {
            return xw2Var;
        }
        bv1.y("No signature for function: ", this);
        return null;
    }

    @Override // com.aibrowser.runtime.r33
    public final xj6 Z() {
        return (xj6) this.u.getValue();
    }

    @Override // com.aibrowser.runtime.r33
    public final List a0() {
        return this.t.f;
    }

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        yz2[] yz2VarArr = dz.a;
        j23 j23Var = this.t;
        j23Var.getClass();
        return wd8.i((qt6) dz.h.y(dz.a[22], j23Var));
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return this.t.b;
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        yz2[] yz2VarArr = dz.a;
        j23 j23Var = this.t;
        j23Var.getClass();
        return dz.n.I(dz.a[29], j23Var);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        yz2[] yz2VarArr = dz.a;
        j23 j23Var = this.t;
        j23Var.getClass();
        return dz.l.I(dz.a[26], j23Var);
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.v.getValue();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        yz2[] yz2VarArr = dz.a;
        j23 j23Var = this.t;
        j23Var.getClass();
        return dz.m.I(dz.a[28], j23Var);
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        yz2[] yz2VarArr = dz.a;
        j23 j23Var = this.t;
        j23Var.getClass();
        return (eq3) dz.i.y(dz.a[23], j23Var);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        yz2[] yz2VarArr = dz.a;
        j23 j23Var = this.t;
        j23Var.getClass();
        return dz.j.I(dz.a[24], j23Var);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        yz2[] yz2VarArr = dz.a;
        j23 j23Var = this.t;
        j23Var.getClass();
        return dz.k.I(dz.a[25], j23Var);
    }
}
