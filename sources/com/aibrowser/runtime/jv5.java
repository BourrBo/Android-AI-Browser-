package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jv5 {
    public pv5 a;
    public long b;
    public boolean c;
    public int d;

    public jv5(long j, pv5 pv5Var) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = pv5Var;
        this.b = j;
        so5 so5Var = sv5.a;
        if (j != 0) {
            pv5 pv5VarD = d();
            long j2 = pv5VarD.m;
            long[] jArr = pv5VarD.n;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = pv5VarD.l;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = pv5VarD.k;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (sv5.c) {
                iA = sv5.f.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(jv5 jv5Var) {
        sv5.b.F(jv5Var);
    }

    public final void a() {
        synchronized (sv5.c) {
            b();
            p();
        }
    }

    public void b() {
        sv5.d = sv5.d.b(g());
    }

    public abstract void c();

    public pv5 d() {
        return this.a;
    }

    public abstract k82 e();

    public boolean f() {
        return false;
    }

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public k82 i() {
        return null;
    }

    public final jv5 j() {
        kr krVar = sv5.b;
        jv5 jv5Var = (jv5) krVar.u();
        krVar.F(this);
        return jv5Var;
    }

    public void k() {
        kv7.a();
        throw null;
    }

    public void l() {
        kv7.a();
        throw null;
    }

    public void n(bz5 bz5Var) {
        so5 so5Var = sv5.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            sv5.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(pv5 pv5Var) {
        this.a = pv5Var;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract jv5 u(k82 k82Var);

    public void m() {
    }
}
