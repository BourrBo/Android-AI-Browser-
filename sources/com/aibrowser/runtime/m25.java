package com.aibrowser.runtime;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m25 extends i25 {
    public final Object a;

    public m25(Object obj) {
        obj.getClass();
        this.a = obj;
    }

    @Override // com.aibrowser.runtime.i25
    public final Member b() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.a;
        obj.getClass();
        rq2 rq2Var = tl8.a;
        Method method = null;
        if (rq2Var == null) {
            Class<?> cls = obj.getClass();
            try {
                rq2Var = new rq2(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                rq2Var = new rq2(null, null);
            }
            tl8.a = rq2Var;
        }
        Method method2 = rq2Var.b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(obj, null);
            objInvoke.getClass();
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final n25 f() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.a;
        obj.getClass();
        rq2 rq2Var = tl8.a;
        Class cls = null;
        if (rq2Var == null) {
            Class<?> cls2 = obj.getClass();
            try {
                rq2Var = new rq2(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                rq2Var = new rq2(null, null);
            }
            tl8.a = rq2Var;
        }
        Method method = rq2Var.a;
        if (method != null) {
            Object objInvoke = method.invoke(obj, null);
            objInvoke.getClass();
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new c25(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
