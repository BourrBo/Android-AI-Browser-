package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class or5 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public gh4 c = new gh4("V", null);

    public or5(d14 d14Var, String str, String str2) {
        this.a = str2;
    }

    public final void a(String str, us2... us2VarArr) {
        gj6 gj6Var;
        str.getClass();
        if (us2VarArr.length == 0) {
            gj6Var = null;
        } else {
            kk2 kk2Var = new kk2(new ai(us2VarArr, (byte) 2));
            int iT = il3.T(js0.p0(kk2Var, 10));
            if (iT < 16) {
                iT = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
            Iterator it = kk2Var.iterator();
            while (true) {
                x0 x0Var = (x0) it;
                if (!((Iterator) x0Var.m).hasNext()) {
                    break;
                }
                jk2 jk2Var = (jk2) x0Var.next();
                linkedHashMap.put(Integer.valueOf(jk2Var.a), (us2) jk2Var.b);
            }
            gj6Var = new gj6(linkedHashMap);
        }
        this.b.add(new gh4(str, gj6Var));
    }

    public final void b(cx2 cx2Var) {
        cx2Var.getClass();
        this.c = new gh4(cx2Var.m, null);
    }

    public final void c(String str, us2... us2VarArr) {
        str.getClass();
        kk2 kk2Var = new kk2(new ai(us2VarArr, (byte) 2));
        int iT = il3.T(js0.p0(kk2Var, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        Iterator it = kk2Var.iterator();
        while (true) {
            x0 x0Var = (x0) it;
            if (!((Iterator) x0Var.m).hasNext()) {
                this.c = new gh4(str, new gj6(linkedHashMap));
                return;
            } else {
                jk2 jk2Var = (jk2) x0Var.next();
                linkedHashMap.put(Integer.valueOf(jk2Var.a), (us2) jk2Var.b);
            }
        }
    }
}
