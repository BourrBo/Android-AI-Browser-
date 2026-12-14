package com.aibrowser.runtime;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yk6 {
    public static final pm8 a;
    public static final sr8 b;

    static {
        byte b2 = 17;
        a = new pm8(b2);
        b = new sr8(b2);
    }

    public static final Type a(a03 a03Var, boolean z) {
        vy2 vy2VarJ = a03Var.J();
        if (vy2VarJ instanceof c03) {
            c03 c03Var = (c03) vy2VarJ;
            GenericDeclaration genericDeclaration = (GenericDeclaration) c03Var.l.getValue();
            if (genericDeclaration == null) {
                b35.g("javaType is not supported for this type: ", a03Var);
                return null;
            }
            TypeVariable<?>[] typeParameters = genericDeclaration.getTypeParameters();
            typeParameters.getClass();
            TypeVariable<?> typeVariable = null;
            boolean z2 = false;
            for (TypeVariable<?> typeVariable2 : typeParameters) {
                if (qp2.o(typeVariable2.getName(), c03Var.m)) {
                    if (z2) {
                        lw.n("Array contains more than one matching element.");
                        return null;
                    }
                    z2 = true;
                    typeVariable = typeVariable2;
                }
            }
            if (z2) {
                typeVariable.getClass();
                return typeVariable;
            }
            zu3.n("Array contains no element matching the predicate.");
            return null;
        }
        if (!(vy2VarJ instanceof gy2)) {
            b35.g("Unsupported type classifier: ", a03Var);
            return null;
        }
        gy2 gy2Var = (gy2) vy2VarJ;
        Class clsN = z ? hw2.n(gy2Var) : hw2.m(gy2Var);
        List listI = a03Var.I();
        if (listI.isEmpty()) {
            return clsN;
        }
        if (!clsN.isArray()) {
            return b(clsN, listI);
        }
        if (clsN.getComponentType().isPrimitive()) {
            return clsN;
        }
        f03 f03Var = (f03) is0.b1(listI);
        if (f03Var == null) {
            zu3.v("kotlin.Array must have exactly one type argument: ", a03Var);
            return null;
        }
        j03 j03Var = f03Var.a;
        a03 a03Var2 = f03Var.b;
        int i = j03Var == null ? -1 : wk6.a[j03Var.ordinal()];
        if (i == -1 || i == 1) {
            return clsN;
        }
        if (i != 2 && i != 3) {
            bv1.p();
            return null;
        }
        a03Var2.getClass();
        Type typeA = a(a03Var2, false);
        return typeA instanceof Class ? clsN : new wa2(typeA);
    }

    public static final bi4 b(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(c((f03) it.next()));
            }
            return new bi4(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(c((f03) it2.next()));
            }
            return new bi4(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        bi4 bi4VarB = b(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(js0.p0(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(c((f03) it3.next()));
        }
        return new bi4(cls, bi4VarB, arrayList3);
    }

    public static final Type c(f03 f03Var) {
        j03 j03Var = f03Var.a;
        if (j03Var == null) {
            return yu6.m;
        }
        a03 a03Var = f03Var.b;
        a03Var.getClass();
        int iOrdinal = j03Var.ordinal();
        if (iOrdinal == 0) {
            return a(a03Var, true);
        }
        if (iOrdinal == 1) {
            return new yu6(null, a(a03Var, true));
        }
        if (iOrdinal == 2) {
            return new yu6(a(a03Var, true), null);
        }
        bv1.p();
        return null;
    }

    public static final String d(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        fn5 fn5VarL = hn5.L(type, xk6.r);
        StringBuilder sb = new StringBuilder(((Class) hn5.N(fn5VarL)).getName());
        Iterator it = fn5VarL.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                qp2.k0();
                throw null;
            }
        }
        sb.append(q06.Y(i, "[]"));
        return sb.toString();
    }
}
