package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.ai.edge.litertlm.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fo2 {
    public static final /* synthetic */ int a = 0;

    public static void A(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            f3.c(window, z);
        } else if (i >= 30) {
            vi1.c(window, z);
        } else {
            tb8.c(window, z);
        }
    }

    public static final d45 B(z72 z72Var) {
        return new d45(new h51(z72Var, null), (byte) 26);
    }

    public static final String C(long j, CharSequence charSequence) {
        return charSequence.subSequence(zb6.g(j), zb6.f(j)).toString();
    }

    public static final long D(long j) {
        return (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final void E(hc1 hc1Var, Object obj, k82 k82Var) {
        jz3 jz3Var;
        if (!((kq3) hc1Var).k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var = ((kq3) hc1Var).k.o;
        i63 i63VarQ = t60.Q(hc1Var);
        while (i63VarQ != null) {
            if ((i63VarQ.P.f.n & 262144) != 0) {
                while (kq3Var != null) {
                    if ((kq3Var.m & 262144) != 0) {
                        ?? M = kq3Var;
                        ?? nu3Var = 0;
                        while (M != 0) {
                            if (M instanceof dh6) {
                                dh6 dh6Var = (dh6) M;
                                if (!(obj.equals(dh6Var.q()) ? ((Boolean) k82Var.A(dh6Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((M.m & 262144) != 0 && (M instanceof ic1)) {
                                kq3 kq3Var2 = ((ic1) M).z;
                                int i = 0;
                                while (kq3Var2 != null) {
                                    if ((kq3Var2.m & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            M = M;
                                            nu3Var = nu3Var;
                                            nu3Var = nu3Var;
                                            M = kq3Var2;
                                        } else {
                                            if (nu3Var == 0) {
                                                nu3Var = new nu3(0, new kq3[16]);
                                            }
                                            if (M != 0) {
                                                nu3Var.b(M);
                                                M = 0;
                                            }
                                            nu3Var.b(kq3Var2);
                                        }
                                    } else {
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    kq3Var2 = kq3Var2.p;
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                                if (i == 1) {
                                    M = M;
                                    nu3Var = nu3Var;
                                } else {
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                            }
                            M = t60.M(nu3Var);
                        }
                    }
                    kq3Var = kq3Var.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aibrowser.runtime.dh6, com.aibrowser.runtime.hc1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final void F(dh6 dh6Var, k82 k82Var) {
        jz3 jz3Var;
        kq3 kq3Var = (kq3) dh6Var;
        if (!kq3Var.k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var2 = kq3Var.k.o;
        i63 i63VarQ = t60.Q(dh6Var);
        while (i63VarQ != null) {
            if ((i63VarQ.P.f.n & 262144) != 0) {
                while (kq3Var2 != null) {
                    if ((kq3Var2.m & 262144) != 0) {
                        ?? M = kq3Var2;
                        ?? nu3Var = 0;
                        while (M != 0) {
                            boolean zBooleanValue = true;
                            if (M instanceof dh6) {
                                dh6 dh6Var2 = (dh6) M;
                                if (qp2.o(dh6Var.q(), dh6Var2.q()) && dh6Var.getClass() == dh6Var2.getClass()) {
                                    zBooleanValue = ((Boolean) k82Var.A(dh6Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((M.m & 262144) != 0 && (M instanceof ic1)) {
                                kq3 kq3Var3 = ((ic1) M).z;
                                int i = 0;
                                while (kq3Var3 != null) {
                                    if ((kq3Var3.m & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            M = M;
                                            nu3Var = nu3Var;
                                            nu3Var = nu3Var;
                                            M = kq3Var3;
                                        } else {
                                            if (nu3Var == 0) {
                                                nu3Var = new nu3(0, new kq3[16]);
                                            }
                                            if (M != 0) {
                                                nu3Var.b(M);
                                                M = 0;
                                            }
                                            nu3Var.b(kq3Var3);
                                        }
                                    } else {
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    kq3Var3 = kq3Var3.p;
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                                if (i == 1) {
                                    M = M;
                                    nu3Var = nu3Var;
                                } else {
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                            }
                            M = t60.M(nu3Var);
                        }
                    }
                    kq3Var2 = kq3Var2.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var2 = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final void G(kq3 kq3Var, String str, k82 k82Var) {
        if (!kq3Var.k.x) {
            rl2.b("visitSubtreeIf called on an unattached node");
        }
        nu3 nu3Var = new nu3(0, new kq3[16]);
        kq3 kq3Var2 = kq3Var.k;
        kq3 kq3Var3 = kq3Var2.p;
        if (kq3Var3 == null) {
            t60.i(nu3Var, kq3Var2);
        } else {
            nu3Var.b(kq3Var3);
        }
        while (true) {
            int i = nu3Var.m;
            if (i == 0) {
                return;
            }
            kq3 kq3Var4 = (kq3) nu3Var.k(i - 1);
            if ((kq3Var4.n & 262144) != 0) {
                kq3 kq3Var5 = kq3Var4;
                while (true) {
                    if (kq3Var5 != null && kq3Var5.x) {
                        if ((kq3Var5.m & 262144) != 0) {
                            ?? M = kq3Var5;
                            ?? nu3Var2 = 0;
                            while (M != 0) {
                                if (M instanceof dh6) {
                                    dh6 dh6Var = (dh6) M;
                                    ch6 ch6Var = str.equals(dh6Var.q()) ? (ch6) k82Var.A(dh6Var) : ch6.k;
                                    if (ch6Var != ch6.m) {
                                        if (ch6Var == ch6.l) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M.m & 262144) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var6 = ((ic1) M).z;
                                    int i2 = 0;
                                    M = M;
                                    nu3Var2 = nu3Var2;
                                    while (kq3Var6 != null) {
                                        if ((kq3Var6.m & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nu3Var2 = nu3Var2;
                                                M = kq3Var6;
                                            } else {
                                                if (nu3Var2 == 0) {
                                                    nu3Var2 = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var2.b(M);
                                                    M = 0;
                                                }
                                                nu3Var2.b(kq3Var6);
                                            }
                                        }
                                        kq3Var6 = kq3Var6.p;
                                        M = M;
                                        nu3Var2 = nu3Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = t60.M(nu3Var2);
                            }
                        }
                        kq3Var5 = kq3Var5.p;
                    }
                }
            }
            t60.i(nu3Var, kq3Var4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.aibrowser.runtime.dh6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void H(dh6 dh6Var, k82 k82Var) {
        kq3 kq3Var = (kq3) dh6Var;
        if (!kq3Var.k.x) {
            rl2.b("visitSubtreeIf called on an unattached node");
        }
        nu3 nu3Var = new nu3(0, new kq3[16]);
        kq3 kq3Var2 = kq3Var.k;
        kq3 kq3Var3 = kq3Var2.p;
        if (kq3Var3 == null) {
            t60.i(nu3Var, kq3Var2);
        } else {
            nu3Var.b(kq3Var3);
        }
        while (true) {
            int i = nu3Var.m;
            if (i == 0) {
                return;
            }
            kq3 kq3Var4 = (kq3) nu3Var.k(i - 1);
            if ((kq3Var4.n & 262144) != 0) {
                kq3 kq3Var5 = kq3Var4;
                while (true) {
                    if (kq3Var5 != null && kq3Var5.x) {
                        if ((kq3Var5.m & 262144) != 0) {
                            ?? M = kq3Var5;
                            ?? nu3Var2 = 0;
                            while (M != 0) {
                                if (M instanceof dh6) {
                                    dh6 dh6Var2 = (dh6) M;
                                    ch6 ch6Var = (qp2.o(dh6Var.q(), dh6Var2.q()) && dh6Var.getClass() == dh6Var2.getClass()) ? (ch6) k82Var.A(dh6Var2) : ch6.k;
                                    if (ch6Var != ch6.m) {
                                        if (ch6Var == ch6.l) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M.m & 262144) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var6 = ((ic1) M).z;
                                    int i2 = 0;
                                    M = M;
                                    nu3Var2 = nu3Var2;
                                    while (kq3Var6 != null) {
                                        if ((kq3Var6.m & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nu3Var2 = nu3Var2;
                                                M = kq3Var6;
                                            } else {
                                                if (nu3Var2 == 0) {
                                                    nu3Var2 = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var2.b(M);
                                                    M = 0;
                                                }
                                                nu3Var2.b(kq3Var6);
                                            }
                                        }
                                        kq3Var6 = kq3Var6.p;
                                        M = M;
                                        nu3Var2 = nu3Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = t60.M(nu3Var2);
                            }
                        }
                        kq3Var5 = kq3Var5.p;
                    }
                }
            }
            t60.i(nu3Var, kq3Var4);
        }
    }

    public static final String I(String str, String str2, String str3, String str4) {
        StringBuilder sbR = ps4.r("Route ", str3, " could not find any NavType for argument ", str, " of type ");
        sbR.append(str2);
        sbR.append(" - typeMap received was ");
        sbR.append(str4);
        return sbR.toString();
    }

    public static void J(int i, int i2) {
        String strC;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strC = sd8.c("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    lw.n(ps4.h(i2, "negative size: "));
                    return;
                }
                strC = sd8.c("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void K(int i, int i2, int i3) {
        String strL;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strL = L(i, "start index", i3);
            } else {
                strL = (i2 < 0 || i2 > i3) ? L(i2, "end index", i3) : sd8.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strL);
        }
    }

    public static String L(int i, String str, int i2) {
        if (i < 0) {
            return sd8.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return sd8.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        lw.n(ps4.h(i2, "negative size: "));
        return null;
    }

    public static final void a(Boolean bool, Object obj, od3 od3Var, k82 k82Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(696924721);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(k82Var) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                od3Var = (od3) z92Var.j(ch3.a);
            } else {
                z92Var.Q();
            }
            int i3 = i2 & (-897);
            z92Var.q();
            boolean zF = z92Var.f(bool) | z92Var.f(obj) | z92Var.f(od3Var);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                objK = new wd3(od3Var.m());
                z92Var.g0(objK);
            }
            b(od3Var, (wd3) objK, k82Var, z92Var, (i3 >> 3) & 896);
        } else {
            z92Var.Q();
        }
        od3 od3Var2 = od3Var;
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new hd3(bool, obj, od3Var2, k82Var, i, (byte) 0);
        }
    }

    public static final void b(od3 od3Var, wd3 wd3Var, k82 k82Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(228371534);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(od3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(wd3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(k82Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            boolean zH = z92Var.h(wd3Var) | ((i2 & 896) == 256) | z92Var.h(od3Var);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new q20(od3Var, wd3Var, k82Var);
                z92Var.g0(objK);
            }
            rl3.g(od3Var, wd3Var, (k82) objK, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new l70(od3Var, wd3Var, k82Var, i, (byte) 4);
        }
    }

    public static final c15 c(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new c15(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    public static final long d(int i, int i2) {
        if (i < 0 || i2 < 0) {
            sl2.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + "]");
        }
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = zb6.c;
        return j;
    }

    public static void e(Appendable appendable, Object obj, k82 k82Var) {
        if (k82Var != null) {
            appendable.append((CharSequence) k82Var.A(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(du4 du4Var, z72 z72Var, h11 h11Var) {
        au4 au4Var;
        if (h11Var instanceof au4) {
            au4Var = (au4) h11Var;
            int i = au4Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                au4Var.m = i - Integer.MIN_VALUE;
            } else {
                au4Var = new au4(h11Var);
            }
        } else {
            au4Var = new au4(h11Var);
        }
        Object obj = au4Var.l;
        int i2 = au4Var.m;
        try {
            if (i2 == 0) {
                et2.M(obj);
                if (au4Var.getContext().b0(lr0.G) != du4Var) {
                    lw.r("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                au4Var.k = z72Var;
                au4Var.m = 1;
                jl0 jl0Var = new jl0(1, vp2.n(au4Var));
                jl0Var.t();
                ((cu4) du4Var).n0(new kp3(jl0Var, (byte) 1));
                Object objP = jl0Var.p();
                e31 e31Var = e31.k;
                if (objP == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z72Var = au4Var.k;
                et2.M(obj);
            }
            z72Var.a();
            return nm6.a;
        } catch (Throwable th) {
            z72Var.a();
            throw th;
        }
    }

    public static final c15 g(o53 o53Var) {
        o53 o53VarK = o53Var.K();
        return o53VarK != null ? o53VarK.g(o53Var, true) : new c15(0.0f, 0.0f, (int) (o53Var.p() >> 32), (int) (o53Var.p() & 4294967295L));
    }

    public static final c15 h(o53 o53Var, boolean z) {
        o53 o53VarN = n(o53Var);
        float fP = (int) (o53VarN.p() >> 32);
        float fP2 = (int) (o53VarN.p() & 4294967295L);
        c15 c15VarG = o53VarN.g(o53Var, z);
        float f = c15VarG.a;
        if (z) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f > fP) {
                f = fP;
            }
        }
        float f2 = c15VarG.b;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fP2) {
                f2 = fP2;
            }
        }
        float f3 = c15VarG.c;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 <= fP) {
                fP = f3;
            }
            f3 = fP;
        }
        float f4 = c15VarG.d;
        if (z) {
            float f5 = f4 >= 0.0f ? f4 : 0.0f;
            if (f5 <= fP2) {
                fP2 = f5;
            }
            f4 = fP2;
        }
        if (f == f3 || f2 == f4) {
            return c15.e;
        }
        long jE = o53VarN.e((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jE2 = o53VarN.e((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jE3 = o53VarN.e((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long jE4 = o53VarN.e((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jE4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jE3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jE & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jE2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jE4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jE3 & 4294967295L));
        return new c15(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final int i(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final long j(long j, int i) {
        int i2 = zb6.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : d(i4, i);
    }

    public static final ku3 k(vy5 vy5Var, z92 z92Var) {
        Object value = vy5Var.getValue();
        iq1 iq1Var = iq1.k;
        boolean zH = z92Var.h(iq1Var) | z92Var.h(vy5Var);
        Object objK = z92Var.K();
        g11 g11Var = null;
        Object obj = dx0.a;
        if (zH || objK == obj) {
            objK = new c0(iq1Var, vy5Var, null);
            z92Var.g0(objK);
        }
        o82 o82Var = (o82) objK;
        Object objK2 = z92Var.K();
        if (objK2 == obj) {
            objK2 = ip2.A(value);
            z92Var.g0(objK2);
        }
        ku3 ku3Var = (ku3) objK2;
        boolean zH2 = z92Var.h(o82Var);
        Object objK3 = z92Var.K();
        if (zH2 || objK3 == obj) {
            objK3 = new aw5(o82Var, ku3Var, g11Var, (byte) 1);
            z92Var.g0(objK3);
        }
        rl3.j(vy5Var, iq1Var, (o82) objK3, z92Var);
        return ku3Var;
    }

    public static final dx3 l(nn5 nn5Var, Map map) {
        Object next;
        dx3 dx3VarC;
        boolean zEquals;
        Iterator it = map.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            a03 a03Var = (a03) next;
            nn5Var.getClass();
            a03Var.getClass();
            if (nn5Var.c() != a03Var.z()) {
                zEquals = false;
            } else {
                zz2 zz2VarJ = qu2.J(rl3.M, a03Var);
                if (zz2VarJ == null) {
                    zu3.e(ps4.l("Cannot find KSerializer for [", nn5Var.a(), "]. If applicable, custom KSerializers for custom and third-party KType is currently not supported when declared directly on a class field via @Serializable(with = ...). Please use @Serializable or @Serializable(with = ...) on the class or object declaration."));
                    return null;
                }
                zEquals = nn5Var.equals(zz2VarJ.d());
            }
        } while (!zEquals);
        a03 a03Var2 = (a03) next;
        dx3 dx3Var = a03Var2 != null ? (dx3) map.get(a03Var2) : null;
        if (dx3Var == null) {
            dx3Var = null;
        }
        ul6 ul6Var = ul6.r;
        if (dx3Var == null) {
            nn5Var.getClass();
            switch (vp2.z(nn5Var).ordinal()) {
                case 0:
                    dx3VarC = dx3.b;
                    dx3Var = dx3VarC;
                    break;
                case 1:
                    dx3VarC = he.B;
                    dx3Var = dx3VarC;
                    break;
                case 2:
                    dx3VarC = dx3.k;
                    dx3Var = dx3VarC;
                    break;
                case 3:
                    dx3VarC = he.C;
                    dx3Var = dx3VarC;
                    break;
                case 4:
                    dx3VarC = he.D;
                    dx3Var = dx3VarC;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    dx3VarC = he.E;
                    dx3Var = dx3VarC;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    dx3VarC = dx3.h;
                    dx3Var = dx3VarC;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    dx3VarC = he.F;
                    dx3Var = dx3VarC;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    dx3VarC = dx3.e;
                    dx3Var = dx3VarC;
                    break;
                case lo8.a /* 9 */:
                    dx3VarC = he.G;
                    dx3Var = dx3VarC;
                    break;
                case lo8.b /* 10 */:
                    dx3VarC = he.H;
                    dx3Var = dx3VarC;
                    break;
                case 11:
                    dx3VarC = dx3.n;
                    dx3Var = dx3VarC;
                    break;
                case lo8.c /* 12 */:
                    dx3VarC = dx3.c;
                    dx3Var = dx3VarC;
                    break;
                case 13:
                    dx3VarC = dx3.l;
                    dx3Var = dx3VarC;
                    break;
                case 14:
                    dx3VarC = he.K;
                    dx3Var = dx3VarC;
                    break;
                case xb8.e /* 15 */:
                    dx3VarC = dx3.i;
                    dx3Var = dx3VarC;
                    break;
                case 16:
                    dx3VarC = dx3.f;
                    dx3Var = dx3VarC;
                    break;
                case 17:
                    int iOrdinal = vp2.z(nn5Var.i(0)).ordinal();
                    if (iOrdinal == 10) {
                        dx3VarC = dx3.o;
                    } else if (iOrdinal != 11) {
                        dx3Var = ul6Var;
                    } else {
                        dx3VarC = he.I;
                    }
                    dx3Var = dx3VarC;
                    break;
                case 18:
                    int iOrdinal2 = vp2.z(nn5Var.i(0)).ordinal();
                    if (iOrdinal2 == 0) {
                        dx3VarC = dx3.d;
                    } else if (iOrdinal2 == 2) {
                        dx3VarC = dx3.m;
                    } else if (iOrdinal2 == 4) {
                        dx3VarC = he.L;
                    } else if (iOrdinal2 == 6) {
                        dx3VarC = dx3.j;
                    } else if (iOrdinal2 == 8) {
                        dx3VarC = dx3.g;
                    } else if (iOrdinal2 == 19) {
                        dx3VarC = vr8.c(nn5Var);
                    } else if (iOrdinal2 == 10) {
                        dx3VarC = dx3.p;
                    } else if (iOrdinal2 != 11) {
                        dx3Var = ul6Var;
                    } else {
                        dx3VarC = he.J;
                    }
                    dx3Var = dx3VarC;
                    break;
                case 19:
                    dx3VarC = vr8.b(nn5Var);
                    dx3Var = dx3VarC;
                    break;
                case 20:
                    dx3VarC = vr8.d(nn5Var);
                    dx3Var = dx3VarC;
                    break;
                default:
                    dx3Var = ul6Var;
                    break;
            }
        }
        if (dx3Var.equals(ul6Var)) {
            return null;
        }
        return dx3Var;
    }

    public static final lw3 m(Context context) {
        context.getClass();
        lw3 lw3Var = new lw3(context);
        wv3 wv3Var = lw3Var.b;
        qx3 qx3Var = wv3Var.s;
        qx3Var.a(new iw0(qx3Var));
        qx3 qx3Var2 = wv3Var.s;
        qx3Var2.a(new kw0());
        qx3Var2.a(new mh1());
        return lw3Var;
    }

    public static final o53 n(o53 o53Var) {
        o53 o53Var2;
        o53 o53VarK = o53Var.K();
        while (true) {
            o53 o53Var3 = o53VarK;
            o53Var2 = o53Var;
            o53Var = o53Var3;
            if (o53Var == null) {
                break;
            }
            o53VarK = o53Var.K();
        }
        qz3 qz3Var = o53Var2 instanceof qz3 ? (qz3) o53Var2 : null;
        if (qz3Var == null) {
            return o53Var2;
        }
        qz3 qz3Var2 = qz3Var.G;
        while (true) {
            qz3 qz3Var3 = qz3Var2;
            qz3 qz3Var4 = qz3Var;
            qz3Var = qz3Var3;
            if (qz3Var == null) {
                return qz3Var4;
            }
            qz3Var2 = qz3Var.G;
        }
    }

    public static la1 o(z92 z92Var) {
        float f = nx5.a;
        wc1 wc1Var = (wc1) z92Var.j(ay0.h);
        boolean zC = z92Var.c(wc1Var.a());
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zC || objK == obj) {
            objK = new d91(new nv5(wc1Var));
            z92Var.g0(objK);
        }
        d91 d91Var = (d91) objK;
        boolean zF = z92Var.f(d91Var);
        Object objK2 = z92Var.K();
        if (zF || objK2 == obj) {
            objK2 = new la1(d91Var);
            z92Var.g0(objK2);
        }
        return (la1) objK2;
    }

    public static final int p(zz2 zz2Var) {
        int iHashCode = zz2Var.d().a().hashCode();
        int iE = zz2Var.d().e();
        for (int i = 0; i < iE; i++) {
            iHashCode = (iHashCode * 31) + zz2Var.d().f(i).hashCode();
        }
        return iHashCode;
    }

    public static final String q(Object obj, LinkedHashMap linkedHashMap) {
        obj.getClass();
        zz2 zz2VarH = qu2.H(f35.a.b(obj.getClass()));
        fa5 fa5Var = new fa5(zz2VarH, linkedHashMap);
        zz2VarH.a(fa5Var, obj);
        Map mapY = il3.Y(fa5Var.W);
        u51 u51Var = new u51(zz2VarH);
        ip5 ip5Var = new ip5(mapY, u51Var, (byte) 1);
        int iE = zz2VarH.d().e();
        for (int i = 0; i < iE; i++) {
            String strF = zz2VarH.d().f(i);
            dx3 dx3Var = (dx3) linkedHashMap.get(strF);
            if (dx3Var == null) {
                zu3.e(ps4.l("Cannot locate NavType for argument [", strF, "]"));
                return null;
            }
            ip5Var.f(Integer.valueOf(i), strF, dx3Var);
        }
        return ((String) u51Var.l) + ((String) u51Var.m) + ((String) u51Var.n);
    }

    public static final boolean s(jc6 jc6Var) {
        xn4 xn4Var;
        po4 po4Var = jc6Var.c;
        vp1 vp1Var = (po4Var == null || (xn4Var = po4Var.b) == null) ? null : new vp1(xn4Var.b);
        boolean z = false;
        if (vp1Var != null && vp1Var.a == 1) {
            z = true;
        }
        return !z;
    }

    public static final zp4 v(View view) {
        zp4 zp4Var = (zp4) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (zp4Var != null) {
            return zp4Var;
        }
        zp4 zp4Var2 = new zp4();
        view.setTag(R.id.pooling_container_listener_holder_tag, zp4Var2);
        return zp4Var2;
    }

    public static final int w(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final boolean x(nm5 nm5Var) {
        hm5 hm5VarK = nm5Var.k();
        return hm5VarK.k.c(rm5.B);
    }

    public static final boolean y(nn5 nn5Var) {
        nn5Var.getClass();
        return qp2.o(nn5Var.h(), s06.b) && nn5Var.j() && nn5Var.e() == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z(kq3 kq3Var, z72 z72Var) {
        e24 e24Var = kq3Var.q;
        if (e24Var == null) {
            e24Var = new e24((d24) kq3Var);
            kq3Var.q = e24Var;
        }
        s84 snapshotObserver = ((sd) t60.R(kq3Var)).getSnapshotObserver();
        snapshotObserver.a.d(e24Var, e24.l, z72Var);
    }

    public Object r(int i) {
        hp2 hp2VarB = t().b(i);
        return hp2VarB.c.getType().A(Integer.valueOf(i - hp2VarB.a));
    }

    public abstract ht3 t();

    public Object u(int i) {
        Object objA;
        hp2 hp2VarB = t().b(i);
        int i2 = i - hp2VarB.a;
        k82 key = hp2VarB.c.getKey();
        return (key == null || (objA = key.A(Integer.valueOf(i2))) == null) ? new ta1(i) : objA;
    }
}
