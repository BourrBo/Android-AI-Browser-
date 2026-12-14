package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wa8 {
    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[RETURN] */
    public static final jk0 a(jk0 jk0Var, r25 r25Var, List list, boolean z) {
        List listG = r25Var.g();
        if (listG == null || !listG.isEmpty()) {
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                if (uo6.i(((rz2) it.next()).getType())) {
                }
            }
            if (!uo6.i(r25Var.k())) {
                return jk0Var;
            }
        } else if (!uo6.i(r25Var.k())) {
            return jk0Var;
        }
        return new kp6(jk0Var, r25Var, list, z);
    }

    public static final Method b(Class cls, r25 r25Var) {
        r25Var.getClass();
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            declaredMethod.getClass();
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            bv1.m("No unbox method found in inline class: ", cls, " (calling ", r25Var);
            return null;
        }
    }

    public static final boolean c(a03 a03Var) {
        if (a03Var.z()) {
            return false;
        }
        vy2 vy2VarJ = a03Var.J();
        gy2 gy2Var = vy2VarJ instanceof gy2 ? (gy2) vy2VarJ : null;
        Class clsO = gy2Var != null ? hw2.o(gy2Var) : null;
        return (clsO == null || clsO.equals(Void.TYPE)) ? false : true;
    }

    public static final boolean d(w25 w25Var) {
        z13 z13VarJ0;
        List listR = w25Var.r();
        if (listR == null || !listR.isEmpty()) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                if (((rz2) it.next()).h() != qz2.k) {
                    return false;
                }
            }
        }
        String name = w25Var.getName();
        yy2 yy2VarD = w25Var.D();
        String str = null;
        oy2 oy2Var = yy2VarD instanceof oy2 ? (oy2) yy2VarD : null;
        if (oy2Var != null && (z13VarJ0 = oy2Var.j0()) != null) {
            str = z13VarJ0.m;
        }
        return qp2.o(name, str);
    }

    public static ti0 e(sy3 sy3Var) {
        String strSubstring;
        int iA = -1;
        int iA2 = -1;
        int iA3 = -1;
        String str = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (Map.Entry entry : sy3Var.a.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) is0.F0((List) entry.getValue());
            if (str3 != null) {
                int i = 1;
                if (q06.V(str2, "Cache-Control", true)) {
                    if (str == null) {
                        str = str3;
                    }
                } else if (q06.V(str2, "Pragma", true)) {
                }
                int i2 = 0;
                while (i2 < str3.length()) {
                    z71 z71Var = bp6.a;
                    int length = str3.length();
                    int length2 = i2;
                    while (true) {
                        if (length2 >= length) {
                            length2 = str3.length();
                            break;
                        }
                        if (j06.g0("=,;", str3.charAt(length2))) {
                            break;
                        }
                        length2++;
                    }
                    String string = j06.K0(str3.substring(i2, length2)).toString();
                    if (length2 == str3.length() || str3.charAt(length2) == ',' || str3.charAt(length2) == ';') {
                        i2 = length2 + 1;
                        strSubstring = null;
                    } else {
                        int length3 = length2 + 1;
                        int length4 = str3.length();
                        while (true) {
                            if (length3 >= length4) {
                                length3 = str3.length();
                                break;
                            }
                            char cCharAt = str3.charAt(length3);
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                break;
                            }
                            length3++;
                        }
                        if (length3 >= str3.length() || str3.charAt(length3) != '\"') {
                            int length5 = str3.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = str3.length();
                                    break;
                                }
                                if (j06.g0(",;", str3.charAt(length6))) {
                                    break;
                                }
                                length6++;
                            }
                            String string2 = j06.K0(str3.substring(length3, length6)).toString();
                            i2 = length6;
                            strSubstring = string2;
                        } else {
                            int i3 = length3 + 1;
                            int iL0 = j06.l0(str3, '\"', i3, 4);
                            strSubstring = str3.substring(i3, iL0);
                            i2 = iL0 + i;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z2 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iA = bp6.a(-1, strSubstring);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        bp6.a(-1, strSubstring);
                    } else if (!"private".equalsIgnoreCase(string) && !"public".equalsIgnoreCase(string)) {
                        if ("must-revalidate".equalsIgnoreCase(string)) {
                            z3 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iA2 = bp6.a(Integer.MAX_VALUE, strSubstring);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iA3 = bp6.a(-1, strSubstring);
                        } else if (!"only-if-cached".equalsIgnoreCase(string) && !"no-transform".equalsIgnoreCase(string)) {
                            "immutable".equalsIgnoreCase(string);
                        }
                    }
                    i = 1;
                }
            }
        }
        return new ti0(z, z2, iA, z3, iA2, iA3);
    }

    public static final Class f(a03 a03Var) {
        vy2 vy2VarJ = a03Var != null ? a03Var.J() : null;
        gy2 gy2Var = vy2VarJ instanceof gy2 ? (gy2) vy2VarJ : null;
        if (gy2Var != null && gy2Var.B()) {
            if (!uo6.k(a03Var)) {
                return hw2.m(gy2Var);
            }
            a03 a03VarS = uo6.s(a03Var);
            if (a03VarS != null && !uo6.k(a03VarS) && !c(a03VarS)) {
                return hw2.m(gy2Var);
            }
        }
        return null;
    }
}
