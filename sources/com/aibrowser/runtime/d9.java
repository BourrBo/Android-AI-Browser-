package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d9 extends x26 implements o82 {
    public final /* synthetic */ byte k = 0;
    public Object l;
    public byte m;
    public Object n;
    public Object o;
    public Object p;
    public /* synthetic */ Object q;
    public Object r;
    public final /* synthetic */ Object s;
    public Object t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(e9 e9Var, String str, y8 y8Var, ArrayList arrayList, g11 g11Var) {
        super(2, g11Var);
        this.o = e9Var;
        this.q = str;
        this.s = y8Var;
        this.u = arrayList;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.s;
        switch (b) {
            case 0:
                d9 d9Var = new d9((e9) this.o, (String) this.q, (y8) obj2, (ArrayList) this.u, g11Var);
                d9Var.l = obj;
                return d9Var;
            default:
                d9 d9Var2 = new d9((qu3) this.r, (wu3) obj2, (o82) this.t, this.u, g11Var);
                d9Var2.q = obj;
                return d9Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((d9) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x017e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0182 A[LOOP:2: B:72:0x0182->B:95:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:74:0x018f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.aibrowser.runtime.yu3, java.lang.Object] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object a65Var;
        Throwable thA;
        Object value;
        Object value2;
        y8 y8Var;
        String message;
        String str;
        Object objE;
        ArrayList arrayList;
        y8 y8Var2;
        tu3 tu3Var;
        yu3 yu3Var;
        o82 o82Var;
        Object obj2;
        tu3 tu3Var2;
        wu3 wu3Var;
        Object objInvoke;
        yu3 yu3Var2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        byte b = this.k;
        ?? r2 = this.u;
        Object obj3 = e31.k;
        Object obj4 = this.s;
        switch (b) {
            case 0:
                e9 e9Var = (e9) this.o;
                xy5 xy5Var = e9Var.f;
                byte b2 = this.m;
                nm6 nm6Var = nm6.a;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            ArrayList arrayList2 = (ArrayList) this.t;
                            y8Var2 = (y8) this.r;
                            str = (String) this.p;
                            e9 e9Var2 = (e9) this.n;
                            et2.M(obj);
                            arrayList = arrayList2;
                            e9Var = e9Var2;
                            objE = obj;
                        } else {
                            if (b2 != 2) {
                                lw.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            et2.M(obj);
                        }
                        a65Var = nm6Var;
                        thA = b65.a(a65Var);
                        if (thA != null) {
                            if (!(thA instanceof CancellationException)) {
                                throw thA;
                            }
                            do {
                                value2 = xy5Var.getValue();
                                y8Var = (y8) value2;
                                message = thA.getMessage();
                                if (message == null) {
                                    message = "The AI request could not be completed.";
                                }
                            } while (!xy5Var.h(value2, y8.a(y8Var, null, null, null, null, null, false, message, 127)));
                        }
                        do {
                            value = xy5Var.getValue();
                        } while (!xy5Var.h(value, y8.a((y8) value, null, null, null, null, null, false, null, 191)));
                        return nm6Var;
                    }
                    et2.M(obj);
                    str = (String) this.q;
                    y8 y8Var3 = (y8) obj4;
                    ArrayList arrayList3 = (ArrayList) r2;
                    this.l = null;
                    this.n = e9Var;
                    this.p = str;
                    this.r = y8Var3;
                    this.t = arrayList3;
                    this.m = (byte) 1;
                    objE = e9Var.e(str, y8Var3, this);
                    if (objE == obj3) {
                        return obj3;
                    }
                    arrayList = arrayList3;
                    y8Var2 = y8Var3;
                    String str2 = str;
                    sj3 sj3Var = e9Var.b;
                    s9 s9Var = new s9(y8Var2.d, str2, arrayList, y8Var2.c, null, 16);
                    sj3Var.getClass();
                    d45 d45Var = new d45(new b0(s9Var, sj3Var, null, (byte) 5), (byte) 26);
                    c9 c9Var = new c9(e9Var, (String) objE, (byte) 0);
                    this.l = null;
                    this.n = null;
                    this.p = null;
                    this.r = null;
                    this.t = null;
                    this.m = (byte) 2;
                    if (d45Var.f0(c9Var, this) == obj3) {
                        return obj3;
                    }
                    a65Var = nm6Var;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                thA = b65.a(a65Var);
                if (thA != null) {
                    if (!(thA instanceof CancellationException)) {
                        throw thA;
                    }
                    do {
                        value2 = xy5Var.getValue();
                        y8Var = (y8) value2;
                        message = thA.getMessage();
                        if (message == null) {
                            message = "The AI request could not be completed.";
                        }
                    } while (!xy5Var.h(value2, y8.a(y8Var, null, null, null, null, null, false, message, 127)));
                }
                do {
                    value = xy5Var.getValue();
                } while (!xy5Var.h(value, y8.a((y8) value, null, null, null, null, null, false, null, 191)));
                return nm6Var;
            default:
                wu3 wu3Var2 = (wu3) obj4;
                byte b3 = this.m;
                try {
                    try {
                        if (b3 == 0) {
                            et2.M(obj);
                            d31 d31Var = (d31) this.q;
                            qu3 qu3Var = (qu3) this.r;
                            s21 s21VarB0 = d31Var.w().b0(lr0.G);
                            s21VarB0.getClass();
                            tu3 tu3Var3 = new tu3(qu3Var, (bt2) s21VarB0);
                            wu3Var2.a(tu3Var3);
                            bv3 bv3Var = wu3Var2.b;
                            o82 o82Var2 = (o82) this.t;
                            this.q = tu3Var3;
                            this.n = bv3Var;
                            this.l = o82Var2;
                            this.o = r2;
                            this.p = wu3Var2;
                            this.m = (byte) 1;
                            if (bv3Var.a(this) == obj3) {
                                return obj3;
                            }
                            tu3Var = tu3Var3;
                            yu3Var = bv3Var;
                            o82Var = o82Var2;
                            obj2 = r2;
                        } else {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    lw.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                wu3Var = (wu3) this.l;
                                yu3Var2 = (yu3) this.n;
                                tu3Var2 = (tu3) this.q;
                                try {
                                    et2.M(obj);
                                    objInvoke = obj;
                                    atomicReference2 = wu3Var.a;
                                    while (!atomicReference2.compareAndSet(tu3Var2, null) && atomicReference2.get() == tu3Var2) {
                                    }
                                    yu3Var2.b(null);
                                    return objInvoke;
                                } catch (Throwable th2) {
                                    th = th2;
                                    atomicReference = wu3Var.a;
                                    while (!atomicReference.compareAndSet(tu3Var2, null) && atomicReference.get() == tu3Var2) {
                                    }
                                    throw th;
                                }
                            }
                            wu3Var2 = (wu3) this.p;
                            Object obj5 = this.o;
                            o82 o82Var3 = (o82) this.l;
                            yu3Var = (yu3) this.n;
                            tu3Var = (tu3) this.q;
                            et2.M(obj);
                            o82Var = o82Var3;
                            obj2 = obj5;
                        }
                        this.q = tu3Var;
                        this.n = yu3Var;
                        this.l = wu3Var2;
                        this.o = null;
                        this.p = null;
                        this.m = (byte) 2;
                        objInvoke = o82Var.invoke(obj2, this);
                        if (objInvoke == obj3) {
                            return obj3;
                        }
                        yu3Var2 = yu3Var;
                        tu3Var2 = tu3Var;
                        wu3Var = wu3Var2;
                        atomicReference2 = wu3Var.a;
                        while (!atomicReference2.compareAndSet(tu3Var2, null)) {
                        }
                        yu3Var2.b(null);
                        return objInvoke;
                    } catch (Throwable th3) {
                        th = th3;
                        tu3Var2 = tu3Var;
                        wu3Var = wu3Var2;
                        atomicReference = wu3Var.a;
                        while (!atomicReference.compareAndSet(tu3Var2, null)) {
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    r2.b(null);
                    throw th4;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(qu3 qu3Var, wu3 wu3Var, o82 o82Var, Object obj, g11 g11Var) {
        super(2, g11Var);
        this.r = qu3Var;
        this.s = wu3Var;
        this.t = o82Var;
        this.u = obj;
    }
}
