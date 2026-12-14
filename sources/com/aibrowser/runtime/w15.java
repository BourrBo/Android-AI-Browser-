package com.aibrowser.runtime;

import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w15 extends j92 implements k82 {
    public static final w15 r = new w15(1, d25.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Constructor constructor = (Constructor) obj;
        constructor.getClass();
        return new d25(constructor);
    }
}
