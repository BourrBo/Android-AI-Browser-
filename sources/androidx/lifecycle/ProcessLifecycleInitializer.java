package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.aibrowser.runtime.bd3;
import com.aibrowser.runtime.fd3;
import com.aibrowser.runtime.gd3;
import com.aibrowser.runtime.kr;
import com.aibrowser.runtime.ll2;
import com.aibrowser.runtime.lq1;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.tt4;
import com.aibrowser.runtime.ut4;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lcom/aibrowser/runtime/ll2;", "Lcom/aibrowser/runtime/od3;", "<init>", "()V", "lifecycle-process"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcessLifecycleInitializer implements ll2 {
    @Override // com.aibrowser.runtime.ll2
    public final List a() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.ll2
    public final Object b(Context context) {
        context.getClass();
        kr krVarY = kr.y(context);
        krVarY.getClass();
        if (!((HashSet) krVarY.m).contains(ProcessLifecycleInitializer.class)) {
            lw.r("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!gd3.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new fd3());
        }
        ut4 ut4Var = ut4.r;
        ut4Var.getClass();
        ut4Var.o = new Handler();
        ut4Var.p.d(bd3.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new tt4(ut4Var));
        return ut4Var;
    }
}
