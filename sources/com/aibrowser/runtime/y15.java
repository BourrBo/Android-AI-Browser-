package com.aibrowser.runtime;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y15 extends j92 implements k82 {
    public static final y15 r = new y15(1, g25.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Field field = (Field) obj;
        field.getClass();
        return new g25(field);
    }
}
