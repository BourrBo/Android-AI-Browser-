package com.aibrowser.runtime;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ai4 extends j92 implements k82 {
    public static final ai4 r = new ai4(1, yk6.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Type type = (Type) obj;
        type.getClass();
        return yk6.d(type);
    }
}
