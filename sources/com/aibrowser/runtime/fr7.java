package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fr7 {
    public static final String a(Constructor constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        parameterTypes.getClass();
        return ix.S0(parameterTypes, "", "<init>(", ")V", hb3.F, 24);
    }

    public static final String b(Field field) {
        String name = field.getName();
        name.getClass();
        StringBuilder sb = new StringBuilder(rv2.a(name));
        sb.append("()");
        Class<?> type = field.getType();
        type.getClass();
        sb.append(p15.b(type));
        return sb.toString();
    }

    public static final String c(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        parameterTypes.getClass();
        sb.append(ix.S0(parameterTypes, "", "(", ")", hb3.G, 24));
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        sb.append(p15.b(returnType));
        return sb.toString();
    }

    public static lq3 d(lq3 lq3Var, dh4 dh4Var, s01 s01Var, g50 g50Var, int i) {
        return lq3Var.y0(new eh4(dh4Var, lr0.p, s01Var, 1.0f, g50Var));
    }
}
