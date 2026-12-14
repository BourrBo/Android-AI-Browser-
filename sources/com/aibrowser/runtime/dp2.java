package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dp2 extends yk0 implements v60 {
    public final Object e;

    public dp2(Method method, Object obj) {
        super(method, lq1.k);
        this.e = obj;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        objArr.getClass();
        e(objArr.length);
        return ((Method) this.c).invoke(this.e, Arrays.copyOf(objArr, objArr.length));
    }
}
