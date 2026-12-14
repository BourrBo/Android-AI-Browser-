package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fn7 {
    public static final wq3 a = new wq3("InvalidModuleNotifier", (byte) 0);

    public static final Type[] a(Constructor constructor) {
        Class declaringClass = constructor.getDeclaringClass();
        Class<?> declaringClass2 = declaringClass.getDeclaringClass();
        if (declaringClass2 == null || Modifier.isStatic(declaringClass.getModifiers())) {
            declaringClass2 = null;
        }
        if (declaringClass2 == null) {
            return b(constructor);
        }
        fe2 fe2Var = new fe2(2);
        fe2Var.a(declaringClass2);
        fe2Var.d(b(constructor));
        ArrayList arrayList = fe2Var.a;
        return (Type[]) arrayList.toArray(new Type[arrayList.size()]);
    }

    public static final Type[] b(Constructor constructor) {
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        if (genericParameterTypes.length == constructor.getParameterTypes().length) {
            Class declaringClass = constructor.getDeclaringClass();
            if (!Modifier.isStatic(declaringClass.getModifiers()) && declaringClass.getDeclaringClass() != null) {
                return (Type[]) ix.D0(1, genericParameterTypes).toArray(new Type[0]);
            }
        }
        return genericParameterTypes;
    }
}
