package com.aibrowser.runtime;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n15 extends gs0 {
    public final gy2 b;
    public final tw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n15(gy2 gy2Var, zz2 zz2Var) {
        super(zz2Var);
        zz2Var.getClass();
        this.b = gy2Var;
        nn5 nn5VarD = zz2Var.d();
        nn5VarD.getClass();
        this.c = new tw(nn5VarD, (byte) 0);
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.h0
    public final int f(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // com.aibrowser.runtime.h0
    public final Iterator g(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return new x0(objArr);
    }

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return objArr.length;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        throw null;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object l(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) hw2.m(this.b), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }

    @Override // com.aibrowser.runtime.gs0
    public final void m(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
