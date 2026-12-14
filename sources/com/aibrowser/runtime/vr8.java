package com.aibrowser.runtime;

import android.os.Parcelable;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vr8 {
    public static final Class a(nn5 nn5Var) {
        String strA0 = q06.a0(nn5Var.a(), "?", "");
        try {
            return Class.forName(strA0);
        } catch (ClassNotFoundException unused) {
            if (j06.f0(strA0, ".", false)) {
                Pattern patternCompile = Pattern.compile("(\\.+)(?!.*\\.)");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(strA0).replaceAll("\\$");
                strReplaceAll.getClass();
                return Class.forName(strReplaceAll);
            }
            String strL = ps4.l("Cannot find class with name \"", nn5Var.a(), "\". Ensure that the serialName for this argument is the default fully qualified name");
            if (nn5Var.h() instanceof sn5) {
                strL = strL.concat(".\nIf the build is minified, try annotating the Enum class with \"androidx.annotation.Keep\" to ensure the Enum is not removed.");
            }
            lw.n(strL);
            return null;
        }
    }

    public static final dx3 b(nn5 nn5Var) {
        dx3 cx3Var;
        nn5Var.getClass();
        Class clsA = a(nn5Var);
        if (Parcelable.class.isAssignableFrom(clsA)) {
            cx3Var = new bx3(clsA);
        } else if (Enum.class.isAssignableFrom(clsA)) {
            cx3Var = new ax3(clsA);
        } else {
            cx3Var = Serializable.class.isAssignableFrom(clsA) ? new cx3(clsA) : null;
        }
        return cx3Var == null ? ul6.r : cx3Var;
    }

    public static final vo2 c(nn5 nn5Var) {
        nn5Var.getClass();
        return new vo2(a(nn5Var.i(0)));
    }

    public static final dx3 d(nn5 nn5Var) {
        nn5Var.getClass();
        Class clsA = a(nn5Var);
        return Enum.class.isAssignableFrom(clsA) ? new wo2(clsA) : ul6.r;
    }
}
