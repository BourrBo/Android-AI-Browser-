package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hq0 {
    public final String a;
    public List b = lq1.k;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public hq0(String str) {
        this.a = str;
    }

    public final void a(String str, nn5 nn5Var) {
        str.getClass();
        nn5Var.getClass();
        if (!this.d.add(str)) {
            zu3.t("Element with name '", str, "' is already registered in ", this.a);
            return;
        }
        this.c.add(str);
        this.e.add(nn5Var);
        this.f.add(lq1.k);
        this.g.add(Boolean.FALSE);
    }
}
