package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wk0 extends pk0 implements v60 {
    public final boolean f;
    public final Object g;

    /* JADX WARN: Illegal instructions before constructor call */
    public wk0(Method method, boolean z, Object obj) {
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : ix.C0(genericParameterTypes, 1, genericParameterTypes.length)));
        this.f = z;
        this.g = obj;
    }

    @Override // com.aibrowser.runtime.pk0, com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        objArr.getClass();
        e(objArr.length);
        fe2 fe2Var = new fe2(2);
        fe2Var.a(this.g);
        fe2Var.d(objArr);
        ArrayList arrayList = fe2Var.a;
        return h(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
