package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class i35 extends g35 {
    public static yy2 l(ek0 ek0Var) {
        wy2 wy2VarU = ek0Var.U();
        return wy2VarU instanceof yy2 ? (yy2) wy2VarU : hq1.l;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.g35
    public final zy2 a(j92 j92Var) throws IOException {
        boolean z;
        Constructor<?> constructor;
        yy2 yy2VarL = l(j92Var);
        Object obj = j92Var.l;
        String str = j92Var.n;
        String str2 = j92Var.o;
        if (!v36.a) {
            int i = 0;
            if ((yy2VarL instanceof oy2) && ((oy2) yy2VarL).l.getAnnotation(Metadata.class) == null) {
                gy2 gy2Var = (gy2) yy2VarL;
                if (qp2.o(hw2.m(gy2Var).getCanonicalName(), gy2Var.q())) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (str.equals("<init>")) {
                if (!z) {
                    Iterator it = yy2VarL.X().iterator();
                    Object obj2 = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (i != 0) {
                                break;
                            }
                            break;
                        }
                        Object next = it.next();
                        d23 d23Var = (d23) next;
                        d23Var.getClass();
                        if (String.valueOf(an8.b(d23Var).a).equals(str2)) {
                            if (i == 0) {
                                i = 1;
                                obj2 = next;
                            }
                        }
                        obj2 = null;
                        break;
                    }
                    d23 d23Var2 = (d23) obj2;
                    if (d23Var2 != null) {
                        return new p33(yy2VarL, str2, obj, d23Var2);
                    }
                    String strL0 = is0.L0(yy2VarL.X(), "\n", null, null, lf1.F, 30);
                    StringBuilder sb = new StringBuilder("Constructor (JVM signature: ");
                    sb.append(str2);
                    sb.append(") not resolved in ");
                    sb.append(yy2VarL);
                    sb.append(':');
                    sb.append(strL0.length() != 0 ? " several matching constructors found:\n".concat(strL0) : " no constructors found");
                    throw new h31(sb.toString());
                }
                Constructor<?>[] declaredConstructors = yy2VarL.a().getDeclaredConstructors();
                declaredConstructors.getClass();
                int length = declaredConstructors.length;
                boolean z2 = false;
                Constructor<?> constructor2 = null;
                while (true) {
                    if (i >= length) {
                        if (!z2) {
                            break;
                        }
                        constructor = constructor2;
                        break;
                    }
                    Constructor<?> constructor3 = declaredConstructors[i];
                    constructor3.getClass();
                    if (fr7.a(constructor3).equals(str2)) {
                        if (!z2) {
                            z2 = true;
                            constructor2 = constructor3;
                        }
                    }
                    i++;
                    constructor = null;
                    break;
                }
                if (constructor != null) {
                    return new rr2(yy2VarL, constructor, obj);
                }
                Constructor<?>[] declaredConstructors2 = yy2VarL.a().getDeclaredConstructors();
                declaredConstructors2.getClass();
                String strS0 = ix.S0(declaredConstructors2, "\n", null, null, lf1.G, 30);
                StringBuilder sb2 = new StringBuilder("Constructor (JVM signature: ");
                sb2.append(str2);
                sb2.append(") not resolved in ");
                sb2.append(yy2VarL);
                sb2.append(':');
                sb2.append(strS0.length() != 0 ? "\n".concat(strS0) : " no constructors found");
                throw new h31(sb2.toString());
            }
            if (z) {
                String strSubstring = str2.substring(j06.l0(str2, '(', 0, 6), str2.length());
                ba1 ba1VarM = uo6.m(p15.d(yy2VarL.a()), strSubstring, true);
                Class[] clsArr = (Class[]) ((ArrayList) ba1VarM.l).toArray(new Class[0]);
                Class cls = (Class) ba1VarM.m;
                cls.getClass();
                Method methodD0 = yy2.d0(yy2VarL.b0(), str, clsArr, cls, false);
                if (methodD0 == null) {
                    Method[] declaredMethods = yy2VarL.a().getDeclaredMethods();
                    declaredMethods.getClass();
                    String strS1 = ix.S0(declaredMethods, "\n", null, null, lf1.E, 30);
                    StringBuilder sbR = ps4.r("Method '", str, "' (JVM signature: ", strSubstring, ") not resolved in ");
                    sbR.append(yy2VarL);
                    sbR.append(':');
                    sbR.append(strS1.length() == 0 ? " no methods found" : "\n".concat(strS1));
                    throw new h31(sbR.toString());
                }
                if (Modifier.isStatic(methodD0.getModifiers())) {
                    return new xr2(yy2VarL, methodD0, obj, fy2.j);
                }
            } else if (yy2VarL instanceof pz2) {
                pz2 pz2Var = (pz2) yy2VarL;
                ArrayList arrayListF0 = pz2Var.f0();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : arrayListF0) {
                    j23 j23Var = (j23) obj3;
                    if (qp2.o(j23Var.b, str) && String.valueOf(an8.c(j23Var).a).equals(str2)) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == 1) {
                    return new z33(yy2VarL, str2, j92Var.l, (j23) is0.Z0(arrayList), fy2.j);
                }
                String strL1 = is0.L0(pz2Var.f0(), "\n", null, null, lf1.C, 30);
                StringBuilder sbR2 = ps4.r("Function '", str, "' (JVM signature: ", str2, ") not resolved in ");
                sbR2.append(yy2VarL);
                sbR2.append(':');
                sbR2.append(strL1.length() == 0 ? " no members found" : " several matching members found:\n".concat(strL1));
                throw new h31(sbR2.toString());
            }
        }
        return new wd1(yy2VarL, str, str2, null, j92Var.l, fy2.j);
    }

    @Override // com.aibrowser.runtime.g35
    public final gy2 b(Class cls) {
        return pj0.a(cls);
    }

    @Override // com.aibrowser.runtime.g35
    public final wy2 c(Class cls) {
        return (wy2) pj0.b.a(cls);
    }

    @Override // com.aibrowser.runtime.g35
    public final a03 d(a03 a03Var) {
        String strQ;
        a03Var.getClass();
        if (!v36.a) {
            wr5 wr5Var = (wr5) a03Var;
            vy2 vy2Var = wr5Var.l;
            gy2 gy2Var = vy2Var instanceof gy2 ? (gy2) vy2Var : null;
            if (gy2Var == null || (strQ = gy2Var.q()) == null) {
                bv1.y("Non-class type cannot be a mutable collection type: ", a03Var);
                return null;
            }
            String str = os2.a;
            c62 c62VarI = os2.i(new d62(strQ));
            if (c62VarI != null) {
                return new wr5(wr5Var.l, wr5Var.m, wr5Var.n, wr5Var.o, wr5Var.p, wr5Var.q, wr5Var.r, wr5Var.s, kr8.a(c62VarI, (gy2) vy2Var), null);
            }
            zu3.v("Not a readonly collection: ", a03Var);
            return null;
        }
        s43 s43Var = ((cf1) a03Var).l;
        if (!(s43Var instanceof zr5)) {
            zu3.o("Non-simple type cannot be a mutable collection type: ", a03Var);
            return null;
        }
        pq0 pq0VarA = s43Var.o0().A();
        uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
        if (uq3Var == null) {
            zu3.v("Non-class type cannot be a mutable collection type: ", a03Var);
            return null;
        }
        zr5 zr5Var = (zr5) s43Var;
        String str2 = os2.a;
        int i = tf1.a;
        d62 d62VarF = rf1.f(uq3Var);
        d62VarF.getClass();
        c62 c62VarI2 = os2.i(d62VarF);
        if (c62VarI2 == null) {
            zu3.v("Not a readonly collection: ", uq3Var);
            return null;
        }
        zi6 zi6VarM = tf1.e(uq3Var).j(c62VarI2).m();
        zi6VarM.getClass();
        ui6 ui6VarN0 = zr5Var.n0();
        List listM0 = zr5Var.m0();
        boolean zP0 = zr5Var.p0();
        ui6VarN0.getClass();
        listM0.getClass();
        return new cf1(yo8.c(ui6VarN0, zi6VarM, listM0, zP0), null, false);
    }

    @Override // com.aibrowser.runtime.g35
    public final gz2 e(zt3 zt3Var) {
        yy2 yy2VarL = l(zt3Var);
        String str = zt3Var.n;
        String str2 = zt3Var.o;
        return !v36.a ? new i93(str, new h35(str2, yy2VarL, zt3Var, str, (byte) 1)) : new yd1(yy2VarL, str, str2, zt3Var.l);
    }

    @Override // com.aibrowser.runtime.g35
    public final iz2 f(au3 au3Var) {
        yy2 yy2VarL = l(au3Var);
        String str = au3Var.n;
        String str2 = au3Var.o;
        return !v36.a ? new j93(str, new h35(yy2VarL, str, str2, au3Var, (byte) 3)) : new ae1(yy2VarL, str, str2, au3Var.l);
    }

    @Override // com.aibrowser.runtime.g35
    public final vz2 g(wu4 wu4Var) {
        yy2 yy2VarL = l(wu4Var);
        String str = wu4Var.n;
        String str2 = wu4Var.o;
        return !v36.a ? new k93(str, new h35(str2, yy2VarL, wu4Var, str, (byte) 0)) : new qe1(yy2VarL, str, str2, wu4Var.l);
    }

    @Override // com.aibrowser.runtime.g35
    public final xz2 h(xu4 xu4Var) {
        yy2 yy2VarL = l(xu4Var);
        String str = xu4Var.n;
        String str2 = xu4Var.o;
        return !v36.a ? new l93(str, new h35(yy2VarL, str, str2, xu4Var, (byte) 2)) : new te1(yy2VarL, str, str2, xu4Var.l);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0011  */
    @Override // com.aibrowser.runtime.g35
    public final String i(y82 y82Var) throws IOException {
        wd1 wd1Var;
        Metadata metadata = (Metadata) y82Var.getClass().getAnnotation(Metadata.class);
        Object obj = null;
        if (metadata == null) {
            wd1Var = null;
        } else {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 == null) {
                wd1Var = null;
            } else {
                gh4 gh4VarG = ux2.g(strArrD1, metadata.d2());
                yw2 yw2Var = (yw2) gh4VarG.k;
                zv4 zv4Var = (zv4) gh4VarG.l;
                uo3 uo3Var = new uo3(metadata.mv(), (metadata.xi() & 8) != 0);
                Class<?> cls = y82Var.getClass();
                xw4 xw4Var = zv4Var.A;
                xw4Var.getClass();
                wd1Var = new wd1(hq1.l, (ur5) uo6.g(cls, d35.k, zv4Var, yw2Var, new ri1(xw4Var), uo3Var, z25.r));
            }
        }
        if (wd1Var == null) {
            return super.i(y82Var);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = wd1Var.g().iterator();
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (((rz2) next).h() == qz2.m) {
                if (z) {
                    break;
                }
                z = true;
                obj2 = next;
            }
        }
        rz2 rz2Var = (rz2) obj;
        if (rz2Var != null) {
            sb.append(sr8.u(rz2Var.getType(), false));
            sb.append(".");
        }
        is0.K0(yn8.a(wd1Var), sb, ", ", "(", ")", hb3.z, 48);
        sb.append(" -> ");
        sb.append(sr8.u(wd1Var.k(), false));
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.g35
    public final String j(a53 a53Var) {
        return i(a53Var);
    }

    @Override // com.aibrowser.runtime.g35
    public final a03 k(gy2 gy2Var, List list, boolean z) {
        if (!(gy2Var instanceof pp0)) {
            return ao8.b(gy2Var, list, z, Collections.EMPTY_LIST);
        }
        Class clsA = ((pp0) gy2Var).a();
        hy0 hy0Var = pj0.a;
        clsA.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return z ? (a03) pj0.d.a(clsA) : (a03) pj0.c.a(clsA);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) pj0.e.a(clsA);
        gh4 gh4Var = new gh4(list, Boolean.valueOf(z));
        Object obj = concurrentHashMap.get(gh4Var);
        if (obj == null) {
            v0 v0VarD = ao8.d(pj0.a(clsA), list, z, lq1.k, null);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(gh4Var, v0VarD);
            obj = objPutIfAbsent == null ? v0VarD : objPutIfAbsent;
        }
        return (a03) obj;
    }
}
