package com.aibrowser.runtime;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class af5 extends jm1 implements s03, km5 {
    public final xx3 T;
    public ik3 U;
    public v1 V;
    public boolean W;
    public boolean X;
    public yr3 Y;
    public pf6 Z;
    public final la1 a0;
    public final hf5 b0;
    public final we5 c0;
    public final w32 d0;
    public final j01 e0;

    public af5(mf mfVar, a80 a80Var, la1 la1Var, gt3 gt3Var, c74 c74Var, bf5 bf5Var, boolean z, boolean z2) {
        super(be0.k, z, gt3Var, c74Var);
        this.T = new xx3();
        la1 la1Var2 = new la1(new d91(new nv5(ue5.c)));
        this.a0 = la1Var2;
        hf5 hf5Var = new hf5(bf5Var, mfVar, la1Var == null ? la1Var2 : la1Var, c74Var, z2, z1(), this, new xe5(this, (byte) 0));
        this.b0 = hf5Var;
        this.c0 = new we5(hf5Var, z);
        w32 w32Var = new w32(2, null, 10);
        e1(w32Var);
        this.d0 = w32Var;
        j01 j01Var = new j01(c74Var, hf5Var, z2, a80Var, new xe5(this, (byte) 1));
        e1(j01Var);
        this.e0 = j01Var;
        e1(new by3(this.c0, this.T));
        x70 x70Var = new x70();
        x70Var.y = j01Var;
        e1(x70Var);
    }

    public final void A1(mf mfVar, a80 a80Var, la1 la1Var, gt3 gt3Var, c74 c74Var, bf5 bf5Var, boolean z, boolean z2) {
        boolean z3;
        if (this.C != z) {
            this.c0.l = z;
            this.U = null;
            this.V = null;
            hw2.q(this);
        }
        if (la1Var == null) {
            la1Var = this.a0;
        }
        xx3 xx3VarZ1 = z1();
        hf5 hf5Var = this.b0;
        boolean z4 = true;
        if (qp2.o(hf5Var.a, bf5Var)) {
            z3 = false;
        } else {
            hf5Var.a = bf5Var;
            z3 = true;
        }
        hf5Var.b = mfVar;
        c74 c74Var2 = hf5Var.d;
        if (c74Var2 != c74Var) {
            hf5Var.d = c74Var;
            c74Var2 = c74Var;
            z3 = true;
        }
        if (hf5Var.e != z2) {
            hf5Var.e = z2;
        } else {
            z4 = z3;
        }
        hf5Var.c = la1Var;
        hf5Var.f = xx3VarZ1;
        j01 j01Var = this.e0;
        j01Var.y = c74Var;
        j01Var.A = z2;
        j01Var.B = a80Var;
        c74 c74Var3 = c74.k;
        if (c74Var2 != c74Var3) {
            c74Var3 = c74.l;
        }
        y1(be0.k, z, gt3Var, c74Var3, z4);
    }

    @Override // com.aibrowser.runtime.s03
    public final boolean F(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (this.C) {
            long jA = ko8.a(keyEvent);
            int i = m03.O;
            if ((m03.a(jA, ho8.m()) || m03.a(ko8.a(keyEvent), ho8.n())) && jo8.a(ko8.b(keyEvent), 2) && !ko8.d(keyEvent)) {
                boolean z = this.b0.d == c74.k;
                j01 j01Var = this.e0;
                if (z) {
                    int iF1 = (int) (j01Var.f1() & 4294967295L);
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(m03.a(ko8.a(keyEvent), ho8.n()) ? iF1 : -iF1)));
                } else {
                    int iF2 = (int) (j01Var.f1() >> 32);
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(m03.a(ko8.a(keyEvent), ho8.n()) ? iF2 : -iF2)) << 32);
                }
                qp2.U(S0(), null, null, new v1(this, jFloatToRawIntBits, null, (byte) 1), 3);
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        if (this.C && (this.U == null || this.V == null)) {
            this.U = new ik3(this, (byte) 2);
            this.V = new v1(this, null);
        }
        ik3 ik3Var = this.U;
        if (ik3Var != null) {
            yz2[] yz2VarArr = sm5.a;
            um5Var.a(gm5.d, new q2(null, ik3Var));
        }
        v1 v1Var = this.V;
        if (v1Var != null) {
            yz2[] yz2VarArr2 = sm5.a;
            um5Var.a(gm5.e, v1Var);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        yr3 yr3Var = this.Y;
        if (yr3Var != null) {
            yr3Var.c = t60.Q(this).I;
        }
        pf6 pf6Var = this.Z;
        if (pf6Var != null) {
            pf6Var.c = t60.Q(this).I;
        }
        if (this.x) {
            wc1 wc1Var = t60.Q(this).I;
            la1 la1Var = this.a0;
            la1Var.getClass();
            la1Var.a = new d91(new nv5(wc1Var));
        }
    }

    @Override // com.aibrowser.runtime.hc1, com.aibrowser.runtime.ep4
    public final void f() {
        J();
        yr3 yr3Var = this.Y;
        if (yr3Var != null) {
            yr3Var.c = t60.Q(this).I;
        }
        pf6 pf6Var = this.Z;
        if (pf6Var != null) {
            pf6Var.c = t60.Q(this).I;
        }
        J();
        if (this.x) {
            wc1 wc1Var = t60.Q(this).I;
            la1 la1Var = this.a0;
            la1Var.getClass();
            la1Var.a = new d91(new nv5(wc1Var));
        }
    }

    @Override // com.aibrowser.runtime.jm1
    public final Object i1(j7 j7Var, im1 im1Var) {
        hf5 hf5Var = this.b0;
        Object objG = hf5Var.g(qu3.l, new oa5(j7Var, hf5Var, (g11) null, (byte) 1), im1Var);
        return objG == e31.k ? objG : nm6.a;
    }

    @Override // com.aibrowser.runtime.s03
    public final boolean l(KeyEvent keyEvent) {
        return false;
    }

    @Override // com.aibrowser.runtime.jm1
    public final void o1(ql1 ql1Var) {
        if (this.x) {
            qp2.U(z1().c(), null, null, new r12(ql1Var, this, null, (byte) 13), 3);
        }
    }

    @Override // com.aibrowser.runtime.jm1, com.aibrowser.runtime.ep4
    public final void q0(to4 to4Var, uo4 uo4Var, long j) {
        int i;
        List list = to4Var.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((Boolean) this.B.A(new jp4(((ap4) list.get(i2)).i))).booleanValue()) {
                super.q0(to4Var, uo4Var, j);
                break;
            }
        }
        if (this.C) {
            if (this.K == null) {
                db2 db2Var = new db2(this);
                e1(db2Var);
                this.K = db2Var;
            }
            uo4 uo4Var2 = uo4.k;
            if (uo4Var == uo4Var2 && to4Var.f == 6) {
                if (!this.W) {
                    this.Y = new yr3(this.b0, new u95(ViewConfiguration.get(hf8.a(this).getContext()), (byte) 6), new ye5(2, this, af5.class, "onMouseWheelScrollStopped", "onMouseWheelScrollStopped-TH1AsA0(J)V", 4, (byte) 0), t60.Q(this).I);
                    this.W = true;
                }
                yr3 yr3Var = this.Y;
                if (yr3Var != null) {
                    yr3Var.h(S0());
                }
            }
            yr3 yr3Var2 = this.Y;
            if (yr3Var2 != null) {
                yr3Var2.g(to4Var, uo4Var, j);
            }
            if (uo4Var == uo4Var2 && ((i = to4Var.f) == 10 || i == 11 || i == 12)) {
                if (!this.X) {
                    this.Z = new pf6(this.b0, new ye5(2, this, af5.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4, (byte) 1), t60.Q(this).I);
                    this.X = true;
                }
                pf6 pf6Var = this.Z;
                if (pf6Var != null) {
                    pf6Var.f(S0());
                }
            }
            pf6 pf6Var2 = this.Z;
            if (pf6Var2 != null) {
                pf6Var2.e(to4Var, uo4Var, j);
            }
        }
    }

    public final xx3 z1() {
        return this.T;
    }
}
