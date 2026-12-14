package com.aibrowser.runtime;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xl3 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;

    public xl3(m71 m71Var, m85 m85Var, a42 a42Var) {
        int i;
        Object objA;
        w75 w75Var = m71Var.g;
        wz7 wz7Var = m71Var.c;
        wa5 wa5Var = m71Var.p;
        String str = m71Var.b;
        this.c = m71Var;
        this.d = m85Var;
        Object obj = m71Var.e;
        this.e = obj == null ? lq1.k : obj;
        t72 t72Var = null;
        if (wa5Var != null) {
            this.g = null;
            if (wa5Var.u()) {
                objA = new bj4(new eh0(this, wa5Var), str == null ? ":memory:" : str, a42Var);
            } else if (str == null) {
                objA = kd8.b(new eh0(this, wa5Var));
            } else {
                eh0 eh0Var = new eh0(this, wa5Var);
                int iOrdinal = w75Var.ordinal();
                if (iOrdinal == 1) {
                    i = 1;
                } else {
                    if (iOrdinal != 2) {
                        zu3.u("Can't get max number of reader for journal mode '", w75Var);
                        throw null;
                    }
                    i = 4;
                }
                int iOrdinal2 = w75Var.ordinal();
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    zu3.u("Can't get max number of writers for journal mode '", w75Var);
                    throw null;
                }
                objA = kd8.a(eh0Var, str, i);
            }
            this.f = objA;
        } else {
            if (wz7Var == null) {
                lw.n("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            t72Var = new t72(m71Var.a, str, new ho2(this, m85Var.a));
            this.g = t72Var;
            this.f = new bj4(new nv5(t72Var), str == null ? ":memory:" : str, a42Var);
        }
        boolean z = w75Var == w75.l;
        if (t72Var != null) {
            t72Var.setWriteAheadLoggingEnabled(z);
        }
    }

    public static void b(va5 va5Var) {
        ab5 ab5VarD0 = va5Var.d0("PRAGMA busy_timeout");
        try {
            ab5VarD0.Y();
            long j = ab5VarD0.getLong(0);
            a98.a(ab5VarD0, null);
            if (j < 3000) {
                ir7.h(va5Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static boolean e(i63 i63Var, tz0 tz0Var) {
        boolean zQ0;
        i63 i63Var2 = i63Var.r;
        m63 m63Var = i63Var.Q;
        if (i63Var2 == null) {
            return false;
        }
        if (tz0Var == null) {
            mj3 mj3Var = m63Var.q;
            tz0 tz0VarP0 = mj3Var != null ? mj3Var.p0() : null;
            if (tz0VarP0 == null || i63Var.r == null) {
                zQ0 = false;
            } else {
                mj3 mj3Var2 = m63Var.q;
                mj3Var2.getClass();
                zQ0 = mj3Var2.Q0(tz0VarP0.a);
            }
        } else if (i63Var2 != null) {
            mj3 mj3Var3 = m63Var.q;
            mj3Var3.getClass();
            zQ0 = mj3Var3.Q0(tz0Var.a);
        } else {
            zQ0 = false;
        }
        i63 i63VarU = i63Var.u();
        if (zQ0 && i63VarU != null) {
            if (i63VarU.r == null) {
                i63.W(i63VarU, false, 3);
                return zQ0;
            }
            if (i63Var.s() == g63.k) {
                i63.U(i63VarU, false, 3);
                return zQ0;
            }
            if (i63Var.s() == g63.l) {
                i63VarU.T(false);
            }
        }
        return zQ0;
    }

    public static boolean f(i63 i63Var, tz0 tz0Var) {
        boolean zY0;
        g63 g63Var = g63.m;
        if (tz0Var != null) {
            if (i63Var.M == g63Var) {
                i63Var.e();
            }
            zY0 = i63Var.Q.p.y0(tz0Var.a);
        } else {
            zl3 zl3Var = i63Var.Q.p;
            tz0 tz0Var2 = zl3Var.t ? new tz0(zl3Var.n) : null;
            if (tz0Var2 != null) {
                if (i63Var.M == g63Var) {
                    i63Var.e();
                }
                zY0 = i63Var.Q.p.y0(tz0Var2.a);
            } else {
                i63Var.getClass();
                zY0 = false;
            }
        }
        i63 i63VarU = i63Var.u();
        if (zY0 && i63VarU != null) {
            if (i63Var.r() == g63.k) {
                i63.W(i63VarU, false, 3);
                return zY0;
            }
            if (i63Var.r() == g63.l) {
                i63VarU.V(false);
            }
        }
        return zY0;
    }

    public static boolean k(i63 i63Var) {
        mj3 mj3Var;
        gb gbVarC;
        if (i63Var.Q.e) {
            return (i63Var.s() == g63.m && ((mj3Var = i63Var.Q.q) == null || (gbVarC = mj3Var.c()) == null || !gbVarC.f())) ? false : true;
        }
        return false;
    }

    public static boolean l(i63 i63Var) {
        if (!i63Var.q()) {
            return false;
        }
        do {
            if (i63Var.r() == g63.m && !i63Var.Q.p.H.f()) {
                i63 i63VarU = i63Var.u();
                if ((i63VarU != null ? i63VarU.Q.d : null) != e63.k) {
                    return false;
                }
            }
            i63Var = i63Var.u();
            if (i63Var == null) {
                return false;
            }
        } while (!i63Var.J());
        return true;
    }

    public static boolean m(i63 i63Var) {
        mj3 mj3Var;
        gb gbVarC;
        m63 m63Var = i63Var.Q;
        return i63Var.J() || m63Var.p.D || l(i63Var) || qp2.o(i63Var.K(), Boolean.TRUE) || k(i63Var) || m63Var.p.H.f() || !((mj3Var = m63Var.q) == null || (gbVarC = mj3Var.c()) == null || !gbVarC.f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void a() {
        nu3 nu3Var = (nu3) this.f;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            jz3 jz3Var = ((i63) objArr[i2]).P;
            am2 am2Var = jz3Var.c;
            boolean zG = rz3.g(4194304);
            kq3 kq3Var = am2Var.l0;
            if (zG || (kq3Var = kq3Var.o) != null) {
                tc3 tc3Var = qz3.e0;
                for (kq3 kq3VarB1 = am2Var.b1(zG); kq3VarB1 != null && (kq3VarB1.n & 4194304) != 0; kq3VarB1 = kq3VarB1.p) {
                    if ((kq3VarB1.m & 4194304) != 0) {
                        ?? M = kq3VarB1;
                        ?? nu3Var2 = 0;
                        while (M != 0) {
                            if (M instanceof m53) {
                                ((m53) M).j0(jz3Var.c);
                            } else if ((M.m & 4194304) != 0 && (M instanceof ic1)) {
                                kq3 kq3Var2 = ((ic1) M).z;
                                int i3 = 0;
                                M = M;
                                nu3Var2 = nu3Var2;
                                while (kq3Var2 != null) {
                                    if ((kq3Var2.m & 4194304) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nu3Var2 = nu3Var2;
                                            M = kq3Var2;
                                        } else {
                                            if (nu3Var2 == 0) {
                                                nu3Var2 = new nu3(0, new kq3[16]);
                                            }
                                            if (M != 0) {
                                                nu3Var2.b(M);
                                                M = 0;
                                            }
                                            nu3Var2.b(kq3Var2);
                                        }
                                    }
                                    kq3Var2 = kq3Var2.p;
                                    M = M;
                                    nu3Var2 = nu3Var2;
                                }
                                if (i3 == 1) {
                                }
                            }
                            M = t60.M(nu3Var2);
                        }
                    }
                    if (kq3VarB1 == kq3Var) {
                        break;
                    }
                }
            }
        }
        nu3Var.g();
    }

    public void c(va5 va5Var) throws Throwable {
        Object a65Var;
        m85 m85Var = (m85) this.d;
        b(va5Var);
        m71 m71Var = (m71) this.c;
        w75 w75Var = m71Var.g;
        w75 w75Var2 = w75.l;
        if (w75Var == w75Var2) {
            ir7.h(va5Var, "PRAGMA journal_mode = WAL");
        } else {
            ir7.h(va5Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (m71Var.g == w75Var2) {
            ir7.h(va5Var, "PRAGMA synchronous = NORMAL");
        } else {
            ir7.h(va5Var, "PRAGMA synchronous = FULL");
        }
        ab5 ab5VarD0 = va5Var.d0("PRAGMA user_version");
        try {
            ab5VarD0.Y();
            int i = (int) ab5VarD0.getLong(0);
            a98.a(ab5VarD0, null);
            int i2 = m85Var.a;
            int i3 = m85Var.a;
            if (i != i2) {
                ir7.h(va5Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        q(va5Var);
                    } else {
                        r(va5Var, i, i3);
                    }
                    ir7.h(va5Var, "PRAGMA user_version = " + i3);
                    a65Var = nm6.a;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                if (!(a65Var instanceof a65)) {
                    ir7.h(va5Var, "END TRANSACTION");
                }
                Throwable thA = b65.a(a65Var);
                if (thA != null) {
                    ir7.h(va5Var, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            s(va5Var);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                a98.a(ab5VarD0, th2);
                throw th3;
            }
        }
    }

    public void d(boolean z) {
        gm2 gm2Var = (gm2) this.e;
        nu3 nu3Var = (nu3) gm2Var.k;
        if (z) {
            i63 i63Var = (i63) this.c;
            if (i63Var.Z > 0) {
                nu3Var.g();
                nu3Var.b(i63Var);
                i63Var.Y = true;
            }
        }
        if (nu3Var.m != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                gm2Var.k();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void g() {
        nu3 nu3Var = (nu3) this.g;
        int i = nu3Var.m;
        if (i != 0) {
            Object[] objArr = nu3Var.k;
            for (int i2 = 0; i2 < i; i2++) {
                wl3 wl3Var = (wl3) objArr[i2];
                if (wl3Var.a.I()) {
                    boolean z = wl3Var.b;
                    i63 i63Var = wl3Var.a;
                    boolean z2 = wl3Var.c;
                    if (z) {
                        i63.U(i63Var, z2, 2);
                    } else {
                        i63.W(i63Var, z2, 2);
                    }
                }
            }
            nu3Var.g();
        }
    }

    public void h(i63 i63Var) {
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            if (qp2.o(i63Var2.K(), Boolean.TRUE) && !i63Var2.a0) {
                if (((kr) this.d).g(i63Var2)) {
                    i63Var2.L();
                }
                h(i63Var2);
            }
        }
    }

    public void i(i63 i63Var, boolean z) {
        if (!this.a) {
            rl2.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? i63Var.Q.e : i63Var.q()) {
            rl2.a("node not yet measured");
        }
        j(i63Var, z);
    }

    public void j(i63 i63Var, boolean z) {
        mj3 mj3Var;
        gb gbVarC;
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            g63 g63Var = g63.k;
            if ((!z && (i63Var2.r() == g63Var || i63Var2.Q.p.H.f())) || (z && (i63Var2.s() == g63Var || ((mj3Var = i63Var2.Q.q) != null && (gbVarC = mj3Var.c()) != null && gbVarC.f())))) {
                boolean zO = vp2.o(i63Var2);
                m63 m63Var = i63Var2.Q;
                if (zO && !z) {
                    if (m63Var.e && ((kr) this.d).g(i63Var2)) {
                        u(i63Var2, true);
                    } else {
                        i(i63Var2, true);
                    }
                }
                if (z ? m63Var.e : i63Var2.q()) {
                    u(i63Var2, z);
                }
                if (!(z ? m63Var.e : i63Var2.q())) {
                    j(i63Var2, z);
                }
            }
        }
        if (z ? i63Var.Q.e : i63Var.q()) {
            u(i63Var, z);
        }
    }

    public boolean n(z72 z72Var) {
        boolean z;
        boolean z2;
        i63 i63Var;
        boolean z3;
        boolean zU;
        kr krVar = (kr) this.d;
        d45 d45Var = (d45) krVar.l;
        i63 i63Var2 = (i63) this.c;
        if (!i63Var2.I()) {
            rl2.a("performMeasureAndLayout called with unattached root");
        }
        if (!i63Var2.J()) {
            rl2.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.a) {
            rl2.a("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (((tz0) this.h) != null) {
            this.a = true;
            this.b = true;
            try {
                if (krVar.D()) {
                    z = false;
                    while (true) {
                        d45 d45Var2 = (d45) krVar.n;
                        mw5 mw5Var = (mw5) d45Var2.l;
                        d45 d45Var3 = (d45) krVar.m;
                        mw5 mw5Var2 = (mw5) d45Var3.l;
                        if (!((mw5) d45Var.l).isEmpty()) {
                            i63Var = (i63) ((mw5) d45Var.l).first();
                            d45Var.p(i63Var);
                            z3 = i63Var.r != null;
                            z2 = false;
                        } else if (!mw5Var2.isEmpty()) {
                            i63Var = (i63) mw5Var2.first();
                            d45Var3.p(i63Var);
                            z3 = i63Var.r != null;
                            z2 = true;
                        } else {
                            if (mw5Var.isEmpty()) {
                                break;
                            }
                            i63 i63Var3 = (i63) mw5Var.first();
                            d45Var2.p(i63Var3);
                            z2 = true;
                            i63Var = i63Var3;
                            z3 = false;
                        }
                        if (z2) {
                            zU = t(i63Var, z3);
                        } else {
                            zU = u(i63Var, z3);
                            if (i63Var.Q.f) {
                                krVar.a(i63Var, cq2.l);
                            }
                            if (i63Var.p()) {
                                krVar.a(i63Var, cq2.n);
                            }
                        }
                        if (i63Var == i63Var2 && zU) {
                            z = true;
                        }
                    }
                    if (z72Var != null) {
                        z72Var.a();
                    }
                } else {
                    z = false;
                }
                this.a = false;
                this.b = false;
                z4 = z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.a = false;
                    this.b = false;
                    throw th2;
                }
            }
        }
        a();
        return z4;
    }

    public void o(i63 i63Var, long j) {
        i63 i63Var2 = (i63) this.c;
        boolean z = i63Var.a0;
        m63 m63Var = i63Var.Q;
        if (z) {
            return;
        }
        if (i63Var == i63Var2) {
            rl2.a("measureAndLayout called on root");
        }
        if (!i63Var2.I()) {
            rl2.a("performMeasureAndLayout called with unattached root");
        }
        if (!i63Var2.J()) {
            rl2.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.a) {
            rl2.a("performMeasureAndLayout called during measure layout");
        }
        if (((tz0) this.h) != null) {
            this.a = true;
            this.b = false;
            try {
                kr krVar = (kr) this.d;
                ((d45) krVar.l).p(i63Var);
                ((d45) krVar.m).p(i63Var);
                ((d45) krVar.n).p(i63Var);
                if (e(i63Var, new tz0(j)) || m63Var.f) {
                    if (qp2.o(i63Var.K(), Boolean.TRUE)) {
                        i63Var.L();
                    }
                }
                h(i63Var);
                if (i63Var.M == g63.m) {
                    i63Var.e();
                }
                boolean zY0 = m63Var.p.y0(j);
                i63 i63VarU = i63Var.u();
                if (zY0 && i63VarU != null) {
                    if (i63Var.r() == g63.k) {
                        i63.W(i63VarU, false, 3);
                    } else if (i63Var.r() == g63.l) {
                        i63VarU.V(false);
                    }
                }
                if (i63Var.p() && i63Var.J()) {
                    i63Var.S();
                    gm2 gm2Var = (gm2) this.e;
                    if (i63Var.Z > 0) {
                        ((nu3) gm2Var.k).b(i63Var);
                        i63Var.Y = true;
                    }
                }
                g();
                this.a = false;
                this.b = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.a = false;
                    this.b = false;
                    throw th2;
                }
            }
        }
        a();
    }

    public void p() {
        i63 i63Var = (i63) this.c;
        kr krVar = (kr) this.d;
        if (krVar.D()) {
            if (!i63Var.I()) {
                rl2.a("performMeasureAndLayout called with unattached root");
            }
            if (!i63Var.J()) {
                rl2.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.a) {
                rl2.a("performMeasureAndLayout called during measure layout");
            }
            if (((tz0) this.h) != null) {
                this.a = true;
                this.b = false;
                try {
                    if ((((mw5) ((d45) krVar.n).l).isEmpty() || ((mw5) ((d45) krVar.l).l).isEmpty()) ? false : true) {
                        if (i63Var.r != null) {
                            w(i63Var, true);
                        } else {
                            v(i63Var);
                        }
                    }
                    w(i63Var, false);
                    this.a = false;
                    this.b = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.a = false;
                        this.b = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public void q(va5 va5Var) {
        m85 m85Var = (m85) this.d;
        va5Var.getClass();
        ab5 ab5VarD0 = va5Var.d0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (ab5VarD0.Y() && ab5VarD0.getLong(0) == 0) {
                z = true;
            }
            a98.a(ab5VarD0, null);
            m85Var.a(va5Var);
            if (!z) {
                l85 l85VarG = m85Var.g(va5Var);
                if (!l85VarG.b) {
                    zu3.s("Pre-packaged database has an invalid schema: ", l85VarG.a);
                    return;
                }
            }
            ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            ir7.h(va5Var, pn7.a(m85Var.b));
            m85Var.c(va5Var);
            Iterator it = ((List) this.e).iterator();
            while (it.hasNext()) {
                ((v75) it.next()).getClass();
                v75.a(va5Var);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[LOOP:4: B:9:0x0028->B:125:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    public void r(va5 va5Var, int i, int i2) {
        Iterable iterable;
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        gh4 gh4Var;
        Iterator it;
        boolean z;
        int iIntValue;
        TreeMap treeMap2;
        boolean z2;
        m85 m85Var = (m85) this.d;
        va5Var.getClass();
        m71 m71Var = (m71) this.c;
        ml2 ml2Var = m71Var.d;
        if (i == i2) {
            iterable = lq1.k;
        } else {
            boolean z3 = i2 > i;
            ArrayList arrayList = new ArrayList();
            int i3 = i;
            while (true) {
                if (z3) {
                    if (i3 < i2) {
                        linkedHashMap = ml2Var.a;
                        if (z3) {
                            treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                            if (treeMap2 == null) {
                                gh4Var = null;
                            } else {
                                gh4Var = new gh4(treeMap2, treeMap2.descendingKeySet());
                            }
                        } else {
                            treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                            if (treeMap == null) {
                                gh4Var = null;
                            } else {
                                gh4Var = new gh4(treeMap, treeMap.keySet());
                            }
                        }
                        if (gh4Var == null) {
                            Map map = (Map) gh4Var.k;
                            it = ((Iterable) gh4Var.l).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                iIntValue = ((Number) it.next()).intValue();
                                if (!z3) {
                                    if (i2 <= iIntValue && iIntValue < i3) {
                                        Object obj = map.get(Integer.valueOf(iIntValue));
                                        obj.getClass();
                                        arrayList.add(obj);
                                        z = true;
                                        i3 = iIntValue;
                                        break;
                                        break;
                                    }
                                } else if (i3 + 1 <= iIntValue && iIntValue <= i2) {
                                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                                    obj2.getClass();
                                    arrayList.add(obj2);
                                    z = true;
                                    i3 = iIntValue;
                                    break;
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                } else if (i3 > i2) {
                    linkedHashMap = ml2Var.a;
                    if (z3) {
                        treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        if (treeMap2 == null) {
                            gh4Var = null;
                        } else {
                            gh4Var = new gh4(treeMap2, treeMap2.descendingKeySet());
                        }
                    } else {
                        treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        if (treeMap == null) {
                            gh4Var = null;
                        } else {
                            gh4Var = new gh4(treeMap, treeMap.keySet());
                        }
                    }
                    if (gh4Var == null) {
                        Map map2 = (Map) gh4Var.k;
                        it = ((Iterable) gh4Var.l).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z = false;
                                break;
                                break;
                            }
                            iIntValue = ((Number) it.next()).intValue();
                            if (!z3) {
                                if (i3 + 1 <= iIntValue) {
                                    continue;
                                }
                            } else if (i2 <= iIntValue) {
                                continue;
                            }
                        }
                        if (!z) {
                        }
                    }
                    iterable = null;
                } else {
                    iterable = arrayList;
                }
            }
        }
        if (iterable != null) {
            m85Var.f(va5Var);
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                ((wo3) it2.next()).a(va5Var);
            }
            l85 l85VarG = m85Var.g(va5Var);
            if (!l85VarG.b) {
                zu3.s("Migration didn't properly handle: ", l85VarG.a);
                return;
            }
            m85Var.e(va5Var);
            ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            ir7.h(va5Var, pn7.a(m85Var.b));
            return;
        }
        m71Var.getClass();
        if (i <= i2 || !m71Var.k) {
            Set set = m71Var.l;
            if (!m71Var.j || (set != null && set.contains(Integer.valueOf(i)))) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (m71Var.o) {
            ab5 ab5VarD0 = va5Var.d0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                df3 df3VarF = qp2.F();
                while (ab5VarD0.Y()) {
                    String strF = ab5VarD0.F(0);
                    if (!q06.c0(strF, "sqlite_", false) && !strF.equals("android_metadata")) {
                        df3VarF.add(new gh4(strF, Boolean.valueOf(qp2.o(ab5VarD0.F(1), "view"))));
                    }
                }
                df3 df3VarT = qp2.t(df3VarF);
                a98.a(ab5VarD0, null);
                ListIterator listIterator = df3VarT.listIterator(0);
                while (true) {
                    ef2 ef2Var = (ef2) listIterator;
                    if (!ef2Var.hasNext()) {
                        break;
                    }
                    gh4 gh4Var2 = (gh4) ef2Var.next();
                    String str = (String) gh4Var2.k;
                    if (((Boolean) gh4Var2.l).booleanValue()) {
                        ir7.h(va5Var, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        ir7.h(va5Var, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a98.a(ab5VarD0, th);
                    throw th2;
                }
            }
        } else {
            m85Var.b(va5Var);
        }
        Iterator it3 = ((List) this.e).iterator();
        while (it3.hasNext()) {
            ((v75) it3.next()).getClass();
            v75.b(va5Var);
        }
        m85Var.a(va5Var);
    }

    public void s(va5 va5Var) throws Throwable {
        Object a65Var;
        va5Var.getClass();
        m85 m85Var = (m85) this.d;
        ab5 ab5VarD0 = va5Var.d0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = ab5VarD0.Y() && ab5VarD0.getLong(0) != 0;
            a98.a(ab5VarD0, null);
            if (z) {
                ab5 ab5VarD1 = va5Var.d0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strF = ab5VarD1.Y() ? ab5VarD1.F(0) : null;
                    a98.a(ab5VarD1, null);
                    if (!m85Var.b.equals(strF) && !m85Var.c.equals(strF)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + m85Var.b + ", found: " + strF).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        a98.a(ab5VarD1, th);
                        throw th2;
                    }
                }
            } else {
                ir7.h(va5Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    l85 l85VarG = m85Var.g(va5Var);
                    if (!l85VarG.b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + l85VarG.a).toString());
                    }
                    m85Var.e(va5Var);
                    ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    ir7.h(va5Var, pn7.a(m85Var.b));
                    a65Var = nm6.a;
                    if (!(a65Var instanceof a65)) {
                        ir7.h(va5Var, "END TRANSACTION");
                    }
                    Throwable thA = b65.a(a65Var);
                    if (thA != null) {
                        ir7.h(va5Var, "ROLLBACK TRANSACTION");
                        throw thA;
                    }
                } catch (Throwable th3) {
                    a65Var = new a65(th3);
                }
            }
            m85Var.d(va5Var);
            Iterator it = ((List) this.e).iterator();
            while (it.hasNext()) {
                ((v75) it.next()).c(va5Var);
            }
            this.a = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                a98.a(ab5VarD0, th4);
                throw th5;
            }
        }
    }

    public boolean t(i63 i63Var, boolean z) {
        tz0 tz0Var;
        i63 i63VarU;
        i63 i63Var2 = (i63) this.c;
        boolean z2 = i63Var.a0;
        m63 m63Var = i63Var.Q;
        boolean zE = false;
        if (!z2 && m(i63Var)) {
            if (i63Var == i63Var2) {
                tz0Var = (tz0) this.h;
                tz0Var.getClass();
            } else {
                tz0Var = null;
            }
            if (z) {
                zE = m63Var.e ? e(i63Var, tz0Var) : false;
                if ((zE || m63Var.f) && qp2.o(i63Var.K(), Boolean.TRUE)) {
                    i63Var.L();
                }
            } else {
                boolean zF = i63Var.q() ? f(i63Var, tz0Var) : false;
                if (i63Var.p() && (i63Var == i63Var2 || ((i63VarU = i63Var.u()) != null && i63VarU.J() && m63Var.p.D))) {
                    if (i63Var == i63Var2) {
                        if (i63Var.M == g63.m) {
                            i63Var.f();
                        }
                        i63 i63VarU2 = i63Var.u();
                        tm4.i(i63VarU2 != null ? i63VarU2.P.c.z : ((sd) l63.a(i63Var)).getPlacementScope(), m63Var.p, 0, 0);
                    } else {
                        i63Var.S();
                    }
                    gm2 gm2Var = (gm2) this.e;
                    if (i63Var.Z > 0) {
                        ((nu3) gm2Var.k).b(i63Var);
                        i63Var.Y = true;
                    }
                }
                zE = zF;
            }
            g();
        }
        return zE;
    }

    public boolean u(i63 i63Var, boolean z) {
        tz0 tz0Var;
        boolean zF = false;
        if (!i63Var.a0 && m(i63Var)) {
            if (i63Var == ((i63) this.c)) {
                tz0Var = (tz0) this.h;
                tz0Var.getClass();
            } else {
                tz0Var = null;
            }
            if (z) {
                if (i63Var.Q.e) {
                    zF = e(i63Var, tz0Var);
                }
            } else if (i63Var.q()) {
                zF = f(i63Var, tz0Var);
            }
            g();
        }
        return zF;
    }

    public void v(i63 i63Var) {
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            if (i63Var2.r() == g63.k || i63Var2.Q.p.H.f()) {
                if (vp2.o(i63Var2)) {
                    w(i63Var2, true);
                } else {
                    v(i63Var2);
                }
            }
        }
    }

    public void w(i63 i63Var, boolean z) {
        tz0 tz0Var;
        if (i63Var.a0) {
            return;
        }
        if (i63Var == ((i63) this.c)) {
            tz0Var = (tz0) this.h;
            tz0Var.getClass();
        } else {
            tz0Var = null;
        }
        if (z) {
            e(i63Var, tz0Var);
        } else {
            f(i63Var, tz0Var);
        }
    }

    public boolean x(i63 i63Var, boolean z) {
        int iOrdinal = i63Var.Q.d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                ((nu3) this.g).b(new wl3(i63Var, false, z));
            } else {
                if (iOrdinal != 4) {
                    lw.q();
                    return false;
                }
                if (!i63Var.q() || z) {
                    i63Var.Q.p.E = true;
                    if (!i63Var.a0 && (i63Var.J() || l(i63Var))) {
                        i63 i63VarU = i63Var.u();
                        if (i63VarU == null || !i63VarU.q()) {
                            ((kr) this.d).a(i63Var, cq2.m);
                        }
                        if (!this.b) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void y(long j) {
        i63 i63Var = (i63) this.c;
        tz0 tz0Var = (tz0) this.h;
        if (tz0Var == null ? false : tz0.b(tz0Var.a, j)) {
            return;
        }
        if (this.a) {
            rl2.a("updateRootConstraints called while measuring");
        }
        this.h = new tz0(j);
        boolean zI = i63Var.I();
        m63 m63Var = i63Var.Q;
        if (zI) {
            i63 i63Var2 = i63Var.r;
            if (i63Var2 != null) {
                m63Var.e = true;
            }
            m63Var.p.E = true;
            ((kr) this.d).a(i63Var, i63Var2 != null ? cq2.k : cq2.m);
        }
    }

    public xl3(m71 m71Var, tc3 tc3Var, uw1 uw1Var) {
        this.c = m71Var;
        this.d = new u75();
        List list = m71Var.e;
        lq1 lq1Var = lq1.k;
        this.e = list == null ? lq1Var : list;
        is0.U0(list == null ? lq1Var : list, new v75(new rm1(this, (byte) 26)));
        throw new n04(0);
    }

    public xl3(i63 i63Var) {
        this.c = i63Var;
        this.d = new kr((byte) 5);
        this.e = new gm2((byte) 13);
        this.f = new nu3(0, new i63[16]);
        this.g = new nu3(0, new wl3[16]);
    }
}
