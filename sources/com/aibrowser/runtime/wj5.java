package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wj5 extends g83 {
    public static final pm s = new pm(0.0f);
    public static final pm t = new pm(1.0f);
    public final hi4 b;
    public final hi4 c;
    public Object d;
    public pg6 e;
    public long f;
    public final ne5 g;
    public ew5 h;
    public final di4 i;
    public jl0 j;
    public final bv3 k;
    public final xu3 l;
    public long m;
    public final tt3 n;
    public pj5 o;
    public final oj5 p;
    public float q;
    public final oj5 r;

    /* JADX WARN: Type inference failed for: r4v6, types: [com.aibrowser.runtime.oj5] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.aibrowser.runtime.oj5] */
    public wj5(pv3 pv3Var) {
        super((byte) 3);
        this.b = ip2.A(pv3Var);
        this.c = ip2.A(pv3Var);
        this.d = pv3Var;
        final byte b = 1;
        this.g = new ne5(this, b);
        this.i = new di4(0.0f);
        this.k = new bv3();
        this.l = new xu3();
        this.m = Long.MIN_VALUE;
        this.n = new tt3();
        final byte b2 = 0;
        this.p = new k82(this) { // from class: com.aibrowser.runtime.oj5
            public final /* synthetic */ wj5 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                byte b3 = b2;
                nm6 nm6Var = nm6.a;
                wj5 wj5Var = this.l;
                long jLongValue = ((Long) obj).longValue();
                switch (b3) {
                    case 0:
                        wj5Var.m = jLongValue;
                        break;
                    default:
                        long j = jLongValue - wj5Var.m;
                        wj5Var.m = jLongValue;
                        long jV = rl3.V(j / ((double) wj5Var.q));
                        tt3 tt3Var = wj5Var.n;
                        if (tt3Var.j()) {
                            Object[] objArr = tt3Var.a;
                            int i = tt3Var.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                pj5 pj5Var = (pj5) objArr[i3];
                                wj5.z(pj5Var, jV);
                                pj5Var.c = true;
                            }
                            pg6 pg6Var = wj5Var.e;
                            if (pg6Var != null) {
                                pg6Var.p();
                            }
                            int i4 = tt3Var.b;
                            Object[] objArr2 = tt3Var.a;
                            yn2 yn2VarR = et2.R(0, i4);
                            int i5 = yn2VarR.k;
                            int i6 = yn2VarR.l;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((pj5) objArr2[i5]).c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            ix.E0(i4 - i2, i4, null, objArr2);
                            tt3Var.b -= i2;
                        }
                        pj5 pj5Var2 = wj5Var.o;
                        if (pj5Var2 != null) {
                            pj5Var2.g = wj5Var.f;
                            wj5.z(pj5Var2, jV);
                            wj5Var.D(pj5Var2.d);
                            if (pj5Var2.d == 1.0f) {
                                wj5Var.o = null;
                            }
                            wj5Var.C();
                        }
                        break;
                }
                return nm6Var;
            }
        };
        this.r = new k82(this) { // from class: com.aibrowser.runtime.oj5
            public final /* synthetic */ wj5 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                byte b3 = b;
                nm6 nm6Var = nm6.a;
                wj5 wj5Var = this.l;
                long jLongValue = ((Long) obj).longValue();
                switch (b3) {
                    case 0:
                        wj5Var.m = jLongValue;
                        break;
                    default:
                        long j = jLongValue - wj5Var.m;
                        wj5Var.m = jLongValue;
                        long jV = rl3.V(j / ((double) wj5Var.q));
                        tt3 tt3Var = wj5Var.n;
                        if (tt3Var.j()) {
                            Object[] objArr = tt3Var.a;
                            int i = tt3Var.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                pj5 pj5Var = (pj5) objArr[i3];
                                wj5.z(pj5Var, jV);
                                pj5Var.c = true;
                            }
                            pg6 pg6Var = wj5Var.e;
                            if (pg6Var != null) {
                                pg6Var.p();
                            }
                            int i4 = tt3Var.b;
                            Object[] objArr2 = tt3Var.a;
                            yn2 yn2VarR = et2.R(0, i4);
                            int i5 = yn2VarR.k;
                            int i6 = yn2VarR.l;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((pj5) objArr2[i5]).c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            ix.E0(i4 - i2, i4, null, objArr2);
                            tt3Var.b -= i2;
                        }
                        pj5 pj5Var2 = wj5Var.o;
                        if (pj5Var2 != null) {
                            pj5Var2.g = wj5Var.f;
                            wj5.z(pj5Var2, jV);
                            wj5Var.D(pj5Var2.d);
                            if (pj5Var2.d == 1.0f) {
                                wj5Var.o = null;
                            }
                            wj5Var.C();
                        }
                        break;
                }
                return nm6Var;
            }
        };
    }

    public static void z(pj5 pj5Var, long j) {
        long j2 = pj5Var.a + j;
        pj5Var.a = j2;
        long j3 = pj5Var.h;
        if (j2 >= j3) {
            pj5Var.d = 1.0f;
            return;
        }
        kq6 kq6Var = pj5Var.b;
        pm pmVar = pj5Var.e;
        if (kq6Var == null) {
            float f = j2 / j3;
            pj5Var.d = (f * 1.0f) + ((1.0f - f) * pmVar.a(0));
            return;
        }
        pm pmVar2 = pj5Var.f;
        if (pmVar2 == null) {
            pmVar2 = s;
        }
        pj5Var.d = et2.n(((pm) kq6Var.c(j2, pmVar, t, pmVar2)).a(0), 0.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(h11 h11Var) {
        rj5 rj5Var;
        if (h11Var instanceof rj5) {
            rj5Var = (rj5) h11Var;
            int i = rj5Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                rj5Var.m = i - Integer.MIN_VALUE;
            } else {
                rj5Var = new rj5(this, h11Var);
            }
        } else {
            rj5Var = new rj5(this, h11Var);
        }
        Object obj = rj5Var.k;
        int i2 = rj5Var.m;
        tt3 tt3Var = this.n;
        nm6 nm6Var = nm6.a;
        Object obj2 = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            if (tt3Var.i() && this.o == null) {
                return nm6Var;
            }
            if (hq2.u(rj5Var.getContext()) == 0.0f) {
                x();
                this.m = Long.MIN_VALUE;
                return nm6Var;
            }
            if (this.m == Long.MIN_VALUE) {
                rj5Var.m = 1;
                if (ip2.q(rj5Var.getContext()).c(rj5Var, this.p) != obj2) {
                }
            }
            return obj2;
        }
        if (i2 != 1 && i2 != 2) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        do {
            if (!tt3Var.j() && this.o == null) {
                this.m = Long.MIN_VALUE;
                return nm6Var;
            }
            rj5Var.m = 2;
        } while (w(rj5Var) != obj2);
        return obj2;
    }

    public final Object B(float f, Object obj, x26 x26Var) {
        if (0.0f > f || f > 1.0f) {
            wr4.a("Expecting fraction between 0 and 1. Got " + f);
        }
        pg6 pg6Var = this.e;
        if (pg6Var != null) {
            Object objA = xu3.a(this.l, new tj5(obj, this.b.getValue(), this, pg6Var, f, null), x26Var);
            if (objA == e31.k) {
                return objA;
            }
        }
        return nm6.a;
    }

    public final void C() {
        pg6 pg6Var = this.e;
        if (pg6Var == null) {
            return;
        }
        pg6Var.l(rl3.V(((double) this.i.g()) * ((Number) pg6Var.m.getValue()).longValue()));
    }

    public final void D(float f) {
        this.i.h(f);
    }

    public final void E(ew5 ew5Var) {
        c44 c44Var;
        if (qp2.o(this.h, ew5Var)) {
            return;
        }
        ew5 ew5Var2 = this.h;
        if (ew5Var2 != null) {
            ew5Var2.b(this);
        }
        ew5 ew5Var3 = this.h;
        if (ew5Var3 != null && (c44Var = ew5Var3.h) != null) {
            c44Var.a();
        }
        this.h = ew5Var;
        if (ew5Var != null) {
            ew5Var.e();
        }
        ew5 ew5Var4 = this.h;
        if (ew5Var4 != null) {
            ew5Var4.d(this, he.R, this.g);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(h11 h11Var) {
        uj5 uj5Var;
        Object value;
        Object obj;
        if (h11Var instanceof uj5) {
            uj5Var = (uj5) h11Var;
            int i = uj5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                uj5Var.n = i - Integer.MIN_VALUE;
            } else {
                uj5Var = new uj5(this, h11Var);
            }
        } else {
            uj5Var = new uj5(this, h11Var);
        }
        Object obj2 = uj5Var.l;
        int i2 = uj5Var.n;
        bv3 bv3Var = this.k;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(obj2);
            value = this.b.getValue();
            uj5Var.k = value;
            uj5Var.n = 1;
            if (bv3Var.a(uj5Var) != e31Var) {
            }
            return e31Var;
        }
        if (i2 == 1) {
            Object obj3 = uj5Var.k;
            et2.M(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = uj5Var.k;
            et2.M(obj2);
        }
        if (qp2.o(obj2, obj)) {
            return nm6.a;
        }
        this.m = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        uj5Var.k = value;
        uj5Var.n = 2;
        jl0 jl0Var = new jl0(1, vp2.n(uj5Var));
        jl0Var.t();
        this.j = jl0Var;
        bv3Var.b(null);
        Object objP = jl0Var.p();
        if (objP != e31Var) {
            obj = value;
            obj2 = objP;
            if (qp2.o(obj2, obj)) {
                return nm6.a;
            }
            this.m = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return e31Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0084, please report this as an issue */
    public final Object G(h11 h11Var) {
        vj5 vj5Var;
        Object value;
        Object obj;
        if (h11Var instanceof vj5) {
            vj5Var = (vj5) h11Var;
            int i = vj5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vj5Var.n = i - Integer.MIN_VALUE;
            } else {
                vj5Var = new vj5(this, h11Var);
            }
        } else {
            vj5Var = new vj5(this, h11Var);
        }
        Object obj2 = vj5Var.l;
        int i2 = vj5Var.n;
        bv3 bv3Var = this.k;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(obj2);
            value = this.b.getValue();
            vj5Var.k = value;
            vj5Var.n = 1;
            if (bv3Var.a(vj5Var) != e31Var) {
            }
            return e31Var;
        }
        if (i2 == 1) {
            Object obj3 = vj5Var.k;
            et2.M(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = vj5Var.k;
            et2.M(obj2);
        }
        if (!qp2.o(obj2, obj)) {
            this.m = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return nm6.a;
        if (!qp2.o(value, this.d)) {
            vj5Var.k = value;
            vj5Var.n = 2;
            jl0 jl0Var = new jl0(1, vp2.n(vj5Var));
            jl0Var.t();
            this.j = jl0Var;
            bv3Var.b(null);
            Object objP = jl0Var.p();
            if (objP != e31Var) {
                obj = value;
                obj2 = objP;
                if (!qp2.o(obj2, obj)) {
                    this.m = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return e31Var;
        }
        bv3Var.b(null);
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.g83
    public final Object g() {
        return this.c.getValue();
    }

    @Override // com.aibrowser.runtime.g83
    public final Object k() {
        return this.b.getValue();
    }

    @Override // com.aibrowser.runtime.g83
    public final void r(Object obj) {
        this.c.setValue(obj);
    }

    @Override // com.aibrowser.runtime.g83
    public final void u(pg6 pg6Var) {
        pg6 pg6Var2 = this.e;
        if (pg6Var2 != null && !pg6Var.equals(pg6Var2)) {
            wr4.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.e + ", new instance: " + pg6Var);
        }
        this.e = pg6Var;
    }

    @Override // com.aibrowser.runtime.g83
    public final void v() {
        this.e = null;
        ew5 ew5Var = this.h;
        if (ew5Var != null) {
            ew5Var.b(this);
        }
    }

    public final Object w(h11 h11Var) {
        float fU = hq2.u(h11Var.getContext());
        nm6 nm6Var = nm6.a;
        if (fU <= 0.0f) {
            x();
            return nm6Var;
        }
        this.q = fU;
        Object objC = ip2.q(h11Var.getContext()).c(h11Var, this.r);
        return objC == e31.k ? objC : nm6Var;
    }

    public final void x() {
        pg6 pg6Var = this.e;
        if (pg6Var != null) {
            pg6Var.c();
        }
        this.n.d();
        if (this.o != null) {
            this.o = null;
            D(1.0f);
            C();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    public final void y() {
        pg6 pg6Var = this.e;
        if (pg6Var == null) {
            return;
        }
        pj5 pj5Var = this.o;
        if (pj5Var == null) {
            if (this.f > 0) {
                di4 di4Var = this.i;
                if (di4Var.g() == 1.0f || qp2.o(this.c.getValue(), this.b.getValue())) {
                    pj5Var = null;
                } else {
                    pj5 pj5Var2 = new pj5();
                    pj5Var2.d = di4Var.g();
                    long j = this.f;
                    pj5Var2.g = j;
                    pj5Var2.h = rl3.V((1.0d - ((double) di4Var.g())) * j);
                    pj5Var2.e.e(0, di4Var.g());
                    pj5Var = pj5Var2;
                }
            } else {
                pj5Var = null;
            }
        }
        if (pj5Var != null) {
            pj5Var.g = this.f;
            this.n.a(pj5Var);
            pg6Var.m(pj5Var);
        }
        this.o = null;
    }
}
