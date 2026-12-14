package com.aibrowser.runtime;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qd2 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;

    public /* synthetic */ qd2(z72 z72Var, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        z72 z72Var = this.l;
        switch (b) {
            case 0:
                try {
                    return (List) z72Var.a();
                } catch (SSLPeerUnverifiedException unused) {
                    return lq1.k;
                }
            case 1:
                z72Var.a();
                break;
            case 2:
                z72Var.a();
                break;
            default:
                float fFloatValue = ((Number) z72Var.a()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
        }
        return Boolean.TRUE;
    }
}
