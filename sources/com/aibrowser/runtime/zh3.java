package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class zh3 implements z72 {
    public final ci3 k;
    public final z72 l;
    public volatile Object m;

    public zh3(ci3 ci3Var, z72 z72Var) {
        if (ci3Var == null) {
            d(0);
            throw null;
        }
        this.m = bi3.k;
        this.k = ci3Var;
        this.l = z72Var;
    }

    public static /* synthetic */ void d(int i) {
        String str = (i == 2 || i == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i == 2 || i == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 2) {
            objArr[1] = "recursionDetected";
        } else if (i != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i != 2 && i != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:7:0x0015, B:9:0x001b, B:15:0x002a, B:17:0x0035, B:22:0x0042, B:24:0x004a, B:25:0x004d, B:29:0x005c, B:31:0x0062, B:33:0x0066, B:34:0x006d, B:35:0x0074, B:36:0x0075, B:37:0x007b, B:26:0x004f), top: B:40:0x0015, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004d A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:7:0x0015, B:9:0x001b, B:15:0x002a, B:17:0x0035, B:22:0x0042, B:24:0x004a, B:25:0x004d, B:29:0x005c, B:31:0x0062, B:33:0x0066, B:34:0x006d, B:35:0x0074, B:36:0x0075, B:37:0x007b, B:26:0x004f), top: B:40:0x0015, inners: #1 }] */
    @Override // com.aibrowser.runtime.z72
    public Object a() throws Throwable {
        Object objA;
        qh0 qh0VarG;
        bi3 bi3Var = bi3.m;
        bi3 bi3Var2 = bi3.l;
        Object obj = this.m;
        if (!(obj instanceof bi3)) {
            vu7.a(obj);
            return obj;
        }
        this.k.a.lock();
        try {
            Object obj2 = this.m;
            if (!(obj2 instanceof bi3)) {
                vu7.a(obj2);
                this.k.a.unlock();
                return obj2;
            }
            if (obj2 == bi3Var2) {
                this.m = bi3Var;
                qh0 qh0VarG2 = g(true);
                if (!qh0VarG2.b) {
                    objA = qh0VarG2.c;
                } else if (obj2 == bi3Var) {
                    qh0VarG = g(false);
                    if (qh0VarG.b) {
                        this.m = bi3Var2;
                        try {
                            objA = this.l.a();
                            e(objA);
                            this.m = objA;
                        } catch (Throwable th) {
                            if (jh8.a(th)) {
                                this.m = bi3.k;
                                throw th;
                            }
                            if (this.m == bi3Var2) {
                                this.m = new gy6(th);
                            }
                            this.k.b.getClass();
                            throw th;
                        }
                    } else {
                        objA = qh0VarG.c;
                    }
                } else {
                    this.m = bi3Var2;
                    objA = this.l.a();
                    e(objA);
                    this.m = objA;
                }
            } else if (obj2 == bi3Var) {
                qh0VarG = g(false);
                if (qh0VarG.b) {
                    objA = qh0VarG.c;
                } else {
                    this.m = bi3Var2;
                    objA = this.l.a();
                    e(objA);
                    this.m = objA;
                }
            } else {
                this.m = bi3Var2;
                objA = this.l.a();
                e(objA);
                this.m = objA;
            }
            this.k.a.unlock();
            return objA;
        } catch (Throwable th2) {
            this.k.a.unlock();
            throw th2;
        }
    }

    public qh0 g(boolean z) {
        qh0 qh0VarD = this.k.d("in a lazy value", null);
        if (qh0VarD != null) {
            return qh0VarD;
        }
        d(2);
        throw null;
    }

    public void e(Object obj) {
    }
}
