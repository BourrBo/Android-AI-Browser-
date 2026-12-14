package com.aibrowser.runtime;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zn4 extends ContentObserver {
    public final /* synthetic */ f8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn4(f8 f8Var, Handler handler) {
        super(handler);
        this.a = f8Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.a();
    }
}
