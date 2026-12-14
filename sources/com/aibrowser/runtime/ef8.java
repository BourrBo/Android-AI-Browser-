package com.aibrowser.runtime;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ef8 {
    public static Constructor a;

    public static Object a(Object obj, Method method, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = a;
        if (declaredConstructor == null) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            a = declaredConstructor;
        }
        return ((MethodHandles.Lookup) declaredConstructor.newInstance(u16.class, -1)).unreflectSpecial(method, u16.class).bindTo(obj).invokeWithArguments(objArr);
    }
}
