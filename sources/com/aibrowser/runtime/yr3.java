package com.aibrowser.runtime;

import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yr3 extends d04 {
    public final u95 f;
    public final rd0 g;
    public vx5 h;

    public yr3(hf5 hf5Var, u95 u95Var, ye5 ye5Var, wc1 wc1Var) {
        super(hf5Var, ye5Var, wc1Var);
        this.f = u95Var;
        this.g = qp2.h(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object e(yr3 yr3Var, m15 m15Var, j15 j15Var, hf5 hf5Var, m15 m15Var2, long j, h11 h11Var) {
        xr3 xr3Var;
        j15 j15Var2;
        hf5 hf5Var2;
        m15 m15Var3;
        boolean z;
        if (h11Var instanceof xr3) {
            xr3Var = (xr3) h11Var;
            int i = xr3Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                xr3Var.q = i - Integer.MIN_VALUE;
            } else {
                xr3Var = new xr3(h11Var);
            }
        } else {
            xr3Var = new xr3(h11Var);
        }
        Object objC = xr3Var.p;
        int i2 = xr3Var.q;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(objC);
            if (j < 0) {
                return Boolean.FALSE;
            }
            sc scVar = new sc((byte) 12, g11Var, yr3Var);
            xr3Var.k = yr3Var;
            xr3Var.l = m15Var;
            xr3Var.m = j15Var;
            xr3Var.n = hf5Var;
            xr3Var.o = m15Var2;
            xr3Var.q = 1;
            objC = a88.c(j, scVar, xr3Var);
            e31 e31Var = e31.k;
            if (objC == e31Var) {
                return e31Var;
            }
            j15Var2 = j15Var;
            hf5Var2 = hf5Var;
            m15Var3 = m15Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m15 m15Var4 = xr3Var.o;
            hf5 hf5Var3 = xr3Var.n;
            j15Var2 = xr3Var.m;
            m15 m15Var5 = xr3Var.l;
            yr3 yr3Var2 = xr3Var.k;
            et2.M(objC);
            m15Var3 = m15Var4;
            hf5Var2 = hf5Var3;
            m15Var = m15Var5;
            yr3Var = yr3Var2;
        }
        ur3 ur3Var = (ur3) objC;
        if (ur3Var != null) {
            boolean z2 = ((ur3) m15Var.k).c;
            long j2 = ur3Var.a;
            m15Var.k = new ur3(j2, ur3Var.b, z2);
            j15Var2.k = hf5Var2.j(hf5Var2.f(j2));
            m15Var3.k = qp2.f(30, 0.0f);
            ba1 ba1Var = yr3Var.e;
            long j3 = ur3Var.b;
            long j4 = ur3Var.a;
            ((uq6) ba1Var.l).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
            ((uq6) ba1Var.m).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
            z = !ir8.a(j15Var2.k);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static ur3 i(rd0 rd0Var) {
        ur3 ur3Var = null;
        gn5 gn5VarP = vp2.p(new f04(new tr3(rd0Var, (byte) 0), null));
        while (gn5VarP.hasNext()) {
            ur3 ur3VarA = (ur3) gn5VarP.next();
            if (ur3Var != null) {
                ur3VarA = ur3Var.a(ur3VarA);
            }
            ur3Var = ur3VarA;
        }
        return ur3Var;
    }

    public final float c(ff5 ff5Var, float f) {
        hf5 hf5Var = this.a;
        long jI = hf5Var.i(hf5Var.e(f));
        hf5 hf5Var2 = ff5Var.a;
        return hf5Var.h(hf5Var.f(hf5Var2.d(hf5Var2.k, jI, 1)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object d(hf5 hf5Var, ur3 ur3Var, float f, float f2, h11 h11Var) {
        vr3 vr3Var;
        nm6 nm6Var;
        m15 m15Var;
        Object obj;
        j15 j15Var;
        float f3;
        hf5 hf5Var2;
        long jA;
        if (h11Var instanceof vr3) {
            vr3Var = (vr3) h11Var;
            int i = vr3Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                vr3Var.p = i - Integer.MIN_VALUE;
            } else {
                vr3Var = new vr3(this, h11Var);
            }
        } else {
            vr3Var = new vr3(this, h11Var);
        }
        vr3 vr3Var2 = vr3Var;
        Object obj2 = vr3Var2.n;
        int i2 = vr3Var2.p;
        ba1 ba1Var = this.e;
        nm6 nm6Var2 = nm6.a;
        Object obj3 = e31.k;
        if (i2 == 0) {
            et2.M(obj2);
            m15 m15Var2 = new m15();
            m15Var2.k = ur3Var;
            nm6Var = nm6Var2;
            long j = ur3Var.b;
            long j2 = ur3Var.a;
            ((uq6) ba1Var.l).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
            ((uq6) ba1Var.m).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
            ur3 ur3VarI = i(this.g);
            if (ur3VarI != null) {
                long j3 = ur3VarI.b;
                long j4 = ur3VarI.a;
                ((uq6) ba1Var.l).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
                ((uq6) ba1Var.m).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
                m15Var = m15Var2;
                m15Var.k = ((ur3) m15Var.k).a(ur3VarI);
            } else {
                m15Var = m15Var2;
            }
            j15 j15Var2 = new j15();
            float fH = hf5Var.h(hf5Var.f(((ur3) m15Var.k).a));
            j15Var2.k = fH;
            if (!ir8.a(fH)) {
                m15 m15Var3 = new m15();
                m15Var3.k = qp2.f(30, 0.0f);
                obj = obj3;
                o82 wr3Var = new wr3(j15Var2, m15Var3, m15Var, f, this, f2, hf5Var, null);
                vr3Var2.k = hf5Var;
                vr3Var2.l = j15Var2;
                vr3Var2.m = f2;
                vr3Var2.p = 1;
                if (b(wr3Var, vr3Var2) != obj) {
                    j15Var = j15Var2;
                    f3 = f2;
                    hf5Var2 = hf5Var;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(obj2);
                return nm6Var2;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f3 = vr3Var2.m;
        j15Var = vr3Var2.l;
        hf5Var2 = vr3Var2.k;
        et2.M(obj2);
        obj = obj3;
        nm6Var = nm6Var2;
        long jA2 = za8.a(((uq6) ba1Var.l).c(Float.MAX_VALUE), ((uq6) ba1Var.m).c(Float.MAX_VALUE));
        if (sq6.c(jA2)) {
            float fE = hf5Var2.e(Math.signum(j15Var.k)) * Math.min(Math.abs(j15Var.k) / 100.0f, f3) * 1000.0f;
            if (fE == 0.0f) {
                jA = 0;
            } else {
                jA = hf5Var2.d == c74.l ? za8.a(fE, 0.0f) : za8.a(0.0f, fE);
            }
            jA2 = jA;
        }
        sq6 sq6Var = new sq6(jA2);
        vr3Var2.k = null;
        vr3Var2.l = null;
        vr3Var2.p = 2;
        return this.b.invoke(sq6Var, vr3Var2) == obj ? obj : nm6Var;
    }

    public final boolean f(to4 to4Var) {
        long j;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.f.l;
        float f = -viewConfiguration.getScaledVerticalScrollFactor();
        float f2 = -viewConfiguration.getScaledHorizontalScrollFactor();
        List list = to4Var.a;
        c34 c34Var = new c34(0L);
        int size = list.size();
        boolean zC = false;
        int i = 0;
        while (true) {
            j = c34Var.a;
            if (i >= size) {
                break;
            }
            c34Var = new c34(c34.f(j, ((ap4) list.get(i)).j));
            i++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f)) & 4294967295L);
        hf5 hf5Var = this.a;
        float fJ = hf5Var.j(hf5Var.f(jFloatToRawIntBits));
        if (fJ != 0.0f) {
            bf5 bf5Var = hf5Var.a;
            zC = fJ > 0.0f ? bf5Var.c() : bf5Var.b();
        }
        if (zC) {
            return !(this.g.l(new ur3(jFloatToRawIntBits, ((ap4) is0.D0(to4Var.a)).b, false)) instanceof qn0);
        }
        return this.d;
    }

    public final void g(to4 to4Var, uo4 uo4Var, long j) {
        if (to4Var.f == 6) {
            List list = to4Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((ap4) list.get(i)).c()) {
                    return;
                }
            }
            if (uo4Var == uo4.k && this.d) {
                f(to4Var);
                d04.a(to4Var);
            }
            if (uo4Var == uo4.l && !this.d && f(to4Var)) {
                d04.a(to4Var);
            }
        }
    }

    public final void h(d31 d31Var) {
        if (this.h == null) {
            this.h = qp2.U(d31Var, null, null, new mg((byte) 5, null, this), 3);
        }
    }
}
