package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u62 {
    public static final tr5 b = new tr5(0);
    public final /* synthetic */ a72 a;

    public u62(a72 a72Var) {
        this.a = a72Var;
    }

    public static Class a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        tr5 tr5Var = b;
        tr5 tr5Var2 = (tr5) tr5Var.get(classLoader);
        if (tr5Var2 == null) {
            tr5Var2 = new tr5(0);
            tr5Var.put(classLoader, tr5Var2);
        }
        Class cls = (Class) tr5Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        tr5Var2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e) {
            throw new lu0(ps4.l("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new lu0(ps4.l("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }
}
