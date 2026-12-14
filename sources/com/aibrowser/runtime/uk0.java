package com.aibrowser.runtime;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uk0 extends pk0 implements v60 {
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk0(Method method, Object obj) {
        super(method, false, 4);
        method.getClass();
        this.f = obj;
    }

    @Override // com.aibrowser.runtime.pk0, com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        objArr.getClass();
        e(objArr.length);
        return h(this.f, objArr);
    }
}
