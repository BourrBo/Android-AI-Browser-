package com.aibrowser.runtime;

import java.io.IOException;
import java.io.StringReader;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sm8 {
    public static fu2 a(iv2 iv2Var) {
        int i = iv2Var.x;
        if (i == 2) {
            iv2Var.x = 1;
        }
        try {
            try {
                fu2 fu2VarA = f48.a(iv2Var);
                if (i == 0) {
                    throw null;
                }
                iv2Var.x = i;
                return fu2VarA;
            } catch (OutOfMemoryError | StackOverflowError e) {
                throw new cv2("Failed parsing JSON source: " + iv2Var + " to Json", e);
            }
        } catch (Throwable th) {
            if (i == 0) {
                throw null;
            }
            iv2Var.x = i;
            throw th;
        }
    }

    public static fu2 b(String str) {
        try {
            iv2 iv2Var = new iv2(new StringReader(str));
            fu2 fu2VarA = a(iv2Var);
            fu2VarA.getClass();
            if (!(fu2VarA instanceof vu2) && iv2Var.peek() != 10) {
                throw new nu2("Did not consume the entire document.");
            }
            return fu2VarA;
        } catch (ok3 | NumberFormatException e) {
            throw new nu2(e);
        } catch (IOException e2) {
            throw new nu2(e2);
        }
    }
}
