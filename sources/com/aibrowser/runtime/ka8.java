package com.aibrowser.runtime;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ka8 {
    public static final boolean a(char c) {
        return '0' <= c && c < ':';
    }

    public static final String b(int i, String str) {
        int iL0;
        CharSequence charSequenceSubSequence;
        if (str.length() >= i + 12 && j06.g0("+-", str.charAt(0)) && (iL0 = j06.l0(str, '-', 1, 4)) >= 12) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (str.charAt(i3) != '0') {
                    break;
                }
                i2 = i3;
            }
            if (iL0 - i2 < 12) {
                int i4 = iL0 - 10;
                if (i4 < 1) {
                    lw.f(ps4.i("End index (", i4, ") is less than start index (1)."));
                    return null;
                }
                if (i4 == 1) {
                    charSequenceSubSequence = str.subSequence(0, str.length());
                } else {
                    StringBuilder sb = new StringBuilder(str.length() - (iL0 - 11));
                    sb.append((CharSequence) str, 0, 1);
                    sb.append((CharSequence) str, i4, str.length());
                    charSequenceSubSequence = sb;
                }
                return charSequenceSubSequence.toString();
            }
        }
        return str;
    }

    public static final Object c(u21 u21Var, o82 o82Var) throws Throwable {
        dv1 dv1VarA;
        u21 u21VarU;
        long jL0;
        t21 t21Var = hq3.m;
        w21 w21Var = (w21) u21Var.b0(t21Var);
        iq1 iq1Var = iq1.k;
        if (w21Var == null) {
            dv1VarA = zc6.a();
            u21VarU = b91.u(iq1Var, u21Var.T(dv1VarA), true);
            za1 za1Var = ui1.a;
            if (u21VarU != za1Var && u21VarU.b0(t21Var) == null) {
                u21VarU = u21VarU.T(za1Var);
            }
        } else {
            dv1VarA = (dv1) zc6.a.get();
            u21VarU = b91.u(iq1Var, u21Var, true);
            za1 za1Var2 = ui1.a;
            if (u21VarU != za1Var2 && u21VarU.b0(t21Var) == null) {
                u21VarU = u21VarU.T(za1Var2);
            }
        }
        l50 l50Var = new l50(u21VarU, Thread.currentThread(), dv1VarA);
        l50Var.l0(g31.k, l50Var, o82Var);
        dv1 dv1Var = l50Var.p;
        if (dv1Var != null) {
            int i = dv1.p;
            dv1Var.k0(false);
        }
        while (true) {
            if (dv1Var != null) {
                try {
                    jL0 = dv1Var.l0();
                } catch (Throwable th) {
                    if (dv1Var != null) {
                        int i2 = dv1.p;
                        dv1Var.i0(false);
                    }
                    throw th;
                }
            } else {
                jL0 = Long.MAX_VALUE;
            }
            if (l50Var.R()) {
                break;
            }
            LockSupport.parkNanos(l50Var, jL0);
            if (Thread.interrupted()) {
                l50Var.s(new InterruptedException());
            }
        }
        if (dv1Var != null) {
            int i3 = dv1.p;
            dv1Var.i0(false);
        }
        Object objV = t60.V(l50Var.K());
        ku0 ku0Var = objV instanceof ku0 ? (ku0) objV : null;
        if (ku0Var == null) {
            return objV;
        }
        throw ku0Var.a;
    }
}
