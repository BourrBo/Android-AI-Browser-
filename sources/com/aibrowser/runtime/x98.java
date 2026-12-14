package com.aibrowser.runtime;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x98 {
    public static final void a(f44 f44Var, fk3 fk3Var) {
        f44Var.getClass();
        fk3Var.getClass();
        fk3Var.f(false);
        try {
            f44Var.b().a();
        } finally {
            fk3Var.f(true);
        }
    }

    public static boolean b(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }
}
