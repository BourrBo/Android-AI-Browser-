package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh3 {
    public static final ox4 a;

    static {
        Object a65Var;
        try {
            ClassLoader classLoader = jc5.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("com.aibrowser.runtime.ie").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof ox4) {
                        a65Var = (ox4) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof dd1)) {
                    i++;
                }
                a65Var = null;
                break;
            }
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        ox4 zn1Var = (ox4) (a65Var instanceof a65 ? null : a65Var);
        if (zn1Var == null) {
            zn1Var = new zn1(new xx0((byte) 28), (byte) 1);
        }
        a = zn1Var;
    }
}
