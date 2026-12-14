package com.aibrowser.runtime;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yk0 implements jk0 {
    public final /* synthetic */ byte a = 0;
    public final List b;
    public final Member c;
    public final Type d;

    public yk0(Method method, List list) {
        this.c = method;
        this.b = list;
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        this.d = returnType;
    }

    @Override // com.aibrowser.runtime.jk0
    public final List a() {
        byte b = this.a;
        return this.b;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Member b() {
        switch (this.a) {
            case 0:
                return this.c;
            default:
                return null;
        }
    }

    @Override // com.aibrowser.runtime.jk0
    public final boolean c() {
        switch (this.a) {
        }
        return false;
    }

    public final void e(int i) {
        byte b = this.a;
        List list = this.b;
        switch (b) {
            case 0:
                if (list.size() != i) {
                    bv1.c(list.size(), i);
                    break;
                }
                break;
            default:
                if (list.size() != i) {
                    bv1.c(list.size(), i);
                    break;
                }
                break;
        }
    }

    public void f(Object[] objArr) {
        objArr.getClass();
        e(objArr.length);
    }

    public void g(Object obj) {
        if (obj == null || !this.c.getDeclaringClass().isInstance(obj)) {
            lw.n("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // com.aibrowser.runtime.jk0
    public final Type k() {
        byte b = this.a;
        Type type = this.d;
        switch (b) {
            case 0:
                return type;
            default:
                return (Class) type;
        }
    }

    public yk0(Member member, Type type, Type[] typeArr) {
        this.c = member;
        this.d = type;
        this.b = ix.d1(typeArr);
    }
}
