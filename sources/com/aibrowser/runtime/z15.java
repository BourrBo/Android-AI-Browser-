package com.aibrowser.runtime;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z15 extends j92 implements k82 {
    public static final z15 r = new z15(1, j25.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Method method = (Method) obj;
        method.getClass();
        return new j25(method);
    }
}
