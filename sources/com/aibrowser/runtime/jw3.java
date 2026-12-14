package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jw3 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ m15 l;

    public /* synthetic */ jw3(m15 m15Var, byte b) {
        this.k = b;
        this.l = m15Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        boolean z = true;
        m15 m15Var = this.l;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                Object obj2 = m15Var.k;
                if (obj2 != null && ((Bundle) obj2).containsKey(str)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                Object obj3 = (dh6) obj;
                if (((kq3) obj3).k.x) {
                    m15Var.k = obj3;
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
