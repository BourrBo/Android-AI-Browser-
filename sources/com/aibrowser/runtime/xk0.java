package com.aibrowser.runtime;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xk0 extends pk0 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xk0(byte b, int i, Method method, boolean z) {
        super(method, z, i);
        this.f = b;
    }

    @Override // com.aibrowser.runtime.pk0, com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        byte b = this.f;
        objArr.getClass();
        switch (b) {
            case 0:
                e(objArr.length);
                return h(objArr[0], objArr.length <= 1 ? new Object[0] : ix.C0(objArr, 1, objArr.length));
            case 1:
                e(objArr.length);
                g(ix.K0(objArr));
                return h(null, objArr.length <= 1 ? new Object[0] : ix.C0(objArr, 1, objArr.length));
            default:
                e(objArr.length);
                return h(null, objArr);
        }
    }
}
