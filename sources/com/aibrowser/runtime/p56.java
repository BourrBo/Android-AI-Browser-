package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p56 {
    public static final Logger k;
    public static final p56 l;
    public final fr2 a;
    public final Logger b;
    public int c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final mc j;

    static {
        Logger logger = Logger.getLogger(p56.class.getName());
        logger.getClass();
        k = logger;
        l = new p56(new fr2(mz6.i(mz6.b + " TaskRunner")));
    }

    public p56(fr2 fr2Var) {
        Logger logger = k;
        logger.getClass();
        this.a = fr2Var;
        this.b = logger;
        this.c = 10000;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new mc((Object) this, (byte) 10);
    }

    public final void a(i56 i56Var, long j, boolean z) {
        TimeZone timeZone = mz6.a;
        o56 o56VarB = i56Var.b();
        o56VarB.getClass();
        if (o56VarB.c() != i56Var) {
            lw.r("Check failed.");
            return;
        }
        boolean zD = o56VarB.d();
        o56VarB.k();
        o56VarB.j(null);
        this.h.remove(o56VarB);
        if (j != -1 && !zD && !o56VarB.f()) {
            o56VarB.i(i56Var, j, true);
        }
        if (o56VarB.e().isEmpty()) {
            return;
        }
        this.i.add(o56VarB);
        if (z) {
            return;
        }
        e();
    }

    public final i56 b() {
        boolean z;
        TimeZone timeZone = mz6.a;
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.isEmpty()) {
                break;
            }
            long jZ = fr2.z();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            i56 i56Var = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                i56 i56Var2 = (i56) ((o56) it.next()).e().get(0);
                long jMax = Math.max(0L, i56Var2.a() - jZ);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (i56Var != null) {
                        z = true;
                        break;
                    }
                    i56Var = i56Var2;
                }
            }
            ArrayList arrayList2 = this.h;
            if (i56Var != null) {
                TimeZone timeZone2 = mz6.a;
                i56Var.d();
                o56 o56VarB = i56Var.b();
                o56VarB.getClass();
                o56VarB.e().remove(i56Var);
                arrayList.remove(o56VarB);
                o56VarB.j(i56Var);
                arrayList2.add(o56VarB);
                if (z || (!this.d && !arrayList.isEmpty())) {
                    e();
                }
                return i56Var;
            }
            if (this.d) {
                if (jMin >= this.e - jZ) {
                    break;
                }
                fr2.q(this);
                break;
            }
            this.d = true;
            this.e = jZ + jMin;
            try {
                try {
                    fr2.r(this, jMin);
                } catch (InterruptedException unused) {
                    TimeZone timeZone3 = mz6.a;
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((o56) arrayList2.get(size)).a();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        o56 o56Var = (o56) arrayList.get(size2);
                        o56Var.a();
                        if (o56Var.e().isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.d = false;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
        return null;
    }

    public final void c(o56 o56Var) {
        o56Var.getClass();
        TimeZone timeZone = mz6.a;
        if (o56Var.c() == null) {
            boolean zIsEmpty = o56Var.e().isEmpty();
            ArrayList arrayList = this.i;
            if (zIsEmpty) {
                arrayList.remove(o56Var);
            } else {
                kz6.a(arrayList, o56Var);
            }
        }
        if (this.d) {
            fr2.q(this);
        } else {
            e();
        }
    }

    public final o56 d() {
        int i;
        synchronized (this) {
            i = this.c;
            this.c = i + 1;
        }
        return new o56(this, ps4.h(i, "Q"));
    }

    public final void e() {
        TimeZone timeZone = mz6.a;
        int i = this.f;
        if (i > this.g) {
            return;
        }
        this.f = i + 1;
        this.a.s(this, this.j);
    }
}
