package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mq0 {
    public static final mq0 c = new mq0();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void c(HashMap map, lq0 lq0Var, bd3 bd3Var, Class cls) {
        bd3 bd3Var2 = (bd3) map.get(lq0Var);
        if (bd3Var2 == null || bd3Var == bd3Var2) {
            if (bd3Var2 == null) {
                map.put(lq0Var, bd3Var);
                return;
            }
            return;
        }
        String name = lq0Var.b.getName();
        String name2 = cls.getName();
        String strValueOf = String.valueOf(bd3Var2);
        String strValueOf2 = String.valueOf(bd3Var);
        StringBuilder sbR = ps4.r("Method ", name, " in ", name2, " already declared with different @OnLifecycleEvent value: previous value ");
        sbR.append(strValueOf);
        sbR.append(", new value ");
        sbR.append(strValueOf2);
        throw new IllegalArgumentException(sbR.toString());
    }

    public final kq0 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            kq0 kq0VarA = (kq0) map2.get(superclass);
            if (kq0VarA == null) {
                kq0VarA = a(superclass, null);
            }
            map.putAll(kq0VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            kq0 kq0VarA2 = (kq0) map2.get(cls2);
            if (kq0VarA2 == null) {
                kq0VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : kq0VarA2.b.entrySet()) {
                c(map, (lq0) entry.getKey(), (bd3) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            r44 r44Var = (r44) method.getAnnotation(r44.class);
            if (r44Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!od3.class.isAssignableFrom(parameterTypes[0])) {
                        lw.n("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                bd3 bd3VarValue = r44Var.value();
                if (parameterTypes.length > 1) {
                    if (!bd3.class.isAssignableFrom(parameterTypes[1])) {
                        lw.n("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (bd3VarValue != bd3.ON_ANY) {
                        lw.n("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    lw.n("cannot have more than 2 params");
                    return null;
                }
                c(map, new lq0(method, i), bd3VarValue, cls);
                z = true;
            }
        }
        kq0 kq0Var = new kq0(map);
        map2.put(cls, kq0Var);
        this.b.put(cls, Boolean.valueOf(z));
        return kq0Var;
    }

    public final boolean b(Class cls) {
        HashMap map = this.b;
        Boolean bool = (Boolean) map.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (Method method : declaredMethods) {
                if (((r44) method.getAnnotation(r44.class)) != null) {
                    a(cls, declaredMethods);
                    return true;
                }
            }
            map.put(cls, Boolean.FALSE);
            return false;
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }
}
