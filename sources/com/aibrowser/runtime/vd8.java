package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vd8 {
    public static final List a(Class cls) {
        return hn5.Q(new i02(hn5.L(cls, th.G), th.H, ln5.r));
    }

    public static wr5 b(Type type, vy2 vy2Var, List list, boolean z) {
        return new wr5(vy2Var, list, z, lq1.k, null, false, false, false, null, new j11(type, (byte) 3));
    }

    public static final wr5 c(wr5 wr5Var, Type type) {
        vy2 vy2Var = wr5Var.l;
        gy2 gy2Var = vy2Var instanceof gy2 ? (gy2) vy2Var : null;
        if (gy2Var != null) {
            String str = os2.a;
            String strQ = gy2Var.q();
            c62 c62VarI = os2.i(strQ != null ? new d62(strQ) : null);
            if (c62VarI != null) {
                return new wr5(wr5Var.l, wr5Var.m, wr5Var.n, lq1.k, null, false, false, false, kr8.a(c62VarI, gy2Var), new j11(type, (byte) 3));
            }
        }
        return null;
    }

    public static final d03 d(TypeVariable typeVariable) throws IOException {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (oy2) f35.a.b((Class) genericDeclaration);
        }
        boolean z = false;
        Object obj = null;
        if (genericDeclaration instanceof Constructor) {
            Class declaringClass = ((Constructor) genericDeclaration).getDeclaringClass();
            declaringClass.getClass();
            oy2 oy2Var = (oy2) f35.a.b(declaringClass);
            Iterator it = oy2Var.v().iterator();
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
                if (qp2.o(an7.a((zy2) next), genericDeclaration)) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            }
            rr2 rr2Var = (rr2) obj;
            if (rr2Var != null) {
                return rr2Var;
            }
            StringBuilder sb = new StringBuilder("Constructor ");
            sb.append(genericDeclaration);
            sb.append(" is not found in ");
            sb.append(oy2Var);
            String strL0 = is0.L0(oy2Var.v(), "\n", null, null, th.K, 30);
            sb.append(":\n");
            sb.append(strL0);
            throw new h31(sb.toString());
        }
        if (!(genericDeclaration instanceof Method)) {
            bv1.m("Unsupported container of a type parameter: ", genericDeclaration, " (", typeVariable);
            return null;
        }
        Method method = (Method) genericDeclaration;
        if (!Modifier.isStatic(method.getModifiers())) {
            zu3.o("Only static methods are supported for now: ", genericDeclaration);
            return null;
        }
        Class<?> declaringClass2 = method.getDeclaringClass();
        declaringClass2.getClass();
        oy2 oy2Var2 = (oy2) f35.a.b(declaringClass2);
        Iterator it2 = uy2.d(oy2Var2).iterator();
        Object obj3 = null;
        while (true) {
            if (!it2.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj3;
                break;
            }
            Object next2 = it2.next();
            if (qp2.o(an7.c((zy2) next2), genericDeclaration)) {
                if (z) {
                    break;
                }
                z = true;
                obj3 = next2;
            }
        }
        tr2 tr2Var = (tr2) obj;
        if (tr2Var != null) {
            return tr2Var;
        }
        StringBuilder sb2 = new StringBuilder("Method ");
        sb2.append(genericDeclaration);
        sb2.append(" is not found in ");
        sb2.append(oy2Var2);
        String strL1 = is0.L0(uy2.d(oy2Var2), "\n", null, null, th.E, 30);
        sb2.append(":\n");
        sb2.append(strL1);
        throw new h31(sb2.toString());
    }

    public static final boolean e(Member member) {
        member.getClass();
        if (member instanceof Method) {
            Method method = (Method) member;
            if (method.getDeclaringClass().isEnum() && Modifier.isStatic(method.getModifiers())) {
                if (!qp2.o(method.getName(), "values") || method.getParameterTypes().length != 0) {
                    if (qp2.o(method.getName(), "valueOf")) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        parameterTypes.getClass();
                        if (qp2.o(parameterTypes.length == 1 ? parameterTypes[0] : null, String.class)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final v0 f(wr5 wr5Var, Type type, sj6 sj6Var, boolean z) {
        if (z) {
            return wr5Var;
        }
        vy2 vy2Var = wr5Var.l;
        List<f03> list = wr5Var.m;
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        for (f03 f03Var : list) {
            a03 a03Var = f03Var.b;
            if (a03Var != null) {
                f03Var = new f03(a03Var, j03.m);
            }
            arrayList.add(f03Var);
        }
        wr5 wr5VarB = b(type, vy2Var, arrayList, sj6Var != sj6.k);
        j11 j11Var = new j11(type, (byte) 1);
        boolean zEquals = wr5Var.equals(wr5VarB);
        Object j02Var = wr5Var;
        if (!zEquals) {
            j02Var = new j02(wr5Var, wr5VarB, false, j11Var);
        }
        return (j02) j02Var;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x033d  */
    /* JADX WARN: Code duplicated, block: B:139:0x033f A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    public static a03 g(Type type, Map map, sj6 sj6Var, boolean z, boolean z2, jk6 jk6Var, int i) throws IOException {
        a03 a03Var;
        wr5 wr5VarB;
        ArrayList arrayList;
        th thVar = th.J;
        th thVar2 = th.I;
        int i2 = i & 2;
        sj6 sj6Var2 = sj6.m;
        sj6 sj6Var3 = i2 != 0 ? sj6Var2 : sj6Var;
        boolean z3 = (i & 4) != 0 ? false : z;
        boolean z4 = (i & 8) != 0 ? false : z2;
        jk6 jk6Var2 = (i & 16) != 0 ? jk6.l : jk6Var;
        type.getClass();
        sj6Var3.getClass();
        jk6Var2.getClass();
        if (type.equals(Void.TYPE)) {
            return by5.e;
        }
        boolean z5 = type instanceof Class;
        f03 f03VarI = null;
        if (z5) {
            Class cls = (Class) type;
            if (!a(cls).isEmpty() && !z4) {
                gy2 gy2VarB = (z3 && cls.equals(Class.class)) ? f35.a.b(gy2.class) : f35.a.b(cls);
                List listA = a(cls);
                ArrayList arrayList2 = new ArrayList(js0.p0(listA, 10));
                int i3 = 0;
                for (Object obj : listA) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        qp2.l0();
                        throw null;
                    }
                    Type[] bounds = ((TypeVariable) hn5.N(hn5.L((TypeVariable) obj, th.F))).getBounds();
                    bounds.getClass();
                    Type type2 = (Type) ix.J0(bounds);
                    sj6 sj6Var4 = sj6.k;
                    if (!z3) {
                        if (qp2.o(hw2.m(gy2VarB).getCanonicalName(), gy2VarB.q())) {
                            sj6Var4 = sj6Var2;
                        } else if (!fo8.a(ao8.c((vy2) xl0.a(gy2VarB).get(i3), null, false, 7), by5.a)) {
                            sj6Var4 = sj6.l;
                        }
                    }
                    f03 f03Var = f03.c;
                    type2.getClass();
                    arrayList2.add(co8.a(g(type2, map, sj6Var4, false, true, null, 20)));
                    i3 = i4;
                }
                wr5 wr5VarB2 = b(cls, gy2VarB, arrayList2, false);
                wr5 wr5VarC = c(wr5VarB2, cls);
                if (wr5VarC != null) {
                    wr5VarB2 = wr5VarC;
                }
                List<TypeVariable> listA2 = a(cls);
                ArrayList arrayList3 = new ArrayList(js0.p0(listA2, 10));
                for (TypeVariable typeVariable : listA2) {
                    arrayList3.add(f03.c);
                }
                wr5 wr5VarB3 = b(cls, gy2VarB, arrayList3, true);
                return wr5VarB2.equals(wr5VarB3) ? wr5VarB2 : new j02(wr5VarB2, wr5VarB3, true, new d2(cls, (byte) 6));
            }
            if (cls.isArray()) {
                if (!cls.getComponentType().isPrimitive()) {
                    Class<?> componentType = cls.getComponentType();
                    componentType.getClass();
                    f03VarI = i(componentType, map, z3);
                }
                return f(b(type, f35.a.b(cls), qp2.X(f03VarI), false), type, sj6Var3, z3);
            }
            gy2 gy2VarB2 = f35.a.b(cls);
            List<TypeVariable> listA3 = a(cls);
            ArrayList arrayList4 = new ArrayList(js0.p0(listA3, 10));
            for (TypeVariable typeVariable2 : listA3) {
                arrayList4.add(f03.c);
            }
            wr5VarB = b(type, gy2VarB2, arrayList4, false);
            a03Var = null;
        } else {
            if (type instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                genericComponentType.getClass();
                f03 f03VarI2 = i(genericComponentType, map, z3);
                a03 a03Var2 = f03VarI2.b;
                a03Var2.getClass();
                return f(b(type, f35.a.b(uo6.e(hw2.m(go8.b(a03Var2)))), qp2.V(f03VarI2), false), type, sj6Var3, z3);
            }
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type rawType = parameterizedType.getRawType();
                rawType.getClass();
                a03Var = null;
                Class cls2 = (Class) rawType;
                gy2 gy2VarB3 = (z3 && cls2.equals(Class.class)) ? f35.a.b(gy2.class) : f35.a.b(cls2);
                if (z4) {
                    List<Type> listQ = hn5.Q(new i02(hn5.L(parameterizedType, thVar2), thVar, kn5.r));
                    arrayList = new ArrayList(js0.p0(listQ, 10));
                    for (Type type3 : listQ) {
                        arrayList.add(f03.c);
                    }
                } else {
                    List listQ2 = hn5.Q(new i02(hn5.L(parameterizedType, thVar2), thVar, kn5.r));
                    arrayList = new ArrayList(js0.p0(listQ2, 10));
                    Iterator it = listQ2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(i((Type) it.next(), map, z3));
                    }
                }
                wr5VarB = b(type, gy2VarB3, arrayList, false);
            } else {
                a03Var = null;
                if (!(type instanceof TypeVariable)) {
                    if (type instanceof WildcardType) {
                        bv1.y("Wildcard type is not possible here: ", type);
                        return null;
                    }
                    StringBuilder sb = new StringBuilder("Type is not supported: ");
                    sb.append(type);
                    Class<?> cls3 = type.getClass();
                    sb.append(" (");
                    sb.append(cls3);
                    sb.append(')');
                    throw new h31(sb.toString());
                }
                TypeVariable typeVariable3 = (TypeVariable) type;
                c03 c03Var = (c03) map.get(typeVariable3);
                if (c03Var == null) {
                    Iterator it2 = d(typeVariable3).getTypeParameters().iterator();
                    Object obj2 = null;
                    boolean z6 = false;
                    while (true) {
                        if (!it2.hasNext()) {
                            if (!z6) {
                                break;
                            }
                            break;
                        }
                        Object next = it2.next();
                        if (qp2.o(((c03) next).m, typeVariable3.getName())) {
                            if (!z6) {
                                obj2 = next;
                                z6 = true;
                            }
                        }
                        obj2 = null;
                        break;
                    }
                    c03Var = (c03) obj2;
                    if (c03Var == null) {
                        throw new h31("Type parameter " + typeVariable3.getName() + " is not found in " + d(typeVariable3));
                    }
                }
                wr5VarB = b(type, c03Var, lq1.k, false);
            }
        }
        if (!z3) {
            wr5 wr5VarC2 = c(wr5VarB, type);
            if (jk6Var2 != jk6.k) {
                if (type instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    actualTypeArguments.getClass();
                    Type type4 = (Type) ix.T0(actualTypeArguments);
                    if ((type4 instanceof WildcardType) && ((WildcardType) type4).getLowerBounds().length == 1 && wr5VarC2 != 0) {
                        vy2 vy2Var = wr5VarC2.l;
                        vy2Var.getClass();
                        if (((c03) is0.N0(((gy2) vy2Var).getTypeParameters())).n == j03.m) {
                            if (wr5VarC2 == 0) {
                                wr5VarC2 = wr5VarB;
                            }
                        }
                    }
                }
                if (wr5VarC2 != 0) {
                    j11 j11Var = new j11(type, (byte) 0);
                    if (!wr5VarC2.equals(wr5VarB)) {
                        wr5VarC2 = new j02(wr5VarC2, wr5VarB, false, j11Var);
                    }
                } else {
                    wr5VarC2 = wr5VarB;
                }
            } else if (wr5VarC2 == 0) {
                wr5VarC2 = wr5VarB;
            }
            int iOrdinal = sj6Var3.ordinal();
            if (iOrdinal == 0) {
                return wr5VarC2;
            }
            if (iOrdinal == 1) {
                return wr5VarC2.S(true);
            }
            if (iOrdinal != 2) {
                bv1.p();
                return a03Var;
            }
            if (!z5 || !((Class) type).isPrimitive()) {
                v0 v0VarO = wr5VarC2.O();
                v0 v0Var = v0VarO;
                if (v0VarO == null) {
                    v0Var = wr5VarC2;
                }
                v0 v0VarT = wr5VarC2.T();
                v0 v0Var2 = wr5VarC2;
                if (v0VarT != null) {
                    v0Var2 = v0VarT;
                }
                v0 v0VarS = v0Var2.S(true);
                return v0Var.equals(v0VarS) ? v0Var : new j02(v0Var, v0VarS, false, new j11(type, (byte) 2));
            }
        }
        return wr5VarB;
    }

    public static final List h(TypeVariable[] typeVariableArr, d03 d03Var) {
        d03 d03VarI;
        typeVariableArr.getClass();
        int iT = il3.T(typeVariableArr.length);
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        for (TypeVariable typeVariable : typeVariableArr) {
            r25 r25Var = d03Var instanceof r25 ? (r25) d03Var : null;
            if (r25Var == null || (d03VarI = t25.i(r25Var)) == null) {
                d03VarI = d03Var;
            }
            String name = typeVariable.getName();
            name.getClass();
            linkedHashMap.put(typeVariable, new c03(null, d03VarI, name, j03.k));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            TypeVariable typeVariable2 = (TypeVariable) entry.getKey();
            c03 c03Var = (c03) entry.getValue();
            Type[] bounds = typeVariable2.getBounds();
            bounds.getClass();
            ArrayList arrayList = new ArrayList(bounds.length);
            for (Type type : bounds) {
                type.getClass();
                arrayList.add(g(type, linkedHashMap, null, false, false, null, 30));
            }
            c03Var.getClass();
            c03Var.p = arrayList;
        }
        return is0.j1(linkedHashMap.values());
    }

    public static final f03 i(Type type, Map map, boolean z) {
        if (!(type instanceof WildcardType)) {
            f03 f03Var = f03.c;
            return co8.a(g(type, map, null, z, false, null, 26));
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            bv1.y("Wildcard types with many bounds are not supported: ", type);
            return null;
        }
        if (lowerBounds.length == 1) {
            f03 f03Var2 = f03.c;
            Object objX0 = ix.X0(lowerBounds);
            objX0.getClass();
            a03 a03VarG = g((Type) objX0, map, null, z, false, null, 26);
            a03VarG.getClass();
            return new f03(a03VarG, j03.l);
        }
        if (upperBounds.length != 1) {
            return f03.c;
        }
        if (qp2.o((Type) ix.X0(upperBounds), Object.class)) {
            return f03.c;
        }
        f03 f03Var3 = f03.c;
        Object objX1 = ix.X0(upperBounds);
        objX1.getClass();
        a03 a03VarG2 = g((Type) objX1, map, null, z, false, null, 26);
        a03VarG2.getClass();
        return new f03(a03VarG2, j03.m);
    }

    public static String j(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strM;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strM = "null";
            } else {
                try {
                    strM = obj.toString();
                } catch (Exception e) {
                    String strL = ps4.l(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strL), (Throwable) e);
                    strM = ps4.m("<", strL, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strM;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
