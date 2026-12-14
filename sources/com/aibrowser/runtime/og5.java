package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class og5 {
    public final x75 a;
    public final g9 b = new g9(9);

    public og5(x75 x75Var) {
        this.a = x75Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int, short] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [int, short] */
    /* JADX WARN: Type inference failed for: r14v1, types: [short] */
    /* JADX WARN: Type inference failed for: r14v2, types: [short] */
    public static Object a(og5 og5Var, sg5 sg5Var, long j, int i, h11 h11Var) {
        lg5 lg5Var;
        long j2;
        og5 og5Var2;
        final ?? r10;
        Object objC;
        if (h11Var instanceof lg5) {
            lg5Var = (lg5) h11Var;
            int i2 = lg5Var.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lg5Var.p = i2 - Integer.MIN_VALUE;
            } else {
                lg5Var = new lg5(og5Var, h11Var);
            }
        } else {
            lg5Var = new lg5(og5Var, h11Var);
        }
        Object obj = lg5Var.n;
        int i3 = lg5Var.p;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (i3 == 0) {
            et2.M(obj);
            lg5Var.k = og5Var;
            lg5Var.l = j;
            lg5Var.m = i;
            lg5Var.p = 1;
            Object objC2 = le8.c(lg5Var, new gl1((Object) og5Var, (Object) sg5Var, (byte) 26), og5Var.a, false, true);
            if (objC2 != e31Var) {
                objC2 = nm6Var;
            }
            if (objC2 != e31Var) {
            }
            return e31Var;
        }
        if (i3 == 1) {
            i = lg5Var.m;
            j = lg5Var.l;
            og5Var = lg5Var.k;
            et2.M(obj);
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            short s = lg5Var.m;
            j2 = lg5Var.l;
            og5Var2 = lg5Var.k;
            et2.M(obj);
            r10 = s;
        }
        lg5Var.k = null;
        lg5Var.l = j2;
        lg5Var.m = r10;
        lg5Var.p = 3;
        objC = le8.c(lg5Var, new k82() { // from class: com.aibrowser.runtime.mg5
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj2) throws Exception {
                short s2 = r10;
                va5 va5Var = (va5) obj2;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("DELETE FROM search_health_samples WHERE id NOT IN (SELECT id FROM search_health_samples ORDER BY recordedAt DESC, id DESC LIMIT ?)");
                try {
                    ab5VarD0.c(s2, 1);
                    ab5VarD0.Y();
                    return nm6.a;
                } finally {
                    ab5VarD0.close();
                }
            }
        }, og5Var2.a, false, true);
        if (objC != e31Var) {
            objC = nm6Var;
        }
        if (objC != e31Var) {
            return e31Var;
        }
        return nm6Var;
        lg5Var.k = og5Var;
        lg5Var.l = j;
        lg5Var.m = i;
        lg5Var.p = 2;
        Object objC3 = le8.c(lg5Var, new te(j, (byte) 9), og5Var.a, false, true);
        if (objC3 != e31Var) {
            objC3 = nm6Var;
        }
        if (objC3 != e31Var) {
            j2 = j;
            og5Var2 = og5Var;
            r10 = i;
            lg5Var.k = null;
            lg5Var.l = j2;
            lg5Var.m = r10;
            lg5Var.p = 3;
            objC = le8.c(lg5Var, new k82() { // from class: com.aibrowser.runtime.mg5
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj2) throws Exception {
                    short s2 = r10;
                    va5 va5Var = (va5) obj2;
                    va5Var.getClass();
                    ab5 ab5VarD0 = va5Var.d0("DELETE FROM search_health_samples WHERE id NOT IN (SELECT id FROM search_health_samples ORDER BY recordedAt DESC, id DESC LIMIT ?)");
                    try {
                        ab5VarD0.c(s2, 1);
                        ab5VarD0.Y();
                        return nm6.a;
                    } finally {
                        ab5VarD0.close();
                    }
                }
            }, og5Var2.a, false, true);
            if (objC != e31Var) {
                objC = nm6Var;
            }
            if (objC != e31Var) {
                return nm6Var;
            }
        }
        return e31Var;
    }
}
