package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nq5 {
    public final hi4 a;
    public final hi4 b;
    public final yt0 c;
    public final long d;
    public long e;
    public float f;
    public float g;
    public long h;
    public long i;
    public uq6 j;

    public nq5() {
        Boolean bool = Boolean.FALSE;
        this.a = ip2.A(bool);
        this.b = ip2.A(bool);
        this.c = new yt0((byte) 2);
        this.d = cr3.a();
        this.e = ps0.f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = wf6.b;
        this.i = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final float a(float f) {
        float fG;
        if (m()) {
            yt0 yt0Var = this.c;
            if (((Boolean) ((hi4) yt0Var.b).getValue()).booleanValue()) {
                fG = ((di4) yt0Var.c).g();
            } else {
                fG = 1.0f;
            }
        } else {
            fG = 1.0f;
        }
        float f2 = f * fG;
        if (m()) {
            this.f = f2;
        }
        return f2;
    }

    public final float b(float f) {
        yt0 yt0Var = this.c;
        di4 di4Var = (di4) yt0Var.e;
        boolean z = m() && ((Boolean) ((hi4) yt0Var.d).getValue()).booleanValue();
        float fG = f * (z ? di4Var.g() : 1.0f);
        if (m()) {
            this.g = fG;
            if (z) {
                di4Var.g();
            }
            if (z) {
                uq6 uq6Var = this.j;
                if (uq6Var == null) {
                    uq6Var = new uq6(false);
                    this.j = uq6Var;
                }
                px4 px4Var = ac1.a;
                uq6Var.a(fG, un1.d(zd6.a(this.d)));
            }
        }
        return fG;
    }

    public final long c(long j) {
        m();
        m();
        long jC = vn2.c(j, 0L);
        if (m()) {
            this.i = jC;
        }
        return jC;
    }

    public final long d(long j) {
        if (m()) {
            yt0 yt0Var = this.c;
            if (((Boolean) ((hi4) yt0Var.f).getValue()).booleanValue()) {
                j = ((wf6) ((hi4) yt0Var.g).getValue()).a;
            }
        }
        if (m()) {
            this.h = j;
        }
        return j;
    }

    public final boolean e() {
        return !(this.f == 1.0f);
    }

    public final float f() {
        return this.f;
    }

    public final boolean g() {
        return !(this.g == 1.0f);
    }

    public final vn2 h() {
        if (l()) {
            return new vn2(this.i);
        }
        return null;
    }

    public final qm i() {
        if (!l()) {
            return null;
        }
        float fD = sq6.d(0L);
        Float fValueOf = Float.valueOf(fD);
        if (Float.isNaN(fD)) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        float fE = sq6.e(0L);
        Float fValueOf2 = Float.isNaN(fE) ? null : Float.valueOf(fE);
        return new qm(fFloatValue, fValueOf2 != null ? fValueOf2.floatValue() : 0.0f);
    }

    public final boolean j() {
        return !vn2.a(this.i, 0L);
    }

    public final boolean k() {
        return !pl6.a(this.e, ps0.f);
    }

    public final boolean l() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final boolean m() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final void n(boolean z) {
        hi4 hi4Var = this.a;
        boolean zBooleanValue = ((Boolean) hi4Var.getValue()).booleanValue();
        hi4 hi4Var2 = this.b;
        if (zBooleanValue && !z) {
            hi4Var2.setValue(Boolean.TRUE);
        } else if (z) {
            hi4Var2.setValue(Boolean.FALSE);
        }
        hi4Var.setValue(Boolean.valueOf(z));
    }
}
