package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hz5 implements s91 {
    public final an5 a;

    public hz5(an5 an5Var) {
        this.a = an5Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    @Override // com.aibrowser.runtime.s91
    public final x40 a(rw5 rw5Var, a74 a74Var) {
        ImageDecoder.Source sourceCreateSource;
        pj4 pj4VarQ;
        Bitmap.Config configA = bj2.a(a74Var);
        Context context = a74Var.a;
        if (configA == Bitmap.Config.ARGB_8888 || configA == Bitmap.Config.HARDWARE) {
            dj2 dj2Var = rw5Var.a;
            if (dj2Var.getFileSystem() != ty1.k || (pj4VarQ = dj2Var.Q()) == null) {
                el8 el8VarS = dj2Var.s();
                if (el8VarS instanceof px) {
                    sourceCreateSource = ImageDecoder.createSource(context.getAssets(), ((px) el8VarS).a);
                } else if (el8VarS instanceof o01) {
                    try {
                        final AssetFileDescriptor assetFileDescriptor = ((o01) el8VarS).a;
                        Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                        sourceCreateSource = ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: com.aibrowser.runtime.kz5
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return assetFileDescriptor;
                            }
                        });
                    } catch (ErrnoException unused) {
                        sourceCreateSource = null;
                    }
                } else if (el8VarS instanceof n55) {
                    n55 n55Var = (n55) el8VarS;
                    if (n55Var.a.equals(context.getPackageName())) {
                        sourceCreateSource = ImageDecoder.createSource(context.getResources(), n55Var.b);
                    } else if (el8VarS instanceof of0) {
                        sourceCreateSource = ImageDecoder.createSource(((of0) el8VarS).a);
                    } else {
                        sourceCreateSource = null;
                    }
                } else if (el8VarS instanceof of0) {
                    sourceCreateSource = ImageDecoder.createSource(((of0) el8VarS).a);
                } else {
                    sourceCreateSource = null;
                }
            } else {
                sourceCreateSource = ImageDecoder.createSource(pj4VarQ.toFile());
            }
            if (sourceCreateSource != null) {
                return new x40(sourceCreateSource, rw5Var.a, a74Var, this.a);
            }
        }
        return null;
    }
}
