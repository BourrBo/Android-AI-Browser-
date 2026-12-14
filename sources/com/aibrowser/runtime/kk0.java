package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kk0 extends yk0 implements v60 {
    public final /* synthetic */ byte e;
    public final Object f;

    /* JADX WARN: Illegal instructions before constructor call */
    public kk0(Constructor constructor, Object obj, byte b) {
        this.e = b;
        switch (b) {
            case 1:
                Class declaringClass = constructor.getDeclaringClass();
                declaringClass.getClass();
                super(constructor, declaringClass, fn7.a(constructor));
                this.f = obj;
                break;
            default:
                Class declaringClass2 = constructor.getDeclaringClass();
                declaringClass2.getClass();
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                genericParameterTypes.getClass();
                super(constructor, declaringClass2, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : ix.C0(genericParameterTypes, 1, genericParameterTypes.length - 1)));
                this.f = obj;
                break;
        }
    }

    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        byte b = this.e;
        Object obj = this.f;
        Member member = this.c;
        objArr.getClass();
        switch (b) {
            case 0:
                e(objArr.length);
                fe2 fe2Var = new fe2(3);
                fe2Var.a(obj);
                fe2Var.d(objArr);
                fe2Var.a(null);
                ArrayList arrayList = fe2Var.a;
                return ((Constructor) member).newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                e(objArr.length + 1);
                fe2 fe2Var2 = new fe2(2);
                fe2Var2.a(obj);
                fe2Var2.d(objArr);
                ArrayList arrayList2 = fe2Var2.a;
                return ((Constructor) member).newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
        }
    }
}
