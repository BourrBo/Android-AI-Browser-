package com.aibrowser.runtime;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v42 implements ep1 {
    public final Context a;
    public final u42 b;
    public final Object c = new Object();
    public Handler d;
    public ThreadPoolExecutor e;
    public ThreadPoolExecutor f;
    public qp2 g;

    public v42(Context context, u42 u42Var) {
        et2.l("Context cannot be null", context);
        this.a = context.getApplicationContext();
        this.b = u42Var;
    }

    @Override // com.aibrowser.runtime.ep1
    public final void a(qp2 qp2Var) {
        synchronized (this.c) {
            this.g = qp2Var;
        }
        synchronized (this.c) {
            try {
                if (this.g == null) {
                    return;
                }
                ThreadPoolExecutor threadPoolExecutor = this.e;
                if (threadPoolExecutor == null) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new fy0("emojiCompat"));
                    threadPoolExecutor2.allowCoreThreadTimeOut(true);
                    this.f = threadPoolExecutor2;
                    this.e = threadPoolExecutor2;
                    threadPoolExecutor = threadPoolExecutor2;
                }
                threadPoolExecutor.execute(new j0(this, (byte) 5));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.g = null;
                Handler handler = this.d;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.d = null;
                ThreadPoolExecutor threadPoolExecutor = this.f;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.e = null;
                this.f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final m52 c() {
        try {
            Context context = this.a;
            Object[] objArr = {this.b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            ex0 ex0VarA = t42.a(context, Collections.unmodifiableList(arrayList));
            boolean z = ex0VarA.a;
            if (z) {
                throw new RuntimeException(ps4.i("fetchFonts failed (", z ? 1 : 0, ")"));
            }
            m52[] m52VarArr = (m52[]) ((List) ex0VarA.b).get(0);
            if (m52VarArr == null || m52VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return m52VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            zu3.l("provider not found", e);
            return null;
        }
    }
}
