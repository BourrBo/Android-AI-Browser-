package com.aibrowser.runtime;

import android.os.Build;
import android.util.CloseGuard;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sz4 implements Cloneable {
    public volatile boolean A;
    public volatile ld1 B;
    public final CopyOnWriteArrayList C;
    public final r34 k;
    public final t45 l;
    public final yo1 m;
    public volatile cv1 n;
    public final rz4 o;
    public final AtomicBoolean p;
    public Object q;
    public nv1 r;
    public tz4 s;
    public boolean t;
    public ld1 u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    static {
        AtomicReferenceFieldUpdater.newUpdater(sz4.class, cv1.class, "n");
    }

    public sz4(r34 r34Var, t45 t45Var) {
        r34Var.getClass();
        t45Var.getClass();
        this.k = r34Var;
        this.l = t45Var;
        this.m = (yo1) r34Var.G.l;
        r34Var.d.getClass();
        this.n = cv1.a;
        rz4 rz4Var = new rz4(this);
        rz4Var.g(r34Var.x);
        this.o = rz4Var;
        this.p = new AtomicBoolean();
        this.z = true;
        this.C = new CopyOnWriteArrayList();
        new AtomicReference(t45Var.e);
    }

    public final void a(tz4 tz4Var) {
        tz4Var.getClass();
        TimeZone timeZone = mz6.a;
        if (this.s != null) {
            lw.r("Check failed.");
        } else {
            this.s = tz4Var;
            tz4Var.q.add(new qz4(this, this.q));
        }
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketK;
        TimeZone timeZone = mz6.a;
        tz4 tz4Var = this.s;
        if (tz4Var != null) {
            synchronized (tz4Var) {
                socketK = k();
            }
            if (this.s == null) {
                if (socketK != null) {
                    mz6.c(socketK);
                }
                this.n.getClass();
            } else if (socketK != null) {
                lw.r("Check failed.");
                return null;
            }
        }
        if (!this.t && this.o.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        cv1 cv1Var = this.n;
        if (iOException == null) {
            cv1Var.getClass();
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        cv1Var.getClass();
        return interruptedIOException;
    }

    public final void cancel() {
        if (this.A) {
            return;
        }
        this.A = true;
        ld1 ld1Var = this.B;
        if (ld1Var != null) {
            ((mv1) ld1Var.e).cancel();
        }
        Iterator it = this.C.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ha5) it.next()).cancel();
        }
        this.n.getClass();
    }

    public final Object clone() {
        return new sz4(this.k, this.l);
    }

    public final void d(gk0 gk0Var) {
        Object th;
        if (!this.p.compareAndSet(false, true)) {
            lw.r("Already Executed");
            return;
        }
        dc dcVar = jn4.a;
        jn4.a.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            CloseGuard closeGuardG = c5.g();
            closeGuardG.open("response.body().close()");
            th = closeGuardG;
        } else {
            th = jn4.b.isLoggable(Level.FINE) ? new Throwable("response.body().close()") : null;
        }
        this.q = th;
        this.n.getClass();
        o oVar = this.k.a;
        pz4 pz4Var = new pz4(this, gk0Var);
        oVar.getClass();
        o.G(oVar, pz4Var, null, null, 6);
    }

    public final t55 e() {
        Object th;
        if (!this.p.compareAndSet(false, true)) {
            lw.r("Already Executed");
            return null;
        }
        this.o.h();
        dc dcVar = jn4.a;
        jn4.a.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            CloseGuard closeGuardG = c5.g();
            closeGuardG.open("response.body().close()");
            th = closeGuardG;
        } else {
            th = jn4.b.isLoggable(Level.FINE) ? new Throwable("response.body().close()") : null;
        }
        this.q = th;
        this.n.getClass();
        try {
            o oVar = this.k.a;
            synchronized (oVar) {
                ((ArrayDeque) oVar.o).add(this);
            }
            t55 t55VarG = g();
            o oVar2 = this.k.a;
            oVar2.getClass();
            o.G(oVar2, null, this, null, 5);
            return t55VarG;
        } catch (Throwable th2) {
            o oVar3 = this.k.a;
            oVar3.getClass();
            o.G(oVar3, null, this, null, 5);
            throw th2;
        }
    }

    public final void f(boolean z) {
        ld1 ld1Var;
        synchronized (this) {
            if (!this.z) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (ld1Var = this.B) != null) {
            ((mv1) ld1Var.e).cancel();
            ((sz4) ld1Var.c).h(ld1Var, true, true, true, true, null);
        }
        this.u = null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00ac  */
    public final t55 g() {
        ArrayList arrayList = new ArrayList();
        ns0.s0(arrayList, this.k.b);
        arrayList.add(new zj0((byte) 4));
        arrayList.add(new zj0((byte) 2));
        arrayList.add(new zj0((byte) 3));
        arrayList.add(zj0.c);
        ns0.s0(arrayList, this.k.c);
        arrayList.add(zj0.b);
        t45 t45Var = this.l;
        r34 r34Var = this.k;
        t45Var.getClass();
        r34Var.getClass();
        c05 c05Var = new c05(this, arrayList, 0, null, t45Var, r34Var.y, r34Var.z, r34Var.A, r34Var.g, r34Var.k, r34Var.v, r34Var.G, r34Var.j, r34Var.l, r34Var.u, r34Var.m, r34Var.o, r34Var.n, r34Var.e, r34Var.p, r34Var.q, r34Var.r, r34Var.w);
        boolean z = false;
        try {
            try {
                t55 t55VarB = c05Var.b(this.l);
                if (this.A) {
                    kz6.c(t55VarB);
                    throw new IOException("Canceled");
                }
                i(null);
                return t55VarB;
            } catch (IOException e) {
                z = true;
                IOException iOExceptionI = i(e);
                iOExceptionI.getClass();
                throw iOExceptionI;
            }
        } catch (Throwable th) {
            if (!z) {
                i(null);
            }
            throw th;
        }
        if (!z) {
            i(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x002d A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0031 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0035 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0039 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x004d  */
    public final IOException h(ld1 ld1Var, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        boolean z7;
        ld1Var.getClass();
        if (ld1Var.equals(this.B)) {
            synchronized (this) {
                z5 = false;
                if (z) {
                    try {
                        if (this.v) {
                            if (z) {
                                this.v = false;
                            }
                            if (z2) {
                                this.w = false;
                            }
                            if (z4) {
                                this.x = false;
                            }
                            if (z3) {
                                this.y = false;
                            }
                            if (this.v) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                z5 = true;
                            }
                            boolean z8 = z5;
                            z5 = z7;
                            z6 = z8;
                        } else if ((!z2 && this.w) || ((z4 && this.x) || (z3 && this.y))) {
                            if (z) {
                                this.v = false;
                            }
                            if (z2) {
                                this.w = false;
                            }
                            if (z4) {
                                this.x = false;
                            }
                            if (z3) {
                                this.y = false;
                            }
                            if (this.v || this.w || this.x || this.y) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7 && !this.z) {
                                z5 = true;
                            }
                            boolean z9 = z5;
                            z5 = z7;
                            z6 = z9;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    z6 = !z2 ? false : false;
                }
            }
            if (z5) {
                this.B = null;
                tz4 tz4Var = this.s;
                if (tz4Var != null) {
                    synchronized (tz4Var) {
                        tz4Var.n++;
                    }
                }
            }
            if (z6) {
                return c(iOException);
            }
        }
        return iOException;
    }

    public final IOException i(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.z) {
                this.z = false;
                if (!this.v && !this.w && !this.x && !this.y) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket k() {
        tz4 tz4Var = this.s;
        tz4Var.getClass();
        TimeZone timeZone = mz6.a;
        ArrayList arrayList = tz4Var.q;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (qp2.o(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            lw.r("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.s = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        tz4Var.r = System.nanoTime();
        yo1 yo1Var = this.m;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) yo1Var.d;
        TimeZone timeZone2 = mz6.a;
        if (!tz4Var.k) {
            ((o56) yo1Var.b).g((ii1) yo1Var.c, 0L);
            return null;
        }
        tz4Var.k = true;
        concurrentLinkedQueue.remove(tz4Var);
        if (concurrentLinkedQueue.isEmpty()) {
            o56 o56Var = (o56) yo1Var.b;
            synchronized (o56Var.a) {
                if (o56Var.a()) {
                    o56Var.a.c(o56Var);
                }
            }
        }
        return tz4Var.e;
    }
}
