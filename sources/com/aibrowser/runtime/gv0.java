package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gv0 {
    public final List a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public final o36 f;
    public final o36 g;

    public gv0(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        final byte b = 0;
        this.f = new o36(new z72(this) { // from class: com.aibrowser.runtime.ev0
            public final /* synthetic */ gv0 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b2 = b;
                lq1 lq1Var = lq1.k;
                int i = 0;
                gv0 gv0Var = this.l;
                switch (b2) {
                    case 0:
                        List list6 = gv0Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            ns0.s0(arrayList, (List) ((z72) list6.get(i)).a());
                            i++;
                        }
                        gv0Var.d = lq1Var;
                        return arrayList;
                    default:
                        List list7 = gv0Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            ns0.s0(arrayList2, (List) ((z72) list7.get(i)).a());
                            i++;
                        }
                        gv0Var.e = lq1Var;
                        return arrayList2;
                }
            }
        });
        final byte b2 = 1;
        this.g = new o36(new z72(this) { // from class: com.aibrowser.runtime.ev0
            public final /* synthetic */ gv0 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b3 = b2;
                lq1 lq1Var = lq1.k;
                int i = 0;
                gv0 gv0Var = this.l;
                switch (b3) {
                    case 0:
                        List list6 = gv0Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            ns0.s0(arrayList, (List) ((z72) list6.get(i)).a());
                            i++;
                        }
                        gv0Var.d = lq1Var;
                        return arrayList;
                    default:
                        List list7 = gv0Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            ns0.s0(arrayList2, (List) ((z72) list7.get(i)).a());
                            i++;
                        }
                        gv0Var.e = lq1Var;
                        return arrayList2;
                }
            }
        });
    }
}
