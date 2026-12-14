package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p34 implements tj0 {
    public final c55 k;
    public final Object l;
    public final Object[] m;
    public final sj0 n;
    public final m11 o;
    public volatile boolean p;
    public sz4 q;
    public Throwable r;
    public boolean s;

    public p34(c55 c55Var, Object obj, Object[] objArr, sj0 sj0Var, m11 m11Var) {
        this.k = c55Var;
        this.l = obj;
        this.m = objArr;
        this.n = sj0Var;
        this.o = m11Var;
    }

    public final sz4 a() {
        zh2 zh2VarI;
        c55 c55Var = this.k;
        uk7[] uk7VarArr = c55Var.j;
        Object[] objArr = this.m;
        int length = objArr.length;
        if (length != uk7VarArr.length) {
            lw.n(gt2.k(ps4.p("Argument count (", length, ") doesn't match expected count ("), uk7VarArr.length, ")"));
            return null;
        }
        y45 y45Var = new y45(c55Var.c, c55Var.b, c55Var.d, c55Var.e, c55Var.f, c55Var.g, c55Var.h, c55Var.i);
        if (c55Var.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            uk7VarArr[i].a(y45Var, objArr[i]);
        }
        yh2 yh2Var = y45Var.d;
        if (yh2Var != null) {
            zh2VarI = yh2Var.b();
        } else {
            String str = y45Var.c;
            zh2 zh2Var = y45Var.b;
            zh2VarI = zh2Var.i(str);
            if (zh2VarI == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(zh2Var);
                String str2 = y45Var.c;
                sb.append(", Relative: ");
                sb.append(str2);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        w45 x45Var = y45Var.k;
        if (x45Var == null) {
            r52 r52Var = y45Var.j;
            if (r52Var != null) {
                x45Var = new s52(r52Var.a, r52Var.b);
            } else {
                oz5 oz5Var = y45Var.i;
                if (oz5Var != null) {
                    ArrayList arrayList2 = (ArrayList) oz5Var.n;
                    if (arrayList2.isEmpty()) {
                        lw.r("Multipart body must have at least one part.");
                        return null;
                    }
                    x45Var = new ws3((xf0) oz5Var.l, (im3) oz5Var.m, mz6.l(arrayList2));
                } else if (y45Var.h) {
                    int i2 = w45.a;
                    kz6.b(0L, 0L, 0L);
                    x45Var = new v45(null, 0, new byte[0]);
                }
            }
        }
        im3 im3Var = y45Var.g;
        fe2 fe2Var = y45Var.f;
        if (im3Var != null) {
            if (x45Var != null) {
                x45Var = new x45(x45Var, im3Var);
            } else {
                fe2Var.b("Content-Type", im3Var.a);
            }
        }
        rr rrVar = y45Var.e;
        rrVar.l = zh2VarI;
        fe2Var.getClass();
        rrVar.n = ki6.d(ki6.b(fe2Var));
        rrVar.i(y45Var.a, x45Var);
        rrVar.p = ((j58) rrVar.p).b(f35.a.b(iq2.class), new iq2(this.l, c55Var.a, arrayList));
        sz4 sz4VarA = this.n.a(new t45(rrVar));
        if (sz4VarA != null) {
            return sz4VarA;
        }
        zu3.f("Call.Factory returned null.");
        return null;
    }

    @Override // com.aibrowser.runtime.tj0
    public final boolean b() {
        boolean z = true;
        if (this.p) {
            return true;
        }
        synchronized (this) {
            try {
                sz4 sz4Var = this.q;
                if (sz4Var == null || !sz4Var.A) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final sz4 c() throws IOException {
        sz4 sz4Var = this.q;
        if (sz4Var != null) {
            return sz4Var;
        }
        Throwable th = this.r;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            sz4 sz4VarA = a();
            this.q = sz4VarA;
            return sz4VarA;
        } catch (IOException | Error | RuntimeException e) {
            mu7.n(e);
            this.r = e;
            throw e;
        }
    }

    @Override // com.aibrowser.runtime.tj0
    public final void cancel() {
        sz4 sz4Var;
        this.p = true;
        synchronized (this) {
            sz4Var = this.q;
        }
        if (sz4Var != null) {
            sz4Var.cancel();
        }
    }

    @Override // com.aibrowser.runtime.tj0
    public final tj0 clone() {
        return new p34(this.k, this.l, this.m, this.n, this.o);
    }

    public final s55 d(t55 t55Var) throws IOException {
        v55 v55Var = t55Var.q;
        r55 r55VarB = t55Var.b();
        r55VarB.g = new o34(v55Var.b(), v55Var.a());
        t55 t55VarA = r55VarB.a();
        boolean z = t55VarA.A;
        int i = t55VarA.n;
        if (i < 200 || i >= 300) {
            try {
                v55Var.W().z(new id0());
                v55Var.b();
                v55Var.a();
                if (z) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                s55 s55Var = new s55(t55VarA, null);
                v55Var.close();
                return s55Var;
            } catch (Throwable th) {
                v55Var.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            v55Var.close();
            if (z) {
                return new s55(t55VarA, null);
            }
            lw.n("rawResponse must be successful response");
            return null;
        }
        n34 n34Var = new n34(v55Var);
        try {
            Object objE = this.o.e(n34Var);
            if (z) {
                return new s55(t55VarA, objE);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = n34Var.n;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // com.aibrowser.runtime.tj0
    public final void j(fk0 fk0Var) {
        sz4 sz4Var;
        Throwable th;
        synchronized (this) {
            try {
                if (this.s) {
                    throw new IllegalStateException("Already executed.");
                }
                this.s = true;
                sz4Var = this.q;
                th = this.r;
                if (sz4Var == null && th == null) {
                    try {
                        sz4 sz4VarA = a();
                        this.q = sz4VarA;
                        sz4Var = sz4VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        mu7.n(th);
                        this.r = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            fk0Var.g(this, th);
            return;
        }
        if (this.p) {
            sz4Var.cancel();
        }
        sz4Var.d(new d14(this, fk0Var, (byte) 2));
    }

    @Override // com.aibrowser.runtime.tj0
    public final synchronized t45 m() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return c().l;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object m5clone() {
        return new p34(this.k, this.l, this.m, this.n, this.o);
    }
}
