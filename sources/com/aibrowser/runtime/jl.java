package com.aibrowser.runtime;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.VideoView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jl implements dj1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public jl(mh1 mh1Var, pv3 pv3Var, cw5 cw5Var) {
        this.a = (byte) 5;
        this.c = mh1Var;
        this.d = pv3Var;
        this.b = cw5Var;
    }

    @Override // com.aibrowser.runtime.dj1
    public final void a() {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((cw5) obj3).remove(obj2);
                ((xl) obj).d.l(obj2);
                break;
            case 1:
                ct[] ctVarArr = (ct[]) obj3;
                int length = ctVarArr.length;
                while (i < length) {
                    ctVarArr[i].a();
                    i++;
                }
                ((od3) obj2).m().f((kc) obj);
                break;
            case 2:
                ((od3) obj3).m().f((kc) obj2);
                ((uk) obj).n(false);
                break;
            case 3:
                ((rd3) obj3).f((vb0) obj2);
                uk ukVar = (uk) obj;
                if (ukVar != null) {
                    ukVar.o(null);
                }
                if (ukVar != null) {
                    oz5 oz5Var = ukVar.n;
                    if (((u95) oz5Var.m) != null) {
                        ti tiVar = (ti) oz5Var.n;
                        if (tiVar != null) {
                            tiVar.d(null, false);
                        }
                        oz5Var.m = null;
                        break;
                    }
                }
                break;
            case 4:
                View view = ((x90) obj).b;
                Activity activity = (Activity) obj3;
                if (activity != null && Build.VERSION.SDK_INT >= 31) {
                    activity.setPictureInPictureParams(new PictureInPictureParams.Builder().setAutoEnterEnabled(false).build());
                }
                nv5 nv5Var = (nv5) obj2;
                if (nv5Var != null) {
                    ((vp2) nv5Var.l).y();
                }
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                pv3 pv3Var = (pv3) obj;
                ((mh1) obj2).b().c(pv3Var);
                ((cw5) obj3).remove(pv3Var);
                break;
            default:
                AutoCloseable autoCloseable = (iv) obj3;
                boolean z = autoCloseable instanceof AutoCloseable;
                TimeUnit timeUnit = TimeUnit.DAYS;
                if (z) {
                    autoCloseable.close();
                } else if (!(autoCloseable instanceof ExecutorService)) {
                    zu3.m();
                } else {
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        boolean z2 = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, timeUnit);
                            } catch (InterruptedException unused) {
                                if (!z2) {
                                    executorService.shutdownNow();
                                    z2 = true;
                                }
                            }
                        }
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                AutoCloseable autoCloseable2 = (ba0) ((ku3) obj2).getValue();
                if (autoCloseable2 != null) {
                    if (autoCloseable2 instanceof AutoCloseable) {
                        autoCloseable2.close();
                    } else if (!(autoCloseable2 instanceof ExecutorService)) {
                        zu3.m();
                    } else {
                        ExecutorService executorService2 = (ExecutorService) autoCloseable2;
                        if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService2.isTerminated())) {
                            executorService2.shutdown();
                            while (!zIsTerminated2) {
                                try {
                                    zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused2) {
                                    if (i == 0) {
                                        executorService2.shutdownNow();
                                        i = 1;
                                    }
                                }
                            }
                            if (i != 0) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
                VideoView videoView = (VideoView) ((ku3) obj).getValue();
                if (videoView != null) {
                    videoView.stopPlayback();
                }
                break;
        }
    }

    public /* synthetic */ jl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
