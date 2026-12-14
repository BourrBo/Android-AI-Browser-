package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@ox3("dialog")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/mh1;", "Lcom/aibrowser/runtime/px3;", "Lcom/aibrowser/runtime/lh1;", "navigation-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class mh1 extends px3 {
    @Override // com.aibrowser.runtime.px3
    public final bw3 a() {
        return new lh1(this);
    }

    @Override // com.aibrowser.runtime.px3
    public final void d(List list, yw3 yw3Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((pv3) it.next());
        }
    }

    @Override // com.aibrowser.runtime.px3
    public final void e(pv3 pv3Var, boolean z) {
        b().e(pv3Var, z);
        int iH0 = is0.H0((Iterable) b().f.k.getValue(), pv3Var);
        int i = 0;
        for (Object obj : (Iterable) b().f.k.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            pv3 pv3Var2 = (pv3) obj;
            if (i > iH0) {
                b().c(pv3Var2);
            }
            i = i2;
        }
    }
}
