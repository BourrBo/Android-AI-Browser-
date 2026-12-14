package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@ox3("navigation")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/kw3;", "Lcom/aibrowser/runtime/px3;", "Lcom/aibrowser/runtime/fw3;", "navigation-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class kw3 extends px3 {
    public final qx3 c;

    public kw3(qx3 qx3Var) {
        qx3Var.getClass();
        this.c = qx3Var;
    }

    @Override // com.aibrowser.runtime.px3
    public final void d(List list, yw3 yw3Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pv3 pv3Var = (pv3) it.next();
            bw3 bw3Var = pv3Var.l;
            bw3Var.getClass();
            fw3 fw3Var = (fw3) bw3Var;
            ew3 ew3Var = fw3Var.l;
            m15 m15Var = new m15();
            m15Var.k = pv3Var.b();
            iw3 iw3Var = fw3Var.p;
            int i = iw3Var.c;
            String str = iw3Var.e;
            if (i == 0 && str == null) {
                ew3Var.getClass();
                String strValueOf = String.valueOf(ew3Var.a);
                strValueOf.getClass();
                if (iw3Var.a.l.a == 0) {
                    strValueOf = "the root navigation";
                }
                zu3.e("no start destination defined via app:startDestination for ".concat(strValueOf));
                return;
            }
            byte b = 0;
            bw3 bw3VarB = str != null ? iw3Var.b(str, false) : (bw3) qp2.z(iw3Var.b, i);
            if (bw3VarB == null) {
                String strValueOf2 = iw3Var.d;
                if (strValueOf2 == null) {
                    strValueOf2 = iw3Var.e;
                    if (strValueOf2 == null) {
                        strValueOf2 = String.valueOf(iw3Var.c);
                    }
                    iw3Var.d = strValueOf2;
                }
                strValueOf2.getClass();
                lw.n(ps4.l("navigation destination ", strValueOf2, " is not a direct child of this NavGraph"));
                return;
            }
            ew3 ew3Var2 = bw3VarB.l;
            if (str != null) {
                if (!str.equals((String) ew3Var2.e)) {
                    aw3 aw3VarA = ew3Var2.a(str);
                    Bundle bundle = aw3VarA != null ? aw3VarA.l : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                        bundleB.putAll(bundle);
                        Bundle bundle2 = (Bundle) m15Var.k;
                        if (bundle2 != null) {
                            bundleB.putAll(bundle2);
                        }
                        m15Var.k = bundleB;
                    }
                }
                if (bw3VarB.b().isEmpty()) {
                    continue;
                } else {
                    ArrayList arrayListH = et2.H(bw3VarB.b(), new jw3(m15Var, b));
                    if (!arrayListH.isEmpty()) {
                        zu3.q("Cannot navigate to startDestination ", bw3VarB, ". Missing required arguments [", arrayListH, "]");
                        return;
                    }
                }
            }
            this.c.b(bw3VarB.k).d(qp2.V(b().b(bw3VarB, bw3VarB.a((Bundle) m15Var.k))), yw3Var);
        }
    }

    @Override // com.aibrowser.runtime.px3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public fw3 a() {
        return new fw3(this);
    }
}
