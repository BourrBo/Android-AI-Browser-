package com.aibrowser.runtime;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class mh8 implements Closeable {
    public static final HashMap p = new HashMap();
    public int k;
    public long l;
    public long m;
    public long n = 2147483647L;
    public long o = -2147483648L;

    public mh8(String str) {
    }

    public void a() {
        this.l = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public void b(long j) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.m;
        if (j2 != 0 && jElapsedRealtimeNanos - j2 >= 1000000) {
            this.k = 0;
            this.l = 0L;
            this.n = 2147483647L;
            this.o = -2147483648L;
        }
        this.m = jElapsedRealtimeNanos;
        this.k++;
        this.n = Math.min(this.n, j);
        this.o = Math.max(this.o, j);
        if (this.k % 50 == 0) {
            Locale locale = Locale.US;
            vj8.u();
        }
        if (this.k % 500 == 0) {
            this.k = 0;
            this.l = 0L;
            this.n = 2147483647L;
            this.o = -2147483648L;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.l;
        if (j != 0) {
            d(j);
        } else {
            lw.r("Did you forget to call start()?");
        }
    }

    public void d(long j) {
        b((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
