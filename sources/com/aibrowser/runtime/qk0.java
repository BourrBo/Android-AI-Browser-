package com.aibrowser.runtime;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qk0 extends tk0 implements v60 {
    public final Object g;

    public qk0(Field field, boolean z, Object obj) {
        super(field, z, false);
        this.g = obj;
    }

    @Override // com.aibrowser.runtime.tk0, com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        f(objArr);
        ((Field) this.c).set(this.g, ix.J0(objArr));
        return nm6.a;
    }
}
