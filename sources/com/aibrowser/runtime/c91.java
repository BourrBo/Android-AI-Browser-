package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c91 implements jm {
    public final o a;
    public final ji6 b;
    public final Object c;
    public final tm d;
    public final tm e;
    public final tm f;
    public final Object g;
    public final long h;

    public c91(d91 d91Var, ji6 ji6Var, Object obj, tm tmVar) {
        o oVar = new o(d91Var.a);
        this.a = oVar;
        this.b = ji6Var;
        this.c = obj;
        tm tmVar2 = (tm) ji6Var.a.A(obj);
        this.d = tmVar2;
        this.e = rl3.z(tmVar);
        k82 k82Var = ji6Var.b;
        tm tmVarC = (tm) oVar.o;
        if (tmVarC == null) {
            tmVarC = tmVar2.c();
            oVar.o = tmVarC;
        }
        int iB = tmVarC.b();
        int i = 0;
        while (true) {
            tm tmVar3 = (tm) oVar.o;
            if (i >= iB) {
                if (tmVar3 == null) {
                    qp2.m0("targetVector");
                    throw null;
                }
                this.g = k82Var.A(tmVar3);
                o oVar2 = this.a;
                tm tmVar4 = this.d;
                tm tmVarC2 = (tm) oVar2.n;
                if (tmVarC2 == null) {
                    tmVarC2 = tmVar4.c();
                    oVar2.n = tmVarC2;
                }
                int iB2 = tmVarC2.b();
                long jMax = 0;
                for (int i2 = 0; i2 < iB2; i2++) {
                    nv5 nv5Var = (nv5) oVar2.l;
                    tmVar4.getClass();
                    float fA = tmVar.a(i2);
                    q02 q02Var = (q02) nv5Var.l;
                    float[] fArr = rf.a;
                    jMax = Math.max(jMax, ((long) (Math.exp(rf.a(fA, q02Var.a * q02Var.b) / (((double) r02.a) - 1.0d)) * 1000.0d)) * 1000000);
                }
                this.h = jMax;
                tm tmVarZ = rl3.z(this.a.z(jMax, this.d, tmVar));
                this.f = tmVarZ;
                int iB3 = tmVarZ.b();
                for (int i3 = 0; i3 < iB3; i3++) {
                    tm tmVar5 = this.f;
                    float fA2 = tmVar5.a(i3);
                    this.a.getClass();
                    this.a.getClass();
                    tmVar5.e(i3, et2.n(fA2, -0.0f, 0.0f));
                }
                return;
            }
            if (tmVar3 == null) {
                qp2.m0("targetVector");
                throw null;
            }
            nv5 nv5Var2 = (nv5) oVar.l;
            float fA3 = tmVar2.a(i);
            float fA4 = tmVar.a(i);
            q02 q02Var2 = (q02) nv5Var2.l;
            float f = q02Var2.b;
            float f2 = q02Var2.a;
            float[] fArr2 = rf.a;
            double dA = rf.a(fA4, f2 * f);
            double d = r02.a;
            tmVar3.e(i, (Math.signum(fA4) * ((float) (Math.exp((d / (d - 1.0d)) * dA) * ((double) (f2 * f))))) + fA3);
            i++;
            oVar = oVar;
            iB = iB;
        }
    }

    @Override // com.aibrowser.runtime.jm
    public final boolean a() {
        return false;
    }

    @Override // com.aibrowser.runtime.jm
    public final long b() {
        return this.h;
    }

    @Override // com.aibrowser.runtime.jm
    public final ji6 c() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.jm
    public final tm d(long j) {
        if (e(j)) {
            return this.f;
        }
        return this.a.z(j, this.d, this.e);
    }

    @Override // com.aibrowser.runtime.jm
    public final Object f(long j) {
        if (e(j)) {
            return this.g;
        }
        k82 k82Var = this.b.b;
        o oVar = this.a;
        tm tmVarC = (tm) oVar.m;
        tm tmVar = this.d;
        if (tmVarC == null) {
            tmVarC = tmVar.c();
            oVar.m = tmVarC;
        }
        int iB = tmVarC.b();
        int i = 0;
        while (true) {
            tm tmVar2 = (tm) oVar.m;
            if (i >= iB) {
                if (tmVar2 != null) {
                    return k82Var.A(tmVar2);
                }
                qp2.m0("valueVector");
                throw null;
            }
            if (tmVar2 == null) {
                qp2.m0("valueVector");
                throw null;
            }
            nv5 nv5Var = (nv5) oVar.l;
            float fA = tmVar.a(i);
            long j2 = j / 1000000;
            p02 p02VarA = ((q02) nv5Var.l).a(this.e.a(i));
            long j3 = p02VarA.c;
            tmVar2.e(i, (Math.signum(p02VarA.a) * p02VarA.b * rf.b(j3 > 0 ? j2 / j3 : 1.0f).a) + fA);
            i++;
        }
    }

    @Override // com.aibrowser.runtime.jm
    public final Object g() {
        return this.g;
    }
}
