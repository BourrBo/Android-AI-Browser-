package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p33 extends r33 {
    public final d23 t;
    public final b73 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p33(yy2 yy2Var, String str, Object obj, d23 d23Var) {
        super(yy2Var, str, obj, fy2.j);
        yy2Var.getClass();
        str.getClass();
        d23Var.getClass();
        this.t = d23Var;
        this.u = hw2.t(fc3.k, new qr2(yy2Var, (byte) 2));
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        if (!fy2Var.equals(fy2.j)) {
            zu3.o("Constructors cannot have fake overrides: ", this);
            return null;
        }
        return new p33(yy2Var, this.n, dk0.k, this.t);
    }

    @Override // com.aibrowser.runtime.r33
    public final xw2 Y() {
        d23 d23Var = this.t;
        d23Var.getClass();
        xw2 xw2Var = an8.b(d23Var).a;
        if (xw2Var != null) {
            return xw2Var;
        }
        bv1.y("No signature for constructor: ", this);
        return null;
    }

    @Override // com.aibrowser.runtime.r33
    public final List a0() {
        return this.t.b;
    }

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        yz2[] yz2VarArr = dz.a;
        d23 d23Var = this.t;
        d23Var.getClass();
        return wd8.i((qt6) dz.g.y(dz.a[17], d23Var));
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return "<init>";
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.u.getValue();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        return eq3.FINAL;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        return false;
    }
}
