package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ps7 {
    public static final wq3 a = new wq3("ResolutionAnchorProvider", (byte) 0);

    public static final List a(ab5 ab5Var) {
        int iA = rr7.a(ab5Var, "id");
        int iA2 = rr7.a(ab5Var, "seq");
        int iA3 = rr7.a(ab5Var, "from");
        int iA4 = rr7.a(ab5Var, "to");
        df3 df3VarF = qp2.F();
        while (ab5Var.Y()) {
            df3VarF.add(new p52((int) ab5Var.getLong(iA), (int) ab5Var.getLong(iA2), ab5Var.F(iA3), ab5Var.F(iA4)));
        }
        return is0.c1(qp2.t(df3VarF));
    }

    public static final k46 b(va5 va5Var, String str, boolean z) {
        ab5 ab5VarD0 = va5Var.d0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iA = rr7.a(ab5VarD0, "seqno");
            int iA2 = rr7.a(ab5VarD0, "cid");
            int iA3 = rr7.a(ab5VarD0, "name");
            int iA4 = rr7.a(ab5VarD0, "desc");
            if (iA != -1 && iA2 != -1 && iA3 != -1 && iA4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (ab5VarD0.Y()) {
                    if (((int) ab5VarD0.getLong(iA2)) >= 0) {
                        int i = (int) ab5VarD0.getLong(iA);
                        String strF = ab5VarD0.F(iA3);
                        String str2 = ab5VarD0.getLong(iA4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strF);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listD1 = is0.d1(linkedHashMap.entrySet(), new j31((byte) 21));
                ArrayList arrayList = new ArrayList(js0.p0(listD1, 10));
                Iterator it = listD1.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listJ1 = is0.j1(arrayList);
                List listD2 = is0.d1(linkedHashMap2.entrySet(), new j31((byte) 22));
                ArrayList arrayList2 = new ArrayList(js0.p0(listD2, 10));
                Iterator it2 = listD2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                k46 k46Var = new k46(str, z, listJ1, is0.j1(arrayList2));
                a98.a(ab5VarD0, null);
                return k46Var;
            }
            a98.a(ab5VarD0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }
}
