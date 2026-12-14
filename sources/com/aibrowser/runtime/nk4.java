package com.aibrowser.runtime;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nk4 {
    public final tx0 a;
    public final ox0 b;
    public final z92 c;
    public final o82 d;
    public final boolean e;
    public final kr f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(pk4.m);
    public long i = hq2.o();
    public eu3 j;
    public final v35 k;
    public final oz5 l;

    public nk4(tx0 tx0Var, ox0 ox0Var, z92 z92Var, gu3 gu3Var, o82 o82Var, boolean z, kr krVar, Object obj) {
        this.a = tx0Var;
        this.b = ox0Var;
        this.c = z92Var;
        this.d = o82Var;
        this.e = z;
        this.f = krVar;
        this.g = obj;
        eu3 eu3Var = hd5.a;
        eu3Var.getClass();
        this.j = eu3Var;
        v35 v35Var = new v35();
        v35Var.g(gu3Var, z92Var.y());
        this.k = v35Var;
        this.l = new oz5(krVar.n);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.h;
        try {
            switch (((pk4) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    b();
                    pk4 pk4Var = pk4.p;
                    pk4 pk4Var2 = pk4.q;
                    while (!atomicReference.compareAndSet(pk4Var, pk4Var2)) {
                        if (atomicReference.get() != pk4Var) {
                            ur4.b("Unexpected state change from: " + pk4Var + " to: " + pk4Var2 + ".");
                            return;
                        }
                    }
                    return;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new lu0();
            }
        } catch (Exception e) {
            atomicReference.set(pk4.k);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.A(this.f, this.k);
                    this.k.c();
                    this.k.d();
                    this.k.b();
                    this.a.A = null;
                } catch (Throwable th) {
                    this.k.b();
                    this.a.A = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void c() {
        eu3 eu3Var;
        this.h.set(pk4.l);
        v35 v35Var = this.k;
        if (v35Var.d.h()) {
            eu3Var = v35Var.d;
            eu3 eu3Var2 = hd5.a;
            v35Var.d = new eu3();
            v35Var.c.g();
        } else {
            eu3Var = null;
        }
        v35Var.b();
        tx0 tx0Var = this.a;
        tx0Var.A = null;
        if (eu3Var != null) {
            tx0Var.E.k = eu3Var;
            tx0Var.G = (byte) 2;
        }
    }

    public final oz5 d() {
        return this.l;
    }

    public final v35 e() {
        return this.k;
    }

    public final boolean f() {
        return ((pk4) this.h.get()).compareTo(pk4.p) >= 0;
    }

    public final boolean g() {
        return this.h.get() == pk4.o && this.i == hq2.o();
    }

    public final void h() {
        AtomicReference atomicReference;
        pk4 pk4Var;
        pk4 pk4Var2;
        do {
            atomicReference = this.h;
            pk4Var = pk4.n;
            pk4Var2 = pk4.p;
            if (atomicReference.compareAndSet(pk4Var, pk4Var2)) {
                return;
            }
        } while (atomicReference.get() == pk4Var);
        ur4.b("Unexpected state change from: " + pk4Var + " to: " + pk4Var2 + ".");
    }

    public final void i() {
        AtomicReference atomicReference;
        pk4 pk4Var;
        do {
            atomicReference = this.h;
            pk4Var = pk4.p;
            if (atomicReference.compareAndSet(pk4Var, pk4.n)) {
                return;
            }
        } while (atomicReference.get() == pk4Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:45:0x00e3, B:48:0x00f2, B:50:0x00f6, B:54:0x0100, B:53:0x00fb, B:55:0x0105, B:56:0x0107, B:62:0x012f, B:64:0x0137, B:59:0x010e, B:61:0x0114, B:68:0x0140, B:69:0x0141, B:70:0x0148, B:71:0x0149, B:72:0x0150, B:23:0x006b, B:46:0x00e8), top: B:77:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:45:0x00e3, B:48:0x00f2, B:50:0x00f6, B:54:0x0100, B:53:0x00fb, B:55:0x0105, B:56:0x0107, B:62:0x012f, B:64:0x0137, B:59:0x010e, B:61:0x0114, B:68:0x0140, B:69:0x0141, B:70:0x0148, B:71:0x0149, B:72:0x0150, B:23:0x006b, B:46:0x00e8), top: B:77:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0137 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:45:0x00e3, B:48:0x00f2, B:50:0x00f6, B:54:0x0100, B:53:0x00fb, B:55:0x0105, B:56:0x0107, B:62:0x012f, B:64:0x0137, B:59:0x010e, B:61:0x0114, B:68:0x0140, B:69:0x0141, B:70:0x0148, B:71:0x0149, B:72:0x0150, B:23:0x006b, B:46:0x00e8), top: B:77:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:1: B:25:0x007b->B:85:?, LOOP_END, SYNTHETIC] */
    public final boolean j(gr5 gr5Var) throws Exception {
        long j;
        pk4 pk4Var = pk4.o;
        AtomicReference atomicReference = this.h;
        try {
            int iOrdinal = ((pk4) atomicReference.get()).ordinal();
            pk4 pk4Var2 = pk4.n;
            tx0 tx0Var = this.a;
            ox0 ox0Var = this.b;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    z92 z92Var = this.c;
                    boolean z = this.e;
                    if (z) {
                        z92Var.z = 0;
                        z92Var.y = true;
                    }
                    this.j = ox0Var.b(tx0Var, gr5Var, this.d);
                    if (z) {
                        if (z92Var.F || z92Var.z != 0) {
                            ur4.a("Cannot disable reuse from root if it was caused by other groups");
                        }
                        z92Var.z = -1;
                        z92Var.y = false;
                    }
                    pk4 pk4Var3 = pk4.m;
                    while (!atomicReference.compareAndSet(pk4Var3, pk4Var2)) {
                        if (atomicReference.get() != pk4Var3) {
                            ur4.b("Unexpected state change from: " + pk4Var3 + " to: " + pk4Var2 + ".");
                            if (this.j.g()) {
                                h();
                            }
                            return f();
                        }
                    }
                    if (this.j.g()) {
                        h();
                    }
                    return f();
                case 3:
                    try {
                        while (!atomicReference.compareAndSet(pk4Var2, pk4Var)) {
                            if (atomicReference.get() != pk4Var2) {
                                ur4.b("Unexpected state change from: " + pk4Var2 + " to: " + pk4Var + ".");
                                j = this.i;
                                this.i = hq2.o();
                                this.j = ox0Var.n(tx0Var, gr5Var, this.j);
                                this.i = j;
                                while (!atomicReference.compareAndSet(pk4Var, pk4Var2)) {
                                    if (atomicReference.get() != pk4Var) {
                                        ur4.b("Unexpected state change from: " + pk4Var + " to: " + pk4Var2 + ".");
                                        if (this.j.g()) {
                                            h();
                                        }
                                        return f();
                                    }
                                }
                                if (this.j.g()) {
                                    h();
                                }
                                return f();
                            }
                        }
                        this.i = hq2.o();
                        this.j = ox0Var.n(tx0Var, gr5Var, this.j);
                        this.i = j;
                        while (!atomicReference.compareAndSet(pk4Var, pk4Var2)) {
                            if (atomicReference.get() != pk4Var) {
                                ur4.b("Unexpected state change from: " + pk4Var + " to: " + pk4Var2 + ".");
                                if (this.j.g()) {
                                    h();
                                }
                                return f();
                            }
                        }
                        if (this.j.g()) {
                            h();
                        }
                        return f();
                    } catch (Throwable th) {
                        this.i = j;
                        while (!atomicReference.compareAndSet(pk4Var, pk4Var2)) {
                            if (atomicReference.get() != pk4Var) {
                                ur4.b("Unexpected state change from: " + pk4Var + " to: " + pk4Var2 + ".");
                                throw th;
                            }
                        }
                        throw th;
                    }
                    j = this.i;
                case 4:
                    ix0.b("Recursive call to resume()");
                    throw new lu0();
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new lu0();
            }
        } catch (Exception e) {
            atomicReference.set(pk4.k);
            throw e;
        }
    }
}
