package com.aibrowser.runtime;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f33 extends so8 {
    public f33(Metadata metadata) {
        String[] strArrD1 = metadata.d1();
        strArrD1 = strArrD1.length == 0 ? null : strArrD1;
        if (strArrD1 != null) {
            gh4 gh4VarG = ux2.g(strArrD1, metadata.d2());
            yw2 yw2Var = (yw2) gh4VarG.k;
            zv4 zv4Var = (zv4) gh4VarG.l;
            boolean z = new ww2(metadata.mv()).compareTo(new ww2(1, 4, 0)) < 0;
            zv4Var.getClass();
            yw2Var.getClass();
            xw4 xw4Var = zv4Var.A;
            xw4Var.getClass();
            rm7.j(zv4Var, new zy4(yw2Var, new ri1(xw4Var), cr6.b, z, (List) null, 48));
        }
        new ww2(metadata.mv());
        metadata.xi();
    }
}
