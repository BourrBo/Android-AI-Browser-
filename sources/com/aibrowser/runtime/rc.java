package com.aibrowser.runtime;

import android.webkit.ValueCallback;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rc implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl0 b;

    public /* synthetic */ rc(jl0 jl0Var, byte b) {
        this.a = b;
        this.b = jl0Var;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) throws ni1 {
        byte b = this.a;
        jl0 jl0Var = this.b;
        switch (b) {
            case 0:
                if (jl0Var.s() instanceof j04) {
                    jl0Var.resumeWith(nm6.a);
                }
                break;
            default:
                String str = (String) obj;
                if (jl0Var.s() instanceof j04) {
                    if (str != null) {
                        jl0Var.resumeWith(str);
                    } else {
                        jl0Var.q(new IllegalStateException("Chromium could not save this page for offline use."));
                    }
                    break;
                }
                break;
        }
    }
}
