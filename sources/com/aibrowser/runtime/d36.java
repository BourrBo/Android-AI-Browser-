package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class d36 implements wc1, g11 {
    public final /* synthetic */ f36 k;
    public final jl0 l;
    public jl0 m;
    public uo4 n = uo4.l;
    public final /* synthetic */ f36 o;

    public d36(f36 f36Var, jl0 jl0Var) {
        this.o = f36Var;
        this.k = f36Var;
        this.l = jl0Var;
    }

    @Override // com.aibrowser.runtime.wc1
    public final int B0(float f) {
        return this.k.B0(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float E(long j) {
        return this.k.E(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long G0(long j) {
        return this.k.G0(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float J0(long j) {
        return this.k.J0(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long M(float f) {
        return this.k.M(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float S(int i) {
        return this.k.S(i);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float X(float f) {
        return f / this.k.a();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.k.a();
    }

    public final Object b(uo4 uo4Var, s10 s10Var) {
        jl0 jl0Var = new jl0(1, vp2.n(s10Var));
        jl0Var.t();
        this.n = uo4Var;
        this.m = jl0Var;
        return jl0Var.p();
    }

    public final long c() {
        f36 f36Var = this.o;
        long jG0 = f36Var.G0(t60.Q(f36Var).K.d());
        long j = f36Var.H;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jG0 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jG0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    public final as6 d() {
        return t60.Q(this.o).K;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, o82 o82Var, s10 s10Var) throws Throwable {
        a36 a36Var;
        Throwable th;
        vx5 vx5Var;
        jl0 jl0Var;
        if (s10Var instanceof a36) {
            a36Var = (a36) s10Var;
            int i = a36Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                a36Var.n = i - Integer.MIN_VALUE;
            } else {
                a36Var = new a36(this, s10Var);
            }
        } else {
            a36Var = new a36(this, s10Var);
        }
        Object objInvoke = a36Var.l;
        int i2 = a36Var.n;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vx5Var = a36Var.k;
            try {
                et2.M(objInvoke);
                vx5Var.a(hl0.l);
                return objInvoke;
            } catch (Throwable th2) {
                th = th2;
                vx5Var.a(hl0.l);
                throw th;
            }
        }
        et2.M(objInvoke);
        if (j <= 0 && (jl0Var = this.m) != null) {
            jl0Var.resumeWith(new a65(new vo4(j)));
        }
        vx5 vx5VarU = qp2.U(this.o.S0(), null, null, new b36(j, this, null), 3);
        try {
            a36Var.k = vx5VarU;
            a36Var.n = 1;
            objInvoke = o82Var.invoke(this, a36Var);
            Object obj = e31.k;
            if (objInvoke == obj) {
                return obj;
            }
            vx5Var = vx5VarU;
            vx5Var.a(hl0.l);
            return objInvoke;
        } catch (Throwable th3) {
            th = th3;
            vx5Var = vx5VarU;
            vx5Var.a(hl0.l);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.k.e0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, o82 o82Var, h11 h11Var) {
        c36 c36Var;
        if (h11Var instanceof c36) {
            c36Var = (c36) h11Var;
            int i = c36Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                c36Var.m = i - Integer.MIN_VALUE;
            } else {
                c36Var = new c36(this, h11Var);
            }
        } else {
            c36Var = new c36(this, h11Var);
        }
        Object obj = c36Var.k;
        int i2 = c36Var.m;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    et2.M(obj);
                    return obj;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
            c36Var.m = 1;
            Object objE = e(j, o82Var, c36Var);
            Object obj2 = e31.k;
            return objE == obj2 ? obj2 : objE;
        } catch (vo4 unused) {
            return null;
        }
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return iq1.k;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float m0(float f) {
        return this.k.a() * f;
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) throws ni1 {
        f36 f36Var = this.o;
        synchronized (f36Var.E) {
            f36Var.D.j(this);
        }
        this.l.resumeWith(obj);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long u(float f) {
        return this.k.u(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long v(long j) {
        return this.k.v(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final int w0(long j) {
        return this.k.w0(j);
    }
}
