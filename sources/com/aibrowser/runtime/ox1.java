package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ox1 implements nv1 {
    public final g05 k;
    public final p56 l;
    public long m;
    public final CopyOnWriteArrayList n;
    public final LinkedBlockingDeque o;

    public ox1(g05 g05Var, p56 p56Var) {
        p56Var.getClass();
        this.k = g05Var;
        this.l = p56Var;
        this.m = Long.MIN_VALUE;
        this.n = new CopyOnWriteArrayList();
        this.o = new LinkedBlockingDeque();
    }

    @Override // com.aibrowser.runtime.nv1
    public final tz4 a() throws IOException {
        ga5 ga5VarD;
        long j;
        ga5 ga5Var;
        IOException iOException = null;
        while (true) {
            try {
                if (this.n.isEmpty() && !this.k.a(null)) {
                    break;
                }
                if (this.k.l.A) {
                    throw new IOException("Canceled");
                }
                fr2 fr2Var = this.l.a;
                long jNanoTime = System.nanoTime();
                long j2 = this.m - jNanoTime;
                if (this.n.isEmpty() || j2 <= 0) {
                    ga5VarD = d();
                    j = 250000000;
                    this.m = jNanoTime + 250000000;
                } else {
                    j = j2;
                    ga5VarD = null;
                }
                if (ga5VarD == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.n;
                    if (copyOnWriteArrayList.isEmpty() || (ga5Var = (ga5) this.o.poll(j, timeUnit)) == null) {
                        ga5VarD = null;
                    } else {
                        copyOnWriteArrayList.remove(ga5Var.a);
                        ga5VarD = ga5Var;
                    }
                    if (ga5VarD == null) {
                    }
                }
                boolean z = false;
                if (ga5VarD.b == null && ga5VarD.c == null) {
                    b();
                    if (!ga5VarD.a.c()) {
                        ga5VarD = ga5VarD.a.g();
                    }
                    if (ga5VarD.b == null && ga5VarD.c == null) {
                        z = true;
                    }
                    if (z) {
                        tz4 tz4VarB = ga5VarD.a.b();
                        b();
                        return tz4VarB;
                    }
                }
                Throwable th = ga5VarD.c;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        oh8.a(iOException, th);
                    }
                    if (((IOException) th) instanceof jo1) {
                        break;
                    }
                }
                ha5 ha5Var = ga5VarD.b;
                if (ha5Var != null) {
                    this.k.q.addFirst(ha5Var);
                }
            } catch (Throwable th2) {
                b();
                throw th2;
            }
        }
        b();
        iOException.getClass();
        throw iOException;
    }

    public final void b() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            ha5 ha5Var = (ha5) it.next();
            ha5Var.cancel();
            ha5 ha5VarA = ha5Var.a();
            if (ha5VarA != null) {
                this.k.q.addLast(ha5VarA);
            }
        }
        copyOnWriteArrayList.clear();
    }

    @Override // com.aibrowser.runtime.nv1
    public final g05 c() {
        return this.k;
    }

    public final ga5 d() {
        ha5 gx1Var;
        g05 g05Var = this.k;
        if (g05Var.a(null)) {
            try {
                gx1Var = g05Var.b();
            } catch (Throwable th) {
                gx1Var = new gx1(th);
            }
            if (gx1Var.c()) {
                return new ga5(gx1Var, (Throwable) null, 6);
            }
            if (gx1Var instanceof gx1) {
                return ((gx1) gx1Var).a;
            }
            this.n.add(gx1Var);
            this.l.d().g(new nx1(mz6.b + " connect " + g05Var.j.i.h(), gx1Var, this), 0L);
        }
        return null;
    }
}
