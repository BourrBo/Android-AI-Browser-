package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t94 extends pd4 {
    public final /* synthetic */ byte n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t94(v84 v84Var, vh0 vh0Var, dc4 dc4Var, byte b) {
        super(v84Var, vh0Var, dc4Var);
        this.n = b;
    }

    @Override // com.aibrowser.runtime.pd4
    public void e() {
        switch (this.n) {
            case 1:
                break;
            default:
                List listH = h();
                if (listH.size() <= 0) {
                    l(i());
                } else {
                    try {
                        int i = Integer.parseInt(i());
                        if (i < listH.size()) {
                            k((String) listH.get(i));
                        }
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
                break;
        }
    }

    public List h() {
        switch (this.n) {
            case 1:
                return Collections.EMPTY_LIST;
            default:
                th0 th0VarD = d(ci0.H3);
                if (!(th0VarD instanceof li0)) {
                    return th0VarD instanceof rh0 ? sh0.a((rh0) th0VarD) : Collections.EMPTY_LIST;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(((li0) th0VarD).f0());
                return arrayList;
        }
    }

    public String i() {
        switch (this.n) {
            case 1:
                return "";
            default:
                th0 th0VarD = d(ci0.f5);
                if (!(th0VarD instanceof ci0)) {
                    return "Off";
                }
                String str = ((ci0) th0VarD).k;
                List listH = h();
                if (listH.isEmpty()) {
                    return str;
                }
                try {
                    int i = Integer.parseInt(str, 10);
                    return (i < 0 || i >= listH.size()) ? str : (String) listH.get(i);
                } catch (NumberFormatException unused) {
                    return str;
                }
        }
    }

    public final void k(String str) {
        j94 j94VarE;
        j94 j94VarG;
        ArrayList arrayListF = f();
        List listH = h();
        if (arrayListF.size() != listH.size()) {
            lw.n("The number of options doesn't match the number of widgets");
            return;
        }
        if (str.equals(ci0.C3.k)) {
            l(str);
            return;
        }
        int iIndexOf = listH.indexOf(str);
        if (iIndexOf != -1) {
            ArrayList arrayListF2 = f();
            String str2 = "";
            if (iIndexOf < arrayListF2.size() && (j94VarE = ((i94) arrayListF2.get(iIndexOf)).e()) != null && (j94VarG = j94VarE.g()) != null) {
                for (ci0 ci0Var : j94VarG.i().l.keySet()) {
                    if (ci0.C3.k.compareTo(ci0Var.k) != 0) {
                        str2 = ci0Var.k;
                        break;
                    }
                }
            }
            l(str2);
        }
    }

    public final void l(String str) {
        this.m.B0(ci0.f5, str);
        for (i94 i94Var : f()) {
            j94 j94VarE = i94Var.e();
            vh0 vh0Var = i94Var.k;
            if (j94VarE != null) {
                vh0 vh0Var2 = i94Var.e().g().l;
                if (vh0Var2.k.containsKey(ci0.f0(str))) {
                    vh0Var.B0(ci0.E, str);
                } else {
                    vh0Var.B0(ci0.E, ci0.C3.k);
                }
            }
        }
    }

    private final void g() {
    }
}
