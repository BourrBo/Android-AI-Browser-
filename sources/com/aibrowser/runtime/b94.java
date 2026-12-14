package com.aibrowser.runtime;

import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class b94 extends x84 {
    public void A(float f) {
        B(f, f, f, f);
    }

    public void B(float f, float f2, float f3, float f4) {
        rh0 rh0Var = new rh0();
        rh0Var.f0(new yh0(f));
        rh0Var.f0(new yh0(f2));
        rh0Var.f0(new yh0(f3));
        rh0Var.f0(new yh0(f4));
        this.k.z0(ci0.g4, rh0Var);
    }

    @Override // com.aibrowser.runtime.x84
    public void c(ga4 ga4Var) {
        u84 u84Var;
        xa4 xa4Var;
        ed4 ed4Var;
        qc4 qc4Var;
        pc4 pc4Var;
        pb4 pb4Var;
        db4 db4Var;
        s94 s94Var;
        if ("Caret".equals(l())) {
            s94Var = new s94(this, ga4Var);
        } else if ("FreeText".equals(l())) {
            db4Var = new db4(this, ga4Var);
            db4Var.g = 10.0f;
            db4Var.h = ci0.h2;
        } else if ("Ink".equals(l())) {
            pb4Var = new pb4(this, ga4Var);
        } else if ("Polygon".equals(l())) {
            pc4Var = new pc4(this, ga4Var);
        } else if ("PolyLine".equals(l())) {
            qc4Var = new qc4(this, ga4Var);
        } else if ("Sound".equals(l())) {
            ed4Var = new ed4(this, ga4Var);
        } else if ("FileAttachment".equals(l())) {
            xa4Var = new xa4(this, ga4Var);
        } else {
            u84Var = null;
        }
        if (u84Var == null) {
            u84Var = xa4Var;
            u84Var = ed4Var;
            u84Var = qc4Var;
            u84Var = pc4Var;
            u84Var = pb4Var;
            u84Var = db4Var;
            u84Var = s94Var;
            return;
        }
        u84Var = xa4Var;
        u84Var = ed4Var;
        u84Var = qc4Var;
        u84Var = pc4Var;
        u84Var = pb4Var;
        u84Var = db4Var;
        u84Var = s94Var;
        u84Var.g();
    }

    public j94 o() {
        vh0 vh0Var = (vh0) this.k.l0(ci0.T);
        if (vh0Var != null) {
            return new j94(vh0Var, (byte) 3);
        }
        return null;
    }

    public j94 p() {
        th0 th0VarL0 = this.k.l0(ci0.e0);
        if (th0VarL0 instanceof vh0) {
            return new j94((vh0) th0VarL0, (byte) 4);
        }
        return null;
    }

    public final float q() {
        return this.k.q0(ci0.j0, 1.0f);
    }

    public String r() {
        th0 th0VarL0 = this.k.l0(ci0.L2);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            if (rh0Var.k.size() >= 2) {
                return rh0Var.i0(1, "None");
            }
        }
        return "None";
    }

    public final float[][] s() {
        th0 th0VarL0 = this.k.l0(ci0.x2);
        if (!(th0VarL0 instanceof rh0)) {
            return (float[][]) Array.newInstance((Class<?>) Float.TYPE, 0, 0);
        }
        rh0 rh0Var = (rh0) th0VarL0;
        ArrayList arrayList = rh0Var.k;
        float[][] fArr = new float[arrayList.size()][];
        for (int i = 0; i < arrayList.size(); i++) {
            th0 th0VarJ0 = rh0Var.j0(i);
            if (th0VarJ0 instanceof rh0) {
                fArr[i] = ((rh0) th0VarJ0).n0();
            } else {
                fArr[i] = new float[0];
            }
        }
        return fArr;
    }

    public w94 u() {
        return g(ci0.k2);
    }

    public vc4 v() {
        th0 th0VarL0 = this.k.l0(ci0.g4);
        if (th0VarL0 instanceof rh0) {
            return new vc4((rh0) th0VarL0);
        }
        return null;
    }

    public float[] x() {
        th0 th0VarS0 = this.k.s0(ci0.g4);
        return th0VarS0 instanceof rh0 ? ((rh0) th0VarS0).n0() : new float[0];
    }

    public String y() {
        th0 th0VarL0 = this.k.l0(ci0.L2);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            if (rh0Var.k.size() >= 2) {
                return rh0Var.i0(0, "None");
            }
        }
        return "None";
    }

    public void z(vc4 vc4Var) {
        this.k.A0(ci0.g4, vc4Var);
    }
}
