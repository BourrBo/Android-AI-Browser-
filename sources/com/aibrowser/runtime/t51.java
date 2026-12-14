package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t51 extends x26 implements k82 {
    public Object k;
    public Serializable l;
    public Object m;
    public Object n;
    public Iterator o;
    public int p;
    public byte q;
    public final /* synthetic */ o61 r;
    public final /* synthetic */ u51 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t51(o61 o61Var, u51 u51Var, g11 g11Var) {
        super(1, g11Var);
        this.r = o61Var;
        this.s = u51Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((t51) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new t51(this.r, this.s, g11Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x009f->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        yu3 bv3Var;
        i15 i15Var;
        m15 m15Var;
        m15 m15Var2;
        yu3 yu3Var;
        Iterator it;
        yu3 yu3Var2;
        i15 i15Var2;
        m15 m15Var3;
        s51 s51Var;
        m15 m15Var4;
        i15 i15Var3;
        o82 o82Var;
        Object obj2;
        int iHashCode;
        Integer numA;
        Object obj3;
        byte b = this.q;
        u51 u51Var = this.s;
        o61 o61Var = this.r;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            bv3Var = new bv3();
            i15Var = new i15();
            m15Var = new m15();
            this.k = bv3Var;
            this.l = i15Var;
            this.m = m15Var;
            this.n = m15Var;
            this.q = (byte) 1;
            obj = o61Var.h(true, this);
            if (obj != e31Var) {
                m15Var2 = m15Var;
            }
            return e31Var;
        }
        if (b == 1) {
            m15Var = (m15) this.n;
            m15Var2 = (m15) this.m;
            i15Var = (i15) this.l;
            bv3Var = (yu3) this.k;
            et2.M(obj);
        } else {
            if (b == 2) {
                it = this.o;
                s51Var = (s51) this.n;
                m15Var3 = (m15) this.m;
                i15Var2 = (i15) this.l;
                yu3Var2 = (yu3) this.k;
                et2.M(obj);
                while (it.hasNext()) {
                    o82Var = (o82) it.next();
                    this.k = yu3Var2;
                    this.l = i15Var2;
                    this.m = m15Var3;
                    this.n = s51Var;
                    this.o = it;
                    this.q = (byte) 2;
                    if (o82Var.invoke(s51Var, this) == e31Var) {
                        return e31Var;
                    }
                }
                m15Var2 = m15Var3;
                i15Var = i15Var2;
                yu3Var = yu3Var2;
                u51Var.m = null;
                this.k = i15Var;
                this.l = m15Var2;
                this.m = yu3Var;
                this.n = null;
                this.o = null;
                this.q = (byte) 3;
                if (yu3Var.a(this) != e31Var) {
                    m15Var4 = m15Var2;
                    i15Var3 = i15Var;
                    i15Var3.k = true;
                    yu3Var.b(null);
                    obj2 = m15Var4.k;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    js5 js5VarC = o61Var.c();
                    this.k = obj2;
                    this.l = null;
                    this.m = null;
                    this.p = iHashCode;
                    this.q = (byte) 4;
                    numA = js5VarC.a();
                    if (numA != e31Var) {
                        obj = numA;
                        obj3 = obj2;
                    }
                }
                return e31Var;
            }
            if (b == 3) {
                yu3Var = (yu3) this.m;
                m15Var4 = (m15) this.l;
                i15Var3 = (i15) this.k;
                et2.M(obj);
                try {
                    i15Var3.k = true;
                    yu3Var.b(null);
                    obj2 = m15Var4.k;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    js5 js5VarC2 = o61Var.c();
                    this.k = obj2;
                    this.l = null;
                    this.m = null;
                    this.p = iHashCode;
                    this.q = (byte) 4;
                    numA = js5VarC2.a();
                    if (numA != e31Var) {
                        obj = numA;
                        obj3 = obj2;
                    }
                    return e31Var;
                } catch (Throwable th) {
                    yu3Var.b(null);
                    throw th;
                }
            }
            if (b != 4) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iHashCode = this.p;
            obj3 = this.k;
            et2.M(obj);
        }
        return new e51(iHashCode, ((Number) obj).intValue(), obj3);
        m15Var.k = ((e51) obj).b;
        s51 s51Var2 = new s51(bv3Var, i15Var, m15Var2, o61Var);
        List list = (List) u51Var.m;
        if (list != null) {
            it = list.iterator();
            yu3Var2 = bv3Var;
            i15Var2 = i15Var;
            m15Var3 = m15Var2;
            s51Var = s51Var2;
            while (it.hasNext()) {
                o82Var = (o82) it.next();
                this.k = yu3Var2;
                this.l = i15Var2;
                this.m = m15Var3;
                this.n = s51Var;
                this.o = it;
                this.q = (byte) 2;
                if (o82Var.invoke(s51Var, this) == e31Var) {
                    return e31Var;
                }
            }
            m15Var2 = m15Var3;
            i15Var = i15Var2;
            yu3Var = yu3Var2;
        } else {
            yu3Var = bv3Var;
        }
        u51Var.m = null;
        this.k = i15Var;
        this.l = m15Var2;
        this.m = yu3Var;
        this.n = null;
        this.o = null;
        this.q = (byte) 3;
        if (yu3Var.a(this) != e31Var) {
            m15Var4 = m15Var2;
            i15Var3 = i15Var;
            i15Var3.k = true;
            yu3Var.b(null);
            obj2 = m15Var4.k;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            js5 js5VarC3 = o61Var.c();
            this.k = obj2;
            this.l = null;
            this.m = null;
            this.p = iHashCode;
            this.q = (byte) 4;
            numA = js5VarC3.a();
            if (numA != e31Var) {
                obj = numA;
                obj3 = obj2;
                return new e51(iHashCode, ((Number) obj).intValue(), obj3);
            }
        }
        return e31Var;
    }
}
