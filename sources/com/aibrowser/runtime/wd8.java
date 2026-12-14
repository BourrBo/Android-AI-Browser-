package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wd8 {
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final String a(l23 l23Var, yy2 yy2Var) {
        String strConcat;
        xw2 xw2Var = an8.d(l23Var).c;
        if (xw2Var != null) {
            return xw2Var.toString();
        }
        kw2 kw2Var = an8.d(l23Var).b;
        if (kw2Var == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(rv2.a(kw2Var.a));
        if (dz.b(l23Var) == qt6.INTERNAL && (yy2Var instanceof oy2)) {
            z13 z13VarJ0 = ((oy2) yy2Var).j0();
            String str = z13VarJ0 != null ? an8.a(z13VarJ0).b : null;
            if (str == null) {
                str = "main";
            }
            strConcat = "$".concat(gv3.a.e(str, "_"));
        } else if (dz.b(l23Var) == qt6.PRIVATE && (yy2Var instanceof pz2)) {
            pz2 pz2Var = (pz2) yy2Var;
            a35 a35Var = ((oz2) pz2Var.m.getValue()).d;
            yz2 yz2Var = oz2.g[0];
            x25 x25Var = (x25) a35Var.a();
            if ((x25Var != null ? x25Var.b.a : null) == z23.MULTIFILE_CLASS_PART) {
                strConcat = "$".concat(pz2Var.l.getSimpleName());
            } else {
                strConcat = "";
            }
        } else {
            strConcat = "";
        }
        sb.append(strConcat);
        sb.append("()");
        sb.append(kw2Var.b);
        return sb.toString();
    }

    public static final gy2 b(ClassLoader classLoader, String str, boolean z) {
        Class cls;
        str.getClass();
        Class clsL = uo6.l(classLoader, e(str), 0);
        if (clsL == null) {
            return null;
        }
        if (!z && (cls = (Class) p15.b.get(clsL)) != null) {
            clsL = cls;
        }
        return f35.a.b(clsL);
    }

    public static final Annotation c(e13 e13Var, ClassLoader classLoader) {
        e13Var.getClass();
        String str = e13Var.a;
        Class clsL = uo6.l(classLoader, e(str), 0);
        if (clsL == null) {
            throw new h31("Annotation class not found: ".concat(str));
        }
        Map map = e13Var.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(il3.T(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), d((y13) entry.getValue(), str, (String) entry.getKey(), classLoader));
        }
        return (Annotation) u78.b(clsL, linkedHashMap);
    }

    public static final Object d(y13 y13Var, String str, String str2, ClassLoader classLoader) {
        List listG;
        a03 type;
        if (y13Var instanceof f13) {
            return c(((f13) y13Var).a, classLoader);
        }
        int i = 0;
        if (y13Var instanceof g13) {
            g13 g13Var = (g13) y13Var;
            String str3 = g13Var.a;
            gy2 gy2VarB = b(classLoader, str3, false);
            if (gy2VarB == null) {
                throw new h31("Unresolved class: ".concat(str3));
            }
            Class clsM = hw2.m(gy2VarB);
            int i2 = g13Var.b;
            while (i < i2) {
                clsM = uo6.e(clsM);
                i++;
            }
            return clsM;
        }
        Object obj = null;
        if (y13Var instanceof h13) {
            gy2 gy2VarB2 = b(classLoader, str, false);
            if (gy2VarB2 != null) {
                if (!hw2.m(gy2VarB2).isAnnotation()) {
                    gy2VarB2 = null;
                }
                if (gy2VarB2 != null) {
                    zy2 zy2Var = (zy2) is0.a1(gy2VarB2.v());
                    if (zy2Var != null && (listG = zy2Var.g()) != null) {
                        Iterator it = listG.iterator();
                        boolean z = false;
                        Object obj2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                if (!z) {
                                    break;
                                }
                                break;
                            }
                            Object next = it.next();
                            if (qp2.o(((rz2) next).getName(), str2)) {
                                if (!z) {
                                    z = true;
                                    obj2 = next;
                                }
                            }
                            obj2 = null;
                            break;
                        }
                        rz2 rz2Var = (rz2) obj2;
                        if (rz2Var != null && (type = rz2Var.getType()) != null) {
                            vy2 vy2VarJ = type.J();
                            gy2 gy2Var = vy2VarJ instanceof gy2 ? (gy2) vy2VarJ : null;
                            if (gy2Var == null) {
                                bv1.y("Array parameter type is not a class: ", type);
                                return null;
                            }
                            Class clsM2 = hw2.m(gy2Var);
                            Class<?> componentType = qp2.o(clsM2.getComponentType(), gy2.class) ? Class.class : clsM2.getComponentType();
                            ArrayList arrayList = ((h13) y13Var).a;
                            Object objNewInstance = Array.newInstance(componentType, arrayList.size());
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Array.set(objNewInstance, i, d((y13) it2.next(), str, null, classLoader));
                                i++;
                            }
                            objNewInstance.getClass();
                            return objNewInstance;
                        }
                    }
                    bv1.s("No parameter ", str2, " found in annotation constructor of ", str);
                    return null;
                }
            }
            throw new h31("Not an annotation class: ".concat(str));
        }
        if (!(y13Var instanceof m13)) {
            if (y13Var instanceof p13) {
                String str4 = ((p13) y13Var).a;
                Class clsL = uo6.l(classLoader, e(str4), 0);
                if (clsL != null) {
                    return clsL;
                }
                throw new h31("Unresolved class: ".concat(str4));
            }
            if (y13Var instanceof u13) {
                return Byte.valueOf(((u13) y13Var).a);
            }
            if (y13Var instanceof x13) {
                return Short.valueOf(((x13) y13Var).a);
            }
            if (y13Var instanceof v13) {
                return Integer.valueOf(((v13) y13Var).a);
            }
            if (y13Var instanceof w13) {
                return Long.valueOf(((w13) y13Var).a);
            }
            if (y13Var instanceof q13) {
                return ((q13) y13Var).a();
            }
            bv1.p();
            return null;
        }
        m13 m13Var = (m13) y13Var;
        String str5 = m13Var.b;
        String str6 = m13Var.a;
        Class clsL2 = uo6.l(classLoader, e(str6), 0);
        if (clsL2 == null) {
            throw new h31("Unresolved enum class: ".concat(str6));
        }
        Object[] enumConstants = clsL2.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        boolean z2 = false;
        Object obj3 = null;
        while (true) {
            if (i >= length) {
                if (!z2) {
                    break;
                }
                obj = obj3;
                break;
            }
            Object obj4 = enumConstants[i];
            obj4.getClass();
            if (qp2.o(((Enum) obj4).name(), str5)) {
                if (z2) {
                    break;
                }
                z2 = true;
                obj3 = obj4;
            }
            i++;
        }
        if (obj != null) {
            return obj;
        }
        throw new h31("Unresolved enum entry: " + str6 + '.' + str5);
    }

    public static final aq0 e(String str) {
        str.getClass();
        boolean zC0 = q06.c0(str, ".", false);
        if (zC0) {
            str = str.substring(1);
        }
        int iQ0 = j06.q0(str, '/', 0, 6);
        String strReplace = (iQ0 == -1 ? "" : str.substring(0, iQ0)).replace('/', '.');
        strReplace.getClass();
        return new aq0(new c62(strReplace), new c62(j06.E0('/', str, str)), zC0);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x025f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0262  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e1 A[LOOP:0: B:31:0x00db->B:33:0x00e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x0115  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    /* JADX WARN: Code duplicated, block: B:47:0x0133  */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    /* JADX WARN: Code duplicated, block: B:54:0x0149  */
    /* JADX WARN: Code duplicated, block: B:58:0x0174  */
    /* JADX WARN: Code duplicated, block: B:60:0x0178  */
    /* JADX WARN: Code duplicated, block: B:62:0x0180  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x0209  */
    /* JADX WARN: Code duplicated, block: B:84:0x020c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    public static final v0 f(n23 n23Var, ClassLoader classLoader, xj6 xj6Var, boolean z, z72 z72Var) {
        vy2 vy2VarA;
        vy2 vy2VarB;
        ArrayList arrayList;
        Iterator it;
        n23 n23Var2;
        v0 v0VarG;
        yz2[] yz2VarArr;
        po8 po8VarA;
        a23 a23Var;
        String str;
        eh0 eh0Var;
        po8 po8VarA2;
        a23 a23Var2;
        zs3 zs3VarA;
        z72 z72Var2;
        i23 i23Var;
        Object obj;
        Object obj2;
        wr5 wr5Var;
        boolean z2;
        List list;
        f03 f03Var;
        wr5 wr5Var2;
        StringBuilder sb;
        Object obj3;
        a03 a03Var;
        f03 f03Var2;
        a03 a03Var2;
        String str2;
        n23Var.getClass();
        ArrayList arrayList2 = n23Var.g;
        xj6Var.getClass();
        m15 m15Var = new m15();
        List listQ = hn5.Q(new nj1(new i02(hn5.L(n23Var, th.L), th.M, kn5.r), new k11(classLoader, xj6Var, z72Var, m15Var)));
        po8 po8VarA3 = n23Var.a();
        eh0 eh0Var2 = dz.w;
        yz2[] yz2VarArr2 = dz.a;
        boolean z3 = eh0Var2.I(yz2VarArr2[49], n23Var) || z;
        if (po8VarA3 instanceof a23) {
            String str3 = ((a23) po8VarA3).a;
            if (qp2.o(str3, "kotlin/Array")) {
                a03 a03Var3 = ((f03) is0.Z0(listQ)).b;
                if (a03Var3 == null) {
                    a03Var3 = by5.a;
                }
                vy2VarB = f35.a.b(uo6.e(hw2.m(go8.b(a03Var3))));
            } else {
                vy2VarA = b(classLoader, str3, z3);
                if (vy2VarA == null) {
                    throw new h31("Class not found: ".concat(str3));
                }
            }
            boolean zI = eh0Var2.I(yz2VarArr2[49], n23Var);
            h23 h23Var = ay2.c;
            h23Var.getClass();
            ArrayList arrayList3 = ((ay2) xh8.a(arrayList2, h23Var)).b;
            arrayList = new ArrayList(js0.p0(arrayList3, 10));
            it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(c((e13) it.next(), classLoader));
            }
            n23Var2 = n23Var.d;
            if (n23Var2 != null) {
                v0VarG = g(n23Var2, classLoader, xj6Var, null, 12);
            } else {
                v0VarG = null;
            }
            eh0 eh0Var3 = dz.y;
            yz2VarArr = dz.a;
            boolean zI2 = eh0Var3.I(yz2VarArr[51], n23Var);
            po8VarA = n23Var.a();
            if (po8VarA instanceof a23) {
                a23Var = (a23) po8VarA;
            } else {
                a23Var = null;
            }
            if (a23Var != null) {
                str = a23Var.a;
            } else {
                str = null;
            }
            boolean zO = qp2.o(str, "kotlin/Nothing");
            eh0Var = dz.x;
            boolean zI3 = eh0Var.I(yz2VarArr[50], n23Var);
            po8VarA2 = n23Var.a();
            vy2 vy2Var = vy2VarB;
            if (po8VarA2 instanceof a23) {
                a23Var2 = (a23) po8VarA2;
            } else {
                a23Var2 = null;
            }
            if (a23Var2 != null || (str2 = a23Var2.a) == null) {
                zs3VarA = null;
            } else {
                aq0 aq0VarE = e(str2);
                if (os2.l.containsKey(aq0VarE)) {
                    zs3VarA = kr8.a(aq0VarE.a(), (gy2) vy2Var);
                } else {
                    zs3VarA = null;
                }
            }
            m15Var.k = new wr5(vy2Var, listQ, zI, arrayList, v0VarG, zI2, zO, zI3, zs3VarA, z72Var);
            if (eh0Var.I(yz2VarArr[50], n23Var)) {
                obj2 = m15Var.k;
                if (obj2 != null) {
                    qp2.m0("result");
                    throw null;
                }
                wr5Var = (wr5) obj2;
                z2 = wr5Var.s;
                list = wr5Var.m;
                if (z2) {
                    zu3.o("Not a suspend function type: ", wr5Var);
                    return null;
                }
                f03Var = (f03) is0.G0(list.size() - 2, list);
                if (f03Var != null || (a03Var = f03Var.b) == null || !qp2.o(a03Var.J(), f35.a.b(g11.class)) || (f03Var2 = (f03) is0.b1(a03Var.I())) == null || (a03Var2 = f03Var2.b) == null) {
                    z72Var2 = z72Var;
                    wr5Var2 = null;
                } else {
                    vy2 vy2Var2 = wr5Var.l;
                    List listB0 = is0.B0(2, list);
                    f03 f03Var3 = f03.c;
                    z72Var2 = z72Var;
                    wr5Var2 = new wr5(vy2Var2, is0.U0(listB0, co8.a(a03Var2)), wr5Var.n, wr5Var.o, wr5Var.p, wr5Var.q, wr5Var.r, true, wr5Var.t, z72Var2);
                }
                if (wr5Var2 == null) {
                    sb = new StringBuilder("Invalid suspend function type: ");
                    obj3 = m15Var.k;
                    if (obj3 == null) {
                        qp2.m0("result");
                        throw null;
                    }
                    sb.append((wr5) obj3);
                    throw new h31(sb.toString());
                }
                m15Var.k = wr5Var2;
            } else {
                z72Var2 = z72Var;
            }
            i23Var = n23Var.f;
            if (i23Var != null || !qp2.o(i23Var.b, "kotlin.jvm.PlatformType")) {
                obj = m15Var.k;
                if (obj != null) {
                    return (wr5) obj;
                }
                qp2.m0("result");
                throw null;
            }
            Object obj4 = m15Var.k;
            if (obj4 == null) {
                qp2.m0("result");
                throw null;
            }
            wr5 wr5Var3 = (wr5) obj4;
            v0 v0VarG2 = g(i23Var.a, classLoader, xj6Var, null, 12);
            h23 h23Var2 = ay2.c;
            h23Var2.getClass();
            boolean z4 = ((ay2) xh8.a(arrayList2, h23Var2)).a;
            v0VarG2.getClass();
            return wr5Var3.equals(v0VarG2) ? wr5Var3 : new j02(wr5Var3, v0VarG2, z4, z72Var2);
        }
        if (po8VarA3 instanceof b23) {
            vy2VarA = new b03(e(((b23) po8VarA3).a).a());
        } else {
            if (!(po8VarA3 instanceof c23)) {
                bv1.p();
                return null;
            }
            int i = ((c23) po8VarA3).a;
            vy2VarA = xj6Var.a(i);
            if (vy2VarA == null) {
                vy2VarA = new wu1(i);
            }
        }
        vy2VarB = vy2VarA;
        boolean zI4 = eh0Var2.I(yz2VarArr2[49], n23Var);
        h23 h23Var3 = ay2.c;
        h23Var3.getClass();
        ArrayList arrayList4 = ((ay2) xh8.a(arrayList2, h23Var3)).b;
        arrayList = new ArrayList(js0.p0(arrayList4, 10));
        it = arrayList4.iterator();
        while (it.hasNext()) {
            arrayList.add(c((e13) it.next(), classLoader));
        }
        n23Var2 = n23Var.d;
        if (n23Var2 != null) {
            v0VarG = g(n23Var2, classLoader, xj6Var, null, 12);
        } else {
            v0VarG = null;
        }
        eh0 eh0Var4 = dz.y;
        yz2VarArr = dz.a;
        boolean zI5 = eh0Var4.I(yz2VarArr[51], n23Var);
        po8VarA = n23Var.a();
        if (po8VarA instanceof a23) {
            a23Var = (a23) po8VarA;
        } else {
            a23Var = null;
        }
        if (a23Var != null) {
            str = a23Var.a;
        } else {
            str = null;
        }
        boolean zO2 = qp2.o(str, "kotlin/Nothing");
        eh0Var = dz.x;
        boolean zI6 = eh0Var.I(yz2VarArr[50], n23Var);
        po8VarA2 = n23Var.a();
        vy2 vy2Var3 = vy2VarB;
        if (po8VarA2 instanceof a23) {
            a23Var2 = (a23) po8VarA2;
        } else {
            a23Var2 = null;
        }
        if (a23Var2 != null) {
            zs3VarA = null;
        } else {
            zs3VarA = null;
        }
        m15Var.k = new wr5(vy2Var3, listQ, zI4, arrayList, v0VarG, zI5, zO2, zI6, zs3VarA, z72Var);
        if (eh0Var.I(yz2VarArr[50], n23Var)) {
            obj2 = m15Var.k;
            if (obj2 != null) {
                qp2.m0("result");
                throw null;
            }
            wr5Var = (wr5) obj2;
            z2 = wr5Var.s;
            list = wr5Var.m;
            if (z2) {
                zu3.o("Not a suspend function type: ", wr5Var);
                return null;
            }
            f03Var = (f03) is0.G0(list.size() - 2, list);
            if (f03Var != null) {
                z72Var2 = z72Var;
                wr5Var2 = null;
            } else {
                z72Var2 = z72Var;
                wr5Var2 = null;
            }
            if (wr5Var2 == null) {
                sb = new StringBuilder("Invalid suspend function type: ");
                obj3 = m15Var.k;
                if (obj3 == null) {
                    qp2.m0("result");
                    throw null;
                }
                sb.append((wr5) obj3);
                throw new h31(sb.toString());
            }
            m15Var.k = wr5Var2;
        } else {
            z72Var2 = z72Var;
        }
        i23Var = n23Var.f;
        if (i23Var != null) {
        }
        obj = m15Var.k;
        if (obj != null) {
            return (wr5) obj;
        }
        qp2.m0("result");
        throw null;
    }

    public static /* synthetic */ v0 g(n23 n23Var, ClassLoader classLoader, xj6 xj6Var, z72 z72Var, int i) {
        boolean z = (i & 4) == 0;
        if ((i & 8) != 0) {
            z72Var = null;
        }
        return f(n23Var, classLoader, xj6Var, z, z72Var);
    }

    public static final j03 h(s23 s23Var) {
        s23Var.getClass();
        int iOrdinal = s23Var.ordinal();
        if (iOrdinal == 0) {
            return j03.k;
        }
        if (iOrdinal == 1) {
            return j03.l;
        }
        if (iOrdinal == 2) {
            return j03.m;
        }
        bv1.p();
        return null;
    }

    public static final k03 i(qt6 qt6Var) {
        qt6Var.getClass();
        int iOrdinal = qt6Var.ordinal();
        if (iOrdinal == 0) {
            return k03.m;
        }
        k03 k03Var = k03.n;
        if (iOrdinal == 1) {
            return k03Var;
        }
        if (iOrdinal == 2) {
            return k03.l;
        }
        if (iOrdinal == 3) {
            return k03.k;
        }
        if (iOrdinal != 4) {
            k03Var = null;
            if (iOrdinal == 5) {
                return null;
            }
            bv1.p();
        }
        return k03Var;
    }

    public static String j(AbstractList abstractList) {
        Iterator it = abstractList.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) "\n");
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
