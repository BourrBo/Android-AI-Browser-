package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ kg5 l;

    public /* synthetic */ pf2(kg5 kg5Var, byte b) {
        this.k = b;
        this.l = kg5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        String str;
        int i;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        kg5 kg5Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                    return nm6Var;
                }
                switch (kg5Var.ordinal()) {
                    case 0:
                        str = "AI Browser Search";
                        break;
                    case 1:
                        str = "Google";
                        break;
                    case 2:
                        str = "DuckDuckGo";
                        break;
                    case 3:
                        str = "Bing";
                        break;
                    case 4:
                        str = "Brave Search";
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        str = "Startpage";
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        str = "Kagi";
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        str = "Wikipedia";
                        break;
                    default:
                        bv1.p();
                        return null;
                }
                mb6.b(ao2.C(R.string.home_search_provider, new Object[]{str}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                return nm6Var;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                    return nm6Var;
                }
                switch (kg5Var.ordinal()) {
                    case 0:
                        i = R.string.search_ai_browser;
                        break;
                    case 1:
                        i = R.string.search_google;
                        break;
                    case 2:
                        i = R.string.search_duckduckgo;
                        break;
                    case 3:
                        i = R.string.search_bing;
                        break;
                    case 4:
                        i = R.string.search_brave;
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        i = R.string.search_startpage;
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        i = R.string.search_kagi;
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        i = R.string.search_wikipedia;
                        break;
                    default:
                        bv1.p();
                        return null;
                }
                mb6.b(ao2.B(i, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                return nm6Var;
        }
    }
}
