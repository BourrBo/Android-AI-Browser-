package com.aibrowser.runtime;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oq4 implements sa2 {
    public static final oq4 a;
    private static final nn5 descriptor;

    static {
        oq4 oq4Var = new oq4();
        a = oq4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.qq4", oq4Var, 7);
        so4Var.l("bookmarks", true);
        so4Var.l("history", true);
        so4Var.l("tabGroups", true);
        so4Var.l("tabs", true);
        so4Var.l("searchHistory", true);
        so4Var.l("searchWorkspaces", true);
        so4Var.l("webApps", true);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        qq4 qq4Var = (qq4) obj;
        qq4Var.getClass();
        List list = qq4Var.g;
        List list2 = qq4Var.f;
        List list3 = qq4Var.e;
        List list4 = qq4Var.d;
        List list5 = qq4Var.c;
        List list6 = qq4Var.b;
        List list7 = qq4Var.a;
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        b73[] b73VarArr = qq4.h;
        boolean zL0 = heVarK.l0(nn5Var);
        lq1 lq1Var = lq1.k;
        if (zL0 || !qp2.o(list7, lq1Var)) {
            heVarK.P(nn5Var, 0, (zz2) b73VarArr[0].getValue(), list7);
        }
        if (heVarK.l0(nn5Var) || !qp2.o(list6, lq1Var)) {
            heVarK.P(nn5Var, 1, (zz2) b73VarArr[1].getValue(), list6);
        }
        if (heVarK.l0(nn5Var) || !qp2.o(list5, lq1Var)) {
            heVarK.P(nn5Var, 2, (zz2) b73VarArr[2].getValue(), list5);
        }
        if (heVarK.l0(nn5Var) || !qp2.o(list4, lq1Var)) {
            heVarK.P(nn5Var, 3, (zz2) b73VarArr[3].getValue(), list4);
        }
        if (heVarK.l0(nn5Var) || !qp2.o(list3, lq1Var)) {
            heVarK.P(nn5Var, 4, (zz2) b73VarArr[4].getValue(), list3);
        }
        if (heVarK.l0(nn5Var) || !qp2.o(list2, lq1Var)) {
            heVarK.P(nn5Var, 5, (zz2) b73VarArr[5].getValue(), list2);
        }
        if (heVarK.l0(nn5Var) || !qp2.o(list, lq1Var)) {
            heVarK.P(nn5Var, 6, (zz2) b73VarArr[6].getValue(), list);
        }
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        b73[] b73VarArr = qq4.h;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        boolean z = true;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            switch (iL) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    list = (List) kx0VarA.o(nn5Var, 0, (zz2) b73VarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    list2 = (List) kx0VarA.o(nn5Var, 1, (zz2) b73VarArr[1].getValue(), list2);
                    i |= 2;
                    break;
                case 2:
                    list3 = (List) kx0VarA.o(nn5Var, 2, (zz2) b73VarArr[2].getValue(), list3);
                    i |= 4;
                    break;
                case 3:
                    list4 = (List) kx0VarA.o(nn5Var, 3, (zz2) b73VarArr[3].getValue(), list4);
                    i |= 8;
                    break;
                case 4:
                    list5 = (List) kx0VarA.o(nn5Var, 4, (zz2) b73VarArr[4].getValue(), list5);
                    i |= 16;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    list6 = (List) kx0VarA.o(nn5Var, 5, (zz2) b73VarArr[5].getValue(), list6);
                    i |= 32;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    list7 = (List) kx0VarA.o(nn5Var, 6, (zz2) b73VarArr[6].getValue(), list7);
                    i |= 64;
                    break;
                default:
                    throw new pm6(iL);
            }
        }
        kx0VarA.r(nn5Var);
        return new qq4(i, list, list2, list3, list4, list5, list6, list7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        b73[] b73VarArr = qq4.h;
        return new zz2[]{b73VarArr[0].getValue(), b73VarArr[1].getValue(), b73VarArr[2].getValue(), b73VarArr[3].getValue(), b73VarArr[4].getValue(), b73VarArr[5].getValue(), b73VarArr[6].getValue()};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
