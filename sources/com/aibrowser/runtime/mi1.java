package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mi1 implements AutoCloseable {
    public static final m35 B = new m35("[a-z0-9_-]{1,120}");
    public final ki1 A;
    public final pj4 k;
    public final long l;
    public final pj4 m;
    public final pj4 n;
    public final pj4 o;
    public final LinkedHashMap p;
    public final e11 q;
    public final Object r;
    public long s;
    public int t;
    public nz4 u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public mi1(long j, ty1 ty1Var, pj4 pj4Var) {
        this.k = pj4Var;
        this.l = j;
        if (j <= 0) {
            lw.n("maxSize <= 0");
            throw null;
        }
        this.m = pj4Var.e("journal");
        this.n = pj4Var.e("journal.tmp");
        this.o = pj4Var.e("journal.bkp");
        this.p = new LinkedHashMap(0, 0.75f, true);
        y16 y16VarB = vp2.b();
        za1 za1Var = ui1.a;
        qa1 qa1Var = qa1.m;
        v21 v21Var = w21.l;
        this.q = qp2.j(t60.L(y16VarB, qa1Var.h0(1)));
        this.r = new Object();
        this.A = new ki1(ty1Var);
    }

    public static void H(String str) {
        if (B.d(str)) {
            return;
        }
        lw.e(ps4.l("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    public final void D(fi1 fi1Var) {
        nz4 nz4Var;
        int i = fi1Var.h;
        String str = fi1Var.a;
        if (i > 0 && (nz4Var = this.u) != null) {
            nz4Var.A("DIRTY");
            nz4Var.writeByte(32);
            nz4Var.A(str);
            nz4Var.writeByte(10);
            nz4Var.flush();
        }
        if (fi1Var.h > 0 || fi1Var.g != null) {
            fi1Var.f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.A.t((pj4) fi1Var.c.get(i2));
            long j = this.s;
            long[] jArr = fi1Var.b;
            this.s = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.t++;
        nz4 nz4Var2 = this.u;
        if (nz4Var2 != null) {
            nz4Var2.A("REMOVE");
            nz4Var2.writeByte(32);
            nz4Var2.A(str);
            nz4Var2.writeByte(10);
            nz4Var2.flush();
        }
        this.p.remove(str);
        if (this.t >= 2000) {
            m();
        }
    }

    public final void G() {
        while (this.s > this.l) {
            for (fi1 fi1Var : this.p.values()) {
                if (!fi1Var.f) {
                    D(fi1Var);
                }
            }
            return;
        }
        this.y = false;
    }

    public final void J() {
        Throwable th;
        synchronized (this.r) {
            try {
                nz4 nz4Var = this.u;
                if (nz4Var != null) {
                    nz4Var.close();
                }
                nz4 nz4VarA = ms8.a(this.A.J(this.n, false));
                try {
                    nz4VarA.A("libcore.io.DiskLruCache");
                    nz4VarA.writeByte(10);
                    nz4VarA.A("1");
                    nz4VarA.writeByte(10);
                    nz4VarA.Z(3L);
                    nz4VarA.writeByte(10);
                    nz4VarA.Z(2L);
                    nz4VarA.writeByte(10);
                    nz4VarA.writeByte(10);
                    for (fi1 fi1Var : this.p.values()) {
                        if (fi1Var.g != null) {
                            nz4VarA.A("DIRTY");
                            nz4VarA.writeByte(32);
                            nz4VarA.A(fi1Var.a);
                            nz4VarA.writeByte(10);
                        } else {
                            nz4VarA.A("CLEAN");
                            nz4VarA.writeByte(32);
                            nz4VarA.A(fi1Var.a);
                            for (long j : fi1Var.b) {
                                nz4VarA.writeByte(32);
                                nz4VarA.Z(j);
                            }
                            nz4VarA.writeByte(10);
                        }
                    }
                    try {
                        nz4VarA.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    try {
                        nz4VarA.close();
                    } catch (Throwable th4) {
                        oh8.a(th3, th4);
                    }
                    th = th3;
                }
                if (th != null) {
                    throw th;
                }
                boolean zW = this.A.w(this.m);
                ki1 ki1Var = this.A;
                if (zW) {
                    ki1Var.b(this.m, this.o);
                    this.A.b(this.n, this.m);
                    this.A.m(this.o);
                } else {
                    ki1Var.b(this.n, this.m);
                }
                this.u = new nz4(new sx1(this.A.a(this.m), new f0(this, (byte) 27)));
                this.t = 0;
                this.v = false;
                this.z = false;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x010f A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0013, B:12:0x001a, B:14:0x0022, B:16:0x0032, B:24:0x0040, B:27:0x005a, B:29:0x0069, B:31:0x0077, B:33:0x007e, B:28:0x005e, B:37:0x009e, B:39:0x00a5, B:42:0x00aa, B:44:0x00bb, B:47:0x00c0, B:52:0x00fb, B:54:0x0106, B:58:0x010f, B:48:0x00d8, B:50:0x00ed, B:51:0x00f8, B:36:0x008e, B:61:0x0114, B:62:0x011b), top: B:65:0x0003 }] */
    public final void a(ld1 ld1Var, boolean z) {
        synchronized (this.r) {
            fi1 fi1Var = (fi1) ld1Var.c;
            if (!qp2.o(fi1Var.g, ld1Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || fi1Var.f) {
                for (int i = 0; i < 2; i++) {
                    this.A.t((pj4) fi1Var.d.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((boolean[]) ld1Var.d)[i2] && !this.A.w((pj4) fi1Var.d.get(i2))) {
                        ld1Var.f(false);
                        return;
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    pj4 pj4Var = (pj4) fi1Var.d.get(i3);
                    pj4 pj4Var2 = (pj4) fi1Var.c.get(i3);
                    boolean zW = this.A.w(pj4Var);
                    ki1 ki1Var = this.A;
                    if (zW) {
                        ki1Var.b(pj4Var, pj4Var2);
                    } else {
                        ui8.a(ki1Var, (pj4) fi1Var.c.get(i3));
                    }
                    long j = fi1Var.b[i3];
                    Long l = this.A.D(pj4Var2).d;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    fi1Var.b[i3] = jLongValue;
                    this.s = (this.s - j) + jLongValue;
                }
            }
            fi1Var.g = null;
            if (fi1Var.f) {
                D(fi1Var);
                return;
            }
            this.t++;
            nz4 nz4Var = this.u;
            nz4Var.getClass();
            if (z || fi1Var.e) {
                fi1Var.e = true;
                nz4Var.A("CLEAN");
                nz4Var.writeByte(32);
                nz4Var.A(fi1Var.a);
                for (long j2 : fi1Var.b) {
                    nz4Var.writeByte(32);
                    nz4Var.Z(j2);
                }
                nz4Var.writeByte(10);
            } else {
                this.p.remove(fi1Var.a);
                nz4Var.A("REMOVE");
                nz4Var.writeByte(32);
                nz4Var.A(fi1Var.a);
                nz4Var.writeByte(10);
            }
            nz4Var.flush();
            if (this.s > this.l) {
                m();
            } else if (this.t >= 2000) {
                m();
            }
        }
    }

    public final ld1 b(String str) {
        synchronized (this.r) {
            if (this.x) {
                throw new IllegalStateException("cache is closed");
            }
            H(str);
            j();
            fi1 fi1Var = (fi1) this.p.get(str);
            if ((fi1Var != null ? fi1Var.g : null) != null) {
                return null;
            }
            if (fi1Var != null && fi1Var.h != 0) {
                return null;
            }
            if (!this.y && !this.z) {
                nz4 nz4Var = this.u;
                nz4Var.getClass();
                nz4Var.A("DIRTY");
                nz4Var.writeByte(32);
                nz4Var.A(str);
                nz4Var.writeByte(10);
                nz4Var.flush();
                if (this.v) {
                    return null;
                }
                if (fi1Var == null) {
                    fi1Var = new fi1(this, str);
                    this.p.put(str, fi1Var);
                }
                ld1 ld1Var = new ld1(this, fi1Var);
                fi1Var.g = ld1Var;
                return ld1Var;
            }
            m();
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.r) {
            try {
                if (this.w && !this.x) {
                    for (fi1 fi1Var : (fi1[]) this.p.values().toArray(new fi1[0])) {
                        ld1 ld1Var = fi1Var.g;
                        if (ld1Var != null) {
                            fi1 fi1Var2 = (fi1) ld1Var.c;
                            if (qp2.o(fi1Var2.g, ld1Var)) {
                                fi1Var2.f = true;
                            }
                        }
                    }
                    G();
                    qp2.u(this.q, null);
                    nz4 nz4Var = this.u;
                    nz4Var.getClass();
                    nz4Var.close();
                    this.u = null;
                    this.x = true;
                    return;
                }
                this.x = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final hi1 d(String str) {
        hi1 hi1VarA;
        synchronized (this.r) {
            if (this.x) {
                throw new IllegalStateException("cache is closed");
            }
            H(str);
            j();
            fi1 fi1Var = (fi1) this.p.get(str);
            if (fi1Var != null && (hi1VarA = fi1Var.a()) != null) {
                boolean z = true;
                this.t++;
                nz4 nz4Var = this.u;
                nz4Var.getClass();
                nz4Var.A("READ");
                nz4Var.writeByte(32);
                nz4Var.A(str);
                nz4Var.writeByte(10);
                nz4Var.flush();
                if (this.t < 2000) {
                    z = false;
                }
                if (z) {
                    m();
                }
                return hi1VarA;
            }
            return null;
        }
    }

    public final void j() {
        synchronized (this.r) {
            try {
                if (this.w) {
                    return;
                }
                this.A.m(this.n);
                if (this.A.w(this.o)) {
                    boolean zW = this.A.w(this.m);
                    ki1 ki1Var = this.A;
                    pj4 pj4Var = this.o;
                    if (zW) {
                        ki1Var.m(pj4Var);
                    } else {
                        ki1Var.b(pj4Var, this.m);
                    }
                }
                if (this.A.w(this.m)) {
                    try {
                        w();
                        t();
                        this.w = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            close();
                            ui8.b(this.A, this.k);
                            this.x = false;
                            J();
                            this.w = true;
                        } catch (Throwable th) {
                            this.x = false;
                            throw th;
                        }
                    }
                }
                J();
                this.w = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void m() {
        qp2.U(this.q, null, null, new sk((byte) 3, null, this), 3);
    }

    public final void t() {
        Iterator it = this.p.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            fi1 fi1Var = (fi1) it.next();
            int i = 0;
            if (fi1Var.g == null) {
                while (i < 2) {
                    j += fi1Var.b[i];
                    i++;
                }
            } else {
                fi1Var.g = null;
                while (i < 2) {
                    pj4 pj4Var = (pj4) fi1Var.c.get(i);
                    ki1 ki1Var = this.A;
                    ki1Var.t(pj4Var);
                    ki1Var.t((pj4) fi1Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.s = j;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    public final void w() throws Throwable {
        ki1 ki1Var = this.A;
        ty1 ty1Var = ki1Var.m;
        pj4 pj4Var = this.m;
        oz4 oz4VarB = ms8.b(ty1Var.L(pj4Var));
        try {
            String strH = oz4VarB.H(Long.MAX_VALUE);
            String strH2 = oz4VarB.H(Long.MAX_VALUE);
            String strH3 = oz4VarB.H(Long.MAX_VALUE);
            String strH4 = oz4VarB.H(Long.MAX_VALUE);
            String strH5 = oz4VarB.H(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strH) || !"1".equals(strH2) || !qp2.o(String.valueOf(3), strH3) || !qp2.o(String.valueOf(2), strH4) || strH5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strH + ", " + strH2 + ", " + strH3 + ", " + strH4 + ", " + strH5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    x(oz4VarB.H(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.t = i - this.p.size();
                    if (oz4VarB.a()) {
                        this.u = new nz4(new sx1(ki1Var.a(pj4Var), new f0(this, (byte) 27)));
                    } else {
                        J();
                    }
                    try {
                        oz4VarB.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th == null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                oz4VarB.close();
            } catch (Throwable th3) {
                oh8.a(th, th3);
            }
            if (th == null) {
                throw th;
            }
        }
    }

    public final void x(String str) throws IOException {
        String strSubstring;
        int iL0 = j06.l0(str, ' ', 0, 6);
        if (iL0 == -1) {
            lw.u("unexpected journal line: ".concat(str));
            return;
        }
        int i = iL0 + 1;
        int iL1 = j06.l0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.p;
        if (iL1 == -1) {
            strSubstring = str.substring(i);
            if (iL0 == 6 && q06.c0(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iL1);
        }
        Object fi1Var = linkedHashMap.get(strSubstring);
        if (fi1Var == null) {
            fi1Var = new fi1(this, strSubstring);
            linkedHashMap.put(strSubstring, fi1Var);
        }
        fi1 fi1Var2 = (fi1) fi1Var;
        if (iL1 == -1 || iL0 != 5 || !q06.c0(str, "CLEAN", false)) {
            if (iL1 == -1 && iL0 == 5 && q06.c0(str, "DIRTY", false)) {
                fi1Var2.g = new ld1(this, fi1Var2);
                return;
            } else {
                if (iL1 == -1 && iL0 == 4 && q06.c0(str, "READ", false)) {
                    return;
                }
                lw.u("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listA0 = j06.A0(str.substring(iL1 + 1), new char[]{' '}, 6);
        fi1Var2.e = true;
        fi1Var2.g = null;
        if (listA0.size() != 2) {
            zu3.w("unexpected journal line: ", listA0);
            return;
        }
        try {
            int size = listA0.size();
            for (int i2 = 0; i2 < size; i2++) {
                fi1Var2.b[i2] = Long.parseLong((String) listA0.get(i2));
            }
        } catch (NumberFormatException unused) {
            zu3.w("unexpected journal line: ", listA0);
        }
    }
}
