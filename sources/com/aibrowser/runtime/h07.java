package com.aibrowser.runtime;

import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h07 extends n07 {
    public final /* synthetic */ Intent k;
    public final /* synthetic */ GoogleApiActivity l;

    public h07(Intent intent, GoogleApiActivity googleApiActivity) {
        this.k = intent;
        this.l = googleApiActivity;
    }

    @Override // com.aibrowser.runtime.n07
    public final void a() {
        Intent intent = this.k;
        if (intent != null) {
            this.l.startActivityForResult(intent, 2);
        }
    }
}
