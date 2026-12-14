package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p50 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ s85 l;

    public /* synthetic */ p50(s85 s85Var, byte b) {
        this.k = b;
        this.l = s85Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        s85 s85Var = this.l;
        switch (b) {
            case 0:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0(s85Var.a);
                s85Var.b.A(ab5VarD0);
                try {
                    int iA = or7.a(ab5VarD0, "id");
                    int iA2 = or7.a(ab5VarD0, "url");
                    int iA3 = or7.a(ab5VarD0, "title");
                    int iA4 = or7.a(ab5VarD0, "createdAt");
                    int iA5 = or7.a(ab5VarD0, "updatedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD0.Y()) {
                        arrayList.add(new s50(ab5VarD0.getLong(iA), ab5VarD0.F(iA2), ab5VarD0.F(iA3), ab5VarD0.getLong(iA4), ab5VarD0.getLong(iA5)));
                    }
                    ab5VarD0.close();
                    return arrayList;
                } catch (Throwable th) {
                    ab5VarD0.close();
                    throw th;
                }
            case 1:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0(s85Var.a);
                s85Var.b.A(ab5VarD1);
                try {
                    int iA6 = or7.a(ab5VarD1, "systemId");
                    int iA7 = or7.a(ab5VarD1, "url");
                    int iA8 = or7.a(ab5VarD1, "fileName");
                    int iA9 = or7.a(ab5VarD1, "mimeType");
                    int iA10 = or7.a(ab5VarD1, "status");
                    int iA11 = or7.a(ab5VarD1, "bytesDownloaded");
                    int iA12 = or7.a(ab5VarD1, "totalBytes");
                    int iA13 = or7.a(ab5VarD1, "localUri");
                    int iA14 = or7.a(ab5VarD1, "failureReason");
                    int iA15 = or7.a(ab5VarD1, "createdAt");
                    int iA16 = or7.a(ab5VarD1, "updatedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (ab5VarD1.Y()) {
                        arrayList2.add(new gk1(ab5VarD1.getLong(iA6), ab5VarD1.F(iA7), ab5VarD1.F(iA8), ab5VarD1.isNull(iA9) ? null : ab5VarD1.F(iA9), ab5VarD1.F(iA10), ab5VarD1.getLong(iA11), ab5VarD1.getLong(iA12), ab5VarD1.isNull(iA13) ? null : ab5VarD1.F(iA13), ab5VarD1.isNull(iA14) ? null : Integer.valueOf((int) ab5VarD1.getLong(iA14)), ab5VarD1.getLong(iA15), ab5VarD1.getLong(iA16)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ab5VarD1.close();
                }
            case 2:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ab5 ab5VarD2 = va5Var3.d0(s85Var.a);
                s85Var.b.A(ab5VarD2);
                try {
                    int iA17 = or7.a(ab5VarD2, "id");
                    int iA18 = or7.a(ab5VarD2, "url");
                    int iA19 = or7.a(ab5VarD2, "title");
                    int iA20 = or7.a(ab5VarD2, "lastVisitedAt");
                    int iA21 = or7.a(ab5VarD2, "visitCount");
                    ArrayList arrayList3 = new ArrayList();
                    while (ab5VarD2.Y()) {
                        arrayList3.add(new ze2((int) ab5VarD2.getLong(iA21), ab5VarD2.getLong(iA17), ab5VarD2.getLong(iA20), ab5VarD2.F(iA18), ab5VarD2.F(iA19)));
                    }
                    ab5VarD2.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    ab5VarD2.close();
                    throw th2;
                }
            default:
                ab5 ab5Var = (ab5) obj;
                s85Var.b.A(ab5Var);
                return Integer.valueOf(ab5Var.Y() ? ab5Var.U() : 0);
        }
    }
}
