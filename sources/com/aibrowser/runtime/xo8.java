package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xo8 {
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final jk0 a(c43 c43Var, boolean z) {
        xw2 xw2Var;
        jk0 wk0Var;
        jk0 dp2Var;
        boolean zI;
        m43 m43VarV = c43Var.V();
        boolean zC = cn7.c(m43VarV);
        l23 l23Var = m43VarV.p;
        if (zC) {
            return jd6.a;
        }
        yy2 yy2Var = m43VarV.m;
        if (z) {
            l23Var.getClass();
            xw2Var = an8.d(l23Var).c;
        } else {
            l23Var.getClass();
            xw2Var = an8.d(l23Var).d;
        }
        Method methodU = xw2Var != null ? yy2Var.U(xw2Var.a, xw2Var.b) : null;
        if (methodU == null) {
            if (wa8.d(m43VarV) && m43VarV.e() == k03.m) {
                Class clsF = wa8.f(((rz2) is0.Z0(m43VarV.g())).getType());
                if (clsF == null) {
                    throw new h31("Underlying property of inline class " + m43VarV + " should have a field");
                }
                Method methodB = wa8.b(clsF, m43VarV);
                dp2Var = t25.e(c43Var) ? new dp2(methodB, t25.c(c43Var.V())) : new ep2(methodB);
            } else {
                Field fieldX = m43VarV.x();
                if (fieldX == null) {
                    bv1.y("No accessors or field is found for property ", m43VarV);
                    return null;
                }
                if ((yy2Var instanceof oy2) && ((oy2) yy2Var).h0() == bq0.COMPANION_OBJECT) {
                    Class<?> enclosingClass = hw2.m((gy2) yy2Var).getEnclosingClass();
                    enclosingClass.getClass();
                    gy2 gy2VarB = f35.a.b(enclosingClass);
                    oy2 oy2Var = gy2VarB instanceof oy2 ? (oy2) gy2VarB : null;
                    if (oy2Var == null) {
                        zI = false;
                    } else if (oy2Var.h0() == bq0.INTERFACE || oy2Var.h0() == bq0.ANNOTATION_CLASS) {
                        yz2[] yz2VarArr = vv2.a;
                        l23Var.getClass();
                        zI = vv2.b.I(vv2.a[6], l23Var);
                    } else {
                        zI = true;
                    }
                } else {
                    zI = false;
                }
                if (!zI && Modifier.isStatic(fieldX.getModifiers())) {
                    b(c43Var);
                    wk0Var = z ? new ok0(fieldX, false, (byte) 2) : new sk0(fieldX, !uo6.k(m43VarV.k()), false, (byte) 2);
                } else if (z) {
                    wk0Var = t25.e(c43Var) ? new mk0(fieldX, t25.c(c43Var.V())) : new ok0(fieldX, true, (byte) 0);
                } else {
                    wk0Var = t25.e(c43Var) ? new qk0(fieldX, !uo6.k(m43VarV.k()), t25.c(c43Var.V())) : new sk0(fieldX, !uo6.k(m43VarV.k()), true, (byte) 0);
                }
            }
            return wa8.a(dp2Var, c43Var, lq1.k, false);
        }
        if (Modifier.isStatic(methodU.getModifiers())) {
            b(c43Var);
            wk0Var = t25.e(c43Var) ? new wk0(methodU, false, t25.c(c43Var.V())) : new xk0((byte) 2, 6, methodU, false);
        } else {
            wk0Var = t25.e(c43Var) ? new uk0(methodU, t25.c(c43Var.V())) : new xk0((byte) 0, 6, methodU, false);
        }
        dp2Var = wk0Var;
        return wa8.a(dp2Var, c43Var, lq1.k, false);
    }

    public static final void b(c43 c43Var) {
        if (c43Var.V().m instanceof pz2) {
            return;
        }
        StringBuilder sb = new StringBuilder("Only top-level properties are supported for now: ");
        sb.append(c43Var.V().m);
        String name = c43Var.getName();
        sb.append('/');
        sb.append(name);
        throw new IllegalArgumentException(sb.toString().toString());
    }
}
