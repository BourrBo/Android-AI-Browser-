package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jm1 extends ic1 implements ep4, zk2, ux0, qm1 {
    public c74 A;
    public k82 B;
    public boolean C;
    public gt3 D;
    public rd0 E;
    public lm1 F;
    public boolean G;
    public boolean H;
    public jl1 I;
    public long J = 0;
    public db2 K;
    public db2 L;
    public ml1 M;
    public ll1 N;
    public kl1 O;
    public jg8 P;
    public fr2 Q;
    public kf6 R;
    public yk2 S;

    public jm1(k82 k82Var, boolean z, gt3 gt3Var, c74 c74Var) {
        this.A = c74Var;
        this.B = k82Var;
        this.C = z;
        this.D = gt3Var;
    }

    public static void l1(jm1 jm1Var, ap4 ap4Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        ll1 ll1Var = jm1Var.N;
        if (ll1Var == null) {
            ll1Var = new ll1();
            ll1Var.a = null;
            ll1Var.b = Long.MAX_VALUE;
            ll1Var.c = false;
            jm1Var.N = ll1Var;
        }
        ll1Var.a = ap4Var;
        ll1Var.b = j;
        kf6 kf6Var = jm1Var.R;
        c74 c74Var = jm1Var.A;
        if (kf6Var == null) {
            jm1Var.R = new kf6(c74Var, 2);
        } else {
            kf6Var.a = c74Var;
            kf6Var.b = j2;
        }
        ll1Var.c = false;
        jm1Var.P = ll1Var;
    }

    @Override // com.aibrowser.runtime.ep4
    public final void J() {
        if (this.H) {
            j1();
            if (this.G) {
                s1().l(nl1.a);
            }
            this.Q = null;
        }
        this.H = false;
    }

    @Override // com.aibrowser.runtime.cb2
    public final String R() {
        if (!this.C) {
            return "idle";
        }
        jg8 jg8Var = this.P;
        if (jg8Var instanceof jl1) {
            return ((jl1) jg8Var).c ? "waiting" : "idle";
        }
        if ((jg8Var instanceof ll1) || (jg8Var instanceof kl1)) {
            return "waiting";
        }
        return jg8Var instanceof ml1 ? "recognized" : "idle";
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        this.G = false;
        h1();
        db2 db2Var = this.L;
        if (db2Var != null) {
            f1(db2Var);
        }
        db2 db2Var2 = this.K;
        if (db2Var2 != null) {
            f1(db2Var2);
        }
        this.L = null;
        this.K = null;
    }

    @Override // com.aibrowser.runtime.qm1
    public final c74 b0() {
        return this.A;
    }

    public final void h1() {
        lm1 lm1Var = this.F;
        if (lm1Var != null) {
            gt3 gt3Var = this.D;
            if (gt3Var != null) {
                gt3Var.b(new km1(lm1Var));
            }
            this.F = null;
        }
    }

    public abstract Object i1(j7 j7Var, im1 im1Var);

    public final void j1() {
        this.J = 0L;
        jl1 jl1Var = this.I;
        il1 il1Var = il1.m;
        if (jl1Var == null) {
            jl1Var = new jl1();
            jl1Var.a = il1Var;
            jl1Var.b = false;
            jl1Var.c = false;
            this.I = jl1Var;
        }
        jl1Var.a = il1Var;
        jl1Var.b = false;
        jl1Var.c = false;
        this.P = jl1Var;
    }

    public final void k1(ap4 ap4Var, long j, kf6 kf6Var) {
        kl1 kl1Var = this.O;
        if (kl1Var == null) {
            kl1Var = new kl1();
            kl1Var.a = null;
            kl1Var.b = Long.MAX_VALUE;
            this.O = kl1Var;
        }
        kl1Var.a = ap4Var;
        kl1Var.b = j;
        kf6Var.b = 0L;
        this.P = kl1Var;
    }

    public final void m1(rl1 rl1Var) {
        if ((rl1Var instanceof pl1) && !this.G) {
            this.G = true;
            x1();
        }
        s1().l(rl1Var);
    }

    public abstract void o1(ql1 ql1Var);

    @Override // com.aibrowser.runtime.zk2
    public final void p0() {
        yk2 yk2Var = this.S;
        if (yk2Var != null) {
            yk2Var.f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p1(h11 h11Var) throws Throwable {
        fm1 fm1Var;
        if (h11Var instanceof fm1) {
            fm1Var = (fm1) h11Var;
            int i = fm1Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                fm1Var.m = i - Integer.MIN_VALUE;
            } else {
                fm1Var = new fm1(this, h11Var);
            }
        } else {
            fm1Var = new fm1(this, h11Var);
        }
        Object obj = fm1Var.k;
        int i2 = fm1Var.m;
        if (i2 == 0) {
            et2.M(obj);
            lm1 lm1Var = this.F;
            if (lm1Var != null) {
                gt3 gt3Var = this.D;
                if (gt3Var != null) {
                    km1 km1Var = new km1(lm1Var);
                    fm1Var.m = 1;
                    Object objA = gt3Var.a(km1Var, fm1Var);
                    e31 e31Var = e31.k;
                    if (objA == e31Var) {
                        return e31Var;
                    }
                }
            }
            o1(new ql1(0L));
            return nm6.a;
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        this.F = null;
        o1(new ql1(0L));
        return nm6.a;
    }

    public void q0(to4 to4Var, uo4 uo4Var, long j) {
        Object obj;
        Object obj2;
        String str;
        Object obj3;
        jl1 jl1Var;
        boolean z = true;
        this.H = true;
        if (this.C) {
            if (this.K == null) {
                db2 db2Var = new db2(this);
                e1(db2Var);
                this.K = db2Var;
            }
            jg8 jg8Var = this.P;
            Object obj4 = jg8Var;
            if (jg8Var == null) {
                jl1 jl1Var2 = this.I;
                if (jl1Var2 == null) {
                    jl1Var = jl1Var2;
                    jl1 jl1Var3 = new jl1();
                    jl1Var3.a = il1.m;
                    jl1Var3.b = false;
                    jl1Var3.c = false;
                    this.I = jl1Var3;
                    jl1Var = jl1Var3;
                }
                jl1Var = jl1Var2;
                this.P = jl1Var;
                obj4 = jl1Var;
            }
            boolean z2 = obj4 instanceof jl1;
            uo4 uo4Var2 = uo4.k;
            uo4 uo4Var3 = uo4.l;
            if (z2) {
                jl1 jl1Var4 = (jl1) obj4;
                if (!to4Var.a.isEmpty() && f56.f(to4Var, false, false)) {
                    ap4 ap4Var = (ap4) is0.D0(to4Var.a);
                    int i = em1.a[jl1Var4.a.ordinal()];
                    il1 il1Var = il1.l;
                    il1 il1Var2 = il1.k;
                    il1 il1Var3 = i == 1 ? !w1() ? il1Var2 : il1Var : jl1Var4.a;
                    jl1Var4.a = il1Var3;
                    if (uo4Var == uo4Var2) {
                        if (il1Var3 == il1Var) {
                            ap4Var.a();
                            jl1Var4.b = true;
                        }
                        jl1Var4.c = true;
                    }
                    if (uo4Var == uo4Var3) {
                        if (il1Var3 == il1Var2) {
                            l1(this, ap4Var, ap4Var.a, 0L, 12);
                            return;
                        }
                        if (jl1Var4.b) {
                            v1(ap4Var, ap4Var, 0L);
                            u1(ap4Var, 0L);
                            long j2 = ap4Var.a;
                            ml1 ml1Var = this.M;
                            if (ml1Var == null) {
                                ml1Var = new ml1();
                                this.M = ml1Var;
                            }
                            ml1Var.b(j2);
                            this.P = ml1Var;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z3 = obj4 instanceof ll1;
            uo4 uo4Var4 = uo4.m;
            Object obj5 = null;
            if (!z3) {
                if (obj4 instanceof kl1) {
                    kl1 kl1Var = (kl1) obj4;
                    if (uo4Var != uo4Var4) {
                        return;
                    }
                    List list = to4Var.a;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (((ap4) list.get(i2)).c()) {
                            z = false;
                            break;
                        }
                    }
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (((ap4) list.get(i3)).d) {
                            if (list.isEmpty()) {
                                break;
                            }
                            if (z) {
                                long j3 = ((ap4) is0.D0(list)).c;
                                ap4 ap4Var2 = kl1Var.a;
                                ap4Var2.getClass();
                                long jE = c34.e(j3, ap4Var2.c);
                                ap4 ap4Var3 = kl1Var.a;
                                if (ap4Var3 != null) {
                                    l1(this, ap4Var3, kl1Var.b, jE, 8);
                                    return;
                                } else {
                                    lw.n("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j1();
                    return;
                }
                if (!(obj4 instanceof ml1)) {
                    lw.q();
                    return;
                }
                ml1 ml1Var2 = (ml1) obj4;
                if (uo4Var != uo4Var3) {
                    return;
                }
                long jA = ml1Var2.a();
                List list2 = to4Var.a;
                int size3 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj = null;
                        break;
                    }
                    obj = list2.get(i4);
                    if (ao2.r(((ap4) obj).a, jA)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                ap4 ap4Var4 = (ap4) obj;
                if (ap4Var4 == null) {
                    return;
                }
                boolean zN = qu2.n(ap4Var4);
                Object obj6 = nl1.a;
                if (!zN) {
                    if (ap4Var4.c()) {
                        s1().l(obj6);
                        return;
                    } else {
                        if (c34.c(qu2.C(ap4Var4, true)) == 0.0f) {
                            return;
                        }
                        u1(ap4Var4, qu2.C(ap4Var4, false));
                        ap4Var4.a();
                        return;
                    }
                }
                List list3 = to4Var.a;
                int size4 = list3.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    Object obj7 = list3.get(i5);
                    if (((ap4) obj7).d) {
                        obj5 = obj7;
                        break;
                    }
                }
                ap4 ap4Var5 = (ap4) obj5;
                if (ap4Var5 != null) {
                    ml1Var2.b(ap4Var5.a);
                    return;
                }
                if (ap4Var4.c() || !qu2.n(ap4Var4)) {
                    s1().l(obj6);
                } else {
                    float fE = ((as6) t60.s(this, ay0.t)).e();
                    bb8.a(t1(), ap4Var4);
                    long jP = t1().p(za8.a(fE, fE));
                    t1().B();
                    s1().l(new ql1(sm1.b(jP)));
                    this.H = false;
                }
                j1();
                return;
            }
            ll1 ll1Var = (ll1) obj4;
            if (uo4Var == uo4Var2) {
                return;
            }
            List list4 = to4Var.a;
            int size5 = list4.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size5) {
                    obj2 = null;
                    break;
                }
                obj2 = list4.get(i6);
                if (ao2.r(((ap4) obj2).a, ll1Var.b)) {
                    break;
                } else {
                    i6++;
                }
            }
            ap4 ap4Var6 = (ap4) obj2;
            if (ap4Var6 == null) {
                int size6 = list4.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list4.get(i7);
                    if (((ap4) obj3).d) {
                        break;
                    } else {
                        i7++;
                    }
                }
                ap4Var6 = (ap4) obj3;
                if (ap4Var6 == null) {
                    j1();
                    return;
                }
                ll1Var.b = ap4Var6.a;
            }
            if (uo4Var != uo4Var3) {
                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
            } else if (ap4Var6.c()) {
                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                ap4 ap4Var7 = ll1Var.a;
                if (ap4Var7 == null) {
                    lw.n("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j4 = ll1Var.b;
                kf6 kf6Var = this.R;
                if (kf6Var == null) {
                    lw.n(str);
                    return;
                }
                k1(ap4Var7, j4, kf6Var);
            } else if (qu2.n(ap4Var6)) {
                int size7 = list4.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list4.get(i8);
                    if (((ap4) obj8).d) {
                        obj5 = obj8;
                        break;
                    }
                }
                ap4 ap4Var8 = (ap4) obj5;
                if (ap4Var8 == null) {
                    j1();
                } else {
                    ll1Var.b = ap4Var8.a;
                }
                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
            } else {
                float fJ = cm1.j((as6) t60.s(this, ay0.t), ap4Var6.i);
                kf6 kf6Var2 = this.R;
                if (kf6Var2 == null) {
                    lw.n("Touch slop detector not initialized.");
                    return;
                }
                long jA2 = kf6.a(kf6Var2, qu2.C(ap4Var6, true), fJ);
                if ((9223372034707292159L & jA2) != 9205357640488583168L) {
                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                    long jF = c34.f(this.J, qu2.C(ap4Var6, false));
                    this.J = jF;
                    float fAtan2 = ((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (this.J & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jF >> 32))))) * 57.29578f;
                    c74 c74Var = this.A;
                    boolean zA = c74Var == null ? true : sm1.a(c74Var, fAtan2);
                    i15 i15Var = new i15();
                    sm1.c(this, new dm1(fAtan2, i15Var));
                    if (zA || !i15Var.k) {
                        ap4Var6.a();
                        ap4 ap4Var9 = ll1Var.a;
                        ap4Var9.getClass();
                        v1(ap4Var9, ap4Var6, jA2);
                        u1(ap4Var6, jA2);
                        long j5 = ap4Var6.a;
                        ml1 ml1Var3 = this.M;
                        if (ml1Var3 == null) {
                            ml1Var3 = new ml1();
                            this.M = ml1Var3;
                        }
                        ml1Var3.b(j5);
                        this.P = ml1Var3;
                    } else {
                        ll1Var.c = true;
                    }
                } else {
                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                    ll1Var.c = true;
                    this.J = c34.f(this.J, qu2.C(ap4Var6, true));
                }
            }
            if (uo4Var == uo4Var4 && ll1Var.c) {
                if (!ap4Var6.c()) {
                    ll1Var.c = false;
                    return;
                }
                ap4 ap4Var10 = ll1Var.a;
                if (ap4Var10 == null) {
                    lw.n("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j6 = ll1Var.b;
                kf6 kf6Var3 = this.R;
                if (kf6Var3 != null) {
                    k1(ap4Var10, j6, kf6Var3);
                } else {
                    lw.n(str);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q1(pl1 pl1Var, h11 h11Var) {
        gm1 gm1Var;
        gt3 gt3Var;
        lm1 lm1Var;
        pl1 pl1Var2;
        lm1 lm1Var2;
        if (h11Var instanceof gm1) {
            gm1Var = (gm1) h11Var;
            int i = gm1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gm1Var.o = i - Integer.MIN_VALUE;
            } else {
                gm1Var = new gm1(this, h11Var);
            }
        } else {
            gm1Var = new gm1(this, h11Var);
        }
        Object obj = gm1Var.m;
        int i2 = gm1Var.o;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            lm1 lm1Var3 = this.F;
            if (lm1Var3 != null && (gt3Var = this.D) != null) {
                km1 km1Var = new km1(lm1Var3);
                gm1Var.k = pl1Var;
                gm1Var.o = 1;
                if (gt3Var.a(km1Var, gm1Var) != e31Var) {
                }
                return e31Var;
            }
            this.F = lm1Var;
            n1(pl1Var.a());
            return nm6.a;
        }
        if (i2 == 1) {
            pl1Var = gm1Var.k;
            et2.M(obj);
        } else {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lm1Var2 = gm1Var.l;
            pl1Var2 = gm1Var.k;
            et2.M(obj);
        }
        lm1Var = lm1Var2;
        pl1Var = pl1Var2;
        this.F = lm1Var;
        n1(pl1Var.a());
        return nm6.a;
        lm1Var = new lm1();
        gt3 gt3Var2 = this.D;
        if (gt3Var2 != null) {
            gm1Var.k = pl1Var;
            gm1Var.l = lm1Var;
            gm1Var.o = 2;
            if (gt3Var2.a(lm1Var, gm1Var) != e31Var) {
                pl1Var2 = pl1Var;
                lm1Var2 = lm1Var;
                lm1Var = lm1Var2;
                pl1Var = pl1Var2;
            }
            return e31Var;
        }
        this.F = lm1Var;
        n1(pl1Var.a());
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r1(ql1 ql1Var, h11 h11Var) throws Throwable {
        hm1 hm1Var;
        if (h11Var instanceof hm1) {
            hm1Var = (hm1) h11Var;
            int i = hm1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                hm1Var.n = i - Integer.MIN_VALUE;
            } else {
                hm1Var = new hm1(this, h11Var);
            }
        } else {
            hm1Var = new hm1(this, h11Var);
        }
        Object obj = hm1Var.l;
        int i2 = hm1Var.n;
        if (i2 == 0) {
            et2.M(obj);
            lm1 lm1Var = this.F;
            if (lm1Var != null) {
                gt3 gt3Var = this.D;
                if (gt3Var != null) {
                    mm1 mm1Var = new mm1(lm1Var);
                    hm1Var.k = ql1Var;
                    hm1Var.n = 1;
                    Object objA = gt3Var.a(mm1Var, hm1Var);
                    e31 e31Var = e31.k;
                    if (objA == e31Var) {
                        return e31Var;
                    }
                }
            }
            o1(ql1Var);
            return nm6.a;
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ql1Var = hm1Var.k;
        et2.M(obj);
        this.F = null;
        o1(ql1Var);
        return nm6.a;
    }

    public final en0 s1() {
        rd0 rd0Var = this.E;
        if (rd0Var != null) {
            return rd0Var;
        }
        lw.n("Events channel not initialized.");
        return null;
    }

    @Override // com.aibrowser.runtime.zk2
    public final void t0(yf yfVar, uo4 uo4Var) {
        if (this.C) {
            yk2 yk2Var = this.S;
            if (yk2Var == null) {
                yk2Var = new yk2(this);
                this.S = yk2Var;
            }
            if (this.L == null) {
                db2 db2Var = new db2(yk2Var);
                e1(db2Var);
                this.L = db2Var;
            }
            yk2 yk2Var2 = this.S;
            if (yk2Var2 != null) {
                yk2Var2.d(yfVar, uo4Var);
            }
        }
    }

    public final fr2 t1() {
        fr2 fr2Var = this.Q;
        if (fr2Var != null) {
            return fr2Var;
        }
        lw.n("Velocity Tracker not initialized.");
        return null;
    }

    public final void u1(ap4 ap4Var, long j) {
        this.J = c34.f(this.J, j);
        bb8.a(t1(), ap4Var);
        s1().l(new ol1(j));
    }

    public final void v1(ap4 ap4Var, ap4 ap4Var2, long j) {
        if (this.Q == null) {
            this.Q = new fr2((byte) 28);
        }
        bb8.a(t1(), ap4Var);
        long jE = c34.e(ap4Var2.c, j);
        if (((Boolean) this.B.A(new jp4(ap4Var.i))).booleanValue()) {
            if (!this.G) {
                if (this.E == null) {
                    this.E = qp2.h(Integer.MAX_VALUE, 6, null);
                }
                x1();
            }
            s1().l(new pl1(jE, 0));
        }
    }

    public boolean w1() {
        hf5 hf5Var = ((af5) this).b0;
        if (hf5Var.a.a()) {
            return true;
        }
        mf mfVar = hf5Var.b;
        return mfVar != null ? mfVar.e() : false;
    }

    public final void x1() {
        this.G = true;
        g11 g11Var = null;
        if (this.E == null) {
            this.E = qp2.h(Integer.MAX_VALUE, 6, null);
        }
        qp2.U(S0(), null, null, new im1((byte) 0, g11Var, (Object) this), 3);
    }

    public final void y1(k82 k82Var, boolean z, gt3 gt3Var, c74 c74Var, boolean z2) {
        this.B = k82Var;
        boolean z3 = true;
        if (this.C != z) {
            this.C = z;
            if (!z) {
                db2 db2Var = this.L;
                if (db2Var != null) {
                    f1(db2Var);
                }
                db2 db2Var2 = this.K;
                if (db2Var2 != null) {
                    f1(db2Var2);
                }
                this.L = null;
                this.K = null;
                h1();
                this.S = null;
            }
            z2 = true;
        }
        if (!qp2.o(this.D, gt3Var)) {
            h1();
            this.D = gt3Var;
        }
        if (this.A != c74Var) {
            this.A = c74Var;
        } else {
            z3 = z2;
        }
        if (z3) {
            if (this.H) {
                j1();
                if (this.G) {
                    s1().l(nl1.a);
                }
                this.Q = null;
            }
            yk2 yk2Var = this.S;
            if (yk2Var != null) {
                yk2Var.f();
            }
        }
    }

    public void n1(long j) {
    }
}
