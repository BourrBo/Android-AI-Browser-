package com.aibrowser.runtime;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jd6 implements jk0 {
    public static final jd6 a = new jd6();

    @Override // com.aibrowser.runtime.jk0
    public final List a() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Member b() {
        return null;
    }

    @Override // com.aibrowser.runtime.jk0
    public final boolean c() {
        return false;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        objArr.getClass();
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // com.aibrowser.runtime.jk0
    public final Type k() {
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }
}
