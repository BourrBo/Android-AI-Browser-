package com.aibrowser.runtime;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t25 {
    public static final Object a = new Object();

    public static ya4 a(vh0 vh0Var, lc lcVar) throws IOException {
        ci0 ci0Var = ci0.Z4;
        ci0 ci0Var2 = ci0.M1;
        th0 th0VarL0 = vh0Var.l0(ci0Var);
        ci0 ci0Var3 = th0VarL0 instanceof ci0 ? (ci0) th0VarL0 : ci0Var2;
        if (!ci0Var2.equals(ci0Var3)) {
            Log.e("PdfBox-Android", "Expected 'Font' dictionary but found '" + ci0Var3.k + "'");
        }
        ci0 ci0VarJ0 = vh0Var.j0(ci0.M4);
        if (ci0.b5.equals(ci0VarJ0)) {
            th0 th0VarL1 = vh0Var.l0(ci0.O1);
            if (th0VarL1 instanceof vh0) {
                if (((vh0) th0VarL1).k.containsKey(ci0.S1)) {
                    return new xd4(vh0Var);
                }
            }
            return new yd4(vh0Var);
        }
        if (ci0.k3.equals(ci0VarJ0)) {
            th0 th0VarL2 = vh0Var.l0(ci0.O1);
            if (th0VarL2 instanceof vh0) {
                if (((vh0) th0VarL2).k.containsKey(ci0.S1)) {
                    return new xd4(vh0Var);
                }
            }
            return new yb4(vh0Var);
        }
        if (ci0.X4.equals(ci0VarJ0)) {
            return new vd4(vh0Var);
        }
        if (ci0.c5.equals(ci0VarJ0)) {
            return new zd4(vh0Var, lcVar);
        }
        if (ci0.a5.equals(ci0VarJ0)) {
            return new wd4(vh0Var);
        }
        if (ci0.w0.equals(ci0VarJ0)) {
            lw.u("Type 0 descendant font not allowed");
            return null;
        }
        if (ci0.x0.equals(ci0VarJ0)) {
            lw.u("Type 2 descendant font not allowed");
            return null;
        }
        Log.w("PdfBox-Android", "Invalid font subtype '" + ci0VarJ0 + "'");
        return new yd4(vh0Var);
    }

    public static final Object b(a03 a03Var) {
        Class clsM = hw2.m(go8.b(a03Var));
        if (clsM.isArray()) {
            Object objNewInstance = Array.newInstance(clsM.getComponentType(), 0);
            objNewInstance.getClass();
            return objNewInstance;
        }
        throw new h31("Cannot instantiate the default empty array of type " + clsM.getSimpleName() + ", because it is not an array type");
    }

    public static final Object c(r25 r25Var) {
        Class clsF;
        r25Var.getClass();
        Object objH = r25Var.H();
        if (!(r25Var instanceof w25) || !wa8.d((w25) r25Var)) {
            Iterator it = r25Var.r().iterator();
            boolean z = false;
            Object obj = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Object next = it.next();
                if (((rz2) next).h() != qz2.n) {
                    if (!z) {
                        z = true;
                        obj = next;
                    }
                }
                obj = null;
                break;
            }
            rz2 rz2Var = (rz2) obj;
            a03 type = rz2Var != null ? rz2Var.getType() : null;
            if (type != null && (clsF = wa8.f(type)) != null) {
                return wa8.b(clsF, r25Var).invoke(objH, null);
            }
        }
        return objH;
    }

    public static final boolean d(r25 r25Var) {
        r25Var.getClass();
        return f(r25Var) && r25Var.D().a().isAnnotation();
    }

    public static final boolean e(r25 r25Var) {
        r25Var.getClass();
        return r25Var.H() != dk0.k;
    }

    public static final boolean f(r25 r25Var) {
        r25Var.getClass();
        return qp2.o(r25Var.getName(), "<init>");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void g(Context context, String str) {
        synchronized (a) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e);
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (FileNotFoundException unused3) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0046 A[EXC_TOP_SPLITTER, PHI: r1
  0x0046: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:29:0x0053, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String h(Context context) {
        String attributeValue;
        synchronized (a) {
            attributeValue = "";
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                try {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    }
                } catch (Throwable th) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused4) {
                return "";
            }
        }
        return attributeValue;
    }

    public static final r25 i(r25 r25Var) {
        return !e(r25Var) ? r25Var : r25Var.M(r25Var.D(), ((s25) r25Var).k);
    }
}
