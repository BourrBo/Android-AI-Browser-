package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cu implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;

    public /* synthetic */ cu(byte b, boolean z) {
        this.k = b;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        boolean z = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    mb6.b(ao2.B(z ? R.string.lock_upgrade : R.string.app_lock_unlock, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var2.Q();
                } else {
                    mb6.b(ao2.B(z ? R.string.search_ai_browser_hide_advanced : R.string.search_ai_browser_advanced, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
            case 2:
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    z92Var3.Q();
                } else {
                    mb6.b(ao2.B(z ? R.string.search_hide_filters : R.string.search_show_filters, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262142);
                }
                break;
            case 3:
                z92 z92Var4 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    z92Var4.Q();
                } else {
                    if (z) {
                        i = -147719304;
                        i2 = R.string.settings_clearing;
                    } else {
                        i = -147631791;
                        i2 = R.string.settings_clear_site_data;
                    }
                    mb6.b(l8.h(z92Var4, i, i2, z92Var4, false), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var4, 0, 0, 262142);
                }
                break;
            default:
                z92 z92Var5 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var5.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    z92Var5.Q();
                } else {
                    mb6.b(ao2.B(z ? R.string.settings_export : R.string.settings_restore, z92Var5), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var5, 0, 0, 262142);
                }
                break;
        }
        return nm6Var;
    }
}
