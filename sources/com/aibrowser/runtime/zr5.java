package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zr5 extends pn6 implements bs5, si6 {
    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", mf1.e.o((jn) it.next(), null), "] "};
            for (int i = 0; i < 3; i++) {
                sb.append(strArr[i]);
            }
        }
        sb.append(o0());
        if (!m0().isEmpty()) {
            is0.K0(m0(), sb, ", ", "<", ">", null, 112);
        }
        if (p0()) {
            sb.append("?");
        }
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public abstract zr5 s0(boolean z);

    public zr5 w0(ui6 ui6Var) {
        ui6Var.getClass();
        return this;
    }
}
