package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class l61 extends x26 implements k82 {
    public Object k;
    public byte l;
    public final /* synthetic */ o61 m;
    public final /* synthetic */ u21 n;
    public final /* synthetic */ o82 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l61(o61 o61Var, u21 u21Var, o82 o82Var, g11 g11Var) {
        super(1, g11Var);
        this.m = o61Var;
        this.n = u21Var;
        this.o = o82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((l61) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new l61(this.m, this.n, this.o, g11Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        e51 e51Var;
        Object obj2;
        int iHashCode;
        byte b = this.l;
        o61 o61Var = this.m;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            this.l = (byte) 1;
            obj = o61Var.h(true, this);
            if (obj != e31Var) {
            }
            return e31Var;
        }
        if (b == 1) {
            et2.M(obj);
        } else {
            if (b != 2) {
                if (b != 3) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj3 = this.k;
                et2.M(obj);
                return obj3;
            }
            e51Var = (e51) this.k;
            et2.M(obj);
        }
        obj2 = e51Var.b;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == e51Var.c) {
            lw.r("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
            return null;
        }
        if (!qp2.o(e51Var.b, obj)) {
            this.k = obj;
            this.l = (byte) 3;
            if (o61Var.i(obj, true, this) == e31Var) {
                return e31Var;
            }
        }
        return obj;
        e51Var = (e51) obj;
        gn0 gn0Var = new gn0(this.o, e51Var, null, (byte) 2);
        this.k = e51Var;
        this.l = (byte) 2;
        obj = qp2.o0(this.n, gn0Var, this);
        if (obj != e31Var) {
            obj2 = e51Var.b;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            if (iHashCode == e51Var.c) {
                lw.r("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                return null;
            }
            if (!qp2.o(e51Var.b, obj)) {
                this.k = obj;
                this.l = (byte) 3;
                if (o61Var.i(obj, true, this) == e31Var) {
                }
            }
            return obj;
        }
        return e31Var;
    }
}
