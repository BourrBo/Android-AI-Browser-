package com.aibrowser.runtime;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y14 extends rz6 implements gi2 {
    public final Object d;

    public y14(Object obj) {
        super("com.aibrowser.runtime.gi2", (byte) 1);
        this.d = obj;
    }

    public static gi2 g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.aibrowser.runtime.gi2");
        return iInterfaceQueryLocalInterface instanceof gi2 ? (gi2) iInterfaceQueryLocalInterface : new ul7(iBinder, "com.aibrowser.runtime.gi2", (byte) 1);
    }

    public static Object h(gi2 gi2Var) {
        if (gi2Var instanceof y14) {
            return ((y14) gi2Var).d;
        }
        IBinder iBinderAsBinder = gi2Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            lw.n(ps4.h(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
            return null;
        }
        ip2.i(field);
        if (field.isAccessible()) {
            lw.n("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
