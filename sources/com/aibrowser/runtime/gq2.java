package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gq2 {
    public final AiBrowserDatabase_Impl a;
    public final yh6 b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final AtomicInteger e;
    public final xx0 f;
    public final xx0 g;
    public final Object h;

    public gq2(AiBrowserDatabase_Impl aiBrowserDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.a = aiBrowserDatabase_Impl;
        yh6 yh6Var = new yh6(aiBrowserDatabase_Impl, linkedHashMap, linkedHashMap2, strArr, aiBrowserDatabase_Impl.k, new x(1, this, gq2.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, (byte) 2));
        this.b = yh6Var;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new AtomicInteger(0);
        this.f = new xx0(this, (byte) 21);
        this.g = new xx0(this, (byte) 22);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.h = new Object();
        yh6Var.k = new ai(this, (byte) 12);
    }

    public final v12 a(String[] strArr, boolean z) {
        hw2.y(this.a);
        yh6 yh6Var = this.b;
        gh4 gh4VarH = yh6Var.h(strArr);
        String[] strArr2 = (String[]) gh4VarH.k;
        int[] iArr = (int[]) gh4VarH.l;
        strArr2.getClass();
        iArr.getClass();
        return new v12(new x12(new sk((byte) 4, null, this), new d45(new rh6(yh6Var, iArr, z, strArr2, null), (byte) 26)), new fq2((byte) 0, null, this), (byte) 0);
    }

    public final void b() {
        if (((AtomicBoolean) this.a.g.n).get()) {
            return;
        }
        this.b.d(this.f, this.g);
    }

    public final Object c(x26 x26Var) {
        hw2.y(this.a);
        Object objG = this.b.g(x26Var);
        return objG == e31.k ? objG : nm6.a;
    }
}
