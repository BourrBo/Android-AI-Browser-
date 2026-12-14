package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mh2 implements mv1 {
    public static final List g = mz6.m(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});
    public static final List h = mz6.m(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    public final tz4 a;
    public final c05 b;
    public final lh2 c;
    public volatile sh2 d;
    public final nx4 e;
    public volatile boolean f;

    public mh2(r34 r34Var, tz4 tz4Var, c05 c05Var, lh2 lh2Var) {
        r34Var.getClass();
        lh2Var.getClass();
        this.a = tz4Var;
        this.b = c05Var;
        this.c = lh2Var;
        List list = r34Var.t;
        nx4 nx4Var = nx4.H2_PRIOR_KNOWLEDGE;
        this.e = list.contains(nx4Var) ? nx4Var : nx4.HTTP_2;
    }

    @Override // com.aibrowser.runtime.mv1
    public final void a() {
        sh2 sh2Var = this.d;
        sh2Var.getClass();
        sh2Var.s.close();
    }

    @Override // com.aibrowser.runtime.mv1
    public final boolean b() {
        boolean z;
        sh2 sh2Var = this.d;
        if (sh2Var != null) {
            synchronized (sh2Var) {
                qh2 qh2Var = sh2Var.r;
                z = qh2Var.l && qh2Var.n.w();
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.mv1
    public final xs5 c(t45 t45Var, long j) {
        t45Var.getClass();
        sh2 sh2Var = this.d;
        sh2Var.getClass();
        return sh2Var.s;
    }

    @Override // com.aibrowser.runtime.mv1
    public final void cancel() {
        this.f = true;
        sh2 sh2Var = this.d;
        if (sh2Var != null) {
            sh2Var.f(ju1.CANCEL);
        }
    }

    @Override // com.aibrowser.runtime.mv1
    public final void d(t45 t45Var) throws IOException {
        int i;
        sh2 sh2Var;
        boolean z;
        t45Var.getClass();
        if (this.d != null) {
            return;
        }
        boolean z2 = t45Var.d != null;
        he2 he2Var = t45Var.c;
        ArrayList arrayList = new ArrayList(he2Var.size() + 4);
        arrayList.add(new ce2(ce2.f, t45Var.b));
        xf0 xf0Var = ce2.g;
        zh2 zh2Var = t45Var.a;
        zh2Var.getClass();
        String strB = zh2Var.b();
        String strD = zh2Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new ce2(xf0Var, strB));
        String strA = he2Var.a("Host");
        if (strA != null) {
            arrayList.add(new ce2(ce2.i, strA));
        }
        arrayList.add(new ce2(ce2.h, zh2Var.a));
        int size = he2Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strC = ki6.c(he2Var, i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strC.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && ki6.e(he2Var, i2).equals("trailers"))) {
                arrayList.add(new ce2(lowerCase, ki6.e(he2Var, i2)));
            }
        }
        lh2 lh2Var = this.c;
        lh2Var.getClass();
        boolean z3 = !z2;
        synchronized (lh2Var.H) {
            synchronized (lh2Var) {
                try {
                    if (lh2Var.o > 1073741823) {
                        lh2Var.j(ju1.REFUSED_STREAM);
                    }
                    if (lh2Var.p) {
                        throw new vy0();
                    }
                    i = lh2Var.o;
                    lh2Var.o = i + 2;
                    sh2Var = new sh2(i, lh2Var, z3, false, null);
                    z = !z2 || lh2Var.E >= lh2Var.F || sh2Var.n >= sh2Var.o;
                    if (sh2Var.i()) {
                        lh2Var.l.put(Integer.valueOf(i), sh2Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            lh2Var.H.m(z3, i, arrayList);
        }
        if (z) {
            lh2Var.H.flush();
        }
        this.d = sh2Var;
        boolean z4 = this.f;
        sh2 sh2Var2 = this.d;
        if (z4) {
            sh2Var2.getClass();
            sh2Var2.f(ju1.CANCEL);
            lw.u("Canceled");
        } else {
            sh2Var2.getClass();
            sh2Var2.t.g(this.b.g);
            sh2 sh2Var3 = this.d;
            sh2Var3.getClass();
            sh2Var3.u.g(this.b.h);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    @Override // com.aibrowser.runtime.mv1
    public final r55 e(boolean z) throws IOException {
        he2 he2Var;
        boolean z2;
        sh2 sh2Var = this.d;
        if (sh2Var == null) {
            lw.u("stream wasn't created");
            return null;
        }
        synchronized (sh2Var) {
            while (true) {
                if (!sh2Var.p.isEmpty() || sh2Var.g() != null) {
                    break;
                }
                if (!z) {
                    sh2Var.l.getClass();
                    ph2 ph2Var = sh2Var.s;
                    z2 = ph2Var.m || ph2Var.k;
                }
                if (z2) {
                    sh2Var.t.h();
                }
                try {
                    try {
                        sh2Var.wait();
                        if (z2) {
                            sh2Var.t.k();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        sh2Var.t.k();
                    }
                    throw th;
                }
            }
            if (sh2Var.p.isEmpty()) {
                IOException iOException = sh2Var.w;
                if (iOException != null) {
                    throw iOException;
                }
                ju1 ju1VarG = sh2Var.g();
                ju1VarG.getClass();
                throw new tz5(ju1VarG);
            }
            Object objRemoveFirst = sh2Var.p.removeFirst();
            objRemoveFirst.getClass();
            he2Var = (he2) objRemoveFirst;
        }
        nx4 nx4Var = this.e;
        ArrayList arrayList = new ArrayList(20);
        int size = he2Var.size();
        yf yfVarD = null;
        for (int i = 0; i < size; i++) {
            String strC = ki6.c(he2Var, i);
            String strE = ki6.e(he2Var, i);
            if (strC.equals(":status")) {
                yfVarD = w38.d("HTTP/1.1 ".concat(strE));
            } else if (!h.contains(strC)) {
                arrayList.add(strC);
                arrayList.add(j06.K0(strE).toString());
            }
        }
        if (yfVarD == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        r55 r55Var = new r55();
        r55Var.b = nx4Var;
        r55Var.c = yfVarD.l;
        r55Var.d = (String) yfVarD.n;
        r55Var.f = ki6.d(new he2((String[]) arrayList.toArray(new String[0])));
        if (z && r55Var.c == 100) {
            return null;
        }
        return r55Var;
    }

    @Override // com.aibrowser.runtime.mv1
    public final ow5 f(t55 t55Var) {
        sh2 sh2Var = this.d;
        sh2Var.getClass();
        return sh2Var.r;
    }

    @Override // com.aibrowser.runtime.mv1
    public final long g(t55 t55Var) {
        if (uh2.a(t55Var)) {
            return mz6.e(t55Var);
        }
        return 0L;
    }

    @Override // com.aibrowser.runtime.mv1
    public final void h() {
        this.c.H.flush();
    }

    @Override // com.aibrowser.runtime.mv1
    public final fw5 i() {
        sh2 sh2Var = this.d;
        sh2Var.getClass();
        return sh2Var;
    }

    @Override // com.aibrowser.runtime.mv1
    public final lv1 j() {
        return this.a;
    }
}
