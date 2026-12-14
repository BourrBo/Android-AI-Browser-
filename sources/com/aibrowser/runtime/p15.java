package com.aibrowser.runtime;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p15 {
    public static final List a;
    public static final LinkedHashMap b;
    public static final LinkedHashMap c;
    public static final Map d;

    static {
        g35 g35Var = f35.a;
        int i = 0;
        List<gy2> listW = qp2.W(g35Var.b(Boolean.TYPE), g35Var.b(Byte.TYPE), g35Var.b(Character.TYPE), g35Var.b(Double.TYPE), g35Var.b(Float.TYPE), g35Var.b(Integer.TYPE), g35Var.b(Long.TYPE), g35Var.b(Short.TYPE));
        a = listW;
        int iT = il3.T(js0.p0(listW, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        for (gy2 gy2Var : listW) {
            linkedHashMap.put(hw2.n(gy2Var), hw2.o(gy2Var));
        }
        b = linkedHashMap;
        List<gy2> list = a;
        int iT2 = il3.T(js0.p0(list, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iT2 >= 16 ? iT2 : 16);
        for (gy2 gy2Var2 : list) {
            linkedHashMap2.put(hw2.o(gy2Var2), hw2.n(gy2Var2));
        }
        c = linkedHashMap2;
        List listW2 = qp2.W(z72.class, k82.class, o82.class, p82.class, q82.class, r82.class, s82.class, t82.class, u82.class, v82.class, a82.class, b82.class, c82.class, d82.class, e82.class, f82.class, g82.class, h82.class, i82.class, j82.class, l82.class, m82.class, n82.class);
        ArrayList arrayList = new ArrayList(js0.p0(listW2, 10));
        for (Object obj : listW2) {
            int i2 = i + 1;
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            arrayList.add(new gh4((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        d = il3.X(arrayList);
    }

    public static final aq0 a(Class cls) {
        cls.getClass();
        if (cls.isPrimitive()) {
            zu3.v("Can't compute ClassId for primitive type: ", cls);
            return null;
        }
        if (cls.isArray()) {
            zu3.v("Can't compute ClassId for array type: ", cls);
            return null;
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            c62 c62Var = new c62(cls.getName());
            return new aq0(c62Var.b(), tj8.a(c62Var.a.g()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return a(declaringClass).d(cv3.e(cls.getSimpleName()));
        }
        c62 c62Var2 = new c62(cls.getName());
        return new aq0(c62Var2.b(), c62Var2.a.g());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String b(Class cls) {
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String strReplace = cls.getName().replace('.', '/');
                strReplace.getClass();
                return strReplace;
            }
            StringBuilder sb = new StringBuilder(hy5.u);
            String strReplace2 = cls.getName().replace('.', '/');
            strReplace2.getClass();
            sb.append(strReplace2);
            sb.append(';');
            return sb.toString();
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return o94.m;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return o94.l;
                }
                break;
        }
        zu3.v("Unsupported primitive type: ", cls);
        return null;
    }

    public static final List c(Type type) {
        type.getClass();
        if (!(type instanceof ParameterizedType)) {
            return lq1.k;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return hn5.Q(new i02(hn5.L(type, hb3.t), hb3.u, ln5.r));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        return ix.d1(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        cls.getClass();
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        systemClassLoader.getClass();
        return systemClassLoader;
    }
}
