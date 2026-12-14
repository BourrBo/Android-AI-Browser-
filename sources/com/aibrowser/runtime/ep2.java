package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ep2 extends yk0 {
    public ep2(Method method) {
        super(method, qp2.V(method.getDeclaringClass()));
    }

    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        objArr.getClass();
        e(objArr.length);
        Object obj = objArr[0];
        Object[] objArrC0 = objArr.length <= 1 ? new Object[0] : ix.C0(objArr, 1, objArr.length);
        return ((Method) this.c).invoke(obj, Arrays.copyOf(objArrC0, objArrC0.length));
    }
}
