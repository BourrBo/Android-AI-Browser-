package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wh3 extends zh3 implements o04 {
    public volatile d14 n;
    public final /* synthetic */ m o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh3(ci3 ci3Var, d2 d2Var, m mVar) {
        super(ci3Var, d2Var);
        this.o = mVar;
        if (ci3Var == null) {
            h(0);
            throw null;
        }
        this.n = null;
    }

    public static /* synthetic */ void d(int i) {
        String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i != 2 ? 2 : 3];
        if (i != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ void h(int i) {
        String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 2 ? 3 : 2];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // com.aibrowser.runtime.zh3, com.aibrowser.runtime.z72
    public final Object a() throws Throwable {
        Object objA;
        d14 d14Var = this.n;
        if (d14Var == null || ((Thread) d14Var.m) != Thread.currentThread()) {
            objA = super.a();
        } else if (((Thread) d14Var.m) == Thread.currentThread()) {
            objA = d14Var.l;
        } else {
            lw.r("No value in this thread (hasValue should be checked before)");
            objA = null;
        }
        if (objA != null) {
            return objA;
        }
        h(2);
        throw null;
    }

    @Override // com.aibrowser.runtime.zh3
    public final void e(Object obj) {
        this.n = new d14(obj, (byte) 21);
        try {
            if (obj == null) {
                d(2);
                throw null;
            }
            this.o.A(obj);
            this.n = null;
        } catch (Throwable th) {
            this.n = null;
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.zh3
    public final qh0 g(boolean z) {
        return new qh0(new f2(qp2.V(xu1.d)), false, (byte) 4);
    }
}
