package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aa4 {
    public final wc4 a;
    public final ci0 b;
    public final ya4 c;
    public final float d;
    public w94 e;

    public aa4(li0 li0Var, wc4 wc4Var) throws IOException {
        this.d = 12.0f;
        if (li0Var == null) {
            lw.n("/DA is a required entry. Please set a default appearance first.");
            throw null;
        }
        if (wc4Var == null) {
            lw.n("/DR is a required entry");
            throw null;
        }
        this.a = wc4Var;
        byte[] bArr = li0Var.k;
        ArrayList arrayList = new ArrayList();
        oa4 oa4Var = new oa4(bArr);
        for (Object objW = oa4Var.w(); objW != null; objW = oa4Var.w()) {
            if (objW instanceof p64) {
                String str = ((p64) objW).a;
                if ("Tf".equals(str)) {
                    if (arrayList.size() < 2) {
                        bv1.u("Missing operands for set font operator ", Arrays.toString(arrayList.toArray()));
                        throw null;
                    }
                    th0 th0Var = (th0) arrayList.get(0);
                    th0 th0Var2 = (th0) arrayList.get(1);
                    if ((th0Var instanceof ci0) && (th0Var2 instanceof ei0)) {
                        ci0 ci0Var = (ci0) th0Var;
                        ya4 ya4VarG = this.a.g(ci0Var);
                        float fF0 = ((ei0) th0Var2).f0();
                        if (ya4VarG == null) {
                            bv1.u("Could not find font: /", ci0Var.k);
                            throw null;
                        }
                        this.b = ci0Var;
                        this.c = ya4VarG;
                        this.d = fF0;
                    }
                } else if ("g".equals(str) || "rg".equals(str) || "k".equals(str)) {
                    a(arrayList);
                }
                arrayList = new ArrayList();
            } else {
                arrayList.add((th0) objW);
            }
        }
    }

    public final void a(ArrayList arrayList) throws IOException {
        x94 x94Var;
        int size = arrayList.size();
        if (size == 1) {
            x94Var = da4.l;
        } else {
            if (size != 3 && size != 4) {
                bv1.u("Missing operands for set non stroking color operator ", Arrays.toString(arrayList.toArray()));
                return;
            }
            x94Var = ea4.l;
        }
        rh0 rh0Var = new rh0();
        rh0Var.k.addAll(arrayList);
        this.e = new w94(rh0Var, x94Var);
    }
}
