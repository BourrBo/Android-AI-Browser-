package com.aibrowser.runtime;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mc5 {
    public static final List a = qp2.W(Application.class, ac5.class);
    public static final List b = qp2.V(ac5.class);

    public static final Constructor c(Class cls, List list) {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listD1 = ix.d1(parameterTypes);
            if (list.equals(listD1)) {
                return constructor;
            }
            if (list.size() == listD1.size() && listD1.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final gs6 d(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (gs6) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            zu3.k("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            zu3.l("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }
}
