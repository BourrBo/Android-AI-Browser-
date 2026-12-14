package com.aibrowser.runtime;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wl8 {
    public static o a;

    public static o a() {
        o oVar;
        o oVar2 = a;
        if (oVar2 != null) {
            return oVar2;
        }
        try {
            oVar = new o(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), (byte) 14);
        } catch (NoSuchMethodException unused) {
            oVar = new o(null, null, null, null, (byte) 14);
        }
        a = oVar;
        return oVar;
    }

    public static Boolean b(Class cls) {
        Method method = (Method) a().l;
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(cls, null);
        objInvoke.getClass();
        return (Boolean) objInvoke;
    }
}
