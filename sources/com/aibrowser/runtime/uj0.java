package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uj0 {
    public vj0 a(Type type, Annotation[] annotationArr) {
        if (mu7.e(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            lw.r("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
            return null;
        }
        byte b = 0;
        Type typeD = mu7.d(0, (ParameterizedType) type);
        if (mu7.e(typeD) != s55.class) {
            return new fu0(typeD, b);
        }
        if (typeD instanceof ParameterizedType) {
            return new fu0(mu7.d(0, (ParameterizedType) typeD), (byte) 1);
        }
        lw.r("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        return null;
    }
}
