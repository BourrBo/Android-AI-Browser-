package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eb4 implements hi0 {
    public final id4 k;
    public final vh0 l;
    public rh0 m = null;
    public rh0 n = null;
    public int o = -1;
    public int p = -1;

    public eb4(vh0 vh0Var) {
        this.k = null;
        this.l = null;
        if (vh0Var instanceof ki0) {
            ki0 ki0Var = (ki0) vh0Var;
            this.k = new id4(ki0Var);
            ki0Var.z0(ci0.Z4, ci0.Z1);
        } else if (vh0Var != null) {
            this.l = vh0Var;
        }
    }

    public static float c(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    public static eb4 e(th0 th0Var) throws IOException {
        if (th0Var == ci0.o2) {
            return new jb4(null);
        }
        if (th0Var instanceof fi0) {
            th0Var = ((fi0) th0Var).k;
        }
        if (!(th0Var instanceof vh0)) {
            throw new IOException("Error: Function must be a Dictionary, but is ".concat(th0Var == null ? "(null)" : th0Var.getClass().getSimpleName()));
        }
        vh0 vh0Var = (vh0) th0Var;
        int iR0 = vh0Var.r0(ci0.a2, null, -1);
        if (iR0 == 0) {
            fb4 fb4Var = new fb4(vh0Var);
            fb4Var.q = null;
            fb4Var.r = null;
            fb4Var.s = null;
            fb4Var.t = null;
            return fb4Var;
        }
        if (iR0 == 2) {
            return new gb4(vh0Var);
        }
        if (iR0 != 3) {
            if (iR0 == 4) {
                return new ib4(vh0Var);
            }
            lw.u(ps4.h(iR0, "Error: Unknown function type "));
            return null;
        }
        hb4 hb4Var = new hb4(vh0Var);
        hb4Var.q = null;
        hb4Var.r = null;
        hb4Var.s = null;
        hb4Var.t = null;
        hb4Var.u = null;
        return hb4Var;
    }

    public static float l(float f, float f2, float f3, float f4, float f5) {
        return (((f5 - f4) * (f - f2)) / (f3 - f2)) + f4;
    }

    public final float[] d(float[] fArr) {
        rh0 rh0VarK = k();
        if (rh0VarK == null || rh0VarK.k.size() <= 0) {
            return fArr;
        }
        float[] fArrN0 = rh0VarK.n0();
        int length = fArrN0.length / 2;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            int i2 = i << 1;
            fArr2[i] = c(fArr[i], fArrN0[i2], fArrN0[i2 + 1]);
        }
        return fArr2;
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final vh0 G() {
        id4 id4Var = this.k;
        return id4Var != null ? (ki0) id4Var.l : this.l;
    }

    public int h() {
        return 0;
    }

    public final int i() {
        int i = this.p;
        if (i != -1) {
            return i;
        }
        rh0 rh0VarK = k();
        if (rh0VarK == null) {
            this.p = 0;
            return 0;
        }
        int size = rh0VarK.k.size() / 2;
        this.p = size;
        return size;
    }

    public rh0 k() {
        rh0 rh0Var = this.n;
        if (rh0Var != null) {
            return rh0Var;
        }
        rh0 rh0Var2 = (rh0) G().l0(ci0.f4);
        this.n = rh0Var2;
        return rh0Var2;
    }

    public String toString() {
        return "FunctionType" + h();
    }

    public float[] f(float[] fArr) {
        return fArr;
    }
}
