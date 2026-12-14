package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ze8 {
    public static final StackTraceElement a(s10 s10Var) {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        a91 a91Var = (a91) s10Var.getClass().getAnnotation(a91.class);
        String str = null;
        if (a91Var == null || a91Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = s10Var.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(s10Var);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? a91Var.l()[iIntValue] : -1;
        oz5 oz5Var = rn7.b;
        oz5 oz5Var2 = rn7.a;
        if (oz5Var == null) {
            try {
                oz5 oz5Var3 = new oz5(Class.class.getDeclaredMethod("getModule", null), s10Var.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), s10Var.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), (byte) 17);
                rn7.b = oz5Var3;
                oz5Var = oz5Var3;
            } catch (Exception unused2) {
                rn7.b = oz5Var2;
                oz5Var = oz5Var2;
            }
        }
        if (oz5Var != oz5Var2 && (method = (Method) oz5Var.l) != null && (objInvoke = method.invoke(s10Var.getClass(), null)) != null && (method2 = (Method) oz5Var.m) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) oz5Var.n;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = a91Var.c();
        } else {
            strC = str + '/' + a91Var.c();
        }
        return new StackTraceElement(strC, a91Var.m(), a91Var.f(), i);
    }
}
