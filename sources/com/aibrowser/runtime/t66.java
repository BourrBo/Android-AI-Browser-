package com.aibrowser.runtime;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t66 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Drawable l;

    public /* synthetic */ t66(Drawable drawable, byte b) {
        this.k = b;
        this.l = drawable;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Drawable drawable = this.l;
        switch (b) {
            case 0:
                long j = ((ps0) obj).a;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    sr8.u.a(drawable, z92Var, 48);
                }
                break;
            default:
                long j2 = ((ps0) obj).a;
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var2.Q();
                } else {
                    sr8.u.a(drawable, z92Var2, 48);
                }
                break;
        }
        return nm6Var;
    }
}
