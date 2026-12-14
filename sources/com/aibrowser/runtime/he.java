package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewParent;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class he {
    public static final vs0 A;
    public static final ul6 B;
    public static final ul6 C;
    public static final ul6 D;
    public static final ul6 E;
    public static final ul6 F;
    public static final ul6 G;
    public static final ul6 H;
    public static final ap2 I;
    public static final ap2 J;
    public static final ap2 K;
    public static final ap2 L;
    public static final nv5 M;
    public static final nn5[] N;
    public static final dq5 O;
    public static final float P;
    public static final float Q;
    public static final so5 R;
    public static final /* synthetic */ int S = 0;
    public static final vs0 f;
    public static final float g;
    public static final float h;
    public static final vs0 i;
    public static final float j;
    public static final vs0 k;
    public static final float l;
    public static final vs0 m;
    public static final float n;
    public static final vs0 o;
    public static final float p;
    public static final al6 q;
    public static final vs0 r;
    public static final vs0 s;
    public static final vs0 t;
    public static final float u;
    public static final vs0 v;
    public static final vs0 w;
    public static final vs0 x;
    public static final float y;
    public static final vs0 z;
    public static final g11[] a = new g11[0];
    public static final mv0 b = new mv0(641200809, false, new tv0((byte) 12));
    public static final nv5 c = new nv5("UNDEFINED", (byte) 6);
    public static final nv5 d = new nv5("REUSABLE_CLAIMED", (byte) 6);
    public static final dq5 e = dq5.q;

    static {
        vs0 vs0Var = vs0.r;
        f = vs0Var;
        g = 0.38f;
        h = 8.0f;
        i = vs0Var;
        j = 0.12f;
        k = vs0Var;
        l = 0.12f;
        m = vs0.y;
        n = 1.0f;
        o = vs0.u;
        p = 1.0f;
        q = al6.o;
        vs0 vs0Var2 = vs0.q;
        r = vs0Var2;
        vs0 vs0Var3 = vs0.s;
        s = vs0Var3;
        t = vs0Var;
        u = 0.38f;
        v = vs0Var2;
        w = vs0.v;
        x = vs0Var;
        y = 0.38f;
        z = vs0Var2;
        A = vs0Var3;
        B = new ul6((byte) 5, true);
        C = new ul6((byte) 1, true);
        D = new ul6((byte) 3, false);
        E = new ul6((byte) 2, true);
        F = new ul6((byte) 4, true);
        G = new ul6((byte) 6, true);
        H = new ul6((byte) 7, false);
        I = new ap2((byte) 2, true);
        J = new ap2((byte) 3, true);
        K = new ap2((byte) 0, true);
        L = new ap2((byte) 1, true);
        M = new nv5("NO_OWNER", (byte) 6);
        N = new nn5[0];
        O = dq5.n;
        P = 8.0f;
        Q = 24.0f;
        R = new so5((byte) 10);
    }

    public static final wt1 W(Enum[] enumArr) {
        enumArr.getClass();
        return new wt1(enumArr);
    }

    public static final boolean X(long j2, long j3) {
        return j2 == j3;
    }

    public static final fc1 Y(u21 u21Var) {
        s21 s21VarB0 = u21Var.b0(hq3.m);
        fc1 fc1Var = s21VarB0 instanceof fc1 ? (fc1) s21VarB0 : null;
        return fc1Var == null ? ja1.a : fc1Var;
    }

    public static final void a(int i2, k82 k82Var, z92 z92Var, lq3 lq3Var) {
        z92Var.X(-932836462);
        int i3 = (z92Var.f(lq3Var) ? 4 : 2) | i2 | (z92Var.h(k82Var) ? 32 : 16);
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            vp2.a(z92Var, qp2.G(lq3Var, k82Var));
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new k70((byte) 2, i2, lq3Var, k82Var);
        }
    }

    public static final gy2 a0(a03 a03Var) {
        vy2 vy2VarJ = a03Var.J();
        if (vy2VarJ instanceof gy2) {
            return (gy2) vy2VarJ;
        }
        if (!(vy2VarJ instanceof c03)) {
            zu3.v("Only KClass supported as classifier, got ", vy2VarJ);
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + vy2VarJ + " from generic non-reified function. Such functionality cannot be supported because " + vy2VarJ + " is erased, either specify serializer explicitly or make calling function inline with reified " + vy2VarJ + '.');
    }

    public static final long b(float f2, boolean z2, boolean z3) {
        return (((z2 ? 1L : 0L) | (z3 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
    }

    public static final lq3 b0(s93 s93Var, q70 q70Var, c74 c74Var) {
        return new o93(s93Var, q70Var, c74Var);
    }

    public static final long c(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final lq3 c0(z92 z92Var, lq3 lq3Var) {
        if (lq3Var.c(new t4((byte) 17))) {
            return lq3Var;
        }
        z92Var.R(1219399079, 0, null, null);
        lq3 lq3Var2 = (lq3) lq3Var.g(new i0(z92Var, (byte) 3), iq3.k);
        z92Var.p(false);
        return lq3Var2;
    }

    public static final void d(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        z92Var.X(2064964257);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            e(lq3Var, mv0Var, z92Var, ((i3 << 3) & 896) | (i3 & 14) | 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new cj(lq3Var, mv0Var, i2, b2);
        }
    }

    public static final lq3 d0(z92 z92Var, lq3 lq3Var) {
        z92Var.W(439770924);
        lq3 lq3VarC0 = c0(z92Var, lq3Var);
        z92Var.p(false);
        return lq3VarC0;
    }

    public static final void e(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        z92Var.X(771959668);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.h(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= z92Var.h(mv0Var) ? 256 : 128;
        }
        byte b2 = 1;
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                hi4 hi4Var = new hi4(null, lr0.H);
                z92Var.g0(hi4Var);
                objK = hi4Var;
            }
            ku3 ku3Var = (ku3) objK;
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new b8(ku3Var, (byte) 1);
                z92Var.g0(objK2);
            }
            b91.f(x66.b.a(e0((z72) objK2, z92Var, 0)), ds3.e0(-291176396, new g8(lq3Var, ku3Var, mv0Var, (byte) 2), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new cj(lq3Var, mv0Var, i2, b2);
        }
    }

    public static final bj e0(z72 z72Var, z92 z92Var, int i2) {
        View view = (View) z92Var.j(ie.f);
        boolean zF = z92Var.f(view);
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zF || objK == obj) {
            objK = new bj(view, null, z72Var);
            z92Var.g0(objK);
        }
        bj bjVar = (bj) objK;
        boolean zH = z92Var.h(bjVar);
        Object objK2 = z92Var.K();
        if (zH || objK2 == obj) {
            objK2 = new ui(bjVar, (byte) 3);
            z92Var.g0(objK2);
        }
        rl3.f(bjVar, (k82) objK2, z92Var);
        return bjVar;
    }

    public static final void f(pg6 pg6Var, mg6 mg6Var, Object obj, Object obj2, mz1 mz1Var, z92 z92Var, int i2) {
        int i3;
        z92Var.X(867041821);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.f(pg6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.f(mg6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? z92Var.f(obj) : z92Var.h(obj) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? z92Var.f(obj2) : z92Var.h(obj2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? z92Var.f(mz1Var) : z92Var.h(mz1Var) ? 16384 : 8192;
        }
        if (!z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
            z92Var.Q();
        } else if (pg6Var.g()) {
            mg6Var.f(obj, obj2, mz1Var);
        } else {
            mg6Var.g(obj2, mz1Var, null, null);
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new pl3(pg6Var, mg6Var, obj, obj2, mz1Var, i2, (byte) 1);
        }
    }

    public static final pg6 f0(g83 g83Var, String str, z92 z92Var, int i2) {
        int i3 = (i2 & 14) ^ 6;
        boolean z2 = true;
        boolean z3 = (i3 > 4 && z92Var.f(g83Var)) || (i2 & 6) == 4;
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (z3 || objK == obj) {
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                Object rg6Var = new rg6(g83Var, str);
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                z92Var.g0(rg6Var);
                objK = rg6Var;
            } catch (Throwable th) {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                throw th;
            }
        }
        pg6 pg6Var = (pg6) objK;
        if (g83Var instanceof wj5) {
            z92Var.W(-1357398105);
            Object objK2 = z92Var.K();
            if (objK2 == obj) {
                objK2 = rl3.A(z92Var);
                z92Var.g0(objK2);
            }
            Object obj2 = (d31) objK2;
            boolean zH = z92Var.h(obj2) | ((i3 > 4 && z92Var.f(g83Var)) || (i2 & 6) == 4);
            Object objK3 = z92Var.K();
            if (zH || objK3 == obj) {
                objK3 = new i50(g83Var, obj2, (byte) 18);
                z92Var.g0(objK3);
            }
            rl3.f(obj2, (k82) objK3, z92Var);
            wj5 wj5Var = (wj5) g83Var;
            Object value = wj5Var.c.getValue();
            Object value2 = wj5Var.b.getValue();
            if ((i3 <= 4 || !z92Var.f(g83Var)) && (i2 & 6) != 4) {
                z2 = false;
            }
            Object objK4 = z92Var.K();
            if (z2 || objK4 == obj) {
                objK4 = new dm((byte) 5, null, g83Var);
                z92Var.g0(objK4);
            }
            rl3.j(value, value2, (o82) objK4, z92Var);
            z92Var.p(false);
        } else {
            z92Var.W(-1356407283);
            pg6Var.a(g83Var.k(), z92Var, 0);
            z92Var.p(false);
        }
        boolean zF = z92Var.f(pg6Var);
        Object objK5 = z92Var.K();
        if (zF || objK5 == obj) {
            objK5 = new sg6(pg6Var, (byte) 0);
            z92Var.g0(objK5);
        }
        rl3.f(pg6Var, (k82) objK5, z92Var);
        return pg6Var;
    }

    public static final boolean g(d36 d36Var) {
        List list = d36Var.o.C.a;
        int size = list.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (((ap4) list.get(i2)).d) {
                z2 = true;
                break;
            }
        }
        return !z2;
    }

    public static final void g0(g11 g11Var, Object obj) throws ni1 {
        if (!(g11Var instanceof oi1)) {
            g11Var.resumeWith(obj);
            return;
        }
        oi1 oi1Var = (oi1) g11Var;
        w21 w21Var = oi1Var.n;
        h11 h11Var = oi1Var.o;
        Throwable thA = b65.a(obj);
        Object ku0Var = thA == null ? obj : new ku0(thA, false);
        if (i0(w21Var, h11Var.getContext())) {
            oi1Var.p = ku0Var;
            oi1Var.m = 1;
            h0(w21Var, h11Var.getContext(), oi1Var);
            return;
        }
        dv1 dv1VarA = zc6.a();
        if (dv1VarA.m >= 4294967296L) {
            oi1Var.p = ku0Var;
            oi1Var.m = 1;
            dv1VarA.j0(oi1Var);
            return;
        }
        dv1VarA.k0(true);
        try {
            bt2 bt2Var = (bt2) h11Var.getContext().b0(lr0.G);
            if (bt2Var == null || bt2Var.b()) {
                Object obj2 = oi1Var.q;
                u21 context = h11Var.getContext();
                Object objQ = y75.Q(context, obj2);
                hm6 hm6VarU = objQ != y75.P ? b91.U(h11Var, context, objQ) : null;
                try {
                    h11Var.resumeWith(obj);
                    if (hm6VarU == null || hm6VarU.n0()) {
                        y75.K(context, objQ);
                    }
                } catch (Throwable th) {
                    if (hm6VarU == null || hm6VarU.n0()) {
                        y75.K(context, objQ);
                    }
                    throw th;
                }
            } else {
                oi1Var.resumeWith(et2.r(bt2Var.t()));
            }
            while (dv1VarA.m0()) {
            }
        } catch (Throwable th2) {
            try {
                oi1Var.f(th2);
            } finally {
                dv1VarA.i0(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061 A[LOOP:0: B:20:0x0054->B:24:0x0061, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x003c A[EDGE_INSN: B:28:0x003c->B:16:0x003c BREAK  A[LOOP:0: B:20:0x0054->B:24:0x0061], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:19:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(com.aibrowser.runtime.d36 r6, com.aibrowser.runtime.uo4 r7, com.aibrowser.runtime.s10 r8) {
        /*
            boolean r0 = r8 instanceof com.aibrowser.runtime.n52
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.n52 r0 = (com.aibrowser.runtime.n52) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.n52 r0 = new com.aibrowser.runtime.n52
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.m
            int r1 = r0.n
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2c
            com.aibrowser.runtime.uo4 r6 = r0.l
            com.aibrowser.runtime.d36 r7 = r0.k
            com.aibrowser.runtime.et2.M(r8)
            r5 = r7
            r7 = r6
            r6 = r5
            goto L4b
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            r6 = 0
            return r6
        L33:
            com.aibrowser.runtime.et2.M(r8)
            boolean r8 = g(r6)
            if (r8 != 0) goto L64
        L3c:
            r0.k = r6
            r0.l = r7
            r0.n = r2
            java.lang.Object r8 = r6.b(r7, r0)
            com.aibrowser.runtime.e31 r1 = com.aibrowser.runtime.e31.k
            if (r8 != r1) goto L4b
            return r1
        L4b:
            com.aibrowser.runtime.to4 r8 = (com.aibrowser.runtime.to4) r8
            java.util.List r8 = r8.a
            int r1 = r8.size()
            r3 = 0
        L54:
            if (r3 >= r1) goto L64
            java.lang.Object r4 = r8.get(r3)
            com.aibrowser.runtime.ap4 r4 = (com.aibrowser.runtime.ap4) r4
            boolean r4 = r4.d
            if (r4 == 0) goto L61
            goto L3c
        L61:
            int r3 = r3 + 1
            goto L54
        L64:
            com.aibrowser.runtime.nm6 r6 = com.aibrowser.runtime.nm6.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.he.h(com.aibrowser.runtime.d36, com.aibrowser.runtime.uo4, com.aibrowser.runtime.s10):java.lang.Object");
    }

    public static final void h0(w21 w21Var, u21 u21Var, Runnable runnable) throws ni1 {
        try {
            w21Var.c0(u21Var, runnable);
        } catch (Throwable th) {
            throw new ni1(th, w21Var, u21Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void i(h11 h11Var) {
        gc1 gc1Var;
        if (h11Var instanceof gc1) {
            gc1Var = (gc1) h11Var;
            int i2 = gc1Var.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gc1Var.l = i2 - Integer.MIN_VALUE;
            } else {
                gc1Var = new gc1(h11Var);
            }
        } else {
            gc1Var = new gc1(h11Var);
        }
        Object obj = gc1Var.k;
        int i3 = gc1Var.l;
        if (i3 == 0) {
            et2.M(obj);
            gc1Var.l = 1;
            jl0 jl0Var = new jl0(1, vp2.n(gc1Var));
            jl0Var.t();
            if (jl0Var.p() == e31.k) {
                return;
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            et2.M(obj);
        }
        lw.m();
    }

    public static final boolean i0(w21 w21Var, u21 u21Var) throws ni1 {
        try {
            return w21Var.g0(u21Var);
        } catch (Throwable th) {
            throw new ni1(th, w21Var, u21Var);
        }
    }

    public static final Object j(fp4 fp4Var, o82 o82Var, g11 g11Var) {
        Object objE1 = ((f36) fp4Var).e1(new o52(g11Var.getContext(), o82Var, null), g11Var);
        return objE1 == e31.k ? objE1 : nm6.a;
    }

    public static final lq3 j0(lq3 lq3Var, bf5 bf5Var, c74 c74Var, mf mfVar, boolean z2, la1 la1Var, gt3 gt3Var, qz5 qz5Var) {
        c74 c74Var2 = c74.k;
        iq3 iq3Var = iq3.k;
        return lq3Var.y0(c74Var == c74Var2 ? o(iq3Var, mr6.b) : o(iq3Var, mg2.a)).y0(new me5(mfVar, qz5Var, la1Var, gt3Var, c74Var, bf5Var, z2, false));
    }

    public static final void k0(gy2 gy2Var) {
        gy2Var.getClass();
        String strC = gy2Var.C();
        if (strC == null) {
            strC = "<local class name not available>";
        }
        throw new un5(ps4.l("Serializer for class '", strC, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    public static final lq3 l(lq3 lq3Var, t70 t70Var) {
        return lq3Var.y0(new r70(t70Var));
    }

    public static final Set m(nn5 nn5Var) {
        nn5Var.getClass();
        if (nn5Var instanceof gj0) {
            return ((gj0) nn5Var).b();
        }
        HashSet hashSet = new HashSet(nn5Var.e());
        int iE = nn5Var.e();
        for (int i2 = 0; i2 < iE; i2++) {
            hashSet.add(nn5Var.f(i2));
        }
        return hashSet;
    }

    public static final long m0(float f2, long j2) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j2 >> 32)) - f2);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j2 & 4294967295L)) - f2);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable n(e12 e12Var, f12 f12Var, h11 h11Var) throws Throwable {
        z12 z12Var;
        m15 m15Var;
        bt2 bt2Var;
        CancellationException cancellationExceptionT;
        if (h11Var instanceof z12) {
            z12Var = (z12) h11Var;
            int i2 = z12Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z12Var.m = i2 - Integer.MIN_VALUE;
            } else {
                z12Var = new z12(h11Var);
            }
        } else {
            z12Var = new z12(h11Var);
        }
        Object obj = z12Var.l;
        int i3 = z12Var.m;
        if (i3 == 0) {
            et2.M(obj);
            m15 m15Var2 = new m15();
            try {
                f12 bs1Var = new bs1(f12Var, m15Var2, (byte) 1);
                z12Var.k = m15Var2;
                z12Var.m = 1;
                Object objF0 = e12Var.f0(bs1Var, z12Var);
                e31 e31Var = e31.k;
                if (objF0 == e31Var) {
                    return e31Var;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                m15Var = m15Var2;
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m15Var = z12Var.k;
            try {
                et2.M(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) m15Var.k;
        if ((th3 != null && th3.equals(th)) || ((bt2Var = (bt2) z12Var.getContext().b0(lr0.G)) != null && bt2Var.isCancelled() && (cancellationExceptionT = bt2Var.t()) != null && cancellationExceptionT.equals(th))) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            oh8.a(th3, th);
            throw th3;
        }
        oh8.a(th, th3);
        throw th;
    }

    public static final lq3 n0(lq3 lq3Var, String str) {
        return lq3Var.y0(new v56(str));
    }

    public static final lq3 o(lq3 lq3Var, bq5 bq5Var) {
        return y75.F(lq3Var, 0.0f, 0.0f, 0.0f, 0.0f, 0L, bq5Var, true, 0L, 0L, 1042431);
    }

    public static final long o0(long j2) {
        boolean zG = un1.g(j2);
        if (zG) {
            return un1.d(un1.h(j2, mg8.e(999999L, yn1.NANOSECONDS)));
        }
        if (!zG) {
            return 0L;
        }
        lw.q();
        return 0L;
    }

    public static final lq3 p(lq3 lq3Var) {
        return y75.F(lq3Var, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, true, 0L, 0L, 1044479);
    }

    public static String p0(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3) ? ps4.l("CornerRadius.circular(", ak8.a(Float.intBitsToFloat(i2)), ")") : ps4.m("CornerRadius.elliptical(", ak8.a(Float.intBitsToFloat(i2)), ", ", ak8.a(Float.intBitsToFloat(i3)), ")");
    }

    public static final Object q(g11 g11Var, f12 f12Var, p82 p82Var, e12[] e12VarArr) {
        lt0 lt0Var = new lt0(null, f12Var, p82Var, e12VarArr);
        h12 h12Var = new h12(g11Var, g11Var.getContext());
        Object objL = hq2.L(h12Var, true, h12Var, lt0Var);
        return objL == e31.k ? objL : nm6.a;
    }

    public static final rg6 q0(Object obj, String str, z92 z92Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        Object objK = z92Var.K();
        wz7 wz7Var = dx0.a;
        if (objK == wz7Var) {
            objK = new rg6(str, obj);
            z92Var.g0(objK);
        }
        rg6 rg6Var = (rg6) objK;
        rg6Var.a(obj, z92Var, (i2 & 8) | 48 | (i2 & 14));
        Object objK2 = z92Var.K();
        if (objK2 == wz7Var) {
            objK2 = new sg6(rg6Var, (byte) 1);
            z92Var.g0(objK2);
        }
        rl3.f(rg6Var, (k82) objK2, z92Var);
        return rg6Var;
    }

    public static final nn5[] r(List list) {
        nn5[] nn5VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (nn5VarArr = (nn5[]) list.toArray(new nn5[0])) == null) ? N : nn5VarArr;
    }

    public static lq3 s(lq3 lq3Var, p82 p82Var) {
        return lq3Var.y0(new cx0(p82Var));
    }

    public static final boolean t(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    public static final void u(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        lw.f(ps4.j("toIndex (", i2, ") is greater than size (", i3, ")."));
    }

    public static final ig6 v(pg6 pg6Var, ji6 ji6Var, String str, z92 z92Var, int i2, int i3) {
        hg6 hg6Var;
        if ((i3 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zF = z92Var.f(pg6Var);
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zF || objK == obj) {
            objK = new ig6(pg6Var, ji6Var, str);
            z92Var.g0(objK);
        }
        ig6 ig6Var = (ig6) objK;
        boolean zF2 = z92Var.f(pg6Var) | z92Var.h(ig6Var);
        Object objK2 = z92Var.K();
        if (zF2 || objK2 == obj) {
            objK2 = new i50(pg6Var, ig6Var, (byte) 20);
            z92Var.g0(objK2);
        }
        rl3.f(ig6Var, (k82) objK2, z92Var);
        if (pg6Var.g() && (hg6Var = (hg6) ig6Var.b.getValue()) != null) {
            pg6 pg6Var2 = ig6Var.c;
            hg6Var.k.f(hg6Var.m.A(pg6Var2.f().a()), hg6Var.m.A(pg6Var2.f().c()), (mz1) hg6Var.l.A(pg6Var2.f()));
        }
        return ig6Var;
    }

    public static final mg6 w(pg6 pg6Var, Object obj, Object obj2, mz1 mz1Var, ji6 ji6Var, z92 z92Var, int i2) {
        boolean zF = z92Var.f(pg6Var);
        Object objK = z92Var.K();
        Object obj3 = dx0.a;
        if (zF || objK == obj3) {
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                tm tmVar = (tm) ji6Var.a.A(obj2);
                tmVar.d();
                objK = new mg6(pg6Var, obj, tmVar, ji6Var);
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                z92Var.g0(objK);
            } catch (Throwable th) {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                throw th;
            }
        }
        mg6 mg6Var = (mg6) objK;
        f(pg6Var, mg6Var, obj, obj2, mz1Var, z92Var, 0);
        boolean zF2 = z92Var.f(pg6Var) | z92Var.f(mg6Var);
        Object objK2 = z92Var.K();
        if (zF2 || objK2 == obj3) {
            objK2 = new i50(pg6Var, mg6Var, (byte) 22);
            z92Var.g0(objK2);
        }
        rl3.f(mg6Var, (k82) objK2, z92Var);
        return mg6Var;
    }

    public static final Object x(long j2, h11 h11Var) {
        if (j2 > 0) {
            jl0 jl0Var = new jl0(1, vp2.n(h11Var));
            jl0Var.t();
            if (j2 < Long.MAX_VALUE) {
                Y(jl0Var.o).H(j2, jl0Var);
            }
            Object objP = jl0Var.p();
            if (objP == e31.k) {
                return objP;
            }
        }
        return nm6.a;
    }

    public static final float y(float[] fArr, int i2, float[] fArr2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public void A(nn5 nn5Var, int i2, boolean z2) {
        nn5Var.getClass();
        E(nn5Var, i2);
        z(z2);
    }

    public void B(byte b2) {
        U(Byte.valueOf(b2));
    }

    public void C(char c2) {
        U(Character.valueOf(c2));
    }

    public void D(double d2) {
        U(Double.valueOf(d2));
    }

    public abstract void E(nn5 nn5Var, int i2);

    public void F(nn5 nn5Var, int i2) {
        nn5Var.getClass();
        U(Integer.valueOf(i2));
    }

    public void G(float f2) {
        U(Float.valueOf(f2));
    }

    public abstract he H(nn5 nn5Var);

    public he I(et4 et4Var, int i2) {
        E(et4Var, i2);
        return H(et4Var.i(i2));
    }

    public void J(int i2) {
        U(Integer.valueOf(i2));
    }

    public void K(int i2, int i3, nn5 nn5Var) {
        nn5Var.getClass();
        E(nn5Var, i2);
        J(i3);
    }

    public void L(long j2) {
        U(Long.valueOf(j2));
    }

    public void M(nn5 nn5Var, int i2, long j2) {
        nn5Var.getClass();
        E(nn5Var, i2);
        L(j2);
    }

    public abstract void N();

    public void O(nn5 nn5Var, int i2, zz2 zz2Var, Object obj) {
        nn5Var.getClass();
        E(nn5Var, i2);
        if (zz2Var.d().c()) {
            Q(zz2Var, obj);
        } else if (obj == null) {
            N();
        } else {
            Q(zz2Var, obj);
        }
    }

    public void P(nn5 nn5Var, int i2, zz2 zz2Var, Object obj) {
        nn5Var.getClass();
        zz2Var.getClass();
        E(nn5Var, i2);
        Q(zz2Var, obj);
    }

    public abstract void Q(zz2 zz2Var, Object obj);

    public void R(short s2) {
        U(Short.valueOf(s2));
    }

    public void S(String str) {
        str.getClass();
        U(str);
    }

    public void T(nn5 nn5Var, int i2, String str) {
        nn5Var.getClass();
        str.getClass();
        E(nn5Var, i2);
        S(str);
    }

    public void U(Object obj) {
        StringBuilder sb = new StringBuilder("Non-serializable ");
        Class<?> cls = obj.getClass();
        g35 g35Var = f35.a;
        sb.append(g35Var.b(cls));
        sb.append(" is not supported by ");
        sb.append(g35Var.b(getClass()));
        sb.append(" encoder");
        throw new un5(sb.toString());
    }

    public void V(nn5 nn5Var) {
        nn5Var.getClass();
    }

    public abstract lr0 Z();

    public he k(nn5 nn5Var) {
        nn5Var.getClass();
        return this;
    }

    public boolean l0(nn5 nn5Var) {
        nn5Var.getClass();
        return true;
    }

    public void z(boolean z2) {
        U(Boolean.valueOf(z2));
    }
}
