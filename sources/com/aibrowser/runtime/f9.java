package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f9 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ long l;
    public final /* synthetic */ Object m;

    public /* synthetic */ f9(byte b, long j, Object obj) {
        this.k = b;
        this.l = j;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        long j = this.l;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                String str = (String) obj2;
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("UPDATE ai_conversations SET updatedAt = ? WHERE id = ?");
                try {
                    ab5VarD0.c(j, 1);
                    ab5VarD0.u(2, str);
                    ab5VarD0.Y();
                    return nm6Var;
                } finally {
                    ab5VarD0.close();
                }
            case 1:
                String str2 = (String) obj2;
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("UPDATE tabs SET isActive = 1, lastAccessedAt = ? WHERE id = ?");
                try {
                    ab5VarD1.c(j, 1);
                    ab5VarD1.u(2, str2);
                    ab5VarD1.Y();
                    return nm6Var;
                } finally {
                    ab5VarD1.close();
                }
            default:
                zm1.j((zm1) obj, this.l, 0L, 0L, et2.n(((Number) ((uy5) obj2).getValue()).floatValue(), 0.0f, 1.0f), 118);
                return nm6Var;
        }
    }
}
