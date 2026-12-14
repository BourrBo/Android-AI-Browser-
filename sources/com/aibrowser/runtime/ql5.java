package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ql5 implements i76 {
    public long a = 9205357640488583168L;
    public long b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ rl5 d;

    public ql5(boolean z, rl5 rl5Var) {
        this.c = z;
        this.d = rl5Var;
    }

    @Override // com.aibrowser.runtime.i76
    public final void a(long j, rk5 rk5Var) {
        rl5 rl5Var = this.d;
        if (rl5Var.i() == null) {
            return;
        }
        qk5 qk5VarJ = rl5Var.j();
        qk5VarJ.getClass();
        boolean z = this.c;
        Object objE = rl5Var.k.c.e((z ? qk5VarJ.a : qk5VarJ.b).c);
        if (objE == null) {
            ul2.d("SelectionRegistrar should contain the current selection's selectableIds");
            bv1.t();
            return;
        }
        qs3 qs3Var = (qs3) objE;
        o53 o53VarC = qs3Var.c();
        if (o53VarC == null) {
            ul2.d("Current selectable should have layout coordinates.");
            bv1.t();
            return;
        }
        long jA = qs3Var.a(qk5VarJ, z);
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            return;
        }
        this.a = rl5Var.n().T(o53VarC, ll5.a(jA));
        this.b = 0L;
    }

    @Override // com.aibrowser.runtime.i76
    public final void b() {
        rl5 rl5Var = this.d;
        rl5Var.q(true);
        rl5Var.z.setValue(null);
        rl5Var.A.setValue(null);
    }

    @Override // com.aibrowser.runtime.i76
    public final void c() {
        rl5 rl5Var = this.d;
        rl5Var.q(true);
        rl5Var.z.setValue(null);
        rl5Var.A.setValue(null);
    }

    @Override // com.aibrowser.runtime.i76
    public final void d() {
        qk5 qk5VarJ;
        o53 o53VarC;
        boolean z = this.c;
        rl5 rl5Var = this.d;
        if ((z ? (c34) rl5Var.x.getValue() : (c34) rl5Var.y.getValue()) == null || (qk5VarJ = rl5Var.j()) == null) {
            return;
        }
        qs3 qs3VarD = rl5Var.d(z ? qk5VarJ.a : qk5VarJ.b);
        if (qs3VarD == null || (o53VarC = qs3VarD.c()) == null) {
            return;
        }
        long jA = qs3VarD.a(qk5VarJ, z);
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            return;
        }
        rl5Var.A.setValue(new c34(rl5Var.n().T(o53VarC, ll5.a(jA))));
        rl5Var.z.setValue(z ? kd2.l : kd2.m);
        rl5Var.q(false);
    }

    @Override // com.aibrowser.runtime.i76
    public final void e(long j) {
        rl5 rl5Var = this.d;
        if (rl5Var.i() == null) {
            return;
        }
        long jF = c34.f(this.b, j);
        this.b = jF;
        long jF2 = c34.f(this.a, jF);
        if (rl5Var.t(jF2, this.a, this.c, lr0.N)) {
            this.a = jF2;
            this.b = 0L;
        }
    }

    @Override // com.aibrowser.runtime.i76
    public final void onCancel() {
        rl5 rl5Var = this.d;
        rl5Var.q(true);
        rl5Var.z.setValue(null);
        rl5Var.A.setValue(null);
    }
}
