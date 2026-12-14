package com.aibrowser.runtime;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tu6 {
    public static final vu6 a;

    static {
        vu6 sr8Var;
        try {
            sr8Var = new fr2(x60.a(WebViewProviderFactoryBoundaryInterface.class, rb8.b()), (byte) 29);
        } catch (ClassNotFoundException unused) {
            sr8Var = new sr8((byte) 5);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        a = sr8Var;
    }
}
