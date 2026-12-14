package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lg1 {
    public static final Set b = hw2.w(z23.CLASS);
    public static final Set c = ix.f1(new z23[]{z23.FILE_FACADE, z23.MULTIFILE_CLASS_PART});
    public static final uo3 d;
    public static final uo3 e;
    public wf1 a;

    static {
        new uo3(new int[]{1, 1, 2}, false);
        d = new uo3(new int[]{1, 1, 11}, false);
        e = new uo3(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final sg1 a(ie4 ie4Var, x25 x25Var) {
        String[] strArr;
        gh4 gh4VarI;
        x25Var.getClass();
        a33 a33Var = x25Var.b;
        uo3 uo3Var = a33Var.b;
        String[] strArr2 = a33Var.c;
        if (strArr2 == null) {
            strArr2 = a33Var.d;
        }
        if (strArr2 == null) {
            strArr2 = null;
        } else if (!c.contains(a33Var.a)) {
            strArr2 = null;
        }
        if (strArr2 != null && (strArr = a33Var.e) != null) {
            try {
                try {
                    gh4VarI = ux2.i(strArr2, strArr);
                } catch (zp2 e2) {
                    throw new IllegalStateException("Could not read data from ".concat(x25Var.a()), e2);
                }
            } catch (Throwable th) {
                c().c.getClass();
                uo3 uo3VarE = e();
                uo3VarE.getClass();
                uo3 uo3Var2 = uo3Var.f ? uo3.g : uo3.h;
                int i = uo3Var2.b;
                int i2 = uo3VarE.b;
                if (i > i2 || (i >= i2 && uo3Var2.c > uo3VarE.c)) {
                    uo3VarE = uo3Var2;
                }
                int i3 = uo3Var.c;
                int i4 = uo3Var.b;
                boolean z = false;
                if ((i4 != 1 || i3 != 0) && i4 != 0) {
                    int i5 = uo3VarE.b;
                    if (i4 > i5 || (i4 >= i5 && i3 > uo3VarE.c)) {
                        z = true;
                    }
                    z = !z;
                }
                if (z) {
                    throw th;
                }
                gh4VarI = null;
            }
            if (gh4VarI != null) {
                yw2 yw2Var = (yw2) gh4VarI.k;
                dw4 dw4Var = (dw4) gh4VarI.l;
                d(x25Var);
                ax2 ax2Var = new ax2(x25Var, dw4Var, yw2Var, f(x25Var), b(x25Var));
                return new sg1(ie4Var, dw4Var, yw2Var, uo3Var, ax2Var, c(), "scope for " + ax2Var + " in " + ie4Var, ke0.q);
            }
        }
        return null;
    }

    public final ig1 b(x25 x25Var) {
        c().c.getClass();
        int i = x25Var.b.g;
        return ((i & 16) == 0 || (i & 32) != 0) ? ig1.k : ig1.l;
    }

    public final wf1 c() {
        wf1 wf1Var = this.a;
        if (wf1Var != null) {
            return wf1Var;
        }
        qp2.m0("components");
        throw null;
    }

    public final xj2 d(x25 x25Var) {
        c().c.getClass();
        a33 a33Var = x25Var.b;
        uo3 uo3Var = a33Var.b;
        uo3 uo3Var2 = a33Var.b;
        uo3 uo3VarE = e();
        uo3VarE.getClass();
        uo3 uo3Var3 = uo3Var2.f ? uo3.g : uo3.h;
        int i = uo3Var3.b;
        int i2 = uo3VarE.b;
        if (i > i2 || (i >= i2 && uo3Var3.c > uo3VarE.c)) {
            uo3VarE = uo3Var3;
        }
        int i3 = uo3Var2.c;
        int i4 = uo3Var2.b;
        boolean z = false;
        if ((i4 != 1 || i3 != 0) && i4 != 0) {
            int i5 = uo3VarE.b;
            if (i4 > i5 || (i4 >= i5 && i3 > uo3VarE.c)) {
                z = true;
            }
            z = !z;
        }
        if (z) {
            return null;
        }
        uo3 uo3Var4 = uo3.g;
        uo3 uo3VarE2 = e();
        uo3 uo3VarE3 = e();
        boolean z2 = uo3Var.f;
        uo3VarE3.getClass();
        uo3 uo3Var5 = z2 ? uo3Var4 : uo3.h;
        int i6 = uo3Var5.b;
        int i7 = uo3VarE3.b;
        return new xj2(uo3Var, uo3Var4, uo3VarE2, (i6 <= i7 && (i6 < i7 || uo3Var5.c <= uo3VarE3.c)) ? uo3VarE3 : uo3Var5, x25Var.a());
    }

    public final uo3 e() {
        c().c.getClass();
        return uo3.g;
    }

    public final boolean f(x25 x25Var) {
        c().c.getClass();
        c().c.getClass();
        a33 a33Var = x25Var.b;
        return (a33Var.g & 2) != 0 && a33Var.b.equals(d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public final rp0 g(x25 x25Var) {
        gh4 gh4VarF;
        a33 a33Var = x25Var.b;
        uo3 uo3Var = a33Var.b;
        String[] strArr = a33Var.c;
        if (strArr == null) {
            strArr = a33Var.d;
        }
        if (strArr != null) {
            if (!b.contains(a33Var.a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            String[] strArr2 = a33Var.e;
            try {
                if (strArr2 != null) {
                    try {
                        gh4VarF = ux2.f(strArr, strArr2);
                        if (gh4VarF != null) {
                            yw2 yw2Var = (yw2) gh4VarF.k;
                            jv4 jv4Var = (jv4) gh4VarF.l;
                            d(x25Var);
                            return new rp0(yw2Var, jv4Var, uo3Var, new n33(x25Var, new qr4(f(x25Var)), b(x25Var)));
                        }
                    } catch (zp2 e2) {
                        throw new IllegalStateException("Could not read data from ".concat(x25Var.a()), e2);
                    }
                }
            } catch (Throwable th) {
                c().c.getClass();
                uo3 uo3VarE = e();
                uo3VarE.getClass();
                uo3 uo3Var2 = uo3Var.f ? uo3.g : uo3.h;
                int i = uo3Var2.b;
                int i2 = uo3VarE.b;
                if (i > i2 || (i >= i2 && uo3Var2.c > uo3VarE.c)) {
                    uo3VarE = uo3Var2;
                }
                int i3 = uo3Var.c;
                int i4 = uo3Var.b;
                boolean z = false;
                if ((i4 != 1 || i3 != 0) && i4 != 0) {
                    int i5 = uo3VarE.b;
                    if (i4 > i5 || (i4 >= i5 && i3 > uo3VarE.c)) {
                        z = true;
                    }
                    z = !z;
                }
                if (z) {
                    throw th;
                }
                gh4VarF = null;
            }
        }
        return null;
    }
}
