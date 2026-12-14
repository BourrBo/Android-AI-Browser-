package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mh5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ki5 l;

    public /* synthetic */ mh5(ki5 ki5Var, byte b) {
        this.k = b;
        this.l = ki5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ki5 ki5Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mb6.b(ao2.B(ki5Var.G == null ? R.string.search_connector_token_new_help : R.string.search_connector_token_existing_help, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                    return nm6Var;
                }
                int iOrdinal = ki5Var.C.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.search_connector_help;
                } else if (iOrdinal == 1) {
                    i = R.string.search_connector_checking;
                } else if (iOrdinal == 2) {
                    i = R.string.search_connector_invalid;
                } else if (iOrdinal == 3) {
                    i = R.string.search_connector_incompatible;
                } else if (iOrdinal == 4) {
                    i = R.string.search_connector_duplicate;
                } else {
                    if (iOrdinal != 5) {
                        bv1.p();
                        return null;
                    }
                    i = R.string.search_connector_credential_missing;
                }
                mb6.b(ao2.B(i, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                return nm6Var;
            default:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    if (ki5Var.f) {
                        i2 = R.string.search_ai_browser_invalid;
                    } else if (ki5Var.d == null) {
                        i2 = R.string.search_ai_browser_not_configured;
                    } else {
                        hi5 hi5Var = ki5Var.h;
                        if (hi5Var == hi5.l) {
                            i2 = R.string.search_ai_browser_checking;
                        } else if (hi5Var == hi5.n) {
                            i2 = R.string.search_ai_browser_unreachable;
                        } else {
                            i2 = hi5Var == hi5.m ? R.string.search_ai_browser_ready : R.string.search_ai_browser_saved;
                        }
                    }
                    mb6.b(ao2.B(i2, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262142);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
        }
    }
}
