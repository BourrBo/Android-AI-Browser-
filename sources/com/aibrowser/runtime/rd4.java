package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rd4 extends de4 {
    @Override // com.aibrowser.runtime.pd4
    public final void e() {
        wv wvVar = new wv(this);
        th0 th0VarD = d(ci0.f5);
        String strF0 = "";
        if (th0VarD != null) {
            if (th0VarD instanceof li0) {
                strF0 = ((li0) th0VarD).f0();
            } else if (th0VarD instanceof ki0) {
                ai0 ai0VarF0 = null;
                try {
                    try {
                        ai0VarF0 = ((ki0) th0VarD).F0(o91.b);
                        byte[] bArrE = wk8.e(ai0VarF0);
                        wk8.b(ai0VarF0);
                        strF0 = new li0(bArrE).f0();
                    } catch (IOException e) {
                        Log.d("PdfBox-Android", "An exception occurred trying to get the content - returning empty string instead", e);
                        wk8.b(ai0VarF0);
                    }
                } catch (Throwable th) {
                    wk8.b(ai0VarF0);
                    throw th;
                }
            }
        }
        wvVar.d(strF0);
    }
}
