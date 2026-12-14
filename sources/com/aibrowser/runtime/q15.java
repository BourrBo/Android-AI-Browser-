package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q15 extends e25 {
    public final Annotation a;

    public q15(Annotation annotation) {
        annotation.getClass();
        this.a = annotation;
    }

    public final ArrayList b() throws IllegalAccessException, InvocationTargetException {
        Object b25Var;
        Annotation annotation = this.a;
        Method[] declaredMethods = hw2.m(hw2.j(annotation)).getDeclaredMethods();
        declaredMethods.getClass();
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, null);
            objInvoke.getClass();
            cv3 cv3VarE = cv3.e(method.getName());
            Class<?> cls = objInvoke.getClass();
            List list = p15.a;
            if (Enum.class.isAssignableFrom(cls)) {
                b25Var = new f25(cv3VarE, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                b25Var = new s15(cv3VarE, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                b25Var = new t15(cv3VarE, (Object[]) objInvoke);
            } else {
                b25Var = objInvoke instanceof Class ? new b25(cv3VarE, (Class) objInvoke) : new h25(cv3VarE, objInvoke);
            }
            arrayList.add(b25Var);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q15) {
            return this.a == ((q15) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    public final String toString() {
        return q15.class.getName() + ": " + this.a;
    }
}
