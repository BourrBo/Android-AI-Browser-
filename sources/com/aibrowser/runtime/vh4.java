package com.aibrowser.runtime;

import java.io.EOFException;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vh4 extends uk7 {
    public final Method e;
    public final int f;
    public final String g;
    public final boolean h;

    public vh4(Method method, int i, String str, boolean z) {
        this.e = method;
        this.f = i;
        Objects.requireNonNull(str, "name == null");
        this.g = str;
        this.h = z;
    }

    @Override // com.aibrowser.runtime.uk7
    public final void a(y45 y45Var, Object obj) throws EOFException {
        String strO;
        String str = this.g;
        if (obj == null) {
            throw mu7.k(this.e, this.f, ps4.l("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        String string = obj.toString();
        if (y45Var.c == null) {
            throw new AssertionError();
        }
        int length = string.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strO = string;
                break;
            }
            int iCodePointAt = string.codePointAt(iCharCount);
            boolean z = this.h;
            int i = 47;
            int i2 = -1;
            int i3 = 127;
            int i4 = 32;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                id0 id0Var = new id0();
                id0Var.p0(0, string, iCharCount);
                id0 id0Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = string.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < i4 || iCodePointAt2 >= i3 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != i2 || (!z && (iCodePointAt2 == i || iCodePointAt2 == 37))) {
                            if (id0Var2 == null) {
                                id0Var2 = new id0();
                            }
                            id0Var2.r0(iCodePointAt2);
                            long j = id0Var2.l;
                            long j2 = 0;
                            while (j2 < j) {
                                byte bX = id0Var2.x(j2);
                                id0Var.l0(37);
                                char[] cArr = y45.l;
                                id0Var.l0(cArr[((bX & 255) >> 4) & 15]);
                                id0Var.l0(cArr[bX & 15]);
                                j2++;
                                id0Var2 = id0Var2;
                            }
                            id0Var2.a();
                        } else {
                            id0Var.r0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i = 47;
                    i2 = -1;
                    i3 = 127;
                    i4 = 32;
                }
                strO = id0Var.O();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = y45Var.c.replace("{" + str + "}", strO);
        if (y45.m.matcher(strReplace).matches()) {
            lw.n("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
        } else {
            y45Var.c = strReplace;
        }
    }
}
