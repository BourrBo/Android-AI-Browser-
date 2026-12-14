package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class li1 implements Closeable, Flushable {
    public static final m35 D = new m35("[a-z0-9_-]{1,120}");
    public static final String E = "CLEAN";
    public static final String F = "DIRTY";
    public static final String G = "REMOVE";
    public static final String H = "READ";
    public long A;
    public final o56 B;
    public final pj4 k;
    public final ji1 l;
    public final pj4 n;
    public final pj4 o;
    public final pj4 p;
    public long q;
    public nz4 r;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final int m = 20971520;
    public final LinkedHashMap s = new LinkedHashMap(0, 0.75f, true);
    public final ii1 C = new ii1((Object) this, ps4.n(new StringBuilder(), mz6.b, " Cache"), (byte) 0);

    public li1(ty1 ty1Var, pj4 pj4Var, p56 p56Var) {
        this.k = pj4Var;
        this.l = new ji1(ty1Var);
        this.B = p56Var.d();
        this.n = pj4Var.e("journal");
        this.o = pj4Var.e("journal.tmp");
        this.p = pj4Var.e("journal.bkp");
    }

    public static void L(String str) {
        if (D.d(str)) {
            return;
        }
        lw.e(ps4.f('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    public final void D(String str) throws IOException {
        String strSubstring;
        int iL0 = j06.l0(str, ' ', 0, 6);
        if (iL0 == -1) {
            lw.u("unexpected journal line: ".concat(str));
            return;
        }
        int i = iL0 + 1;
        int iL1 = j06.l0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.s;
        if (iL1 == -1) {
            strSubstring = str.substring(i);
            String str2 = G;
            if (iL0 == str2.length() && q06.c0(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iL1);
        }
        ei1 ei1Var = (ei1) linkedHashMap.get(strSubstring);
        if (ei1Var == null) {
            ei1Var = new ei1(this, strSubstring);
            linkedHashMap.put(strSubstring, ei1Var);
        }
        if (iL1 != -1) {
            String str3 = E;
            if (iL0 == str3.length() && q06.c0(str, str3, false)) {
                List listA0 = j06.A0(str.substring(iL1 + 1), new char[]{' '}, 6);
                ei1Var.e = true;
                ei1Var.g = null;
                int size = listA0.size();
                ei1Var.j.getClass();
                if (size != 2) {
                    zu3.w("unexpected journal line: ", listA0);
                    return;
                }
                try {
                    int size2 = listA0.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ei1Var.b[i2] = Long.parseLong((String) listA0.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    zu3.w("unexpected journal line: ", listA0);
                    return;
                }
            }
        }
        if (iL1 == -1) {
            String str4 = F;
            if (iL0 == str4.length() && q06.c0(str, str4, false)) {
                ei1Var.g = new ld1(this, ei1Var);
                return;
            }
        }
        if (iL1 == -1) {
            String str5 = H;
            if (iL0 == str5.length() && q06.c0(str, str5, false)) {
                return;
            }
        }
        lw.u("unexpected journal line: ".concat(str));
    }

    public final synchronized void G() {
        Throwable th;
        try {
            nz4 nz4Var = this.r;
            if (nz4Var != null) {
                nz4Var.close();
            }
            nz4 nz4VarA = ms8.a(this.l.J(this.o, false));
            try {
                nz4VarA.A("libcore.io.DiskLruCache");
                nz4VarA.writeByte(10);
                nz4VarA.A("1");
                nz4VarA.writeByte(10);
                nz4VarA.Z(201105L);
                nz4VarA.writeByte(10);
                nz4VarA.Z(2L);
                nz4VarA.writeByte(10);
                nz4VarA.writeByte(10);
                for (Object obj : this.s.values()) {
                    obj.getClass();
                    ei1 ei1Var = (ei1) obj;
                    if (ei1Var.g != null) {
                        nz4VarA.A(F);
                        nz4VarA.writeByte(32);
                        nz4VarA.A(ei1Var.a);
                        nz4VarA.writeByte(10);
                    } else {
                        nz4VarA.A(E);
                        nz4VarA.writeByte(32);
                        nz4VarA.A(ei1Var.a);
                        for (long j : ei1Var.b) {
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
            boolean zW = this.l.w(this.n);
            ji1 ji1Var = this.l;
            if (zW) {
                ji1Var.b(this.n, this.p);
                this.l.b(this.o, this.n);
                kz6.e(this.l, this.p);
            } else {
                ji1Var.b(this.o, this.n);
            }
            nz4 nz4Var2 = this.r;
            if (nz4Var2 != null) {
                kz6.c(nz4Var2);
            }
            ji1 ji1Var2 = this.l;
            pj4 pj4Var = this.n;
            ji1Var2.getClass();
            pj4Var.getClass();
            this.r = new nz4(new rx1(ji1Var2.a(pj4Var), new f0(this, (byte) 26)));
            this.u = false;
            this.z = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final void H(ei1 ei1Var) {
        nz4 nz4Var;
        String str = ei1Var.a;
        if (!this.v) {
            if (ei1Var.h > 0 && (nz4Var = this.r) != null) {
                nz4Var.A(F);
                nz4Var.writeByte(32);
                nz4Var.A(str);
                nz4Var.writeByte(10);
                nz4Var.flush();
            }
            if (ei1Var.h > 0 || ei1Var.g != null) {
                ei1Var.f = true;
                return;
            }
        }
        ld1 ld1Var = ei1Var.g;
        if (ld1Var != null) {
            ld1Var.g();
        }
        for (int i = 0; i < 2; i++) {
            kz6.e(this.l, (pj4) ei1Var.c.get(i));
            long j = this.q;
            long[] jArr = ei1Var.b;
            this.q = j - jArr[i];
            jArr[i] = 0;
        }
        this.t++;
        nz4 nz4Var2 = this.r;
        if (nz4Var2 != null) {
            nz4Var2.A(G);
            nz4Var2.writeByte(32);
            nz4Var2.A(str);
            nz4Var2.writeByte(10);
        }
        this.s.remove(str);
        if (t()) {
            this.B.g(this.C, 0L);
        }
    }

    public final void J() {
        while (this.q > this.m) {
            for (Object obj : this.s.values()) {
                obj.getClass();
                ei1 ei1Var = (ei1) obj;
                if (!ei1Var.f) {
                    H(ei1Var);
                }
            }
            return;
        }
        this.y = false;
    }

    public final synchronized void a() {
        if (this.x) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void b(ld1 ld1Var, boolean z) {
        ei1 ei1Var = (ei1) ld1Var.c;
        if (!qp2.o(ei1Var.g, ld1Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !ei1Var.e) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = (boolean[]) ld1Var.d;
                zArr.getClass();
                if (!zArr[i]) {
                    ld1Var.c();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.l.w((pj4) ei1Var.d.get(i))) {
                    ld1Var.c();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            pj4 pj4Var = (pj4) ei1Var.d.get(i2);
            if (!z || ei1Var.f) {
                kz6.e(this.l, pj4Var);
            } else if (this.l.w(pj4Var)) {
                pj4 pj4Var2 = (pj4) ei1Var.c.get(i2);
                this.l.b(pj4Var, pj4Var2);
                long j = ei1Var.b[i2];
                Long l = this.l.D(pj4Var2).d;
                long jLongValue = l != null ? l.longValue() : 0L;
                ei1Var.b[i2] = jLongValue;
                this.q = (this.q - j) + jLongValue;
            }
        }
        ei1Var.g = null;
        if (ei1Var.f) {
            H(ei1Var);
            return;
        }
        this.t++;
        nz4 nz4Var = this.r;
        nz4Var.getClass();
        if (ei1Var.e || z) {
            ei1Var.e = true;
            nz4Var.A(E);
            nz4Var.writeByte(32);
            nz4Var.A(ei1Var.a);
            for (long j2 : ei1Var.b) {
                nz4Var.writeByte(32);
                nz4Var.Z(j2);
            }
            nz4Var.writeByte(10);
            if (z) {
                long j3 = this.A;
                this.A = 1 + j3;
                ei1Var.i = j3;
            }
        } else {
            this.s.remove(ei1Var.a);
            nz4Var.A(G);
            nz4Var.writeByte(32);
            nz4Var.A(ei1Var.a);
            nz4Var.writeByte(10);
        }
        nz4Var.flush();
        if (this.q > this.m || t()) {
            this.B.g(this.C, 0L);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.w && !this.x) {
                Collection collectionValues = this.s.values();
                collectionValues.getClass();
                for (ei1 ei1Var : (ei1[]) collectionValues.toArray(new ei1[0])) {
                    ei1Var.getClass();
                    ld1 ld1Var = ei1Var.g;
                    if (ld1Var != null) {
                        ld1Var.g();
                    }
                }
                J();
                nz4 nz4Var = this.r;
                if (nz4Var != null) {
                    kz6.c(nz4Var);
                }
                this.r = null;
                this.x = true;
                return;
            }
            this.x = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ld1 d(String str, long j) {
        str.getClass();
        m();
        a();
        L(str);
        ei1 ei1Var = (ei1) this.s.get(str);
        if (j != -1 && (ei1Var == null || ei1Var.i != j)) {
            return null;
        }
        if ((ei1Var != null ? ei1Var.g : null) != null) {
            return null;
        }
        if (ei1Var != null && ei1Var.h != 0) {
            return null;
        }
        if (!this.y && !this.z) {
            nz4 nz4Var = this.r;
            nz4Var.getClass();
            nz4Var.A(F);
            nz4Var.writeByte(32);
            nz4Var.A(str);
            nz4Var.writeByte(10);
            nz4Var.flush();
            if (this.u) {
                return null;
            }
            if (ei1Var == null) {
                ei1Var = new ei1(this, str);
                this.s.put(str, ei1Var);
            }
            ld1 ld1Var = new ld1(this, ei1Var);
            ei1Var.g = ld1Var;
            return ld1Var;
        }
        this.B.g(this.C, 0L);
        return null;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.w) {
            a();
            J();
            nz4 nz4Var = this.r;
            nz4Var.getClass();
            nz4Var.flush();
        }
    }

    public final synchronized gi1 j(String str) {
        str.getClass();
        m();
        a();
        L(str);
        ei1 ei1Var = (ei1) this.s.get(str);
        if (ei1Var == null) {
            return null;
        }
        gi1 gi1VarA = ei1Var.a();
        if (gi1VarA == null) {
            return null;
        }
        this.t++;
        nz4 nz4Var = this.r;
        nz4Var.getClass();
        nz4Var.A(H);
        nz4Var.writeByte(32);
        nz4Var.A(str);
        nz4Var.writeByte(10);
        if (t()) {
            this.B.g(this.C, 0L);
        }
        return gi1VarA;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0066 A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #3 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:13:0x0023, B:16:0x002a, B:17:0x002f, B:38:0x006c, B:40:0x0078, B:50:0x00bb, B:44:0x0083, B:46:0x00b4, B:48:0x00b8, B:49:0x00ba, B:37:0x0066, B:53:0x00c2, B:28:0x0055, B:25:0x0050, B:45:0x00aa, B:19:0x0041), top: B:61:0x0003, inners: #1, #2, #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2 A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #3 {all -> 0x0027, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:13:0x0023, B:16:0x002a, B:17:0x002f, B:38:0x006c, B:40:0x0078, B:50:0x00bb, B:44:0x0083, B:46:0x00b4, B:48:0x00b8, B:49:0x00ba, B:37:0x0066, B:53:0x00c2, B:28:0x0055, B:25:0x0050, B:45:0x00aa, B:19:0x0041), top: B:61:0x0003, inners: #1, #2, #4, #8 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized void m() {
        boolean z;
        try {
            TimeZone timeZone = mz6.a;
            if (this.w) {
                return;
            }
            if (this.l.w(this.p)) {
                boolean zW = this.l.w(this.n);
                ji1 ji1Var = this.l;
                pj4 pj4Var = this.p;
                if (zW) {
                    ji1Var.t(pj4Var);
                } else {
                    ji1Var.b(pj4Var, this.n);
                }
            }
            ji1 ji1Var2 = this.l;
            pj4 pj4Var2 = this.p;
            byte[] bArr = kz6.a;
            ji1Var2.getClass();
            pj4Var2.getClass();
            xs5 xs5VarJ = ji1Var2.J(pj4Var2, false);
            try {
                ji1Var2.m.m(pj4Var2);
                if (xs5VarJ != null) {
                    try {
                        xs5VarJ.close();
                    } catch (Throwable unused) {
                    }
                }
                z = true;
            } catch (IOException unused2) {
                if (xs5VarJ != null) {
                    try {
                        xs5VarJ.close();
                    } catch (Throwable th) {
                        th = th;
                        th = th;
                        if (th != null) {
                            throw th;
                        }
                        ji1Var2.m.m(pj4Var2);
                        z = false;
                        this.v = z;
                        if (this.l.w(this.n)) {
                            try {
                                x();
                                w();
                                this.w = true;
                                return;
                            } catch (IOException e) {
                                dc dcVar = jn4.a;
                                jn4.a.b("DiskLruCache " + this.k + " is corrupt: " + e.getMessage() + ", removing", 5, e);
                                try {
                                    close();
                                    kz6.d(this.l, this.k);
                                    this.x = false;
                                    G();
                                    this.w = true;
                                } catch (Throwable th2) {
                                    this.x = false;
                                    throw th2;
                                }
                            }
                        }
                        G();
                        this.w = true;
                    }
                }
                th = null;
                th = th;
                if (th != null) {
                    throw th;
                }
                ji1Var2.m.m(pj4Var2);
                z = false;
            } catch (Throwable th3) {
                th = th3;
                if (xs5VarJ != null) {
                    try {
                        xs5VarJ.close();
                    } catch (Throwable th4) {
                        oh8.a(th, th4);
                    }
                }
                if (th != null) {
                    throw th;
                }
                ji1Var2.m.m(pj4Var2);
                z = false;
                this.v = z;
                if (this.l.w(this.n)) {
                    x();
                    w();
                    this.w = true;
                    return;
                }
                G();
                this.w = true;
            }
            this.v = z;
            if (this.l.w(this.n)) {
                x();
                w();
                this.w = true;
                return;
            }
            G();
            this.w = true;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final boolean t() {
        int i = this.t;
        return i >= 2000 && i >= this.s.size();
    }

    public final void w() {
        pj4 pj4Var = this.o;
        ji1 ji1Var = this.l;
        kz6.e(ji1Var, pj4Var);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ei1 ei1Var = (ei1) next;
            int i = 0;
            if (ei1Var.g == null) {
                while (i < 2) {
                    this.q += ei1Var.b[i];
                    i++;
                }
            } else {
                ei1Var.g = null;
                while (i < 2) {
                    kz6.e(ji1Var, (pj4) ei1Var.c.get(i));
                    kz6.e(ji1Var, (pj4) ei1Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    public final void x() throws Throwable {
        ji1 ji1Var = this.l;
        pj4 pj4Var = this.n;
        oz4 oz4VarB = ms8.b(ji1Var.L(pj4Var));
        try {
            String strH = oz4VarB.H(Long.MAX_VALUE);
            String strH2 = oz4VarB.H(Long.MAX_VALUE);
            String strH3 = oz4VarB.H(Long.MAX_VALUE);
            String strH4 = oz4VarB.H(Long.MAX_VALUE);
            String strH5 = oz4VarB.H(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strH) || !"1".equals(strH2) || !qp2.o(String.valueOf(201105), strH3) || !qp2.o(String.valueOf(2), strH4) || strH5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strH + ", " + strH2 + ", " + strH4 + ", " + strH5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    D(oz4VarB.H(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.t = i - this.s.size();
                    if (oz4VarB.a()) {
                        nz4 nz4Var = this.r;
                        if (nz4Var != null) {
                            kz6.c(nz4Var);
                        }
                        ji1Var.getClass();
                        pj4Var.getClass();
                        this.r = new nz4(new rx1(ji1Var.a(pj4Var), new f0(this, (byte) 26)));
                    } else {
                        G();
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
}
