package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ys4 implements wc1 {
    public final /* synthetic */ wc1 k;
    public boolean l;
    public boolean m;
    public final bv3 n = new bv3();

    public ys4(wc1 wc1Var) {
        this.k = wc1Var;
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
        return this.k.X(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.k.a();
    }

    public final void b() {
        this.m = true;
        bv3 bv3Var = this.n;
        if (bv3Var.f()) {
            bv3Var.b(null);
        }
    }

    public final void c() {
        this.l = true;
        bv3 bv3Var = this.n;
        if (bv3Var.f()) {
            bv3Var.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(h11 h11Var) {
        ws4 ws4Var;
        if (h11Var instanceof ws4) {
            ws4Var = (ws4) h11Var;
            int i = ws4Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                ws4Var.m = i - Integer.MIN_VALUE;
            } else {
                ws4Var = new ws4(this, h11Var);
            }
        } else {
            ws4Var = new ws4(this, h11Var);
        }
        Object obj = ws4Var.k;
        int i2 = ws4Var.m;
        if (i2 == 0) {
            et2.M(obj);
            ws4Var.m = 1;
            Object objA = this.n.a(ws4Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        this.l = false;
        this.m = false;
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(h11 h11Var) {
        xs4 xs4Var;
        if (h11Var instanceof xs4) {
            xs4Var = (xs4) h11Var;
            int i = xs4Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                xs4Var.m = i - Integer.MIN_VALUE;
            } else {
                xs4Var = new xs4(this, h11Var);
            }
        } else {
            xs4Var = new xs4(this, h11Var);
        }
        Object obj = xs4Var.k;
        int i2 = xs4Var.m;
        bv3 bv3Var = this.n;
        if (i2 == 0) {
            et2.M(obj);
            if (!this.l && !this.m) {
                xs4Var.m = 1;
                Object objA = bv3Var.a(xs4Var);
                e31 e31Var = e31.k;
                if (objA == e31Var) {
                    return e31Var;
                }
            }
            return Boolean.valueOf(this.l);
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        bv3Var.b(null);
        return Boolean.valueOf(this.l);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.k.e0();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float m0(float f) {
        return this.k.m0(f);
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
