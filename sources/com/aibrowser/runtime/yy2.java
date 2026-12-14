package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yy2 implements pp0 {
    public static final m35 k = new m35("<v#(\\d+)>");

    public static void O(ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        int size;
        List listSubList;
        boolean zO = qp2.o(is0.O0(arrayList2), ea1.class);
        List list = arrayList2;
        if (zO) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        if (z2) {
            list = listSubList;
            size = list.size() - 1;
        } else {
            list = listSubList;
            size = list.size();
        }
        arrayList.addAll(list);
        int i = (size + 31) / 32;
        for (int i2 = 0; i2 < i; i2++) {
            Class cls = Integer.TYPE;
            cls.getClass();
            arrayList.add(cls);
        }
        arrayList.add(z ? ea1.class : Object.class);
    }

    public static Method d0(Class cls, String str, Class[] clsArr, Class cls2, boolean z) {
        Method methodD0;
        if (z) {
            clsArr[0] = cls;
        }
        Method methodE0 = e0(cls, str, clsArr, cls2);
        if (methodE0 != null) {
            return methodE0;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodD0 = d0(superclass, str, clsArr, cls2, z)) != null) {
            return methodD0;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        interfaces.getClass();
        int length = interfaces.length;
        int i = 0;
        while (true) {
            Class<?> cls3 = null;
            if (i >= length) {
                return null;
            }
            Class<?> cls4 = interfaces[i];
            cls4.getClass();
            Method methodD1 = d0(cls4, str, clsArr, cls2, z);
            if (methodD1 != null) {
                return methodD1;
            }
            if (z) {
                try {
                    cls3 = Class.forName(cls4.getName().concat("$DefaultImpls"), false, p15.d(cls4));
                } catch (ClassNotFoundException unused) {
                }
                if (cls3 != null) {
                    clsArr[0] = cls4;
                    Method methodE1 = e0(cls3, str, clsArr, cls2);
                    if (methodE1 != null) {
                        return methodE1;
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
    }

    public static Method e0(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (qp2.o(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            declaredMethods.getClass();
            for (Method method : declaredMethods) {
                if (qp2.o(method.getName(), str) && qp2.o(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final i43 P(int i, String str) {
        l23 l23VarA0 = a0(i);
        if (l23VarA0 == null) {
            return null;
        }
        if (l23VarA0.f == null) {
            return dz.q.I(dz.a[36], l23VarA0) ? new t33(this, str, null, l23VarA0, fy2.j) : new i43(this, str, null, l23VarA0, fy2.j);
        }
        throw new h31(ps4.n(new StringBuilder("Local property "), l23VarA0.b, " is an extension, which is not yet supported"));
    }

    public final Method S(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(a());
        }
        ba1 ba1VarM = uo6.m(p15.d(a()), str2, true);
        O(arrayList, (ArrayList) ba1VarM.l, false, z2);
        Class clsB0 = b0();
        String strConcat = str.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) ba1VarM.m;
        cls.getClass();
        return d0(clsB0, strConcat, clsArr, cls, z);
    }

    public final Field T(String str) throws NoSuchFieldException {
        Class cls = ((oy2) this).l;
        Field declaredField = cls.getDeclaredField(str);
        if (declaredField != null) {
            return declaredField;
        }
        StringBuilder sb = new StringBuilder("Field ");
        sb.append(str);
        sb.append(" not found in ");
        sb.append(cls);
        sb.append(':');
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        sb.append(declaredFields.length == 0 ? " no fields found" : "\n".concat(ix.S0(declaredFields, "\n", null, null, lf1.H, 30)));
        throw new h31(sb.toString());
    }

    public final Method U(String str, String str2) {
        Method methodD0;
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        ba1 ba1VarM = uo6.m(p15.d(a()), str2, true);
        Class[] clsArr = (Class[]) ((ArrayList) ba1VarM.l).toArray(new Class[0]);
        Class cls = (Class) ba1VarM.m;
        cls.getClass();
        Method methodD1 = d0(b0(), str, clsArr, cls, false);
        if (methodD1 != null) {
            return methodD1;
        }
        if (!b0().isInterface() || (methodD0 = d0(Object.class, str, clsArr, cls, false)) == null) {
            return null;
        }
        return methodD0;
    }

    public final l23 V(String str, String str2) {
        List list = (List) ((oz2) ((pz2) this).m.getValue()).c.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ns0.s0(arrayList, ((k23) it.next()).b);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            l23 l23Var = (l23) obj;
            if (qp2.o(l23Var.b, str) && qp2.o(wd8.a(l23Var, this), str2)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            StringBuilder sbR = ps4.r("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
            sbR.append(this);
            throw new h31(sbR.toString());
        }
        if (arrayList2.size() <= 1) {
            return (l23) is0.Z0(arrayList2);
        }
        StringBuilder sbR2 = ps4.r("Property '", str, "' (JVM signature: ", str2, ") resolved in several methods in ");
        sbR2.append(this);
        throw new h31(sbR2.toString());
    }

    public Collection W() {
        throw new h31("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    public Collection X() {
        throw new h31("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    public Collection Y(cv3 cv3Var) {
        throw new h31("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    public su4 Z(int i) {
        return null;
    }

    public l23 a0(int i) {
        return null;
    }

    public Class b0() {
        Class clsA = a();
        List list = p15.a;
        clsA.getClass();
        Class cls = (Class) p15.c.get(clsA);
        return cls == null ? a() : cls;
    }

    public Collection c0(cv3 cv3Var) {
        throw new h31("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }
}
