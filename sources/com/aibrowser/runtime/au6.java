package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class au6 implements k82 {
    public final /* synthetic */ byte k;

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        switch (this.k) {
            case 0:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("DELETE FROM web_apps");
                try {
                    ab5VarD0.Y();
                    return nm6.a;
                } finally {
                    ab5VarD0.close();
                }
            case 1:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("SELECT * FROM web_apps ORDER BY updatedAt DESC");
                try {
                    int iA = or7.a(ab5VarD1, "id");
                    int iA2 = or7.a(ab5VarD1, "manifestUrl");
                    int iA3 = or7.a(ab5VarD1, "startUrl");
                    int iA4 = or7.a(ab5VarD1, "scopeUrl");
                    int iA5 = or7.a(ab5VarD1, "name");
                    int iA6 = or7.a(ab5VarD1, "shortName");
                    int iA7 = or7.a(ab5VarD1, "displayMode");
                    int iA8 = or7.a(ab5VarD1, "themeColorArgb");
                    int iA9 = or7.a(ab5VarD1, "installedAt");
                    int iA10 = or7.a(ab5VarD1, "updatedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD1.Y()) {
                        arrayList.add(new fu6(ab5VarD1.F(iA), ab5VarD1.F(iA2), ab5VarD1.F(iA3), ab5VarD1.F(iA4), ab5VarD1.F(iA5), ab5VarD1.F(iA6), ab5VarD1.F(iA7), ab5VarD1.isNull(iA8) ? null : Long.valueOf(ab5VarD1.getLong(iA8)), ab5VarD1.getLong(iA9), ab5VarD1.getLong(iA10)));
                        break;
                    }
                    return arrayList;
                } finally {
                    ab5VarD1.close();
                }
            case 2:
                return ((qw6) obj).l;
            case 3:
                return ((qw6) obj).c;
            case 4:
                xw6 xw6Var = (xw6) obj;
                xw6Var.getClass();
                return xw6Var;
            default:
                ((dz6) obj).getClass();
                return Boolean.TRUE;
        }
    }
}
