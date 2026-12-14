package com.aibrowser.runtime;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ez6 extends ty1 {
    public static final pj4 p;
    public final pj4 m;
    public final ty1 n;
    public final LinkedHashMap o;

    static {
        String str = pj4.l;
        p = zs8.F0("/");
    }

    public ez6(pj4 pj4Var, ty1 ty1Var, LinkedHashMap linkedHashMap) {
        ty1Var.getClass();
        this.m = pj4Var;
        this.n = ty1Var;
        this.o = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    @Override // com.aibrowser.runtime.ty1
    public final ky1 G(pj4 pj4Var) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        pj4Var.getClass();
        pj4 pj4Var2 = p;
        pj4Var2.getClass();
        dz6 dz6VarG = (dz6) this.o.get(c.a(pj4Var2, pj4Var, true));
        if (dz6VarG == null) {
            return null;
        }
        long j = dz6VarG.h;
        if (j != -1) {
            lw2 lw2VarH = this.n.H(this.m);
            try {
                oz4 oz4Var = new oz4(lw2VarH.a(j));
                try {
                    dz6VarG = gc8.g(oz4Var, dz6VarG);
                    dz6VarG.getClass();
                    try {
                        oz4Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        oz4Var.close();
                    } catch (Throwable th5) {
                        oh8.a(th4, th5);
                    }
                    th2 = th4;
                    dz6VarG = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    lw2VarH.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (lw2VarH != null) {
                    try {
                        lw2VarH.close();
                    } catch (Throwable th8) {
                        oh8.a(th7, th8);
                    }
                }
                th = th7;
                dz6VarG = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = dz6VarG.b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(dz6VarG.f);
        Long l2 = dz6VarG.m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = dz6VarG.p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = dz6VarG.k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = dz6VarG.n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = dz6VarG.j;
                if (i != -1) {
                    int i2 = dz6VarG.i;
                    if (i == -1) {
                        lValueOf2 = null;
                    } else {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = dz6VarG.l;
        if (l4 == null) {
            Integer num3 = dz6VarG.o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new ky1(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        l = lValueOf3;
        return new ky1(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // com.aibrowser.runtime.ty1
    public final lw2 H(pj4 pj4Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // com.aibrowser.runtime.ty1
    public final xs5 J(pj4 pj4Var, boolean z) throws IOException {
        pj4Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final ow5 L(pj4 pj4Var) throws Throwable {
        Throwable th;
        oz4 oz4Var;
        pj4Var.getClass();
        pj4 pj4Var2 = p;
        pj4Var2.getClass();
        dz6 dz6Var = (dz6) this.o.get(c.a(pj4Var2, pj4Var, true));
        if (dz6Var == null) {
            bv1.r("no such file: ", pj4Var);
            return null;
        }
        long j = dz6Var.f;
        lw2 lw2VarH = this.n.H(this.m);
        try {
            oz4Var = new oz4(lw2VarH.a(dz6Var.h));
            try {
                lw2VarH.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (lw2VarH != null) {
                try {
                    lw2VarH.close();
                } catch (Throwable th4) {
                    oh8.a(th3, th4);
                }
            }
            th = th3;
            oz4Var = null;
        }
        if (th != null) {
            throw th;
        }
        oz4Var.getClass();
        gc8.g(oz4Var, null);
        if (dz6Var.g == 0) {
            return new de3(oz4Var, j, false);
        }
        return new de3(new jl2(new oz4(new de3(oz4Var, dz6Var.e, false)), new Inflater(true)), j, true);
    }

    @Override // com.aibrowser.runtime.ty1
    public final xs5 a(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final void b(pj4 pj4Var, pj4 pj4Var2) throws IOException {
        pj4Var.getClass();
        pj4Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final void j(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final void m(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final List x(pj4 pj4Var) throws IOException {
        pj4 pj4Var2 = p;
        pj4Var2.getClass();
        dz6 dz6Var = (dz6) this.o.get(c.a(pj4Var2, pj4Var, true));
        if (dz6Var != null) {
            return is0.j1(dz6Var.q);
        }
        zu3.w("not a directory: ", pj4Var);
        return null;
    }
}
