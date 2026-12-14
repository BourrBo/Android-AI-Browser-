package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nf8 {
    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x0150  */
    /* JADX WARN: Code duplicated, block: B:60:0x0156  */
    public static final jk0 a(je1 je1Var, boolean z) {
        sw2 sw2Var;
        Method method;
        jk0 uk0Var;
        lx2 lx2Var;
        jk0 wk0Var;
        Field fieldX;
        cv3 cv3Var;
        uq3 uq3Var;
        if (yy2.k.d(je1Var.Y().t)) {
            return jd6.a;
        }
        aq0 aq0Var = ua5.a;
        wn8 wn8VarB = ua5.b(je1Var.Y().W());
        Class clsQ = null;
        if (wn8VarB instanceof gx2) {
            gx2 gx2Var = (gx2) wn8VarB;
            ev3 ev3Var = gx2Var.d;
            nx2 nx2Var = gx2Var.c;
            if (z) {
                if (nx2Var.i()) {
                    lx2Var = nx2Var.o;
                } else {
                    lx2Var = null;
                }
            } else if ((nx2Var.l & 8) == 8) {
                lx2Var = nx2Var.p;
            } else {
                lx2Var = null;
            }
            Method methodU = lx2Var != null ? je1Var.Y().r.U(ev3Var.getString(lx2Var.m), ev3Var.getString(lx2Var.n)) : null;
            if (methodU == null) {
                su4 su4VarW = je1Var.Y().W();
                int i = wl2.a;
                if (su4VarW.U() == null && su4VarW.a0().isEmpty()) {
                    f91 f91VarQ = su4VarW.q();
                    uq3 uq3Var2 = f91VarQ instanceof uq3 ? (uq3) f91VarQ : null;
                    if (uq3Var2 != null) {
                        int i2 = tf1.a;
                        lp6 lp6VarU0 = uq3Var2.u0();
                        vl2 vl2Var = lp6VarU0 instanceof vl2 ? (vl2) lp6VarU0 : null;
                        if (vl2Var != null) {
                            cv3Var = vl2Var.a;
                        } else {
                            cv3Var = null;
                        }
                    } else {
                        cv3Var = null;
                    }
                    if (qp2.o(cv3Var, su4VarW.getName()) && qp2.o(je1Var.Y().W().e(), vf1.d)) {
                        f91 f91VarQ2 = je1Var.Y().W().q();
                        if ((f91VarQ2 instanceof uq3) && wl2.a(f91VarQ2) && (clsQ = uo6.q((uq3Var = (uq3) f91VarQ2))) == null) {
                            StringBuilder sb = new StringBuilder("Class object for the class ");
                            sb.append(uq3Var.getName());
                            aq0 aq0VarF = tf1.f((pq0) f91VarQ2);
                            sb.append(" cannot be found (classId=");
                            sb.append(aq0VarF);
                            sb.append(')');
                            throw new h31(sb.toString());
                        }
                        if (clsQ == null) {
                            throw new h31("Underlying property of inline class " + je1Var.Y() + " should have a field");
                        }
                        Method methodB = wa8.b(clsQ, je1Var.Y());
                        uk0Var = t25.e(je1Var) ? new dp2(methodB, t25.c(je1Var.Y())) : new ep2(methodB);
                    } else {
                        fieldX = je1Var.Y().x();
                        if (fieldX != null) {
                            bv1.w("No accessors or field is found for property ", je1Var.Y());
                            return null;
                        }
                        uk0Var = b(je1Var, z, fieldX);
                    }
                } else {
                    fieldX = je1Var.Y().x();
                    if (fieldX != null) {
                        bv1.w("No accessors or field is found for property ", je1Var.Y());
                        return null;
                    }
                    uk0Var = b(je1Var, z, fieldX);
                }
            } else {
                if (!Modifier.isStatic(methodU.getModifiers())) {
                    wk0Var = t25.e(je1Var) ? new uk0(methodU, t25.c(je1Var.Y())) : new xk0((byte) 0, 6, methodU, false);
                } else if (je1Var.Y().W().getAnnotations().J(uo6.a)) {
                    wk0Var = t25.e(je1Var) ? new vk0(methodU, false, 4) : new xk0((byte) 1, 4, methodU, true);
                } else {
                    wk0Var = t25.e(je1Var) ? new wk0(methodU, false, t25.c(je1Var.Y())) : new xk0((byte) 2, 6, methodU, false);
                }
                uk0Var = wk0Var;
            }
        } else if (wn8VarB instanceof ex2) {
            uk0Var = b(je1Var, z, ((ex2) wn8VarB).a);
        } else {
            if (!(wn8VarB instanceof fx2)) {
                if (!(wn8VarB instanceof hx2)) {
                    bv1.p();
                    return null;
                }
                if (z) {
                    sw2Var = ((hx2) wn8VarB).a;
                } else {
                    sw2Var = ((hx2) wn8VarB).b;
                    if (sw2Var == null) {
                        bv1.w("No setter found for property ", je1Var.Y());
                        return null;
                    }
                }
                yy2 yy2Var = je1Var.Y().r;
                uw2 uw2Var = sw2Var.a;
                Method methodU2 = yy2Var.U(uw2Var.b, uw2Var.c);
                if (methodU2 != null) {
                    Modifier.isStatic(methodU2.getModifiers());
                    return t25.e(je1Var) ? new uk0(methodU2, t25.c(je1Var.Y())) : new xk0((byte) 0, 6, methodU2, false);
                }
                bv1.w("No accessor found for property ", je1Var.Y());
                return null;
            }
            if (z) {
                method = ((fx2) wn8VarB).a;
            } else {
                fx2 fx2Var = (fx2) wn8VarB;
                method = fx2Var.b;
                if (method == null) {
                    bv1.w("No source found for setter of Java method property: ", fx2Var.a);
                    return null;
                }
            }
            uk0Var = t25.e(je1Var) ? new uk0(method, t25.c(je1Var.Y())) : new xk0((byte) 0, 6, method, false);
        }
        return wa8.a(uk0Var, je1Var, lq1.k, false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    public static final yk0 b(je1 je1Var, boolean z, Field field) {
        su4 su4VarW = je1Var.Y().W();
        f91 f91VarQ = su4VarW.q();
        f91VarQ.getClass();
        if (rf1.k(f91VarQ)) {
            f91 f91VarQ2 = f91VarQ.q();
            if ((rf1.l(f91VarQ2, cq0.l) || rf1.l(f91VarQ2, cq0.o)) && (!(su4VarW instanceof tg1) || !ux2.d(((tg1) su4VarW).K))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    if (je1Var.Y().W().getAnnotations().J(uo6.a)) {
                        if (z) {
                        }
                    }
                    if (z) {
                        if (t25.e(je1Var)) {
                        }
                    }
                    if (t25.e(je1Var)) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (je1Var.Y().W().getAnnotations().J(uo6.a)) {
                return z ? new ok0(field, false, (byte) 2) : new sk0(field, c(je1Var), false, (byte) 2);
            }
            if (z) {
                return t25.e(je1Var) ? new nk0(field, false) : new ok0(field, true, (byte) 1);
            }
            return t25.e(je1Var) ? new rk0(field, c(je1Var), false) : new sk0(field, c(je1Var), true, (byte) 1);
        }
        if (z) {
            return t25.e(je1Var) ? new mk0(field, t25.c(je1Var.Y())) : new ok0(field, true, (byte) 0);
        }
        return t25.e(je1Var) ? new qk0(field, c(je1Var), t25.c(je1Var.Y())) : new sk0(field, c(je1Var), true, (byte) 0);
    }

    public static final boolean c(je1 je1Var) {
        return !lk6.e(je1Var.Y().W().getType());
    }
}
