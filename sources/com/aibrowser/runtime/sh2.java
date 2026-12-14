package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sh2 implements fw5 {
    public final int k;
    public final lh2 l;
    public final cv6 m;
    public long n;
    public long o;
    public final ArrayDeque p;
    public boolean q;
    public final qh2 r;
    public final ph2 s;
    public final rh2 t;
    public final rh2 u;
    public ju1 v;
    public IOException w;

    public sh2(int i, lh2 lh2Var, boolean z, boolean z2, he2 he2Var) {
        lh2Var.getClass();
        this.k = i;
        this.l = lh2Var;
        this.m = new cv6(i);
        this.o = lh2Var.C.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.p = arrayDeque;
        this.r = new qh2(this, lh2Var.B.a(), z2);
        this.s = new ph2(this, z);
        this.t = new rh2(this);
        this.u = new rh2(this);
        if (he2Var == null) {
            if (h()) {
                return;
            }
            lw.r("remotely-initiated streams should have headers");
            throw null;
        }
        if (h()) {
            lw.r("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(he2Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void a() {
        boolean z;
        boolean zI;
        TimeZone timeZone = mz6.a;
        synchronized (this) {
            try {
                qh2 qh2Var = this.r;
                if (qh2Var.l || !qh2Var.o) {
                    z = false;
                } else {
                    ph2 ph2Var = this.s;
                    if (ph2Var.k || ph2Var.m) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zI = i();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(ju1.CANCEL, null);
        } else {
            if (zI) {
                return;
            }
            this.l.d(this.k);
        }
    }

    public final void b() throws IOException {
        ph2 ph2Var = this.s;
        if (ph2Var.m) {
            lw.u("stream closed");
            return;
        }
        if (ph2Var.k) {
            lw.u("stream finished");
            return;
        }
        if (g() != null) {
            IOException iOException = this.w;
            if (iOException != null) {
                throw iOException;
            }
            ju1 ju1VarG = g();
            ju1VarG.getClass();
            throw new tz5(ju1VarG);
        }
    }

    public final void c(ju1 ju1Var, IOException iOException) {
        if (e(ju1Var, iOException)) {
            lh2 lh2Var = this.l;
            lh2Var.getClass();
            lh2Var.H.w(this.k, ju1Var);
        }
    }

    @Override // com.aibrowser.runtime.fw5
    public final ow5 d() {
        return this.r;
    }

    public final boolean e(ju1 ju1Var, IOException iOException) {
        TimeZone timeZone = mz6.a;
        synchronized (this) {
            if (g() != null) {
                return false;
            }
            this.v = ju1Var;
            this.w = iOException;
            notifyAll();
            if (this.r.l && this.s.k) {
                return false;
            }
            this.l.d(this.k);
            return true;
        }
    }

    public final void f(ju1 ju1Var) {
        if (e(ju1Var, null)) {
            this.l.w(this.k, ju1Var);
        }
    }

    public final ju1 g() {
        ju1 ju1Var;
        synchronized (this) {
            ju1Var = this.v;
        }
        return ju1Var;
    }

    public final boolean h() {
        boolean z = (this.k & 1) == 1;
        this.l.getClass();
        return true == z;
    }

    public final boolean i() {
        synchronized (this) {
            try {
                if (g() != null) {
                    return false;
                }
                qh2 qh2Var = this.r;
                if (qh2Var.l || qh2Var.o) {
                    ph2 ph2Var = this.s;
                    if ((ph2Var.k || ph2Var.m) && this.q) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(he2 he2Var, boolean z) {
        boolean zI;
        he2Var.getClass();
        TimeZone timeZone = mz6.a;
        synchronized (this) {
            try {
                if (this.q && he2Var.a(":status") == null && he2Var.a(":method") == null) {
                    this.r.getClass();
                } else {
                    this.q = true;
                    this.p.add(he2Var);
                }
                if (z) {
                    this.r.l = true;
                }
                zI = i();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zI) {
            return;
        }
        this.l.d(this.k);
    }

    @Override // com.aibrowser.runtime.fw5
    public final xs5 t() {
        return this.s;
    }
}
