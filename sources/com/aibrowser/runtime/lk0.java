package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lk0 extends yk0 {
    public final /* synthetic */ byte e;

    /* JADX WARN: Illegal instructions before constructor call */
    public lk0(Constructor constructor, byte b) {
        this.e = b;
        switch (b) {
            case 1:
                Class declaringClass = constructor.getDeclaringClass();
                declaringClass.getClass();
                super(constructor, declaringClass, fn7.a(constructor));
                break;
            default:
                Class declaringClass2 = constructor.getDeclaringClass();
                declaringClass2.getClass();
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                genericParameterTypes.getClass();
                super(constructor, declaringClass2, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : ix.C0(genericParameterTypes, 0, genericParameterTypes.length - 1)));
                break;
        }
    }

    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        byte b = this.e;
        Member member = this.c;
        objArr.getClass();
        switch (b) {
            case 0:
                e(objArr.length);
                fe2 fe2Var = new fe2(2);
                fe2Var.d(objArr);
                fe2Var.a(null);
                ArrayList arrayList = fe2Var.a;
                return ((Constructor) member).newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                e(objArr.length);
                return ((Constructor) member).newInstance(Arrays.copyOf(objArr, objArr.length));
        }
    }
}
