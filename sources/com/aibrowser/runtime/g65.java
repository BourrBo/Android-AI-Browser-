package com.aibrowser.runtime;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g65 implements InvocationHandler {
    public final Object[] a = new Object[0];
    public final /* synthetic */ h65 b;

    public g65(h65 h65Var) {
        this.b = h65Var;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0068 A[SYNTHETIC] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        xh2 xh2VarB;
        Object obj2;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.a;
        }
        Object[] objArr2 = objArr;
        vj8 vj8Var = in4.b;
        if (vj8Var.r(method)) {
            return vj8Var.q(obj, method, objArr2);
        }
        h65 h65Var = this.b;
        while (true) {
            Object objPutIfAbsent = h65Var.a.get(method);
            if (!(objPutIfAbsent instanceof xh2)) {
                if (objPutIfAbsent != null) {
                    synchronized (objPutIfAbsent) {
                        obj2 = h65Var.a.get(method);
                        if (obj2 == null) {
                            xh2VarB = (xh2) obj2;
                            break;
                        }
                    }
                } else {
                    Object obj3 = new Object();
                    synchronized (obj3) {
                        try {
                            objPutIfAbsent = h65Var.a.putIfAbsent(method, obj3);
                            if (objPutIfAbsent != null) {
                                synchronized (objPutIfAbsent) {
                                    try {
                                        obj2 = h65Var.a.get(method);
                                        if (obj2 == null) {
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                xh2VarB = (xh2) obj2;
                                break;
                            }
                            try {
                                xh2VarB = xh2.b(h65Var, method);
                                h65Var.a.put(method, xh2VarB);
                                break;
                            } catch (Throwable th2) {
                                h65Var.a.remove(method);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } else {
                xh2VarB = (xh2) objPutIfAbsent;
                break;
            }
        }
        return xh2VarB.a(new p34(xh2VarB.a, obj, objArr2, xh2VarB.b, xh2VarB.c), objArr2);
    }
}
