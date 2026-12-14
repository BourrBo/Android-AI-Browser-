package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ij3 extends gj3 implements vl3 {
    public final qz3 E;
    public LinkedHashMap G;
    public bm3 I;
    public final pt3 J;
    public long F = 0;
    public final jj3 H = new jj3(this);

    public ij3(qz3 qz3Var) {
        this.E = qz3Var;
        pt3 pt3Var = u14.a;
        this.J = new pt3();
    }

    @Override // com.aibrowser.runtime.gj3
    public final bm3 A0() {
        bm3 bm3Var = this.I;
        if (bm3Var != null) {
            return bm3Var;
        }
        rl2.c("LookaheadDelegate has not been measured yet when measureResult is requested.");
        bv1.t();
        return null;
    }

    @Override // com.aibrowser.runtime.gj3
    public final gj3 D0() {
        qz3 qz3Var = this.E.G;
        if (qz3Var != null) {
            return qz3Var.W0();
        }
        return null;
    }

    @Override // com.aibrowser.runtime.gj3
    public final long E0() {
        return this.F;
    }

    @Override // com.aibrowser.runtime.um4, com.aibrowser.runtime.vl3
    public final Object J() {
        return this.E.J();
    }

    @Override // com.aibrowser.runtime.gj3
    public final void L0() {
        h0(this.F, 0.0f, null);
    }

    public final int N0(cb cbVar) {
        pt3 pt3Var = this.J;
        int iD = pt3Var.d(cbVar);
        if (iD >= 0) {
            return pt3Var.c[iD];
        }
        return Integer.MIN_VALUE;
    }

    public void O0() {
        A0().d();
    }

    public final void P0(long j) {
        if (!vn2.a(this.F, j)) {
            this.F = j;
            qz3 qz3Var = this.E;
            mj3 mj3Var = qz3Var.E.Q.q;
            if (mj3Var != null) {
                mj3Var.F0();
            }
            gj3.H0(qz3Var);
        }
        if (this.y) {
            return;
        }
        s0(A0());
    }

    public final long Q0(ij3 ij3Var, boolean z) {
        long jC = 0;
        while (!this.equals(ij3Var)) {
            if (!this.v || !z) {
                jC = vn2.c(jC, this.F);
            }
            qz3 qz3Var = this.E.G;
            qz3Var.getClass();
            this = qz3Var.W0();
            this.getClass();
        }
        return jC;
    }

    public final void R0(bm3 bm3Var) {
        LinkedHashMap linkedHashMap;
        if (bm3Var != null) {
            j0((((long) bm3Var.a()) & 4294967295L) | (((long) bm3Var.b()) << 32));
        } else {
            j0(0L);
        }
        if (!qp2.o(this.I, bm3Var) && bm3Var != null && ((((linkedHashMap = this.G) != null && !linkedHashMap.isEmpty()) || !bm3Var.c().isEmpty()) && !qp2.o(bm3Var.c(), this.G))) {
            mj3 mj3Var = this.E.E.Q.q;
            mj3Var.getClass();
            mj3Var.B.g();
            LinkedHashMap linkedHashMap2 = this.G;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.G = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(bm3Var.c());
        }
        this.I = bm3Var;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.E.a();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.E.e0();
    }

    @Override // com.aibrowser.runtime.jp2
    public final p53 getLayoutDirection() {
        return this.E.E.J;
    }

    @Override // com.aibrowser.runtime.um4
    public final void h0(long j, float f, k82 k82Var) {
        P0(j);
        if (this.x) {
            return;
        }
        O0();
    }

    @Override // com.aibrowser.runtime.gj3, com.aibrowser.runtime.jp2
    public final boolean i0() {
        return true;
    }

    @Override // com.aibrowser.runtime.gj3
    public final gj3 t0() {
        qz3 qz3Var = this.E.F;
        if (qz3Var != null) {
            return qz3Var.W0();
        }
        return null;
    }

    @Override // com.aibrowser.runtime.gj3
    public final o53 x0() {
        return this.H;
    }

    @Override // com.aibrowser.runtime.gj3
    public final boolean y0() {
        return this.I != null;
    }

    @Override // com.aibrowser.runtime.gj3
    public final i63 z0() {
        return this.E.E;
    }
}
