package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h30 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ String l;

    public /* synthetic */ h30(String str, byte b) {
        this.k = b;
        this.l = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        boolean z = false;
        z = false;
        Object ze2Var = null;
        nm6 nm6Var = nm6.a;
        String str = this.l;
        switch (b) {
            case 0:
                um5 um5Var = (um5) obj;
                sm5.l(um5Var, 1);
                sm5.m(um5Var, str);
                return nm6Var;
            case 1:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("DELETE FROM bookmarks WHERE url = ?");
                try {
                    ab5VarD0.u(1, str);
                    ab5VarD0.Y();
                    return nm6Var;
                } finally {
                    ab5VarD0.close();
                }
            case 2:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("SELECT * FROM bookmarks WHERE url = ? LIMIT 1");
                try {
                    ab5VarD1.u(1, str);
                    return ab5VarD1.Y() ? new s50(ab5VarD1.getLong(or7.a(ab5VarD1, "id")), ab5VarD1.F(or7.a(ab5VarD1, "url")), ab5VarD1.F(or7.a(ab5VarD1, "title")), ab5VarD1.getLong(or7.a(ab5VarD1, "createdAt")), ab5VarD1.getLong(or7.a(ab5VarD1, "updatedAt"))) : null;
                } finally {
                    ab5VarD1.close();
                }
            case 3:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ab5 ab5VarD2 = va5Var3.d0("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE url = ?)");
                try {
                    ab5VarD2.u(1, str);
                    if (ab5VarD2.Y() && ((int) ab5VarD2.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    ab5VarD2.close();
                }
            case 4:
                sm5.g((um5) obj, str);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                sm5.m((um5) obj, str);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                ab5 ab5VarD3 = va5Var4.d0("SELECT * FROM history WHERE url = ? LIMIT 1");
                try {
                    ab5VarD3.u(1, str);
                    int iA = or7.a(ab5VarD3, "id");
                    int iA2 = or7.a(ab5VarD3, "url");
                    int iA3 = or7.a(ab5VarD3, "title");
                    int iA4 = or7.a(ab5VarD3, "lastVisitedAt");
                    int iA5 = or7.a(ab5VarD3, "visitCount");
                    if (ab5VarD3.Y()) {
                        ze2Var = new ze2((int) ab5VarD3.getLong(iA5), ab5VarD3.getLong(iA), ab5VarD3.getLong(iA4), ab5VarD3.F(iA2), ab5VarD3.F(iA3));
                    }
                    return ze2Var;
                } finally {
                    ab5VarD3.close();
                }
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                um5 um5Var2 = (um5) obj;
                um5Var2.getClass();
                sm5.g(um5Var2, str);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                um5 um5Var3 = (um5) obj;
                sm5.g(um5Var3, str);
                sm5.n(um5Var3, 5);
                return nm6Var;
            case lo8.a /* 9 */:
                um5 um5Var4 = (um5) obj;
                sm5.g(um5Var4, str);
                sm5.n(um5Var4, 5);
                return nm6Var;
            case lo8.b /* 10 */:
                um5 um5Var5 = (um5) obj;
                sm5.m(um5Var5, str);
                tm5 tm5Var = rm5.u;
                yz2 yz2Var = sm5.a[11];
                Float fValueOf = Float.valueOf(0.0f);
                tm5Var.getClass();
                um5Var5.a(tm5Var, fValueOf);
                return nm6Var;
            case 11:
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                ab5 ab5VarD4 = va5Var5.d0("SELECT * FROM offline_pages WHERE id = ? LIMIT 1");
                try {
                    ab5VarD4.u(1, str);
                    return ab5VarD4.Y() ? new q24(ab5VarD4.F(or7.a(ab5VarD4, "id")), ab5VarD4.F(or7.a(ab5VarD4, "url")), ab5VarD4.F(or7.a(ab5VarD4, "title")), ab5VarD4.F(or7.a(ab5VarD4, "archivePath")), ab5VarD4.getLong(or7.a(ab5VarD4, "sizeBytes")), ab5VarD4.getLong(or7.a(ab5VarD4, "createdAt"))) : null;
                } finally {
                    ab5VarD4.close();
                }
            case lo8.c /* 12 */:
                va5 va5Var6 = (va5) obj;
                va5Var6.getClass();
                ab5 ab5VarD5 = va5Var6.d0("DELETE FROM offline_pages WHERE id = ?");
                try {
                    ab5VarD5.u(1, str);
                    ab5VarD5.Y();
                    return nm6Var;
                } finally {
                    ab5VarD5.close();
                }
            case 13:
                va5 va5Var7 = (va5) obj;
                va5Var7.getClass();
                ab5 ab5VarD6 = va5Var7.d0("SELECT * FROM passwords WHERE origin = ? ORDER BY updatedAt DESC");
                try {
                    ab5VarD6.u(1, str);
                    int iA6 = or7.a(ab5VarD6, "id");
                    int iA7 = or7.a(ab5VarD6, "origin");
                    int iA8 = or7.a(ab5VarD6, "username");
                    int iA9 = or7.a(ab5VarD6, "ciphertext");
                    int iA10 = or7.a(ab5VarD6, "initializationVector");
                    int iA11 = or7.a(ab5VarD6, "createdAt");
                    int iA12 = or7.a(ab5VarD6, "updatedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ab5VarD6.Y()) {
                        arrayList.add(new dj4(ab5VarD6.getLong(iA6), ab5VarD6.F(iA7), ab5VarD6.F(iA8), ab5VarD6.getBlob(iA9), ab5VarD6.getBlob(iA10), ab5VarD6.getLong(iA11), ab5VarD6.getLong(iA12)));
                    }
                    ab5VarD6.close();
                    return arrayList;
                } catch (Throwable th) {
                    ab5VarD6.close();
                    throw th;
                }
            case 14:
                va5 va5Var8 = (va5) obj;
                va5Var8.getClass();
                ab5 ab5VarD7 = va5Var8.d0("DELETE FROM search_connectors WHERE id = ?");
                try {
                    ab5VarD7.u(1, str);
                    ab5VarD7.Y();
                    return nm6Var;
                } finally {
                    ab5VarD7.close();
                }
            case xb8.e /* 15 */:
                va5 va5Var9 = (va5) obj;
                va5Var9.getClass();
                ab5 ab5VarD8 = va5Var9.d0("SELECT * FROM search_history WHERE query = ? LIMIT 1");
                try {
                    ab5VarD8.u(1, str);
                    int iA13 = or7.a(ab5VarD8, "id");
                    int iA14 = or7.a(ab5VarD8, "query");
                    int iA15 = or7.a(ab5VarD8, "searchedAt");
                    if (ab5VarD8.Y()) {
                        ze2Var = new xg5(ab5VarD8.getLong(iA13), ab5VarD8.getLong(iA15), ab5VarD8.F(iA14));
                    }
                    return ze2Var;
                } finally {
                    ab5VarD8.close();
                }
            case 16:
                va5 va5Var10 = (va5) obj;
                va5Var10.getClass();
                ab5 ab5VarD9 = va5Var10.d0("DELETE FROM search_workspaces WHERE id = ?");
                try {
                    ab5VarD9.u(1, str);
                    ab5VarD9.Y();
                    return nm6Var;
                } finally {
                    ab5VarD9.close();
                }
            case 17:
                String str2 = (String) obj;
                str2.getClass();
                if (j06.o0(str2)) {
                    return str2.length() < str.length() ? str : str2;
                }
                return str.concat(str2);
            case 18:
                va5 va5Var11 = (va5) obj;
                va5Var11.getClass();
                ab5 ab5VarD10 = va5Var11.d0("SELECT * FROM tabs WHERE id = ? LIMIT 1");
                try {
                    ab5VarD10.u(1, str);
                    int iA16 = or7.a(ab5VarD10, "id");
                    int iA17 = or7.a(ab5VarD10, "url");
                    int iA18 = or7.a(ab5VarD10, "title");
                    int iA19 = or7.a(ab5VarD10, "position");
                    int iA20 = or7.a(ab5VarD10, "groupId");
                    int iA21 = or7.a(ab5VarD10, "isPinned");
                    int iA22 = or7.a(ab5VarD10, "isActive");
                    int iA23 = or7.a(ab5VarD10, "createdAt");
                    int iA24 = or7.a(ab5VarD10, "lastAccessedAt");
                    if (ab5VarD10.Y()) {
                        ze2Var = new f46(ab5VarD10.F(iA16), ab5VarD10.F(iA17), ab5VarD10.F(iA18), (int) ab5VarD10.getLong(iA19), ab5VarD10.isNull(iA20) ? null : ab5VarD10.F(iA20), ((int) ab5VarD10.getLong(iA21)) != 0, ((int) ab5VarD10.getLong(iA22)) != 0, ab5VarD10.getLong(iA23), ab5VarD10.getLong(iA24));
                    }
                    return ze2Var;
                } finally {
                    ab5VarD10.close();
                }
            case 19:
                va5 va5Var12 = (va5) obj;
                va5Var12.getClass();
                ab5 ab5VarD11 = va5Var12.d0("SELECT COUNT(*) FROM tabs WHERE groupId = ?");
                try {
                    ab5VarD11.u(1, str);
                    return Integer.valueOf(ab5VarD11.Y() ? (int) ab5VarD11.getLong(0) : 0);
                } finally {
                    ab5VarD11.close();
                }
            case 20:
                va5 va5Var13 = (va5) obj;
                va5Var13.getClass();
                ab5 ab5VarD12 = va5Var13.d0("DELETE FROM tabs WHERE id = ?");
                try {
                    ab5VarD12.u(1, str);
                    ab5VarD12.Y();
                    return nm6Var;
                } finally {
                    ab5VarD12.close();
                }
            case 21:
                va5 va5Var14 = (va5) obj;
                va5Var14.getClass();
                ab5 ab5VarD13 = va5Var14.d0("SELECT * FROM tab_groups WHERE id = ? LIMIT 1");
                try {
                    ab5VarD13.u(1, str);
                    int iA25 = or7.a(ab5VarD13, "id");
                    int iA26 = or7.a(ab5VarD13, "name");
                    int iA27 = or7.a(ab5VarD13, "colorArgb");
                    int iA28 = or7.a(ab5VarD13, "position");
                    int iA29 = or7.a(ab5VarD13, "createdAt");
                    if (ab5VarD13.Y()) {
                        ze2Var = new h46((int) ab5VarD13.getLong(iA28), ab5VarD13.getLong(iA27), ab5VarD13.getLong(iA29), ab5VarD13.F(iA25), ab5VarD13.F(iA26));
                    }
                    return ze2Var;
                } finally {
                    ab5VarD13.close();
                }
            case 22:
                va5 va5Var15 = (va5) obj;
                va5Var15.getClass();
                ab5 ab5VarD14 = va5Var15.d0("SELECT * FROM tab_groups WHERE name = ? ORDER BY createdAt DESC LIMIT 1");
                try {
                    ab5VarD14.u(1, str);
                    int iA30 = or7.a(ab5VarD14, "id");
                    int iA31 = or7.a(ab5VarD14, "name");
                    int iA32 = or7.a(ab5VarD14, "colorArgb");
                    int iA33 = or7.a(ab5VarD14, "position");
                    int iA34 = or7.a(ab5VarD14, "createdAt");
                    if (ab5VarD14.Y()) {
                        ze2Var = new h46((int) ab5VarD14.getLong(iA33), ab5VarD14.getLong(iA32), ab5VarD14.getLong(iA34), ab5VarD14.F(iA30), ab5VarD14.F(iA31));
                    }
                    return ze2Var;
                } finally {
                    ab5VarD14.close();
                }
            case 23:
                va5 va5Var16 = (va5) obj;
                va5Var16.getClass();
                ab5 ab5VarD15 = va5Var16.d0("DELETE FROM tab_groups WHERE id = ?");
                try {
                    ab5VarD15.u(1, str);
                    ab5VarD15.Y();
                    return nm6Var;
                } finally {
                    ab5VarD15.close();
                }
            case 24:
                va5 va5Var17 = (va5) obj;
                va5Var17.getClass();
                ab5 ab5VarD16 = va5Var17.d0("SELECT * FROM web_apps WHERE manifestUrl = ? LIMIT 1");
                try {
                    ab5VarD16.u(1, str);
                    int iA35 = or7.a(ab5VarD16, "id");
                    int iA36 = or7.a(ab5VarD16, "manifestUrl");
                    int iA37 = or7.a(ab5VarD16, "startUrl");
                    int iA38 = or7.a(ab5VarD16, "scopeUrl");
                    int iA39 = or7.a(ab5VarD16, "name");
                    int iA40 = or7.a(ab5VarD16, "shortName");
                    int iA41 = or7.a(ab5VarD16, "displayMode");
                    int iA42 = or7.a(ab5VarD16, "themeColorArgb");
                    int iA43 = or7.a(ab5VarD16, "installedAt");
                    int iA44 = or7.a(ab5VarD16, "updatedAt");
                    if (ab5VarD16.Y()) {
                        ze2Var = new fu6(ab5VarD16.F(iA35), ab5VarD16.F(iA36), ab5VarD16.F(iA37), ab5VarD16.F(iA38), ab5VarD16.F(iA39), ab5VarD16.F(iA40), ab5VarD16.F(iA41), ab5VarD16.isNull(iA42) ? null : Long.valueOf(ab5VarD16.getLong(iA42)), ab5VarD16.getLong(iA43), ab5VarD16.getLong(iA44));
                    }
                    return ze2Var;
                } finally {
                    ab5VarD16.close();
                }
            default:
                va5 va5Var18 = (va5) obj;
                va5Var18.getClass();
                ab5 ab5VarD17 = va5Var18.d0("DELETE FROM web_apps WHERE id = ?");
                try {
                    ab5VarD17.u(1, str);
                    ab5VarD17.Y();
                    return nm6Var;
                } finally {
                    ab5VarD17.close();
                }
        }
    }
}
