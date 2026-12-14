package com.aibrowser.runtime;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wy1 extends x26 implements k82 {
    public FileOutputStream k;
    public FileOutputStream l;
    public boolean m;
    public final /* synthetic */ xy1 n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy1(xy1 xy1Var, Object obj, g11 g11Var) {
        super(1, g11Var);
        this.n = xy1Var;
        this.o = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((wy1) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new wy1(this.n, this.o, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Exception {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        File file = this.n.a;
        boolean z = this.m;
        nm6 nm6Var = nm6.a;
        if (!z) {
            et2.M(obj);
            try {
                fileOutputStream = new FileOutputStream(file);
                Object obj2 = this.o;
                try {
                    dm6 dm6Var = new dm6(fileOutputStream);
                    this.k = fileOutputStream;
                    this.l = fileOutputStream;
                    this.m = true;
                    hq3.p(obj2, dm6Var);
                    e31 e31Var = e31.k;
                    if (nm6Var == e31Var) {
                        return e31Var;
                    }
                    fileOutputStream2 = fileOutputStream;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    throw th;
                }
            } catch (Exception e) {
                if (e instanceof FileNotFoundException) {
                    throw zf8.a(file.getParent(), (FileNotFoundException) e);
                }
                throw e;
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fileOutputStream = this.l;
            fileOutputStream2 = this.k;
            try {
                et2.M(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    t60.r(fileOutputStream2, th);
                    throw th3;
                }
            }
        }
        fileOutputStream.getFD().sync();
        t60.r(fileOutputStream2, null);
        return nm6Var;
    }
}
