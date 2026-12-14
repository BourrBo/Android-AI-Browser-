package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class da1 extends uj0 {
    public final Executor a;

    public da1(Executor executor) {
        this.a = executor;
    }

    @Override // com.aibrowser.runtime.uj0
    public final vj0 a(Type type, Annotation[] annotationArr) {
        if (mu7.e(type) != tj0.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new ba1(mu7.d(0, (ParameterizedType) type), mu7.h(annotationArr, wt5.class) ? null : this.a, (byte) 0);
        }
        lw.n("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        return null;
    }
}
