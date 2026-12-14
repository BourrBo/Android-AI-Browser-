package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d25 extends i25 implements ts2 {
    public final Constructor a;

    public d25(Constructor constructor) {
        this.a = constructor;
    }

    @Override // com.aibrowser.runtime.i25
    public final Member b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.ts2
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new o25(typeVariable));
        }
        return arrayList;
    }
}
