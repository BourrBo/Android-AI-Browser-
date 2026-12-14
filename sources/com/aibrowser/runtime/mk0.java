package com.aibrowser.runtime;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mk0 extends pk0 implements v60 {
    public final Object f;

    public mk0(Field field, Object obj) {
        super(field, false);
        this.f = obj;
    }

    @Override // com.aibrowser.runtime.pk0, com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        objArr.getClass();
        e(objArr.length);
        return ((Field) this.c).get(this.f);
    }
}
