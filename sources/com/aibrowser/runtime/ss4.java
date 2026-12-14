package com.aibrowser.runtime;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ss4 implements ja3 {
    public final int a;
    public final kr b;
    public final k82 c;
    public final tz0 d;
    public d16 e;
    public w63 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public g02 l;
    public boolean m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public final /* synthetic */ i53 r;

    public ss4(i53 i53Var, int i, kr krVar, k82 k82Var) {
        this.r = i53Var;
        this.a = i;
        this.b = krVar;
        this.c = k82Var;
        this.p = cr3.a();
    }

    @Override // com.aibrowser.runtime.ja3
    public final void a() {
        this.m = true;
    }

    public final void b() {
        w63 w63Var = this.f;
        if (w63Var != null) {
            switch (w63Var.a) {
                case 0:
                    break;
                default:
                    o63 o63VarB = w63Var.b();
                    if ((o63VarB != null ? o63VarB.f : null) != null) {
                        w63Var.b.g(w63Var.c);
                    }
                    break;
            }
        }
        this.f = null;
        d16 d16Var = this.e;
        if (d16Var != null) {
            d16Var.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(wh whVar) {
        boolean zD;
        if (!this.r.a) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(whVar);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(whVar);
        }
        Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
        return zD;
    }

    @Override // com.aibrowser.runtime.ja3
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:77:0x0164  */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    public final boolean d(wh whVar) {
        tz0 tz0Var;
        ?? r10;
        d16 d16VarE;
        int i = this.a;
        long j = i;
        Trace.setCounter("compose:lazy:prefetch:execute:item", j);
        y93 y93Var = (y93) ((x93) this.r.b).b.a();
        if (!this.h) {
            int iA = y93Var.a();
            if (i >= 0 && i < iA) {
                Object objB = y93Var.b(i);
                Object obj = this.j;
                if (obj != null && !objB.equals(obj)) {
                    b();
                    return false;
                }
                Object objC = y93Var.c(i);
                kr krVar = this.b;
                n00 n00Var = (n00) krVar.n;
                if (krVar.m != objC || n00Var == null) {
                    du3 du3Var = (du3) krVar.l;
                    Object objG = du3Var.g(objC);
                    Object obj2 = objG;
                    if (objG == null) {
                        n00 n00Var2 = new n00();
                        n00Var2.e = -1;
                        du3Var.n(objC, n00Var2);
                        obj2 = n00Var2;
                    }
                    n00Var = (n00) obj2;
                    krVar.m = objC;
                    krVar.n = n00Var;
                }
                f();
                long jA = whVar.a();
                this.n = jA;
                this.p = cr3.a();
                this.o = 0L;
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
                if (!f()) {
                    if (h(this.n, n00Var.a + n00Var.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            g(objB, objC, n00Var);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!f()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!h(this.n, n00Var.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        w63 w63Var = this.f;
                        if (w63Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        switch (w63Var.a) {
                            case 0:
                                d16VarE = w63Var.b.e(w63Var.c);
                                break;
                            default:
                                x63 x63Var = w63Var.b;
                                o63 o63VarB = w63Var.b();
                                if (o63VarB != null) {
                                    x63Var.a(o63VarB, false);
                                }
                                d16VarE = x63Var.e(w63Var.c);
                                break;
                        }
                        this.e = d16VarE;
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        i();
                        n00Var.c = n00.a(this.o, n00Var.c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                byte b = 4;
                if (!this.k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        d16 d16Var = this.e;
                        if (d16Var != null) {
                            m15 m15Var = new m15();
                            d16Var.b(new cd(m15Var, b));
                            List list = (List) m15Var.k;
                            g02 g02Var = list != null ? new g02(this, list) : null;
                            this.l = g02Var;
                            this.k = true;
                            Trace.endSection();
                        } else {
                            ul2.b("Should precompose before resolving nested prefetch states");
                            bv1.t();
                        }
                        this.l = g02Var;
                        this.k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                g02 g02Var2 = this.l;
                if (g02Var2 != null) {
                    int i2 = n00Var.e;
                    boolean z = this.m;
                    List[] listArr = (List[]) g02Var2.e;
                    int i3 = g02Var2.a;
                    List list2 = g02Var2.d;
                    if (i3 < list2.size()) {
                        if (((ss4) g02Var2.f).h) {
                            ul2.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list2.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((ka3) list2.get(i4)).d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (g02Var2.a < list2.size()) {
                                try {
                                    if (listArr[g02Var2.a] == null) {
                                        if (whVar.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = g02Var2.a;
                                        ka3 ka3Var = (ka3) list2.get(i5);
                                        k82 k82Var = ka3Var.a;
                                        ia3 ia3Var = new ia3(ka3Var, ka3Var.d);
                                        k82Var.A(ia3Var);
                                        ArrayList arrayList = ia3Var.b;
                                        ka3Var.f = arrayList.size();
                                        listArr[i5] = arrayList;
                                    }
                                    List list3 = listArr[g02Var2.a];
                                    list3.getClass();
                                    while (g02Var2.b < list3.size()) {
                                        ss4 ss4Var = (ss4) list3.get(g02Var2.b);
                                        if (z) {
                                            ss4 ss4Var2 = ss4Var != null ? ss4Var : null;
                                            if (ss4Var2 != null) {
                                                r10 = 1;
                                                ss4Var2.m = true;
                                            } else {
                                                r10 = 1;
                                            }
                                        } else {
                                            r10 = 1;
                                        }
                                        g02Var2.c = r10;
                                        if (ss4Var.c(whVar)) {
                                            Trace.endSection();
                                            return r10;
                                        }
                                        g02Var2.b += r10;
                                    }
                                    g02Var2.b = 0;
                                    g02Var2.a++;
                                    b = b;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                g02 g02Var3 = this.l;
                if (g02Var3 != null && g02Var3.c) {
                    i();
                    Trace.setCounter("compose:lazy:prefetch:execute:item", j);
                    g02 g02Var4 = this.l;
                    if (g02Var4 != null) {
                        g02Var4.c = false;
                    }
                }
                if (!this.g && (tz0Var = this.d) != null) {
                    if (!h(this.n, n00Var.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = tz0Var.a;
                        if (this.h) {
                            ul2.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            ul2.a("Request was already measured!");
                        }
                        this.g = true;
                        d16 d16Var2 = this.e;
                        if (d16Var2 != null) {
                            int iD = d16Var2.d();
                            for (int i6 = 0; i6 < iD; i6++) {
                                d16Var2.e(j2, i6);
                            }
                        } else {
                            ul2.b("performComposition() must be called before performMeasure()");
                            bv1.t();
                        }
                        Trace.endSection();
                        i();
                        n00Var.d = n00.a(this.o, n00Var.d);
                        k82 k82Var2 = this.c;
                        if (k82Var2 != null) {
                            k82Var2.A(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                g02 g02Var5 = this.l;
                if (this.g && this.k && g02Var5 != null) {
                    List list4 = g02Var5.d;
                    int size2 = list4.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((ka3) list4.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = n00Var.e;
                    n00Var.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list4.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((ka3) list4.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        n00Var.d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final long e(int i) {
        d16 d16Var = this.e;
        if (d16Var != null) {
            return d16Var.c(i);
        }
        return 0L;
    }

    public final boolean f() {
        w63 w63Var;
        return this.i || ((w63Var = this.f) != null && w63Var.c());
    }

    public final void g(Object obj, Object obj2, final n00 n00Var) {
        w63 w63Var;
        w63 w63Var2 = this.f;
        byte b = 0;
        if (w63Var2 == null) {
            i53 i53Var = this.r;
            o82 o82VarA = ((x93) i53Var.b).a(this.a, obj, obj2);
            x63 x63VarA = ((e16) i53Var.c).a();
            if (x63VarA.k.I()) {
                x63VarA.k(obj, o82VarA, true);
                w63Var = new w63(x63VarA, obj, (byte) 1);
            } else {
                w63Var = new w63(x63VarA, obj, b);
            }
            w63Var2 = w63Var;
            this.f = w63Var2;
            this.j = obj;
        }
        this.q = false;
        while (!w63Var2.c() && !this.q) {
            gr5 gr5Var = new gr5() { // from class: com.aibrowser.runtime.rs4
                @Override // com.aibrowser.runtime.gr5
                public final boolean a() {
                    ss4 ss4Var = this.k;
                    boolean z = ss4Var.q;
                    if (z) {
                        return z;
                    }
                    ss4Var.i();
                    long j = ss4Var.o;
                    n00 n00Var2 = n00Var;
                    long jA = n00.a(j, n00Var2.a);
                    n00Var2.a = jA;
                    boolean z2 = !ss4Var.h(ss4Var.n, jA + n00Var2.b);
                    ss4Var.q = z2;
                    return z2;
                }
            };
            switch (w63Var2.a) {
                case 0:
                    break;
                default:
                    o63 o63VarB = w63Var2.b();
                    nk4 nk4Var = o63VarB != null ? o63VarB.f : null;
                    if (nk4Var == null || nk4Var.f()) {
                        break;
                    } else {
                        jv5 jv5VarS = qu2.s();
                        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
                        jv5 jv5VarZ = qu2.z(jv5VarS);
                        try {
                            nk4Var.j(gr5Var);
                            qu2.G(jv5VarS, jv5VarZ, k82VarE);
                            break;
                        } catch (Throwable th) {
                            try {
                                o63VarB.getClass();
                                throw th;
                            } catch (Throwable th2) {
                                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                                throw th2;
                            }
                        }
                    }
                    break;
            }
        }
        i();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            n00Var.b = n00.a(j, n00Var.b);
        } else {
            n00Var.a = n00.a(j, n00Var.a);
        }
    }

    public final boolean h(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void i() {
        long jA = cr3.a();
        long jB = zd6.b(jA, this.p);
        long j = jB >> 1;
        zs8 zs8Var = un1.l;
        if ((((int) jB) & 1) != 0) {
            if (j > 9223372036854L) {
                j = Long.MAX_VALUE;
            } else {
                j = j < -9223372036854L ? Long.MIN_VALUE : j * 1000000;
            }
        }
        this.o = j;
        long j2 = this.n - j;
        this.n = j2;
        this.p = jA;
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j2);
    }

    public final String toString() {
        return "HandleAndRequestImpl { index = " + this.a + ", constraints = " + this.d + ", isComposed = " + f() + ", isMeasured = " + this.g + ", isCanceled = " + this.h + " }";
    }

    public ss4(i53 i53Var, int i, long j, kr krVar, k82 k82Var) {
        this(i53Var, i, krVar, k82Var);
        this.d = new tz0(j);
    }
}
