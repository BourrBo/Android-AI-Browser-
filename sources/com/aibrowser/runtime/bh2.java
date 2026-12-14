package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bh2 implements mv1 {
    public static final he2 f;
    public final r34 a;
    public final lv1 b;
    public final oz5 c;
    public byte d;
    public final ie2 e;

    static {
        he2 he2Var = he2.l;
        f = pk8.a("OkHttp-Response-Body", "Truncated");
    }

    public bh2(r34 r34Var, lv1 lv1Var, oz5 oz5Var) {
        oz5Var.getClass();
        this.a = r34Var;
        this.b = lv1Var;
        this.c = oz5Var;
        this.e = new ie2((oz4) oz5Var.m);
    }

    @Override // com.aibrowser.runtime.mv1
    public final void a() {
        ((nz4) this.c.n).flush();
    }

    @Override // com.aibrowser.runtime.mv1
    public final boolean b() {
        return this.d == 6;
    }

    @Override // com.aibrowser.runtime.mv1
    public final xs5 c(t45 t45Var, long j) {
        t45Var.getClass();
        if ("chunked".equalsIgnoreCase(t45Var.c.a("Transfer-Encoding"))) {
            if (this.d == 1) {
                this.d = (byte) 2;
                return new xg2(this);
            }
            b35.a(this.d, "state: ");
            return null;
        }
        if (j == -1) {
            lw.r("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.d == 1) {
            this.d = (byte) 2;
            return new sx1(this);
        }
        b35.a(this.d, "state: ");
        return null;
    }

    @Override // com.aibrowser.runtime.mv1
    public final void cancel() {
        this.b.cancel();
    }

    @Override // com.aibrowser.runtime.mv1
    public final void d(t45 t45Var) {
        t45Var.getClass();
        Proxy.Type type = this.b.h().b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(t45Var.b);
        sb.append(' ');
        zh2 zh2Var = t45Var.a;
        if (zh2Var.f() || type != Proxy.Type.HTTP) {
            String strB = zh2Var.b();
            String strD = zh2Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(zh2Var);
        }
        sb.append(" HTTP/1.1");
        l(t45Var.c, sb.toString());
    }

    @Override // com.aibrowser.runtime.mv1
    public final r55 e(boolean z) {
        ie2 ie2Var = this.e;
        oz4 oz4Var = (oz4) ie2Var.m;
        byte b = this.d;
        if (b != 0 && b != 1 && b != 2 && b != 3) {
            b35.a(this.d, "state: ");
            return null;
        }
        try {
            String strH = oz4Var.H(ie2Var.l);
            ie2Var.l -= (long) strH.length();
            yf yfVarD = w38.d(strH);
            int i = yfVarD.l;
            r55 r55Var = new r55();
            r55Var.b = (nx4) yfVarD.m;
            r55Var.c = i;
            r55Var.d = (String) yfVarD.n;
            fe2 fe2Var = new fe2();
            while (true) {
                String strH2 = oz4Var.H(ie2Var.l);
                ie2Var.l -= (long) strH2.length();
                if (strH2.length() == 0) {
                    break;
                }
                fe2Var.c(strH2);
            }
            r55Var.f = ki6.d(ki6.b(fe2Var));
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.d = (byte) 3;
                return r55Var;
            }
            if (102 > i || i >= 200) {
                this.d = (byte) 4;
                return r55Var;
            }
            this.d = (byte) 3;
            return r55Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.h().a.i.h()), e);
        }
    }

    @Override // com.aibrowser.runtime.mv1
    public final ow5 f(t55 t55Var) {
        t45 t45Var = t55Var.k;
        if (!uh2.a(t55Var)) {
            return k(t45Var.a, 0L);
        }
        String strA = t55Var.p.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        if ("chunked".equalsIgnoreCase(strA)) {
            zh2 zh2Var = t45Var.a;
            if (this.d == 4) {
                this.d = (byte) 5;
                return new yg2(this, zh2Var);
            }
            b35.a(this.d, "state: ");
            return null;
        }
        long jE = mz6.e(t55Var);
        if (jE != -1) {
            return k(t45Var.a, jE);
        }
        zh2 zh2Var2 = t45Var.a;
        if (this.d != 4) {
            b35.a(this.d, "state: ");
            return null;
        }
        this.d = (byte) 5;
        this.b.f();
        zh2Var2.getClass();
        return new ah2(this, zh2Var2);
    }

    @Override // com.aibrowser.runtime.mv1
    public final long g(t55 t55Var) {
        if (!uh2.a(t55Var)) {
            return 0L;
        }
        String strA = t55Var.p.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        if ("chunked".equalsIgnoreCase(strA)) {
            return -1L;
        }
        return mz6.e(t55Var);
    }

    @Override // com.aibrowser.runtime.mv1
    public final void h() {
        ((nz4) this.c.n).flush();
    }

    @Override // com.aibrowser.runtime.mv1
    public final fw5 i() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.mv1
    public final lv1 j() {
        return this.b;
    }

    public final zg2 k(zh2 zh2Var, long j) {
        if (this.d == 4) {
            this.d = (byte) 5;
            return new zg2(this, zh2Var, j);
        }
        b35.a(this.d, "state: ");
        return null;
    }

    public final void l(he2 he2Var, String str) {
        if (this.d != 0) {
            b35.a(this.d, "state: ");
            return;
        }
        oz5 oz5Var = this.c;
        nz4 nz4Var = (nz4) oz5Var.n;
        nz4Var.A(str);
        nz4Var.A("\r\n");
        int size = he2Var.size();
        int i = 0;
        while (true) {
            nz4 nz4Var2 = (nz4) oz5Var.n;
            if (i >= size) {
                nz4Var2.A("\r\n");
                this.d = (byte) 1;
                return;
            } else {
                nz4Var2.A(ki6.c(he2Var, i));
                nz4Var2.A(": ");
                nz4Var2.A(ki6.e(he2Var, i));
                nz4Var2.A("\r\n");
                i++;
            }
        }
    }
}
