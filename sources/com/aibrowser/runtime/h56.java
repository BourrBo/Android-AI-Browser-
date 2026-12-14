package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class h56 implements jm {
    public final hq6 a;
    public final ji6 b;
    public Object c;
    public Object d;
    public tm e;
    public tm f;
    public final tm g;
    public long h;
    public tm i;

    public h56(nm nmVar, ji6 ji6Var, Object obj, Object obj2, tm tmVar) {
        this.a = nmVar.a(ji6Var);
        this.b = ji6Var;
        this.c = obj2;
        this.d = obj;
        this.e = (tm) ji6Var.a.A(obj);
        k82 k82Var = ji6Var.a;
        this.f = (tm) k82Var.A(obj2);
        this.g = tmVar != null ? rl3.z(tmVar) : ((tm) k82Var.A(obj)).c();
        this.h = -1L;
    }

    @Override // com.aibrowser.runtime.jm
    public final boolean a() {
        return this.a.a();
    }

    @Override // com.aibrowser.runtime.jm
    public final long b() {
        long j = this.h;
        if (j >= 0) {
            return j;
        }
        long jB = this.a.b(this.e, this.f, this.g);
        this.h = jB;
        return jB;
    }

    @Override // com.aibrowser.runtime.jm
    public final ji6 c() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.jm
    public final tm d(long j) {
        if (!e(j)) {
            return this.a.f(j, this.e, this.f, this.g);
        }
        tm tmVar = this.i;
        if (tmVar != null) {
            return tmVar;
        }
        tm tmVarD = this.a.d(this.e, this.f, this.g);
        this.i = tmVarD;
        return tmVarD;
    }

    @Override // com.aibrowser.runtime.jm
    public final Object f(long j) {
        if (e(j)) {
            return this.c;
        }
        tm tmVarC = this.a.c(j, this.e, this.f, this.g);
        int iB = tmVarC.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(tmVarC.a(i))) {
                wr4.b("AnimationVector cannot contain a NaN. " + tmVarC + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.A(tmVarC);
    }

    @Override // com.aibrowser.runtime.jm
    public final Object g() {
        return this.c;
    }

    public final void h(Object obj) {
        if (qp2.o(obj, this.d)) {
            return;
        }
        this.d = obj;
        this.e = (tm) this.b.a.A(obj);
        this.i = null;
        this.h = -1L;
    }

    public final void i(Object obj) {
        if (qp2.o(this.c, obj)) {
            return;
        }
        this.c = obj;
        this.f = (tm) this.b.a.A(obj);
        this.i = null;
        this.h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + r78.b(this) + " ms,animationSpec: " + this.a;
    }
}
