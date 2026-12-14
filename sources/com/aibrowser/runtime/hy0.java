package com.aibrowser.runtime;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hy0 implements wn5 {
    public final k82 k;
    public final ConcurrentHashMap l;

    public hy0(k82 k82Var, byte b) {
        switch (b) {
            case 1:
                this.k = k82Var;
                this.l = new ConcurrentHashMap();
                break;
            default:
                this.k = k82Var;
                this.l = new ConcurrentHashMap();
                break;
        }
    }

    public Object a(Class cls) {
        cls.getClass();
        ConcurrentHashMap concurrentHashMap = this.l;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object objA = this.k.A(cls);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objA);
        return objPutIfAbsent == null ? objA : objPutIfAbsent;
    }

    @Override // com.aibrowser.runtime.wn5
    public zz2 i(gy2 gy2Var) {
        Object objPutIfAbsent;
        Class clsM = hw2.m(gy2Var);
        ConcurrentHashMap concurrentHashMap = this.l;
        Object yi0Var = concurrentHashMap.get(clsM);
        if (yi0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM, (yi0Var = new yi0((zz2) this.k.A(gy2Var))))) != null) {
            yi0Var = objPutIfAbsent;
        }
        return ((yi0) yi0Var).a;
    }
}
