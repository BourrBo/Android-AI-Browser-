package com.aibrowser.runtime;

import java.io.BufferedInputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nh0 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static mh0 a(String str) {
        BufferedInputStream bufferedInputStreamD;
        ConcurrentHashMap concurrentHashMap = a;
        mh0 mh0Var = (mh0) concurrentHashMap.get(str);
        if (mh0Var != null) {
            return mh0Var;
        }
        qh0 qh0Var = new qh0();
        try {
            bufferedInputStreamD = qh0.d(str);
            try {
                qh0Var.b = false;
                mh0 mh0VarH = qh0Var.h(bufferedInputStreamD);
                bufferedInputStreamD.close();
                concurrentHashMap.put(mh0VarH.b, mh0VarH);
                return mh0VarH;
            } catch (Throwable th) {
                th = th;
                if (bufferedInputStreamD != null) {
                    bufferedInputStreamD.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStreamD = null;
        }
    }
}
