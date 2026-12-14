package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o56 {
    public final p56 a;
    public final String b;
    public boolean c;
    public i56 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public o56(p56 p56Var, String str) {
        this.a = p56Var;
        this.b = str;
    }

    public static void b(o56 o56Var, String str, z72 z72Var) {
        o56Var.getClass();
        str.getClass();
        z72Var.getClass();
        o56Var.g(new ii1(str, z72Var, (byte) 2), 0L);
    }

    public final boolean a() {
        i56 i56Var = this.d;
        if (i56Var != null && i56Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((i56) arrayList.get(size)).b) {
                Logger logger = this.a.b;
                i56 i56Var2 = (i56) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    m58.c(logger, i56Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final i56 c() {
        return this.d;
    }

    public final boolean d() {
        return this.f;
    }

    public final ArrayList e() {
        return this.e;
    }

    public final boolean f() {
        return this.c;
    }

    public final void g(i56 i56Var, long j) {
        i56Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (i(i56Var, j, false)) {
                    this.a.c(this);
                }
                return;
            }
            boolean z = i56Var.b;
            Logger logger = this.a.b;
            if (z) {
                if (logger.isLoggable(Level.FINE)) {
                    m58.c(logger, i56Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (logger.isLoggable(Level.FINE)) {
                    m58.c(logger, i56Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[LOOP:0: B:23:0x0062->B:28:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[EDGE_INSN: B:40:0x007a->B:30:0x007a BREAK  A[LOOP:0: B:23:0x0062->B:28:0x0076], SYNTHETIC] */
    public final boolean i(i56 i56Var, long j, boolean z) {
        Iterator it;
        int size;
        String strConcat;
        Logger logger = this.a.b;
        i56Var.getClass();
        o56 o56Var = i56Var.c;
        if (o56Var != this) {
            if (o56Var != null) {
                lw.r("task is in multiple queues");
                return false;
            }
            i56Var.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(i56Var);
        if (iIndexOf == -1) {
            i56Var.d = j2;
            if (logger.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(m58.a(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(m58.a(j2 - jNanoTime));
                }
                m58.c(logger, i56Var, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((i56) it.next()).d - jNanoTime > j) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, i56Var);
            if (size == 0) {
                return true;
            }
        } else if (i56Var.d > j2) {
            arrayList.remove(iIndexOf);
            i56Var.d = j2;
            if (logger.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(m58.a(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(m58.a(j2 - jNanoTime));
                }
                m58.c(logger, i56Var, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((i56) it.next()).d - jNanoTime > j) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, i56Var);
            if (size == 0) {
                return true;
            }
        } else if (logger.isLoggable(Level.FINE)) {
            m58.c(logger, i56Var, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void j(i56 i56Var) {
        this.d = i56Var;
    }

    public final void k() {
        this.f = false;
    }

    public final void l() {
        p56 p56Var = this.a;
        TimeZone timeZone = mz6.a;
        synchronized (p56Var) {
            this.c = true;
            if (a()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
