package com.aibrowser.runtime;

import android.speech.tts.TextToSpeech;
import android.webkit.WebView;
import com.google.ai.edge.litertlm.R;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ze implements dj1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.dj1
    public final void a() {
        vx5 vx5Var;
        boolean zIsTerminated;
        switch (this.a) {
            case 0:
                qh1 qh1Var = (qh1) this.b;
                qh1Var.dismiss();
                qh1Var.r.f();
                return;
            case 1:
                cq4 cq4Var = (cq4) this.b;
                cq4Var.f();
                cq4Var.setTag(R.id.view_tree_lifecycle_owner, null);
                cq4Var.z.removeViewImmediate(cq4Var);
                return;
            case 2:
                wt wtVar = (wt) this.b;
                wtVar.a.setValue("");
                hi4 hi4Var = wtVar.b;
                Boolean bool = Boolean.FALSE;
                hi4Var.setValue(bool);
                wtVar.c.setValue(bool);
                return;
            case 3:
                o35 o35Var = (o35) this.b;
                Executor executor = o35Var.a;
                if (executor == null) {
                    o35Var.c = true;
                    Runnable runnable = o35Var.b;
                    if (runnable != null) {
                        runnable.run();
                    }
                    o35Var.b = null;
                    return;
                }
                try {
                    executor.execute(new mc((Object) o35Var, (byte) 8));
                    return;
                } catch (RejectedExecutionException unused) {
                    synchronized (o35Var) {
                        o35Var.c = true;
                        Runnable runnable2 = o35Var.b;
                        o35Var.b = null;
                        if (runnable2 != null) {
                            runnable2.run();
                            return;
                        }
                        return;
                    }
                }
            case 4:
                ra6 ra6Var = (ra6) this.b;
                c76 c76Var = ra6Var.e.a;
                if (c76Var != null && (vx5Var = c76Var.E) != null) {
                    vx5Var.a(null);
                    c76Var.E = null;
                }
                ra6Var.k = null;
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                jl0 jl0Var = ((ff6) this.b).c;
                if (jl0Var != null) {
                    jl0Var.q(null);
                    return;
                }
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((j80) this.b).close();
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                AutoCloseable autoCloseable = (iv) this.b;
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                    return;
                }
                if (!(autoCloseable instanceof ExecutorService)) {
                    zu3.m();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                    return;
                }
                executorService.shutdown();
                boolean z = false;
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused2) {
                        if (!z) {
                            executorService.shutdownNow();
                            z = true;
                        }
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                    return;
                }
                return;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                qp3 qp3Var = (qp3) this.b;
                qp3Var.dismiss();
                qp3Var.s.f();
                return;
            case lo8.a /* 9 */:
                ((mw3) this.b).e();
                return;
            case lo8.b /* 10 */:
                xg xgVar = (xg) this.b;
                if (xgVar.d) {
                    return;
                }
                xgVar.d = true;
                xgVar.e = null;
                TextToSpeech textToSpeech = xgVar.b;
                if (textToSpeech != null) {
                    textToSpeech.stop();
                }
                TextToSpeech textToSpeech2 = xgVar.b;
                if (textToSpeech2 != null) {
                    textToSpeech2.shutdown();
                }
                xgVar.b = null;
                return;
            case 11:
                WebView webView = (WebView) ((m15) this.b).k;
                if (webView != null) {
                    webView.destroy();
                    return;
                }
                return;
            case lo8.c /* 12 */:
                ((j84) this.b).close();
                return;
            default:
                rl5 rl5Var = (rl5) this.b;
                rl5Var.m();
                rl5Var.s.setValue(Boolean.FALSE);
                return;
        }
    }
}
