package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mf {
    public final wc1 a;
    public long b = 9205357640488583168L;
    public final mo1 c;
    public final hi4 d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final ic1 i;

    public mf(Context context, wc1 wc1Var, long j, ue4 ue4Var) {
        this.a = wc1Var;
        mo1 mo1Var = new mo1(context, rl3.X(j));
        this.c = mo1Var;
        this.d = new hi4(nm6.a, lr0.H);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        lf lfVar = new lf(this, (byte) 0);
        to4 to4Var = z26.a;
        f36 f36Var = new f36(null, null, lfVar);
        this.i = Build.VERSION.SDK_INT >= 31 ? new a06(f36Var, this, mo1Var) : new ob2(f36Var, this, mo1Var, ue4Var);
    }

    public final void a() {
        boolean z;
        mo1 mo1Var = this.c;
        EdgeEffect edgeEffect = mo1Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = mo1Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = mo1Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = mo1Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(long j, gf5 gf5Var, h11 h11Var) {
        jf jfVar;
        float fA;
        float fA2;
        long j2;
        if (h11Var instanceof jf) {
            jfVar = (jf) h11Var;
            int i = jfVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                jfVar.n = i - Integer.MIN_VALUE;
            } else {
                jfVar = new jf(this, h11Var);
            }
        } else {
            jfVar = new jf(this, h11Var);
        }
        Object objInvoke = jfVar.l;
        int i2 = jfVar.n;
        nm6 nm6Var = nm6.a;
        mo1 mo1Var = this.c;
        if (i2 == 0) {
            et2.M(objInvoke);
            boolean zE = kt5.e(this.g);
            Object obj = e31.k;
            if (zE) {
                Object objA = sq6.a(j);
                jfVar.n = 1;
                if (gf5Var.invoke(objA, jfVar) != obj) {
                    return nm6Var;
                }
            } else {
                boolean zG = mo1.g(mo1Var.f);
                wc1 wc1Var = this.a;
                if (!zG || sq6.d(j) >= 0.0f) {
                    fA = (!mo1.g(mo1Var.g) || sq6.d(j) <= 0.0f) ? 0.0f : -rg8.a(mo1Var.d(), -sq6.d(j), Float.intBitsToFloat((int) (this.g >> 32)), wc1Var);
                } else {
                    fA = rg8.a(mo1Var.c(), sq6.d(j), Float.intBitsToFloat((int) (this.g >> 32)), wc1Var);
                }
                if (!mo1.g(mo1Var.d) || sq6.e(j) >= 0.0f) {
                    fA2 = (!mo1.g(mo1Var.e) || sq6.e(j) <= 0.0f) ? 0.0f : -rg8.a(mo1Var.b(), -sq6.e(j), Float.intBitsToFloat((int) (4294967295L & this.g)), wc1Var);
                } else {
                    fA2 = rg8.a(mo1Var.e(), sq6.e(j), Float.intBitsToFloat((int) (4294967295L & this.g)), wc1Var);
                }
                long jA = za8.a(fA, fA2);
                if (!sq6.c(jA)) {
                    d();
                }
                long jF = sq6.f(j, jA);
                Object objA2 = sq6.a(jF);
                jfVar.k = jF;
                jfVar.n = 2;
                objInvoke = gf5Var.invoke(objA2, jfVar);
                if (objInvoke != obj) {
                    j2 = jF;
                }
            }
            return obj;
        }
        if (i2 == 1) {
            et2.M(objInvoke);
            return nm6Var;
        }
        if (i2 != 2) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = jfVar.k;
        et2.M(objInvoke);
        long jF2 = sq6.f(j2, ((sq6) objInvoke).j());
        this.f = false;
        if (sq6.d(jF2) > 0.0f) {
            rg8.d(mo1Var.c(), rl3.U(sq6.d(jF2)));
        } else if (sq6.d(jF2) < 0.0f) {
            rg8.d(mo1Var.d(), -rl3.U(sq6.d(jF2)));
        }
        if (sq6.e(jF2) > 0.0f) {
            rg8.d(mo1Var.e(), rl3.U(sq6.e(jF2)));
        } else if (sq6.e(jF2) < 0.0f) {
            rg8.d(mo1Var.b(), -rl3.U(sq6.e(jF2)));
        }
        a();
        return nm6Var;
    }

    public final long c() {
        long jI = this.b;
        if ((9223372034707292159L & jI) == 9205357640488583168L) {
            jI = vp2.i(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jI & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void d() {
        if (this.e) {
            this.d.setValue(nm6.a);
        }
    }

    public final boolean e() {
        mo1 mo1Var = this.c;
        EdgeEffect edgeEffect = mo1Var.d;
        if (edgeEffect != null && rg8.c(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = mo1Var.e;
        if (edgeEffect2 != null && rg8.c(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = mo1Var.f;
        if (edgeEffect3 != null && rg8.c(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = mo1Var.g;
        return (edgeEffect4 == null || rg8.c(edgeEffect4) == 0.0f) ? false : true;
    }

    public final float f(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectB = this.c.b();
        return rg8.c(edgeEffectB) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * (-rg8.e(edgeEffectB, -fIntBitsToFloat2, 1.0f - fIntBitsToFloat)) : Float.intBitsToFloat(i);
    }

    public final float g(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectC = this.c.c();
        return rg8.c(edgeEffectC) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * rg8.e(edgeEffectC, fIntBitsToFloat2, 1.0f - fIntBitsToFloat) : Float.intBitsToFloat(i);
    }

    public final float h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectD = this.c.d();
        return rg8.c(edgeEffectD) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * (-rg8.e(edgeEffectD, -fIntBitsToFloat2, fIntBitsToFloat)) : Float.intBitsToFloat(i);
    }

    public final float i(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectE = this.c.e();
        return rg8.c(edgeEffectE) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * rg8.e(edgeEffectE, fIntBitsToFloat2, fIntBitsToFloat) : Float.intBitsToFloat(i);
    }

    public final void j(long j) {
        boolean zA = kt5.a(this.g, 0L);
        boolean zA2 = kt5.a(j, this.g);
        this.g = j;
        if (!zA2) {
            int iU = rl3.U(Float.intBitsToFloat((int) (j >> 32)));
            long jU = (((long) rl3.U(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iU) << 32);
            mo1 mo1Var = this.c;
            mo1Var.c = jU;
            EdgeEffect edgeEffect = mo1Var.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jU >> 32), (int) (jU & 4294967295L));
            }
            EdgeEffect edgeEffect2 = mo1Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jU >> 32), (int) (jU & 4294967295L));
            }
            EdgeEffect edgeEffect3 = mo1Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jU & 4294967295L), (int) (jU >> 32));
            }
            EdgeEffect edgeEffect4 = mo1Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jU & 4294967295L), (int) (jU >> 32));
            }
            EdgeEffect edgeEffect5 = mo1Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jU >> 32), (int) (jU & 4294967295L));
            }
            EdgeEffect edgeEffect6 = mo1Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jU >> 32), (int) (jU & 4294967295L));
            }
            EdgeEffect edgeEffect7 = mo1Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jU & 4294967295L), (int) (jU >> 32));
            }
            EdgeEffect edgeEffect8 = mo1Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jU), (int) (jU >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        a();
    }
}
