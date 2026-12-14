package com.aibrowser.runtime;

import android.view.autofill.AutofillValue;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class q21 extends ic1 implements km5 {
    public yf6 A;
    public bb6 B;
    public uc3 C;
    public boolean D;
    public boolean E;
    public k34 F;
    public y96 G;
    public rj2 H;
    public o32 I;

    public static void h1(uc3 uc3Var, String str, boolean z) throws IOException {
        if (z) {
            kb6 kb6Var = uc3Var.e;
            x11 x11Var = uc3Var.v;
            if (kb6Var == null) {
                int length = str.length();
                x11Var.A(new bb6(4, fo2.d(length, length), str));
            } else {
                bb6 bb6VarF = uc3Var.d.f(qp2.W(new qc1(), new pt0(1, str)));
                kb6Var.c(null, bb6VarF);
                x11Var.A(bb6VarF);
            }
        }
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean L0() {
        return true;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        boolean z = this.E;
        sm5.k(um5Var, this.B.a);
        sm5.i(um5Var, this.A.a);
        long j = this.B.b;
        tm5 tm5Var = rm5.H;
        yz2[] yz2VarArr = sm5.a;
        yz2 yz2Var = yz2VarArr[20];
        zb6 zb6Var = new zb6(j);
        tm5Var.getClass();
        um5Var.a(tm5Var, zb6Var);
        sm5.f(um5Var, lr0.B);
        sm5.j(um5Var, new pf(AutofillValue.forText(d98.c(this.B.a))));
        byte b = 0;
        sm5.c(um5Var, new p21(this, b));
        int i = this.H.d;
        byte b2 = 4;
        byte b3 = 6;
        if (i == 6) {
            v01.a.getClass();
            sm5.h(um5Var, u01.a());
        } else if (i == 7 || i == 8) {
            v01.a.getClass();
            sm5.h(um5Var, u01.b());
        } else if (i == 4) {
            v01.a.getClass();
            sm5.h(um5Var, u01.c());
        }
        boolean z2 = this.D;
        nm6 nm6Var = nm6.a;
        if (!z2) {
            um5Var.a(rm5.j, nm6Var);
        }
        if (z) {
            um5Var.a(rm5.N, nm6Var);
        }
        boolean z3 = this.D;
        tm5 tm5Var2 = rm5.Q;
        yz2 yz2Var2 = yz2VarArr[28];
        Boolean boolValueOf = Boolean.valueOf(z3);
        tm5Var2.getClass();
        um5Var.a(tm5Var2, boolValueOf);
        byte b4 = 1;
        sm5.a(um5Var, new p21(this, b4));
        byte b5 = 2;
        if (z3) {
            sm5.p(um5Var, new p21(this, b5));
            um5Var.a(gm5.o, new q2(null, new p21(this, um5Var)));
        }
        um5Var.a(gm5.j, new q2(null, new v5(this, (byte) 1)));
        sm5.d(um5Var, this.H.e, new o21(this, (byte) 5));
        um5Var.a(gm5.b, new q2(null, new o21(this, b3)));
        um5Var.a(gm5.c, new q2(null, new o21(this, b)));
        if (!zb6.d(this.B.b) && !z) {
            um5Var.a(gm5.q, new q2(null, new o21(this, b4)));
            if (this.D) {
                um5Var.a(gm5.r, new q2(null, new o21(this, b5)));
            }
        }
        if (this.D) {
            sm5.e(um5Var, new o21(this, b2));
        }
    }
}
