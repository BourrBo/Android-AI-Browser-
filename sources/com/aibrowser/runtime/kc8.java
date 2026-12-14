package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kc8 {
    public static hj2 a;

    public static um3 a(String str, List list) {
        tm3 tm3Var;
        qu5 qu5Var = new qu5();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            tm3Var = tm3.b;
            if (!zHasNext) {
                break;
            }
            um3 um3Var = (um3) it.next();
            if (um3Var != tm3Var) {
                if (um3Var instanceof zm0) {
                    um3[] um3VarArr = ((zm0) um3Var).c;
                    um3VarArr.getClass();
                    List listAsList = Arrays.asList(um3VarArr);
                    listAsList.getClass();
                    qu5Var.addAll(listAsList);
                } else {
                    qu5Var.add(um3Var);
                }
            }
        }
        int i = qu5Var.k;
        if (i != 0) {
            return i != 1 ? new zm0(str, (um3[]) qu5Var.toArray(new um3[0])) : (um3) qu5Var.get(0);
        }
        return tm3Var;
    }
}
