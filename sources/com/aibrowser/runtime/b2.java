package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b2 implements z72 {
    public final /* synthetic */ byte k = 1;
    public final List l;

    public b2(List list, qr5 qr5Var) {
        this.l = list;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        List<w43> list = this.l;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                for (w43 w43Var : list) {
                    w43Var.getClass();
                    s43 s43VarB = v98.b((s43) w43Var);
                    if (s43VarB != null) {
                        arrayList.add(s43VarB);
                    }
                }
                return arrayList;
            default:
                return list;
        }
    }

    public b2(List list) {
        this.l = list;
    }
}
