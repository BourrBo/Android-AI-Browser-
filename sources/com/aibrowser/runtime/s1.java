package com.aibrowser.runtime;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s1 implements Future {
    public static final boolean n = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger o = Logger.getLogger(s1.class.getName());
    public static final w38 p;
    public static final Object q;
    public volatile Object k;
    public volatile o1 l;
    public volatile r1 m;

    static {
        w38 q1Var;
        try {
            q1Var = new p1(AtomicReferenceFieldUpdater.newUpdater(r1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(r1.class, r1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s1.class, r1.class, "m"), AtomicReferenceFieldUpdater.newUpdater(s1.class, o1.class, "l"), AtomicReferenceFieldUpdater.newUpdater(s1.class, Object.class, "k"));
            th = null;
        } catch (Throwable th) {
            th = th;
            q1Var = new q1();
        }
        p = q1Var;
        if (th != null) {
            o.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        q = new Object();
    }

    public static void b(s1 s1Var) {
        r1 r1Var;
        o1 o1Var;
        do {
            r1Var = s1Var.m;
        } while (!p.c(s1Var, r1Var, r1.c));
        while (r1Var != null) {
            Thread thread = r1Var.a;
            if (thread != null) {
                r1Var.a = null;
                LockSupport.unpark(thread);
            }
            r1Var = r1Var.b;
        }
        do {
            o1Var = s1Var.l;
        } while (!p.a(s1Var, o1Var));
        o1 o1Var2 = null;
        while (o1Var != null) {
            o1 o1Var3 = o1Var.a;
            o1Var.a = o1Var2;
            o1Var2 = o1Var;
            o1Var = o1Var3;
        }
        while (o1Var2 != null) {
            o1Var2 = o1Var2.a;
            try {
                throw null;
            } catch (RuntimeException e) {
                o.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof m1) {
            Throwable th = ((m1) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof n1) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == q) {
            return null;
        }
        return obj;
    }

    public static Object d(s1 s1Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = s1Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objD == this ? "this future" : String.valueOf(objD));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        m1 m1Var;
        Object obj = this.k;
        if (obj != null) {
            return false;
        }
        if (n) {
            m1Var = new m1(new CancellationException("Future.cancel() was called."), z);
        } else {
            m1Var = z ? m1.b : m1.c;
        }
        if (!p.b(this, obj, m1Var)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(r1 r1Var) {
        r1Var.a = null;
        while (true) {
            r1 r1Var2 = this.m;
            if (r1Var2 == r1.c) {
                return;
            }
            r1 r1Var3 = null;
            while (r1Var2 != null) {
                r1 r1Var4 = r1Var2.b;
                if (r1Var2.a != null) {
                    r1Var3 = r1Var2;
                } else if (r1Var3 != null) {
                    r1Var3.b = r1Var4;
                    if (r1Var3.a == null) {
                    }
                } else if (!p.c(this, r1Var2, r1Var4)) {
                }
                r1Var2 = r1Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        r1 r1Var = r1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.k;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            r1 r1Var2 = this.m;
            if (r1Var2 != r1Var) {
                r1 r1Var3 = new r1();
                while (true) {
                    w38 w38Var = p;
                    w38Var.e(r1Var3, r1Var2);
                    if (w38Var.c(this, r1Var2, r1Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(r1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.k;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(r1Var3);
                        break;
                    }
                    r1Var2 = this.m;
                    if (r1Var2 == r1Var) {
                    }
                }
            }
            return c(this.k);
        }
        while (nanos > 0) {
            Object obj3 = this.k;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ps4.l(strConcat, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.k instanceof m1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.k != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.k instanceof m1) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        r1 r1Var = r1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.k;
            if (obj2 != null) {
                return c(obj2);
            }
            r1 r1Var2 = this.m;
            if (r1Var2 != r1Var) {
                r1 r1Var3 = new r1();
                do {
                    w38 w38Var = p;
                    w38Var.e(r1Var3, r1Var2);
                    if (w38Var.c(this, r1Var2, r1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.k;
                            } else {
                                e(r1Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    r1Var2 = this.m;
                } while (r1Var2 != r1Var);
            }
            return c(this.k);
        }
        throw new InterruptedException();
    }
}
