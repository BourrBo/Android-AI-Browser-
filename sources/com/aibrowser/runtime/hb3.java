package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.Content;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hb3 implements k82 {
    public final /* synthetic */ byte k;
    public static final hb3 l = new hb3(0);
    public static final hb3 m = new hb3(1);
    public static final hb3 n = new hb3(2);
    public static final hb3 o = new hb3(3);
    public static final hb3 p = new hb3(4);
    public static final hb3 q = new hb3(5);
    public static final hb3 r = new hb3(6);
    public static final hb3 s = new hb3(7);
    public static final hb3 t = new hb3(8);
    public static final hb3 u = new hb3(9);
    public static final hb3 v = new hb3(10);
    public static final hb3 w = new hb3(11);
    public static final hb3 x = new hb3(12);
    public static final hb3 y = new hb3(13);
    public static final hb3 z = new hb3(14);
    public static final hb3 A = new hb3(15);
    public static final hb3 B = new hb3(16);
    public static final hb3 C = new hb3(17);
    public static final hb3 D = new hb3(18);
    public static final hb3 E = new hb3(19);
    public static final hb3 F = new hb3(20);
    public static final hb3 G = new hb3(21);
    public static final hb3 H = new hb3(22);
    public static final hb3 I = new hb3(23);
    public static final hb3 J = new hb3(24);
    public static final hb3 K = new hb3(25);
    public static final hb3 L = new hb3(26);
    public static final hb3 M = new hb3(27);
    public static final hb3 N = new hb3(28);
    public static final hb3 O = new hb3(29);

    public /* synthetic */ hb3(byte b) {
        this.k = b;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        zr5 zr5VarZ;
        pn6 pn6VarK;
        s43 s43VarK;
        aq0 aq0VarF;
        s43 s43VarK2;
        boolean z2;
        ck0 ck0VarB;
        String strB;
        fx5 fx5Var = null;
        boolean zH = false;
        switch (this.k) {
            case 0:
                ((Number) obj).intValue();
                return null;
            case 1:
                zs8 zs8Var = zs8.s;
                ((cv3) obj).getClass();
                return Boolean.TRUE;
            case 2:
                return Boolean.valueOf(obj instanceof Content.Text);
            case 3:
                e92 e92Var = (e92) obj;
                List list = q64.a;
                e92Var.getClass();
                List listK = e92Var.K();
                listK.getClass();
                up6 up6Var = (up6) is0.O0(listK);
                if (up6Var == null || tf1.a(up6Var) || up6Var.t != null) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            case 4:
                e92 e92Var2 = (e92) obj;
                List list2 = q64.a;
                e92Var2.getClass();
                f91 f91VarQ = e92Var2.q();
                f91VarQ.getClass();
                if (f91VarQ instanceof uq3) {
                    cv3 cv3Var = y23.e;
                    if (y23.b((uq3) f91VarQ, dy5.a)) {
                        return null;
                    }
                }
                Collection collectionR = e92Var2.r();
                collectionR.getClass();
                Collection collection = collectionR;
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        f91 f91VarQ2 = ((e92) it.next()).q();
                        f91VarQ2.getClass();
                        if (f91VarQ2 instanceof uq3) {
                            cv3 cv3Var2 = y23.e;
                            if (y23.b((uq3) f91VarQ2, dy5.a)) {
                                return null;
                            }
                        }
                    }
                }
                f91 f91VarQ3 = e92Var2.q();
                uq3 uq3Var = f91VarQ3 instanceof uq3 ? (uq3) f91VarQ3 : null;
                if (uq3Var != null) {
                    if (!wl2.b(uq3Var)) {
                        uq3Var = null;
                    }
                    if (uq3Var != null && (zr5VarZ = uq3Var.Z()) != null && (pn6VarK = u98.k(zr5VarZ)) != null && (s43VarK = e92Var2.k()) != null && qp2.o(((g91) e92Var2).getName(), r64.d)) {
                        cv3 cv3Var3 = y23.e;
                        if ((y23.C(s43VarK, dy5.h) || y23.F(s43VarK)) && e92Var2.K().size() == 1) {
                            s43 type = ((up6) e92Var2.K().get(0)).getType();
                            type.getClass();
                            if (qp2.o(u98.k(type), pn6VarK) && e92Var2.a0().isEmpty() && e92Var2.U() == null) {
                                return null;
                            }
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("must override ''equals()'' in Any");
                f91 f91VarQ4 = e92Var2.q();
                f91VarQ4.getClass();
                if (wl2.b(f91VarQ4)) {
                    mf1 mf1Var = mf1.d;
                    f91 f91VarQ5 = e92Var2.q();
                    f91VarQ5.getClass();
                    zr5 zr5VarZ2 = ((uq3) f91VarQ5).Z();
                    zr5VarZ2.getClass();
                    sb.append(" or define ''equals(other: " + mf1Var.P(u98.k(zr5VarZ2)) + "): Boolean''");
                }
                return sb.toString();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                e92 e92Var3 = (e92) obj;
                List list3 = q64.a;
                e92Var3.getClass();
                e73 e73VarQ = e92Var3.Q();
                if (e73VarQ == null) {
                    e73VarQ = e92Var3.U();
                }
                if (e73VarQ != null) {
                    s43 s43VarK3 = e92Var3.k();
                    if (s43VarK3 != null ? u98.h(s43VarK3, e73VarQ.getType()) : false) {
                        return null;
                    }
                    n05 n05VarT0 = e73VarQ.t0();
                    n05VarT0.getClass();
                    if (n05VarT0 instanceof uj2) {
                        uq3 uq3Var2 = ((uj2) n05VarT0).k;
                        if (uq3Var2.C() && (aq0VarF = tf1.f(uq3Var2)) != null) {
                            xq3 xq3VarC = rf1.c(uq3Var2);
                            xq3VarC.getClass();
                            pq0 pq0VarB = yi8.b(xq3VarC, aq0VarF);
                            vg1 vg1Var = pq0VarB instanceof vg1 ? (vg1) pq0VarB : null;
                            if (vg1Var != null && (s43VarK2 = e92Var3.k()) != null) {
                                zH = u98.h(s43VarK2, vg1Var.u0());
                            }
                        }
                    }
                    if (zH) {
                        return null;
                    }
                }
                return "receiver must be a supertype of the return type";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ie4 ie4Var = (ie4) obj;
                ie4Var.getClass();
                return ((je4) ie4Var).o;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                str.getClass();
                return "(raw) ".concat(str);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ParameterizedType parameterizedType = (ParameterizedType) obj;
                List list4 = p15.a;
                parameterizedType.getClass();
                Type ownerType = parameterizedType.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case lo8.a /* 9 */:
                ParameterizedType parameterizedType2 = (ParameterizedType) obj;
                List list5 = p15.a;
                parameterizedType2.getClass();
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                actualTypeArguments.getClass();
                return ix.r0(actualTypeArguments);
            case lo8.b /* 10 */:
                return Boolean.valueOf(((Class) obj).getSimpleName().length() == 0);
            case 11:
                String simpleName = ((Class) obj).getSimpleName();
                if (!cv3.f(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return cv3.e(simpleName);
                }
                return null;
            case lo8.c /* 12 */:
                rz2 rz2Var = (rz2) obj;
                rz2Var.getClass();
                String name = rz2Var.getName();
                if (name == null) {
                    name = "_";
                }
                return name + ": " + rz2Var.getType();
            case 13:
                rz2 rz2Var2 = (rz2) obj;
                rz2Var2.getClass();
                return sr8.u(rz2Var2.getType(), false);
            case 14:
                rz2 rz2Var3 = (rz2) obj;
                rz2Var3.getClass();
                return sr8.u(rz2Var3.getType(), false);
            case xb8.e /* 15 */:
                cv3 cv3Var4 = (cv3) obj;
                cv3Var4.getClass();
                return nr8.b(cv3Var4);
            case 16:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 17:
                y23 y23Var = (y23) obj;
                k65 k65Var = k65.c;
                y23Var.getClass();
                return y23Var.t(mt4.BOOLEAN);
            case 18:
                y23 y23Var2 = (y23) obj;
                l65 l65Var = l65.c;
                y23Var2.getClass();
                return y23Var2.t(mt4.INT);
            case 19:
                y23 y23Var3 = (y23) obj;
                m65 m65Var = m65.c;
                y23Var3.getClass();
                return y23Var3.x();
            case 20:
                Class cls = (Class) obj;
                cls.getClass();
                return p15.b(cls);
            case 21:
                Class cls2 = (Class) obj;
                cls2.getClass();
                return p15.b(cls2);
            case 22:
                String str3 = (String) obj;
                str3.getClass();
                return str3.length() > 1 ? ps4.f(';', hy5.u, str3) : str3;
            case 23:
                ck0 ck0Var = (ck0) obj;
                ck0Var.getClass();
                e73 e73VarU = ck0Var.U();
                e73VarU.getClass();
                return e73VarU.getType();
            case 24:
                ck0 ck0Var2 = (ck0) obj;
                ck0Var2.getClass();
                s43 s43VarK4 = ck0Var2.k();
                s43VarK4.getClass();
                return s43VarK4;
            case 25:
                pn6 pn6Var = (pn6) obj;
                pn6Var.getClass();
                return Boolean.valueOf(pn6Var instanceof yy4);
            case 26:
                pq0 pq0VarA = ((pn6) obj).o0().A();
                if (pq0VarA == null) {
                    return Boolean.FALSE;
                }
                cv3 name2 = pq0VarA.getName();
                c62 c62Var = os2.f;
                return Boolean.valueOf(qp2.o(name2, c62Var.a.g()) && qp2.o(tf1.c(pq0VarA), c62Var));
            case 27:
                ck0 ck0Var3 = (ck0) obj;
                ck0Var3.getClass();
                return Boolean.valueOf(uc8.a(tf1.i(ck0Var3)));
            case 28:
                ck0 ck0Var4 = (ck0) obj;
                ck0Var4.getClass();
                int i = re0.l;
                ur5 ur5Var = (ur5) ck0Var4;
                return Boolean.valueOf(y23.A(ur5Var) && tf1.b(ur5Var, new m(ur5Var, (byte) 9)) != null);
            default:
                ck0 ck0Var5 = (ck0) obj;
                ck0Var5.getClass();
                if (y23.A(ck0Var5)) {
                    int i2 = se0.l;
                    if (ix5.e.contains(ck0Var5.getName()) && (ck0VarB = tf1.b(ck0Var5, th.q)) != null && (strB = tq8.b(ck0VarB)) != null) {
                        if (ix5.b.contains(strB)) {
                            fx5Var = fx5.k;
                        } else {
                            fx5Var = ((hx5) il3.S(strB, ix5.d)) == hx5.l ? fx5.m : fx5.l;
                        }
                    }
                    z2 = fx5Var != null;
                }
                return Boolean.valueOf(z2);
        }
    }
}
