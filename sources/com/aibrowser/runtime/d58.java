package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d58 {
    public static void a(v84 v84Var, wc4 wc4Var, ArrayList arrayList, sh0 sh0Var, HashMap map) {
        wc4 wc4VarF;
        for (x84 x84Var : sh0Var.l) {
            if (x84Var instanceof i94) {
                vh0 vh0Var = x84Var.k;
                l94 l94VarI = x84Var.i();
                if (l94VarI != null && (wc4VarF = l94VarI.f()) != null) {
                    for (ci0 ci0Var : wc4VarF.i(ci0.M1)) {
                        String str = ci0Var.k;
                        if (str.startsWith("+")) {
                            Log.d("PdfBox-Android", "font resource for widget was a subsetted font - ignored: ".concat(str));
                        } else {
                            try {
                                if (wc4Var.g(ci0Var) == null) {
                                    ya4 ya4VarG = wc4VarF.g(ci0Var);
                                    ci0 ci0Var2 = ci0.M1;
                                    vh0 vh0Var2 = wc4Var.k;
                                    vh0 vh0VarI0 = vh0Var2.i0(ci0Var2);
                                    if (vh0VarI0 == null) {
                                        vh0VarI0 = new vh0();
                                        vh0Var2.z0(ci0Var2, vh0VarI0);
                                    }
                                    vh0VarI0.A0(ci0Var, ya4VarG);
                                    Log.d("PdfBox-Android", "added font resource to AcroForm from widget for font name " + str);
                                }
                            } catch (IOException unused) {
                                Log.d("PdfBox-Android", "unable to add font to AcroForm for font name ".concat(str));
                            }
                        }
                    }
                }
                vh0 vh0VarI1 = vh0Var.i0(ci0.P3);
                va4 va4VarB = null;
                if (vh0VarI1 != null) {
                    do {
                        ci0 ci0Var3 = ci0.P3;
                        if (!vh0VarI1.k.containsKey(ci0Var3)) {
                            if (map.get(vh0VarI1.v0(ci0.O4)) == null && (va4VarB = uy2.b(v84Var, vh0VarI1, null)) != null) {
                                map.put(va4VarB.c(), va4VarB);
                                break;
                            } else {
                                break;
                                break;
                            }
                        }
                        vh0VarI1 = vh0VarI1.i0(ci0Var3);
                    } while (vh0VarI1 != null);
                    if (va4VarB != null) {
                        arrayList.add(va4VarB);
                    }
                } else {
                    arrayList.add(uy2.b(v84Var, vh0Var, null));
                }
            }
        }
    }

    public static l46 b(va5 va5Var, String str) {
        Map mapB;
        do5 do5Var;
        va5Var.getClass();
        ab5 ab5VarD0 = va5Var.d0("PRAGMA table_info(`" + str + "`)");
        try {
            long j = 0;
            if (ab5VarD0.Y()) {
                int iA = rr7.a(ab5VarD0, "name");
                int iA2 = rr7.a(ab5VarD0, "type");
                int iA3 = rr7.a(ab5VarD0, "notnull");
                int iA4 = rr7.a(ab5VarD0, "pk");
                int iA5 = rr7.a(ab5VarD0, "dflt_value");
                vk3 vk3Var = new vk3();
                do {
                    String strF = ab5VarD0.F(iA);
                    vk3Var.put(strF, new i46(strF, ab5VarD0.F(iA2), ab5VarD0.getLong(iA3) != 0, (int) ab5VarD0.getLong(iA4), ab5VarD0.isNull(iA5) ? null : ab5VarD0.F(iA5), 2));
                } while (ab5VarD0.Y());
                mapB = vk3Var.b();
                a98.a(ab5VarD0, null);
            } else {
                mapB = mq1.k;
                a98.a(ab5VarD0, null);
            }
            ab5 ab5VarD1 = va5Var.d0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iA6 = rr7.a(ab5VarD1, "id");
                int iA7 = rr7.a(ab5VarD1, "seq");
                int iA8 = rr7.a(ab5VarD1, "table");
                int iA9 = rr7.a(ab5VarD1, "on_delete");
                int iA10 = rr7.a(ab5VarD1, "on_update");
                List listA = ps7.a(ab5VarD1);
                ab5VarD1.reset();
                do5 do5Var2 = new do5();
                while (ab5VarD1.Y()) {
                    if (ab5VarD1.getLong(iA7) == j) {
                        int i = (int) ab5VarD1.getLong(iA6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = iA6;
                        ArrayList<p52> arrayList3 = new ArrayList();
                        for (Object obj : listA) {
                            int i3 = iA7;
                            List list = listA;
                            if (((p52) obj).k == i) {
                                arrayList3.add(obj);
                            }
                            iA7 = i3;
                            listA = list;
                        }
                        int i4 = iA7;
                        List list2 = listA;
                        for (p52 p52Var : arrayList3) {
                            arrayList.add(p52Var.m);
                            arrayList2.add(p52Var.n);
                        }
                        do5Var2.add(new j46(ab5VarD1.F(iA8), ab5VarD1.F(iA9), ab5VarD1.F(iA10), arrayList, arrayList2));
                        iA6 = i2;
                        iA7 = i4;
                        listA = list2;
                        j = 0;
                    }
                }
                do5 do5VarB = do5Var2.b();
                a98.a(ab5VarD1, null);
                ab5 ab5VarD2 = va5Var.d0("PRAGMA index_list(`" + str + "`)");
                try {
                    int iA11 = rr7.a(ab5VarD2, "name");
                    int iA12 = rr7.a(ab5VarD2, "origin");
                    int iA13 = rr7.a(ab5VarD2, "unique");
                    if (iA11 == -1 || iA12 == -1 || iA13 == -1) {
                        a98.a(ab5VarD2, null);
                        do5Var = null;
                    } else {
                        do5 do5Var3 = new do5();
                        while (ab5VarD2.Y()) {
                            if ("c".equals(ab5VarD2.F(iA12))) {
                                k46 k46VarB = ps7.b(va5Var, ab5VarD2.F(iA11), ab5VarD2.getLong(iA13) == 1);
                                if (k46VarB == null) {
                                    a98.a(ab5VarD2, null);
                                    do5Var = null;
                                } else {
                                    do5Var3.add(k46VarB);
                                }
                            }
                        }
                        do5 do5VarB2 = do5Var3.b();
                        a98.a(ab5VarD2, null);
                        do5Var = do5VarB2;
                    }
                    return new l46(str, mapB, do5VarB, do5Var);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        a98.a(ab5VarD2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    a98.a(ab5VarD1, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                a98.a(ab5VarD0, th5);
                throw th6;
            }
        }
    }
}
