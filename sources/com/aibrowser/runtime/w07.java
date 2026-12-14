package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w07 extends com.google.android.gms.common.internal.a {
    public final u56 y;

    public w07(Context context, Looper looper, lc lcVar, u56 u56Var, uz6 uz6Var, uz6 uz6Var2) {
        super(context, looper, 270, lcVar, uz6Var, uz6Var2);
        this.y = u56Var;
    }

    @Override // com.aibrowser.runtime.fo
    public final int g() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof r07 ? (r07) iInterfaceQueryLocalInterface : new r07(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final tx1[] o() {
        return bv7.b;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle p() {
        u56 u56Var = this.y;
        u56Var.getClass();
        Bundle bundle = new Bundle();
        String str = u56Var.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean t() {
        return true;
    }
}
