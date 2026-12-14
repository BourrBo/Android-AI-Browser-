package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ia6 implements i76 {
    public final m73 a;
    public int b = -1;
    public long c = 9205357640488583168L;
    public long d = 0;
    public kd2 e = kd2.m;
    public boolean f = true;
    public rk5 g = lr0.J;
    public final /* synthetic */ ra6 h;

    public ia6(ra6 ra6Var, m73 m73Var) {
        this.h = ra6Var;
        this.a = m73Var;
    }

    @Override // com.aibrowser.runtime.i76
    public final void a(long j, rk5 rk5Var) {
        ra6 ra6Var = this.h;
        boolean z = ra6Var.j;
        bg6 bg6Var = ra6Var.a;
        rb6 rb6Var = ra6Var.b;
        if (z) {
            ra6Var.C(this.e, j);
            ra6Var.y(false);
            ra6Var.r.setValue(ga6.l);
            this.c = j;
            this.d = 0L;
            ra6Var.w = -1;
            this.f = true;
            this.g = rk5Var;
            if (rb6Var.c() == null) {
                return;
            }
            if (rb6Var.f(j)) {
                if (bg6Var.d().m.length() == 0) {
                    return;
                }
                int iD = rb6Var.d(j, true);
                long jD = ra6Var.D(new l76(ra6Var.a.d(), zb6.b, null, null, null, null, null, 124), iD, iD, false, this.g, false, false, new xd2(0));
                bg6Var.j(jD);
                ra6Var.z(nc6.m);
                this.b = (int) (jD >> 32);
                return;
            }
            int iD2 = rb6Var.d(j, true);
            wd2 wd2Var = ra6Var.k;
            if (wd2Var != null) {
                ((tn4) wd2Var).a(0);
            }
            bg6Var.getClass();
            bg6Var.j(fo2.d(iD2, iD2));
            ra6Var.y(true);
            this.f = false;
            ra6Var.z(nc6.l);
        }
    }

    @Override // com.aibrowser.runtime.i76
    public final void b() {
        f();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ff A[PHI: r16
  0x00ff: PHI (r16v4 long) = (r16v3 long), (r16v5 long) binds: [B:60:0x0113, B:56:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.aibrowser.runtime.i76
    public final void e(long j) {
        int iIntValue;
        int iD;
        rk5 rk5Var;
        an anVar;
        long j2;
        ra6 ra6Var = this.h;
        boolean z = ra6Var.j;
        bg6 bg6Var = ra6Var.a;
        rb6 rb6Var = ra6Var.b;
        if (!z || rb6Var.c() == null || bg6Var.d().m.length() == 0) {
            return;
        }
        long jF = c34.f(this.d, j);
        this.d = jF;
        long jF2 = c34.f(this.c, jF);
        if (this.b >= 0 || rb6Var.f(jF2)) {
            pb6 pb6VarC = rb6Var.c();
            int length = (pb6VarC == null || (anVar = pb6VarC.a.a) == null) ? 0 : anVar.l.length();
            int i = this.b;
            Integer numValueOf = Integer.valueOf(i);
            if (i < 0 || i > length) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : rb6Var.d(this.c, false);
            iD = rb6Var.d(jF2, false);
            if (this.b < 0 && iIntValue == iD) {
                return;
            }
            rk5Var = this.g;
            ra6Var.z(nc6.m);
        } else {
            iIntValue = rb6Var.d(this.c, true);
            iD = rb6Var.d(jF2, true);
            rk5Var = iIntValue == iD ? lr0.J : this.g;
        }
        rk5 rk5Var2 = rk5Var;
        int i2 = iIntValue;
        int i3 = iD;
        long j3 = bg6Var.d().n;
        long jD = ra6Var.D(ra6Var.a.d(), i2, i3, false, rk5Var2, false, false, new xd2(9));
        if (this.b == -1 && !zb6.d(jD)) {
            this.b = (int) (jD >> 32);
        }
        if (zb6.h(jD)) {
            jD = fo2.d((int) (jD & 4294967295L), (int) (jD >> 32));
        }
        if (zb6.c(jD, j3)) {
            j2 = j3;
        } else {
            int i4 = (int) (jD >> 32);
            int i5 = (int) (j3 >> 32);
            kd2 kd2Var = kd2.l;
            if (i4 == i5 || ((int) (jD & 4294967295L)) != ((int) (j3 & 4294967295L))) {
                kd2 kd2Var2 = kd2.m;
                if (i4 == i5) {
                    j2 = j3;
                    if (((int) (jD & 4294967295L)) != ((int) (j2 & 4294967295L))) {
                        kd2Var = kd2Var2;
                    }
                } else {
                    j2 = j3;
                }
                if ((i4 + ((int) (jD & 4294967295L))) / 2.0f > (i5 + ((int) (j2 & 4294967295L))) / 2.0f) {
                    kd2Var = kd2Var2;
                }
            } else {
                j2 = j3;
            }
            this.e = kd2Var;
            this.f = false;
        }
        if (zb6.d(j2) || !zb6.d(jD)) {
            bg6Var.j(jD);
        }
        ra6Var.C(this.e, jF2);
    }

    public final void f() {
        if ((this.c & 9223372034707292159L) != 9205357640488583168L) {
            ra6 ra6Var = this.h;
            ra6Var.b();
            this.b = -1;
            this.c = 9205357640488583168L;
            this.d = 0L;
            ra6Var.w = -1;
            this.g = lr0.J;
            ra6Var.r.setValue(ga6.k);
            this.a.a();
            if (this.f) {
                ra6Var.t();
            }
        }
    }

    @Override // com.aibrowser.runtime.i76
    public final void onCancel() {
        f();
    }

    @Override // com.aibrowser.runtime.i76
    public final void c() {
    }

    @Override // com.aibrowser.runtime.i76
    public final void d() {
    }
}
