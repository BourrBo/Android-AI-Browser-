package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.aibrowser.runtime.bh6;
import com.aibrowser.runtime.h00;
import com.aibrowser.runtime.j4;
import com.aibrowser.runtime.ot4;
import com.aibrowser.runtime.pt4;
import com.aibrowser.runtime.tn6;
import com.aibrowser.runtime.zu3;
import com.aibrowser.runtime.zz;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int k = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        bh6.b(getApplicationContext());
        if (string == null) {
            zu3.f("Null backendName");
            return false;
        }
        ot4 ot4VarB = pt4.b(i);
        byte[] bArrDecode = string2 != null ? Base64.decode(string2, 0) : null;
        zz zzVar = bh6.a().d;
        ((Executor) zzVar.p).execute(new tn6(zzVar, new h00(string, bArrDecode, ot4VarB), i2, new j4((byte) 5, this, jobParameters, false)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
