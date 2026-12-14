package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yk2 implements qm1 {
    public final jm1 k;
    public tk2 l;
    public wk2 m;
    public vk2 n;
    public uk2 o;
    public il8 p;
    public fr2 q;
    public kf6 r;
    public final oa s;
    public final oa t;

    public yk2(jm1 jm1Var) {
        this.k = jm1Var;
        oa oaVar = new oa((byte) 4);
        oaVar.m = new tt3();
        this.s = oaVar;
        oa oaVar2 = new oa((byte) 9);
        oaVar2.m = new kt3();
        this.t = oaVar2;
    }

    public static void c(yk2 yk2Var, rk2 rk2Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        jm1 jm1Var = yk2Var.k;
        vk2 vk2Var = yk2Var.n;
        if (vk2Var == null) {
            vk2Var = new vk2();
            vk2Var.a = null;
            vk2Var.b = Long.MAX_VALUE;
            vk2Var.c = false;
            yk2Var.n = vk2Var;
        }
        vk2Var.a = rk2Var;
        vk2Var.b = j;
        kf6 kf6Var = yk2Var.r;
        c74 c74Var = jm1Var.A;
        if (kf6Var == null) {
            yk2Var.r = new kf6(c74Var, 2);
        } else {
            kf6Var.a = c74Var;
            kf6Var.b = j2;
        }
        vk2Var.c = false;
        yk2Var.p = vk2Var;
    }

    @Override // com.aibrowser.runtime.cb2
    public final String R() {
        il8 il8Var = this.p;
        if (il8Var instanceof tk2) {
            return ((tk2) il8Var).c ? "waiting" : "idle";
        }
        if ((il8Var instanceof vk2) || (il8Var instanceof uk2)) {
            return "waiting";
        }
        return il8Var instanceof wk2 ? "recognized" : "idle";
    }

    public final void a() {
        tk2 tk2Var = this.l;
        sk2 sk2Var = sk2.m;
        if (tk2Var == null) {
            tk2Var = new tk2();
            tk2Var.a = sk2Var;
            tk2Var.b = false;
            tk2Var.c = false;
            this.l = tk2Var;
        }
        tk2Var.a = sk2Var;
        tk2Var.b = false;
        tk2Var.c = false;
        this.p = tk2Var;
    }

    public final void b(rk2 rk2Var, long j, kf6 kf6Var) {
        uk2 uk2Var = this.o;
        if (uk2Var == null) {
            uk2Var = new uk2();
            uk2Var.a = null;
            uk2Var.b = Long.MAX_VALUE;
            this.o = uk2Var;
        }
        uk2Var.a = rk2Var;
        uk2Var.b = j;
        kf6Var.b = 0L;
        this.p = uk2Var;
    }

    @Override // com.aibrowser.runtime.qm1
    public final c74 b0() {
        return this.k.A;
    }

    public final void d(yf yfVar, uo4 uo4Var) {
        Object obj;
        Object obj2;
        char c;
        long j;
        float f;
        float fIntBitsToFloat;
        boolean z;
        uo4 uo4Var2;
        Object obj3;
        Object obj4;
        Object obj5;
        tk2 tk2Var;
        int i = yfVar.l;
        ArrayList arrayList = (ArrayList) yfVar.m;
        il8 il8Var = this.p;
        Object obj6 = il8Var;
        if (il8Var == null) {
            tk2 tk2Var2 = this.l;
            if (tk2Var2 == null) {
                tk2Var = tk2Var2;
                tk2 tk2Var3 = new tk2();
                tk2Var3.a = sk2.m;
                tk2Var3.b = false;
                tk2Var3.c = false;
                this.l = tk2Var3;
                tk2Var = tk2Var3;
            }
            tk2Var = tk2Var2;
            this.p = tk2Var;
            obj6 = tk2Var;
        }
        boolean z2 = obj6 instanceof tk2;
        uo4 uo4Var3 = uo4.k;
        uo4 uo4Var4 = uo4.l;
        jm1 jm1Var = this.k;
        if (z2) {
            tk2 tk2Var4 = (tk2) obj6;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!jl8.a((rk2) arrayList.get(i2))) {
                    return;
                }
            }
            rk2 rk2Var = (rk2) is0.D0(arrayList);
            int i3 = xk2.a[tk2Var4.a.ordinal()];
            sk2 sk2Var = sk2.l;
            sk2 sk2Var2 = sk2.k;
            sk2 sk2Var3 = i3 == 1 ? !jm1Var.w1() ? sk2Var2 : sk2Var : tk2Var4.a;
            tk2Var4.a = sk2Var3;
            if (uo4Var == uo4Var3) {
                if (sk2Var3 == sk2Var) {
                    rk2Var.i = true;
                    tk2Var4.b = true;
                }
                tk2Var4.c = true;
            }
            if (uo4Var == uo4Var4) {
                if (sk2Var3 == sk2Var2) {
                    c(this, rk2Var, rk2Var.a, 0L, 12);
                    return;
                }
                if (tk2Var4.b) {
                    h(rk2Var, rk2Var, new qk2(i), 0L);
                    g(rk2Var, new qk2(i), 0L);
                    long j2 = rk2Var.a;
                    wk2 wk2Var = this.m;
                    if (wk2Var == null) {
                        wk2Var = new wk2();
                        wk2Var.a = Long.MAX_VALUE;
                        this.m = wk2Var;
                    }
                    wk2Var.a = j2;
                    this.p = wk2Var;
                    return;
                }
                return;
            }
            return;
        }
        boolean z3 = obj6 instanceof vk2;
        uo4 uo4Var5 = uo4.m;
        if (z3) {
            vk2 vk2Var = (vk2) obj6;
            if (uo4Var == uo4Var3) {
                return;
            }
            int size2 = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    uo4Var2 = uo4Var5;
                    obj3 = null;
                    break;
                }
                obj3 = arrayList.get(i4);
                uo4Var2 = uo4Var5;
                if (ao2.r(((rk2) obj3).a, vk2Var.b)) {
                    break;
                }
                i4++;
                uo4Var5 = uo4Var2;
            }
            rk2 rk2Var2 = (rk2) obj3;
            if (rk2Var2 == null) {
                int size3 = arrayList.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size3) {
                        obj5 = null;
                        break;
                    }
                    obj5 = arrayList.get(i5);
                    if (((rk2) obj5).d) {
                        break;
                    } else {
                        i5++;
                    }
                }
                rk2Var2 = (rk2) obj5;
                if (rk2Var2 == null) {
                    a();
                    return;
                }
                vk2Var.b = rk2Var2.a;
            }
            rk2 rk2Var3 = rk2Var2;
            if (uo4Var == uo4Var4) {
                if (rk2Var3.i) {
                    rk2 rk2Var4 = vk2Var.a;
                    if (rk2Var4 == null) {
                        lw.n("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j3 = vk2Var.b;
                    kf6 kf6Var = this.r;
                    if (kf6Var == null) {
                        lw.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    b(rk2Var4, j3, kf6Var);
                } else if (jl8.b(rk2Var3)) {
                    int size4 = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size4) {
                            obj4 = null;
                            break;
                        }
                        obj4 = arrayList.get(i6);
                        if (((rk2) obj4).d) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    rk2 rk2Var5 = (rk2) obj4;
                    if (rk2Var5 == null) {
                        a();
                    } else {
                        vk2Var.b = rk2Var5.a;
                    }
                } else {
                    as6 as6Var = (as6) t60.s(jm1Var, ay0.t);
                    float f2 = cm1.a;
                    float f3 = as6Var.f();
                    kf6 kf6Var2 = this.r;
                    if (kf6Var2 == null) {
                        lw.n("Touch slop detector not initialized.");
                        return;
                    }
                    long jA = kf6.a(kf6Var2, jl8.c(rk2Var3, jm1Var.A, new qk2(i), true), f3);
                    if ((9223372034707292159L & jA) != 9205357640488583168L) {
                        rk2Var3.i = true;
                        rk2 rk2Var6 = vk2Var.a;
                        rk2Var6.getClass();
                        h(rk2Var6, rk2Var3, new qk2(i), jA);
                        g(rk2Var3, new qk2(i), jA);
                        long j4 = rk2Var3.a;
                        wk2 wk2Var2 = this.m;
                        if (wk2Var2 == null) {
                            wk2Var2 = new wk2();
                            wk2Var2.a = Long.MAX_VALUE;
                            this.m = wk2Var2;
                        }
                        wk2Var2.a = j4;
                        this.p = wk2Var2;
                    } else {
                        vk2Var.c = true;
                    }
                }
            }
            if (uo4Var == uo4Var2 && vk2Var.c) {
                if (!rk2Var3.i) {
                    vk2Var.c = false;
                    return;
                }
                rk2 rk2Var7 = vk2Var.a;
                if (rk2Var7 == null) {
                    lw.n("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j5 = vk2Var.b;
                kf6 kf6Var3 = this.r;
                if (kf6Var3 != null) {
                    b(rk2Var7, j5, kf6Var3);
                    return;
                } else {
                    lw.n("AwaitTouchSlop.touchSlopDetector was not initialized");
                    return;
                }
            }
            return;
        }
        if (obj6 instanceof uk2) {
            uk2 uk2Var = (uk2) obj6;
            if (uo4Var != uo4Var5) {
                return;
            }
            int size5 = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size5) {
                    z = true;
                    break;
                } else {
                    if (((rk2) arrayList.get(i7)).i) {
                        z = false;
                        break;
                    }
                    i7++;
                }
            }
            int size6 = arrayList.size();
            for (int i8 = 0; i8 < size6; i8++) {
                if (((rk2) arrayList.get(i8)).d) {
                    if (arrayList.isEmpty()) {
                        break;
                    }
                    if (z) {
                        long jD = jl8.d((rk2) is0.D0(arrayList), jm1Var.A, new qk2(i));
                        rk2 rk2Var8 = uk2Var.a;
                        rk2Var8.getClass();
                        long jE = c34.e(jD, jl8.d(rk2Var8, jm1Var.A, new qk2(i)));
                        rk2 rk2Var9 = uk2Var.a;
                        if (rk2Var9 != null) {
                            c(this, rk2Var9, uk2Var.b, jE, 8);
                            return;
                        } else {
                            lw.n("AwaitGesturePickup.initialDown was not initialized.");
                            return;
                        }
                    }
                    return;
                }
            }
            a();
            return;
        }
        if (!(obj6 instanceof wk2)) {
            bv1.p();
            return;
        }
        wk2 wk2Var3 = (wk2) obj6;
        if (uo4Var != uo4Var4) {
            return;
        }
        long j6 = wk2Var3.a;
        int size7 = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size7) {
                obj = null;
                break;
            }
            obj = arrayList.get(i9);
            if (ao2.r(((rk2) obj).a, j6)) {
                break;
            } else {
                i9++;
            }
        }
        rk2 rk2Var10 = (rk2) obj;
        if (rk2Var10 == null) {
            return;
        }
        long j7 = rk2Var10.c;
        boolean zB = jl8.b(rk2Var10);
        nl1 nl1Var = nl1.a;
        if (!zB) {
            if (rk2Var10.i) {
                jm1Var.m1(nl1Var);
                return;
            } else {
                if (c34.c(jl8.c(rk2Var10, jm1Var.A, new qk2(i), true)) == 0.0f) {
                    return;
                }
                g(rk2Var10, new qk2(i), jl8.c(rk2Var10, jm1Var.A, new qk2(i), false));
                rk2Var10.i = true;
                return;
            }
        }
        int size8 = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size8) {
                obj2 = null;
                break;
            }
            Object obj7 = arrayList.get(i10);
            if (((rk2) obj7).d) {
                obj2 = obj7;
                break;
            }
            i10++;
        }
        rk2 rk2Var11 = (rk2) obj2;
        if (rk2Var11 != null) {
            wk2Var3.a = rk2Var11.a;
            return;
        }
        if (rk2Var10.i || !jl8.b(rk2Var10)) {
            jm1Var.m1(nl1Var);
        } else {
            fr2 fr2VarE = e();
            c74 c74Var = jm1Var.A;
            oa oaVar = this.s;
            tt3 tt3Var = (tt3) oaVar.m;
            char c2 = ' ';
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j7 >> 32));
            long j8 = 4294967295L;
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j7 & 4294967295L));
            if (jl8.a(rk2Var10)) {
                oaVar.l = 0;
                tt3Var.d();
            }
            if (jl8.b(rk2Var10) || jl8.a(rk2Var10)) {
                c = ' ';
                j = 4294967295L;
                f = 0.0f;
            } else {
                if (tt3Var.b == 3) {
                    int i11 = oaVar.l;
                    oaVar.l = i11 + 1;
                    tt3Var.o(i11, rk2Var10);
                } else {
                    tt3Var.a(rk2Var10);
                }
                if (oaVar.l == 3) {
                    oaVar.l = 0;
                }
                Object[] objArr = tt3Var.a;
                int i12 = tt3Var.b;
                int i13 = 0;
                float fIntBitsToFloat4 = 0.0f;
                while (i13 < i12) {
                    char c3 = c2;
                    fIntBitsToFloat4 = Float.intBitsToFloat((int) (((rk2) objArr[i13]).c >> c3)) + fIntBitsToFloat4;
                    i13++;
                    c2 = c3;
                }
                c = c2;
                f = 0.0f;
                int i14 = tt3Var.b;
                fIntBitsToFloat2 = fIntBitsToFloat4 / i14;
                Object[] objArr2 = tt3Var.a;
                float fIntBitsToFloat5 = 0.0f;
                int i15 = 0;
                while (i15 < i14) {
                    long j9 = j8;
                    fIntBitsToFloat5 += Float.intBitsToFloat((int) (((rk2) objArr2[i15]).c & j9));
                    i15++;
                    j8 = j9;
                }
                j = j8;
                fIntBitsToFloat3 = fIntBitsToFloat5 / tt3Var.b;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j);
            if (c74Var != null) {
                if (i == 1) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> c));
                } else if (i == 2) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j));
                }
                jFloatToRawIntBits = c74Var == c74.l ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c) | (((long) Float.floatToRawIntBits(f)) & j) : (((long) Float.floatToRawIntBits(f)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j);
            }
            ((pt) fr2VarE.l).a(rk2Var10.b, jFloatToRawIntBits);
            float fE = ((as6) t60.s(jm1Var, ay0.t)).e();
            long jP = e().p(za8.a(fE, fE));
            e().B();
            jm1Var.m1(new ql1(sm1.b(jP), true));
        }
        a();
    }

    public final fr2 e() {
        fr2 fr2Var = this.q;
        if (fr2Var != null) {
            return fr2Var;
        }
        lw.n("Velocity Tracker not initialized.");
        return null;
    }

    public final void f() {
        a();
        jm1 jm1Var = this.k;
        if (jm1Var.G) {
            jm1Var.m1(nl1.a);
        }
        this.q = null;
        oa oaVar = this.t;
        oaVar.l = 0;
        ((kt3) oaVar.m).b = 0;
    }

    public final void g(rk2 rk2Var, qk2 qk2Var, long j) {
        long j2;
        float fIntBitsToFloat;
        long j3 = rk2Var.c;
        jm1 jm1Var = this.k;
        c74 c74Var = jm1Var.A;
        c74Var.getClass();
        oj0 oj0Var = sm1.a;
        long j4 = 4294967295L;
        if (Math.abs(Float.intBitsToFloat((int) (c74Var == c74.k ? j & 4294967295L : j >> 32))) > 2.0f) {
            fr2 fr2VarE = e();
            c74 c74Var2 = jm1Var.A;
            oa oaVar = this.s;
            tt3 tt3Var = (tt3) oaVar.m;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 >> 32));
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j3 & 4294967295L));
            if (jl8.a(rk2Var)) {
                oaVar.l = 0;
                tt3Var.d();
            }
            float fIntBitsToFloat4 = 0.0f;
            if (jl8.b(rk2Var) || jl8.a(rk2Var)) {
                j2 = 4294967295L;
            } else {
                if (tt3Var.b == 3) {
                    int i = oaVar.l;
                    oaVar.l = i + 1;
                    tt3Var.o(i, rk2Var);
                } else {
                    tt3Var.a(rk2Var);
                }
                if (oaVar.l == 3) {
                    oaVar.l = 0;
                }
                Object[] objArr = tt3Var.a;
                int i2 = tt3Var.b;
                int i3 = 0;
                float fIntBitsToFloat5 = 0.0f;
                while (i3 < i2) {
                    fIntBitsToFloat5 += Float.intBitsToFloat((int) (((rk2) objArr[i3]).c >> 32));
                    i3++;
                    j4 = j4;
                }
                j2 = j4;
                int i4 = tt3Var.b;
                fIntBitsToFloat2 = fIntBitsToFloat5 / i4;
                Object[] objArr2 = tt3Var.a;
                float fIntBitsToFloat6 = 0.0f;
                for (int i5 = 0; i5 < i4; i5++) {
                    fIntBitsToFloat6 += Float.intBitsToFloat((int) (((rk2) objArr2[i5]).c & j2));
                }
                fIntBitsToFloat3 = fIntBitsToFloat6 / tt3Var.b;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
            if (c74Var2 != null) {
                int i6 = qk2Var.a;
                if (i6 == 1) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                } else if (i6 == 2) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j2));
                }
                jFloatToRawIntBits = c74Var2 == c74.l ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & j2) : (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
            }
            ((pt) fr2VarE.l).a(rk2Var.b, jFloatToRawIntBits);
            oa oaVar2 = this.t;
            kt3 kt3Var = (kt3) oaVar2.m;
            if (kt3Var.b == 3) {
                int i7 = oaVar2.l;
                oaVar2.l = i7 + 1;
                kt3Var.e(j, i7);
            } else {
                kt3Var.a(j);
            }
            if (oaVar2.l == 3) {
                oaVar2.l = 0;
            }
            long[] jArr = kt3Var.a;
            int i8 = kt3Var.b;
            float fIntBitsToFloat7 = 0.0f;
            for (int i9 = 0; i9 < i8; i9++) {
                fIntBitsToFloat7 += Float.intBitsToFloat((int) (jArr[i9] >> 32));
            }
            int i10 = kt3Var.b;
            float f = fIntBitsToFloat7 / i10;
            long[] jArr2 = kt3Var.a;
            for (int i11 = 0; i11 < i10; i11++) {
                fIntBitsToFloat4 = Float.intBitsToFloat((int) (jArr2[i11] & j2)) + fIntBitsToFloat4;
            }
            jm1Var.m1(new ol1((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4 / kt3Var.b)) & j2), true));
        }
    }

    public final void h(rk2 rk2Var, rk2 rk2Var2, qk2 qk2Var, long j) {
        char c;
        long j2;
        float fIntBitsToFloat;
        if (this.q == null) {
            this.q = new fr2((byte) 28);
        }
        fr2 fr2VarE = e();
        jm1 jm1Var = this.k;
        c74 c74Var = jm1Var.A;
        oa oaVar = this.s;
        tt3 tt3Var = (tt3) oaVar.m;
        char c2 = ' ';
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rk2Var.c >> 32));
        long j3 = 4294967295L;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (rk2Var.c & 4294967295L));
        if (jl8.a(rk2Var)) {
            oaVar.l = 0;
            tt3Var.d();
        }
        if (jl8.b(rk2Var) || jl8.a(rk2Var)) {
            c = ' ';
            j2 = 4294967295L;
        } else {
            if (tt3Var.b == 3) {
                int i = oaVar.l;
                oaVar.l = i + 1;
                tt3Var.o(i, rk2Var);
            } else {
                tt3Var.a(rk2Var);
            }
            if (oaVar.l == 3) {
                oaVar.l = 0;
            }
            Object[] objArr = tt3Var.a;
            int i2 = tt3Var.b;
            int i3 = 0;
            float fIntBitsToFloat4 = 0.0f;
            while (i3 < i2) {
                char c3 = c2;
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((rk2) objArr[i3]).c >> c3));
                i3++;
                c2 = c3;
                j3 = j3;
            }
            c = c2;
            j2 = j3;
            int i4 = tt3Var.b;
            fIntBitsToFloat2 = fIntBitsToFloat4 / i4;
            Object[] objArr2 = tt3Var.a;
            float fIntBitsToFloat5 = 0.0f;
            for (int i5 = 0; i5 < i4; i5++) {
                fIntBitsToFloat5 += Float.intBitsToFloat((int) (((rk2) objArr2[i5]).c & j2));
            }
            fIntBitsToFloat3 = fIntBitsToFloat5 / tt3Var.b;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j2);
        if (c74Var != null) {
            int i6 = qk2Var.a;
            if (i6 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> c));
            } else if (i6 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j2));
            }
            jFloatToRawIntBits = c74Var == c74.l ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & j2) : (((long) Float.floatToRawIntBits(0.0f)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
        }
        ((pt) fr2VarE.l).a(rk2Var.b, jFloatToRawIntBits);
        long jE = c34.e(jl8.d(rk2Var2, jm1Var.A, qk2Var), j);
        if (((Boolean) jm1Var.B.A(new jp4(1))).booleanValue()) {
            jm1Var.m1(new pl1(jE));
        }
        oa oaVar2 = this.t;
        oaVar2.l = 0;
        ((kt3) oaVar2.m).b = 0;
    }
}
