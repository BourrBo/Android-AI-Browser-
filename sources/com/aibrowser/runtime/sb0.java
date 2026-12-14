package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sb0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;

    public /* synthetic */ sb0(byte b, boolean z) {
        this.k = b;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        boolean z = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    li2.a(z ? z38.a() : gn7.a(), ao2.B(z ? R.string.browser_stop : R.string.browser_reload, z92Var), qt5.h(iq3.k, 20.0f), 0L, z92Var, 384, 8);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    mb6.b(ao2.B(z ? R.string.settings_backup_export_title : R.string.settings_backup_restore_title, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
        }
        return nm6Var;
    }
}
