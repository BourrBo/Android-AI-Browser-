package com.aibrowser.runtime;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qs {
    public boolean A;
    public long B;
    public boolean C;
    public Long D;
    public long E;
    public final lr1 a;
    public final lr1 b;
    public final kv c;
    public final za1 d;
    public final nt e;
    public final nc f;
    public final bv3 g;
    public final xy5 h;
    public final xy5 i;
    public final xy5 j;
    public final mz4 k;
    public final mz4 l;
    public final mz4 m;
    public final Object n;
    public long o;
    public long p;
    public long q;
    public boolean r;
    public Long s;
    public Long t;
    public sr u;
    public final uw v;
    public qr w;
    public boolean x;
    public boolean y;
    public boolean z;

    public qs(lr1 lr1Var, lr1 lr1Var2, eh0 eh0Var, vj8 vj8Var, kv kvVar, za1 za1Var) {
        lr1Var.getClass();
        lr1Var2.getClass();
        kvVar.getClass();
        this.a = lr1Var;
        this.b = lr1Var2;
        this.c = kvVar;
        this.d = za1Var;
        this.e = (nt) eh0Var.l;
        this.f = (nc) eh0Var.m;
        this.g = new bv3();
        xy5 xy5VarM = rl3.m(cv.a);
        this.h = xy5VarM;
        xy5 xy5VarM2 = rl3.m(Boolean.TRUE);
        this.i = xy5VarM2;
        xy5 xy5VarM3 = rl3.m(null);
        this.j = xy5VarM3;
        this.k = qp2.q(xy5VarM3);
        this.l = qp2.q(xy5VarM);
        this.m = qp2.q(xy5VarM2);
        this.n = new Object();
        this.v = new uw();
    }

    public static nr w(char[] cArr, char[] cArr2) {
        if (!d88.b(cArr)) {
            return nr.m;
        }
        if (Arrays.equals(cArr, cArr2)) {
            return null;
        }
        return nr.n;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0091 A[LOOP:1: B:41:0x008b->B:43:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(char[][] cArr, o82 o82Var, g11 g11Var) {
        ur urVar;
        ArrayList arrayList;
        Iterator it;
        if (g11Var instanceof ur) {
            urVar = (ur) g11Var;
            int i = urVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                urVar.n = i - Integer.MIN_VALUE;
            } else {
                urVar = new ur(this, g11Var);
            }
        } else {
            urVar = new ur(this, g11Var);
        }
        Object obj = urVar.l;
        int i2 = urVar.n;
        bv3 bv3Var = this.g;
        g11 g11Var2 = null;
        if (i2 == 0) {
            et2.M(obj);
            if (!bv3Var.g()) {
                return nr.r;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (char[] cArr2 : cArr) {
                    arrayList2.add(Arrays.copyOf(cArr2, cArr2.length));
                }
                k82 ubVar = new ub(o82Var, arrayList2, g11Var2, (byte) 2);
                urVar.k = arrayList2;
                urVar.n = 1;
                Enum enumE = e(ubVar, urVar);
                Enum r10 = e31.k;
                if (enumE == r10) {
                    return r10;
                }
                obj = enumE;
                arrayList = arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ix.G0((char[]) it.next());
                }
                bv3Var.b(null);
                throw th;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = urVar.k;
            try {
                et2.M(obj);
            } catch (Throwable th2) {
                th = th2;
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ix.G0((char[]) it.next());
                }
                bv3Var.b(null);
                throw th;
            }
        }
        nr nrVar = (nr) obj;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ix.G0((char[]) it2.next());
        }
        bv3Var.b(null);
        return nrVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    public final Object b(ot otVar, h11 h11Var) {
        vr vrVar;
        pt ptVar;
        if (h11Var instanceof vr) {
            vrVar = (vr) h11Var;
            int i = vrVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vrVar.n = i - Integer.MIN_VALUE;
            } else {
                vrVar = new vr(this, h11Var);
            }
        } else {
            vrVar = new vr(this, h11Var);
        }
        Object obj = vrVar.l;
        int i2 = vrVar.n;
        on4 on4Var = nn4.a;
        boolean z = false;
        g11 g11Var = null;
        try {
            if (i2 == 0) {
                et2.M(obj);
                pt ptVar2 = new pt(otVar, SystemClock.elapsedRealtime());
                this.z = false;
                this.h.j(null, gv.a);
                f();
                try {
                    w wVar = new w(this, ptVar2, g11Var, (byte) 12);
                    vrVar.k = ptVar2;
                    vrVar.n = 1;
                    Object objC = a88.c(60000L, wVar, vrVar);
                    e31 e31Var = e31.k;
                    if (objC == e31Var) {
                        return e31Var;
                    }
                    obj = objC;
                    ptVar = ptVar2;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    ptVar = ptVar2;
                } catch (Throwable th) {
                    th = th;
                    otVar = ptVar2;
                    ((AtomicBoolean) otVar.c).set(true);
                    q(null);
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ptVar = vrVar.k;
                try {
                    et2.M(obj);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused2) {
                }
            }
            on4 on4Var2 = (on4) obj;
            if (on4Var2 != null) {
                on4Var = on4Var2;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ptVar.getClass();
            if (((AtomicBoolean) ptVar.c).compareAndSet(false, true) && (on4Var instanceof kn4)) {
                kn4 kn4Var = (kn4) on4Var;
                if (kn4Var.a == ptVar && kn4Var.b == ((ot) ptVar.b)) {
                    long j = ptVar.a;
                    if (jElapsedRealtime >= j) {
                        long j2 = jElapsedRealtime - j;
                        if (0 <= j2 && j2 < 60001) {
                            z = true;
                        }
                    }
                }
            }
            ((AtomicBoolean) ptVar.c).set(true);
            if (!z) {
                q(null);
            }
            return Boolean.valueOf(z);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(h11 h11Var) {
        wr wrVar;
        if (h11Var instanceof wr) {
            wrVar = (wr) h11Var;
            int i = wrVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                wrVar.m = i - Integer.MIN_VALUE;
            } else {
                wrVar = new wr(this, h11Var);
            }
        } else {
            wrVar = new wr(this, h11Var);
        }
        Object obj = wrVar.k;
        int i2 = wrVar.m;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            k82 xrVar = new xr(this, g11Var, (byte) 0);
            wrVar.m = 1;
            Enum enumU = u(xrVar, wrVar);
            Enum r5 = e31.k;
            if (enumU == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    public final long d() {
        long j;
        synchronized (this.n) {
            j = this.o;
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum e(k82 k82Var, h11 h11Var) {
        bs bsVar;
        if (h11Var instanceof bs) {
            bsVar = (bs) h11Var;
            int i = bsVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                bsVar.m = i - Integer.MIN_VALUE;
            } else {
                bsVar = new bs(this, h11Var);
            }
        } else {
            bsVar = new bs(this, h11Var);
        }
        Object objA = bsVar.k;
        int i2 = bsVar.m;
        try {
            if (i2 == 0) {
                et2.M(objA);
                m();
                bsVar.m = 1;
                objA = k82Var.A(bsVar);
                e31 e31Var = e31.k;
                if (objA == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(objA);
            }
            return (nr) objA;
        } catch (xt unused) {
            this.y = true;
            this.z = false;
            this.C = false;
            q(null);
            return nr.s;
        } catch (CancellationException e) {
            this.z = false;
            this.C = false;
            q(null);
            f();
            throw e;
        } catch (Exception unused2) {
            this.y = true;
            this.z = false;
            this.C = false;
            q(null);
            return nr.t;
        }
    }

    public final void f() {
        synchronized (this.n) {
            this.i.j(null, Boolean.TRUE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(h11 h11Var) {
        cs csVar;
        if (h11Var instanceof cs) {
            csVar = (cs) h11Var;
            int i = csVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                csVar.m = i - Integer.MIN_VALUE;
            } else {
                csVar = new cs(this, h11Var);
            }
        } else {
            csVar = new cs(this, h11Var);
        }
        Object obj = csVar.k;
        Enum r1 = e31.k;
        int i2 = csVar.m;
        g11 g11Var = null;
        byte b = 1;
        if (i2 == 0) {
            et2.M(obj);
            synchronized (this.n) {
                long j = this.o + 1;
                this.o = j;
                this.p = j;
                this.i.j(null, Boolean.TRUE);
            }
            k82 xrVar = new xr(this, g11Var, b);
            csVar.m = 1;
            if (u(xrVar, csVar) == r1) {
                return r1;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    public final void h() {
        qr qrVar = this.w;
        if (qrVar != null) {
            long j = qrVar.g;
            Long l = this.D;
            if (l != null && l.longValue() == j) {
                return;
            }
            this.D = Long.valueOf(j);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = 0;
            if (jCurrentTimeMillis < 0) {
                jCurrentTimeMillis = 0;
            }
            if (j > jCurrentTimeMillis) {
                long j3 = j - jCurrentTimeMillis;
                j2 = j3 > 900000 ? 900000L : j3;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.E = jElapsedRealtime <= Long.MAX_VALUE - j2 ? jElapsedRealtime + j2 : Long.MAX_VALUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(h11 h11Var) {
        ds dsVar;
        xu xuVar;
        u95 u95Var;
        qr qrVar;
        if (h11Var instanceof ds) {
            dsVar = (ds) h11Var;
            int i = dsVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsVar.m = i - Integer.MIN_VALUE;
            } else {
                dsVar = new ds(this, h11Var);
            }
        } else {
            dsVar = new ds(this, h11Var);
        }
        Object obj = dsVar.k;
        Enum r1 = e31.k;
        int i2 = dsVar.m;
        if (i2 == 0) {
            et2.M(obj);
            synchronized (this.n) {
                try {
                    this.o++;
                    this.r = true;
                    this.i.j(null, Boolean.TRUE);
                    if (this.u == null) {
                        Object value = this.a.g.getValue();
                        ys ysVar = value instanceof ys ? (ys) value : null;
                        if (ysVar == null || (qrVar = ysVar.a) == null || (xuVar = qrVar.e) == null) {
                            xuVar = xu.m;
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        kv kvVar = this.c;
                        synchronized (kvVar.a) {
                            kvVar.b();
                            u95Var = new u95((Object) is0.n1(kvVar.a), (byte) 7);
                        }
                        this.u = new sr(jElapsedRealtime, u95Var, xuVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            k82 esVar = new es(1, null);
            dsVar.m = 1;
            if (u(esVar, dsVar) == r1) {
                return r1;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object j(h11 h11Var) {
        fs fsVar;
        long j;
        boolean z;
        if (h11Var instanceof fs) {
            fsVar = (fs) h11Var;
            int i = fsVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                fsVar.m = i - Integer.MIN_VALUE;
            } else {
                fsVar = new fs(this, h11Var);
            }
        } else {
            fsVar = new fs(this, h11Var);
        }
        Object obj = fsVar.k;
        Enum r3 = e31.k;
        int i2 = fsVar.m;
        if (i2 == 0) {
            et2.M(obj);
            synchronized (this.n) {
                try {
                    sr srVar = this.u;
                    if (srVar != null) {
                        uw uwVar = this.v;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        kv kvVar = this.c;
                        u95 u95Var = srVar.b;
                        synchronized (kvVar.a) {
                            kvVar.b();
                            LinkedHashSet linkedHashSet = kvVar.a;
                            if (!linkedHashSet.isEmpty()) {
                                Iterator it = linkedHashSet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    if (((Set) u95Var.l).contains((jv) it.next())) {
                                        z = true;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        uwVar.addLast(new tr(srVar, jElapsedRealtime, z));
                    }
                    this.u = null;
                    this.s = new Long(this.o);
                    j = this.o;
                } catch (Throwable th) {
                    throw th;
                }
            }
            k82 gsVar = new gs(this, j, null);
            fsVar.m = 1;
            if (u(gsVar, fsVar) == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    public final void k() {
        if (!this.x || this.y) {
            return;
        }
        zs zsVar = (zs) this.a.g.getValue();
        if (qp2.o(zsVar, xs.a)) {
            this.w = null;
            this.z = false;
            return;
        }
        if (zsVar instanceof ws) {
            this.y = true;
            this.z = false;
            this.C = false;
            q(null);
            return;
        }
        if (!(zsVar instanceof ys)) {
            bv1.p();
            return;
        }
        qr qrVar = this.w;
        ts tsVar = qrVar != null ? qrVar.c : null;
        qr qrVar2 = ((ys) zsVar).a;
        if (qp2.o(tsVar, qrVar2.c)) {
            qr qrVar3 = this.w;
            if ((qrVar3 != null ? qrVar3.b : null) != qrVar2.b) {
                this.z = false;
                this.C = false;
            }
        } else {
            this.z = false;
            this.C = false;
        }
        this.w = qrVar2;
        h();
    }

    public final qr l() {
        k();
        q(null);
        qr qrVar = this.w;
        if (!this.x || this.y) {
            return null;
        }
        return qrVar;
    }

    public final void m() {
        synchronized (this.n) {
            try {
                long j = this.p;
                if (j != this.q) {
                    this.z = false;
                    this.C = false;
                    this.q = j;
                }
                while (!this.v.isEmpty()) {
                    tr trVar = (tr) this.v.removeFirst();
                    qr qrVar = this.w;
                    if (this.z && qrVar != null && !trVar.c) {
                        long j2 = trVar.b;
                        sr srVar = trVar.a;
                        if (j2 - srVar.a >= srVar.c.k) {
                            this.z = false;
                        }
                    }
                }
                Long l = this.s;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (this.u == null) {
                        this.r = false;
                        if (this.o == jLongValue) {
                            this.t = Long.valueOf(jLongValue);
                        }
                    }
                    this.s = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Enum n(qr qrVar, h11 h11Var) throws Throwable {
        is isVar;
        long j;
        qr qrVar2;
        int i;
        long j2;
        long j3;
        if (h11Var instanceof is) {
            isVar = (is) h11Var;
            int i2 = isVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                isVar.q = i2 - Integer.MIN_VALUE;
            } else {
                isVar = new is(this, h11Var);
            }
        } else {
            isVar = new is(this, h11Var);
        }
        Object obj = isVar.o;
        int i3 = isVar.q;
        if (i3 == 0) {
            et2.M(obj);
            int i4 = qrVar.f;
            int i5 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i4 + 1;
            long j4 = 0;
            if (i5 >= 0 && i5 < 5) {
                j = 0;
            } else if (i5 == 5) {
                j = 30000;
            } else if (i5 == 6) {
                j = 60000;
            } else {
                j = i5 == 7 ? 300000L : 900000L;
            }
            if (j != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                j4 = jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L;
                j4 = j4 > Long.MAX_VALUE - j ? Long.MAX_VALUE : j4 + j;
            }
            isVar.k = qrVar;
            isVar.l = i5;
            isVar.m = j;
            isVar.n = j4;
            isVar.q = 1;
            Object objG = this.a.g(i5, j4, isVar);
            e31 e31Var = e31.k;
            if (objG == e31Var) {
                return e31Var;
            }
            qrVar2 = qrVar;
            i = i5;
            j2 = j4;
            j3 = j;
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j5 = isVar.n;
            j3 = isVar.m;
            int i6 = isVar.l;
            qr qrVar3 = isVar.k;
            et2.M(obj);
            i = i6;
            qrVar2 = qrVar3;
            j2 = j5;
        }
        this.w = qr.a(qrVar2, null, false, null, i, j2, 31);
        this.D = new Long(j2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.E = jElapsedRealtime <= Long.MAX_VALUE - j3 ? jElapsedRealtime + j3 : Long.MAX_VALUE;
        this.z = false;
        q(null);
        return nr.l;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(h11 h11Var) {
        js jsVar;
        if (h11Var instanceof js) {
            jsVar = (js) h11Var;
            int i = jsVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                jsVar.m = i - Integer.MIN_VALUE;
            } else {
                jsVar = new js(this, h11Var);
            }
        } else {
            jsVar = new js(this, h11Var);
        }
        Object obj = jsVar.k;
        int i2 = jsVar.m;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            k82 xrVar = new xr(this, g11Var, (byte) 2);
            jsVar.m = 1;
            Enum enumU = u(xrVar, jsVar);
            Enum r5 = e31.k;
            if (enumU == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    public final long p() {
        long jElapsedRealtime = this.E - SystemClock.elapsedRealtime();
        if (jElapsedRealtime < 0) {
            return 0L;
        }
        return jElapsedRealtime;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    public final void q(Long l) {
        Object dvVar;
        qt qtVar;
        boolean z;
        m();
        Long l2 = this.t;
        this.t = null;
        qr qrVar = this.w;
        if (this.A) {
            dvVar = ev.a;
        } else if (this.y) {
            dvVar = zu.a;
        } else if (qrVar == null) {
            dvVar = cv.a;
        } else if (qrVar.b == bt.l) {
            dvVar = av.a;
        } else if (p() > 0) {
            dvVar = new yu(p());
        } else if (this.C) {
            dvVar = bv.a;
        } else {
            dvVar = this.z ? fv.a : new dv(qrVar.d);
        }
        xy5 xy5Var = this.j;
        if (qrVar == null) {
            qtVar = null;
        } else {
            if (this.y) {
                qrVar = null;
            }
            if (qrVar != null) {
                qtVar = new qt(qrVar.b, qrVar.e, qrVar.d);
            } else {
                qtVar = null;
            }
        }
        xy5Var.i(qtVar);
        this.h.j(null, dvVar);
        if (!dvVar.equals(av.a) && !dvVar.equals(fv.a)) {
            f();
            return;
        }
        synchronized (this.n) {
            try {
                long j = this.o;
                if (l == null || j != l.longValue()) {
                    z = l2 != null && this.o == l2.longValue();
                }
                if (!this.r && z) {
                    this.i.j(null, Boolean.FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(qr qrVar, h11 h11Var) throws Throwable {
        ks ksVar;
        if (h11Var instanceof ks) {
            ksVar = (ks) h11Var;
            int i = ksVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ksVar.n = i - Integer.MIN_VALUE;
            } else {
                ksVar = new ks(this, h11Var);
            }
        } else {
            ksVar = new ks(this, h11Var);
        }
        Object obj = ksVar.l;
        int i2 = ksVar.n;
        if (i2 == 0) {
            et2.M(obj);
            ksVar.k = qrVar;
            ksVar.n = 1;
            Object objF = this.a.f(qrVar, ksVar);
            e31 e31Var = e31.k;
            if (objF == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qrVar = ksVar.k;
            et2.M(obj);
        }
        this.w = qrVar;
        h();
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(h11 h11Var) {
        ls lsVar;
        if (h11Var instanceof ls) {
            lsVar = (ls) h11Var;
            int i = lsVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                lsVar.m = i - Integer.MIN_VALUE;
            } else {
                lsVar = new ls(this, h11Var);
            }
        } else {
            lsVar = new ls(this, h11Var);
        }
        Object obj = lsVar.k;
        int i2 = lsVar.m;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            k82 xrVar = new xr(this, g11Var, (byte) 3);
            lsVar.m = 1;
            Enum enumU = u(xrVar, lsVar);
            Enum r5 = e31.k;
            if (enumU == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(h11 h11Var) {
        ms msVar;
        if (h11Var instanceof ms) {
            msVar = (ms) h11Var;
            int i = msVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                msVar.m = i - Integer.MIN_VALUE;
            } else {
                msVar = new ms(this, h11Var);
            }
        } else {
            msVar = new ms(this, h11Var);
        }
        Object obj = msVar.k;
        int i2 = msVar.m;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            k82 nsVar = new ns((byte) 0, g11Var, this);
            msVar.m = 1;
            Enum enumU = u(nsVar, msVar);
            Enum r5 = e31.k;
            if (enumU == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Enum u(k82 k82Var, h11 h11Var) throws Throwable {
        os osVar;
        k82 k82Var2;
        yu3 yu3Var;
        Throwable th;
        yu3 yu3Var2;
        if (h11Var instanceof os) {
            osVar = (os) h11Var;
            int i = osVar.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                osVar.o = i - Integer.MIN_VALUE;
            } else {
                osVar = new os(this, h11Var);
            }
        } else {
            osVar = new os(this, h11Var);
        }
        Object objE = osVar.m;
        int i2 = osVar.o;
        e31 e31Var = e31.k;
        try {
            if (i2 == 0) {
                et2.M(objE);
                osVar.k = (x26) k82Var;
                bv3 bv3Var = this.g;
                osVar.l = bv3Var;
                osVar.o = 1;
                if (bv3Var.a(osVar) != e31Var) {
                    k82Var2 = k82Var;
                    yu3Var = bv3Var;
                }
                return e31Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3Var2 = osVar.l;
                try {
                    et2.M(objE);
                    nr nrVar = (nr) objE;
                    yu3Var2.b(null);
                    return nrVar;
                } catch (Throwable th2) {
                    th = th2;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            yu3Var = osVar.l;
            k82 k82Var3 = (k82) osVar.k;
            et2.M(objE);
            k82Var2 = k82Var3;
            osVar.k = null;
            osVar.l = yu3Var;
            osVar.o = 2;
            objE = e(k82Var2, osVar);
            if (objE != e31Var) {
                yu3Var2 = yu3Var;
                nr nrVar2 = (nr) objE;
                yu3Var2.b(null);
                return nrVar2;
            }
            return e31Var;
        } catch (Throwable th3) {
            yu3 yu3Var3 = yu3Var;
            th = th3;
            yu3Var2 = yu3Var3;
            yu3Var2.b(null);
            throw th;
        }
    }

    public final nr v() {
        return this.y ? nr.s : nr.p;
    }
}
