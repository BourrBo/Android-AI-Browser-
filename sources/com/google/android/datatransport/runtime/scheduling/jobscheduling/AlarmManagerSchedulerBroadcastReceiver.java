package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.aibrowser.runtime.bh6;
import com.aibrowser.runtime.h00;
import com.aibrowser.runtime.ia;
import com.aibrowser.runtime.ot4;
import com.aibrowser.runtime.pt4;
import com.aibrowser.runtime.tn6;
import com.aibrowser.runtime.zu3;
import com.aibrowser.runtime.zz;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        bh6.b(context);
        if (queryParameter == null) {
            zu3.f("Null backendName");
            return;
        }
        ot4 ot4VarB = pt4.b(iIntValue);
        byte[] bArrDecode = queryParameter2 != null ? Base64.decode(queryParameter2, 0) : null;
        zz zzVar = bh6.a().d;
        ((Executor) zzVar.p).execute(new tn6(zzVar, new h00(queryParameter, bArrDecode, ot4VarB), i, ia.l));
    }
}
