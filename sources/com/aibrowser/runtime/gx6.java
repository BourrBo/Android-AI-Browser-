package com.aibrowser.runtime;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gx6 extends ContentObserver {
    public final /* synthetic */ rd0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx6(rd0 rd0Var, Handler handler) {
        super(handler);
        this.a = rd0Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        this.a.l(nm6.a);
    }
}
