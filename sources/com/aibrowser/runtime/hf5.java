package com.aibrowser.runtime;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hf5 {
    public bf5 a;
    public mf b;
    public la1 c;
    public c74 d;
    public boolean e;
    public xx3 f;
    public final af5 g;
    public final xe5 h;
    public boolean i;
    public byte j = 1;
    public je5 k = ue5.a;
    public final ff5 l = new ff5(this);
    public final b6 m = new b6(this, 22);

    public hf5(bf5 bf5Var, mf mfVar, la1 la1Var, c74 c74Var, boolean z, xx3 xx3Var, af5 af5Var, xe5 xe5Var) {
        this.a = bf5Var;
        this.b = mfVar;
        this.c = la1Var;
        this.d = c74Var;
        this.e = z;
        this.f = xx3Var;
        this.g = af5Var;
        this.h = xe5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, h11 h11Var) throws Throwable {
        df5 df5Var;
        hf5 hf5Var;
        Throwable th;
        l15 l15Var;
        if (h11Var instanceof df5) {
            df5Var = (df5) h11Var;
            int i = df5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                df5Var.n = i - Integer.MIN_VALUE;
            } else {
                df5Var = new df5(this, h11Var);
            }
        } else {
            df5Var = new df5(this, h11Var);
        }
        Object obj = df5Var.l;
        int i2 = df5Var.n;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l15Var = df5Var.k;
            try {
                et2.M(obj);
                hf5Var = this;
                hf5Var.i = false;
                return sq6.a(l15Var.k);
            } catch (Throwable th2) {
                th = th2;
                hf5Var = this;
                hf5Var.i = false;
                throw th;
            }
        }
        et2.M(obj);
        l15 l15Var2 = new l15();
        l15Var2.k = j;
        this.i = true;
        try {
            qu3 qu3Var = qu3.k;
            hf5Var = this;
            try {
                ef5 ef5Var = new ef5(hf5Var, l15Var2, j, null);
                df5Var.k = l15Var2;
                df5Var.n = 1;
                Object objG = hf5Var.g(qu3Var, ef5Var, df5Var);
                e31 e31Var = e31.k;
                if (objG == e31Var) {
                    return e31Var;
                }
                l15Var = l15Var2;
                hf5Var.i = false;
                return sq6.a(l15Var.k);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                hf5Var.i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            hf5Var = this;
        }
    }

    public final boolean b() {
        mf mfVar;
        return this.a.c() || this.a.b() || ((mfVar = this.b) != null && mfVar.e());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public final Object c(long j, boolean z, x26 x26Var) {
        int i;
        long jB;
        gf5 gf5Var;
        mf mfVar;
        e31 e31Var;
        Object objInvoke;
        if (z) {
            la1 la1Var = this.c;
            re5 re5Var = ue5.a;
            if (!(la1Var instanceof la1)) {
                if (this.d == c74.l) {
                    i = 1;
                } else {
                    i = 2;
                }
                jB = sq6.b(j, 0.0f, 0.0f, i);
                gf5Var = new gf5(this, null);
                mfVar = this.b;
                e31Var = e31.k;
                if (mfVar == null && b()) {
                    Object objB = mfVar.b(jB, gf5Var, x26Var);
                    if (objB == e31Var) {
                        return objB;
                    }
                } else {
                    objInvoke = gf5Var.invoke(sq6.a(jB), x26Var);
                    if (objInvoke == e31Var) {
                        return objInvoke;
                    }
                }
            }
        } else {
            if (this.d == c74.l) {
                i = 1;
            } else {
                i = 2;
            }
            jB = sq6.b(j, 0.0f, 0.0f, i);
            gf5Var = new gf5(this, null);
            mfVar = this.b;
            e31Var = e31.k;
            if (mfVar == null) {
                objInvoke = gf5Var.invoke(sq6.a(jB), x26Var);
                if (objInvoke == e31Var) {
                    return objInvoke;
                }
            } else {
                objInvoke = gf5Var.invoke(sq6.a(jB), x26Var);
                if (objInvoke == e31Var) {
                    return objInvoke;
                }
            }
        }
        return nm6.a;
    }

    public final long d(je5 je5Var, long j, int i) {
        by3 by3Var = this.f.a;
        by3 by3VarF1 = by3Var != null ? by3Var.f1() : null;
        long jD0 = by3VarF1 != null ? by3VarF1.d0(j, i) : 0L;
        long jE = c34.e(j, jD0);
        long jF = f(i(je5Var.a(h(f(this.d == c74.l ? c34.a(jE, 0.0f, 1) : c34.a(jE, 0.0f, 2))))));
        af5 af5Var = this.g;
        if (af5Var.x) {
            ViewTreeObserver viewTreeObserver = ((sd) t60.R(af5Var)).getViewTreeObserver();
            try {
                Method declaredMethod = sd.X0;
                if (declaredMethod == null) {
                    declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    sd.X0 = declaredMethod;
                }
                declaredMethod.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long jE2 = c34.e(jE, jF);
        by3 by3Var2 = this.f.a;
        by3 by3VarF2 = by3Var2 != null ? by3Var2.f1() : null;
        return c34.f(c34.f(jD0, jF), by3VarF2 != null ? by3VarF2.A0(i, jF, jE2) : 0L);
    }

    public final float e(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long f(long j) {
        return this.e ? c34.g(-1.0f, j) : j;
    }

    public final Object g(qu3 qu3Var, o82 o82Var, h11 h11Var) {
        Object objE = this.a.e(qu3Var, new oa5((Object) this, (Object) o82Var, (g11) null, (byte) 2), h11Var);
        return objE == e31.k ? objE : nm6.a;
    }

    public final float h(long j) {
        return Float.intBitsToFloat((int) (this.d == c74.l ? j >> 32 : j & 4294967295L));
    }

    public final long i(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == c74.l) {
            return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float j(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        double dAtan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i)), Math.abs(Float.intBitsToFloat(i2)));
        c74 c74Var = this.d;
        if (dAtan2 >= 0.7853981633974483d) {
            if (c74Var == c74.k) {
                return Float.intBitsToFloat(i);
            }
            return 0.0f;
        }
        if (c74Var == c74.l) {
            return Float.intBitsToFloat(i2);
        }
        return 0.0f;
    }
}
