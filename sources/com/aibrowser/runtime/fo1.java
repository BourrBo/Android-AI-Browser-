package com.aibrowser.runtime;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fo1 {
    public static Boolean d = null;
    public static String e = null;
    public static boolean f = false;
    public static int g = -1;
    public static Boolean h;
    public static vo8 l;
    public static wp8 m;
    public final Context a;
    public static final ThreadLocal i = new ThreadLocal();
    public static final t71 j = new t71((byte) 2);
    public static final ce5 k = new ce5();
    public static final nr5 b = new nr5();
    public static final pw5 c = new pw5(6);

    public fo1(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (es8.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x025d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0263  */
    /* JADX WARN: Code duplicated, block: B:120:0x026c  */
    /* JADX WARN: Code duplicated, block: B:125:0x027d A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:7:0x004b, B:11:0x007f, B:18:0x008b, B:21:0x0091, B:24:0x00a5, B:102:0x0209, B:103:0x0210, B:106:0x0213, B:107:0x0214, B:108:0x021b, B:125:0x027d, B:126:0x028e, B:109:0x021c, B:111:0x023a, B:113:0x0249, B:123:0x0275, B:124:0x027c, B:127:0x028f, B:128:0x02bb), top: B:142:0x004b, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:7:0x004b, B:11:0x007f, B:18:0x008b, B:21:0x0091, B:24:0x00a5, B:102:0x0209, B:103:0x0210, B:106:0x0213, B:107:0x0214, B:108:0x021b, B:125:0x027d, B:126:0x028e, B:109:0x021c, B:111:0x023a, B:113:0x0249, B:123:0x0275, B:124:0x027c, B:127:0x028f, B:128:0x02bb), top: B:142:0x004b, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0 A[Catch: all -> 0x01fd, TryCatch #7 {, blocks: (B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x01ff, B:99:0x0206), top: B:149:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TRY_ENTER, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00db A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TRY_ENTER, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0155 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0160 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x017f A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0192 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x019a A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ab A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01b5 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c6 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01dc A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01e5 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01ed A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5 A[Catch: all -> 0x0114, bo1 -> 0x0117, RemoteException -> 0x011a, TryCatch #8 {RemoteException -> 0x011a, bo1 -> 0x0117, all -> 0x0114, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d5, B:39:0x00db, B:41:0x00e3, B:43:0x00e7, B:44:0x00f3, B:51:0x00fe, B:59:0x0132, B:61:0x013a, B:63:0x0142, B:64:0x0149, B:58:0x011d, B:67:0x014c, B:68:0x014d, B:69:0x0154, B:70:0x0155, B:71:0x015c, B:74:0x015f, B:75:0x0160, B:77:0x017f, B:79:0x0192, B:81:0x019a, B:87:0x01d6, B:89:0x01dc, B:90:0x01e5, B:91:0x01ec, B:82:0x01ab, B:83:0x01b2, B:85:0x01b5, B:86:0x01c6, B:92:0x01ed, B:93:0x01f4, B:94:0x01f5, B:95:0x01fc, B:101:0x0208), top: B:151:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ff A[Catch: all -> 0x01fd, TRY_ENTER, TryCatch #7 {, blocks: (B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x01ff, B:99:0x0206), top: B:149:0x00aa }] */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x027d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0160, please report this as an issue */
    public static fo1 c(Context context, eo1 eo1Var, String str) throws Throwable {
        long j2;
        fo1 fo1Var;
        int i2;
        Boolean bool;
        vo8 vo8VarH;
        int i3;
        gi2 gi2VarG;
        Object objH;
        fo1 fo1Var2;
        ek8 ek8Var;
        wp8 wp8Var;
        ek8 ek8Var2;
        boolean z;
        gi2 gi2VarG2;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new bo1("null application Context");
        }
        ThreadLocal threadLocal = i;
        ek8 ek8Var3 = (ek8) threadLocal.get();
        ek8 ek8Var4 = new ek8();
        threadLocal.set(ek8Var4);
        t71 t71Var = j;
        Long l2 = (Long) t71Var.get();
        long jLongValue = l2.longValue();
        try {
            t71Var.set(Long.valueOf(SystemClock.elapsedRealtime()));
            do1 do1VarB = eo1Var.b(context, str, k);
            j2 = jLongValue;
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + do1VarB.b + " and remote module " + str + ":" + do1VarB.c);
                int i4 = do1VarB.d;
                if (i4 != 0) {
                    if (i4 != -1) {
                        if (i4 == 1 || do1VarB.c != 0) {
                            if (i4 == -1) {
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                fo1Var = new fo1(applicationContext);
                            } else {
                                if (i4 == 1) {
                                    throw new bo1("VersionPolicy returned invalid code:" + i4);
                                }
                                try {
                                    i2 = do1VarB.c;
                                    try {
                                        synchronized (fo1.class) {
                                            if (g(context)) {
                                                throw new bo1("Remote loading disabled");
                                            }
                                            bool = d;
                                        }
                                        if (bool != null) {
                                            throw new bo1("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                            synchronized (fo1.class) {
                                                wp8Var = m;
                                            }
                                            if (wp8Var != null) {
                                                throw new bo1("DynamiteLoaderV2 was not cached.");
                                            }
                                            ek8Var2 = (ek8) threadLocal.get();
                                            if (ek8Var2 != null || ek8Var2.a == null) {
                                                throw new bo1("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = ek8Var2.a;
                                            new y14(null);
                                            synchronized (fo1.class) {
                                                z = g >= 2;
                                            }
                                            if (z) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                gi2VarG2 = wp8Var.h(new y14(applicationContext2), str, i2, new y14(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                gi2VarG2 = wp8Var.g(new y14(applicationContext2), str, i2, new y14(cursor2));
                                            }
                                            Context context2 = (Context) y14.h(gi2VarG2);
                                            if (context2 == null) {
                                                throw new bo1("Failed to get module context");
                                            }
                                            fo1Var2 = new fo1(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                            vo8VarH = h(context);
                                            if (vo8VarH != null) {
                                                throw new bo1("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel parcelC = vo8VarH.c(vo8VarH.d(), 6);
                                            i3 = parcelC.readInt();
                                            parcelC.recycle();
                                            if (i3 >= 3) {
                                                ek8Var = (ek8) threadLocal.get();
                                                if (ek8Var != null) {
                                                    throw new bo1("No cached result cursor holder");
                                                }
                                                gi2VarG = vo8VarH.h(new y14(context), str, i2, new y14(ek8Var.a));
                                            } else if (i3 == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                gi2VarG = vo8VarH.i(new y14(context), str, i2);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                gi2VarG = vo8VarH.g(new y14(context), str, i2);
                                            }
                                            objH = y14.h(gi2VarG);
                                            if (objH != null) {
                                                throw new bo1("Failed to load remote module.");
                                            }
                                            fo1Var2 = new fo1((Context) objH);
                                        }
                                        fo1Var = fo1Var2;
                                    } catch (RemoteException e2) {
                                        throw new bo1("Failed to load remote module.", e2);
                                    } catch (bo1 e3) {
                                        throw e3;
                                    } catch (Throwable th) {
                                        throw new bo1("Failed to load remote module.", th);
                                    }
                                } catch (bo1 e4) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e4.getMessage());
                                    int i5 = do1VarB.b;
                                    if (i5 == 0 || eo1Var.b(context, str, new f14(i5, (byte) 3)).d != -1) {
                                        throw new bo1("Remote load failed. No local fallback found.", e4);
                                    }
                                    Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                    fo1Var = new fo1(applicationContext);
                                }
                            }
                            if (j2 == 0) {
                                j.remove();
                            } else {
                                j.set(l2);
                            }
                            cursor = ek8Var4.a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            i.set(ek8Var3);
                            return fo1Var;
                        }
                    } else if (do1VarB.b != 0) {
                        i4 = -1;
                        if (i4 == 1) {
                        }
                        if (i4 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            fo1Var = new fo1(applicationContext);
                        } else {
                            if (i4 == 1) {
                                throw new bo1("VersionPolicy returned invalid code:" + i4);
                            }
                            i2 = do1VarB.c;
                            synchronized (fo1.class) {
                                if (g(context)) {
                                    throw new bo1("Remote loading disabled");
                                }
                                bool = d;
                                if (bool != null) {
                                    throw new bo1("Failed to determine which loading route to use.");
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                    synchronized (fo1.class) {
                                        wp8Var = m;
                                        if (wp8Var != null) {
                                            throw new bo1("DynamiteLoaderV2 was not cached.");
                                        }
                                        ek8Var2 = (ek8) threadLocal.get();
                                        if (ek8Var2 != null) {
                                        }
                                        throw new bo1("No result cursor");
                                    }
                                }
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
                                vo8VarH = h(context);
                                if (vo8VarH != null) {
                                    throw new bo1("Failed to create IDynamiteLoader.");
                                }
                                Parcel parcelC2 = vo8VarH.c(vo8VarH.d(), 6);
                                i3 = parcelC2.readInt();
                                parcelC2.recycle();
                                if (i3 >= 3) {
                                    ek8Var = (ek8) threadLocal.get();
                                    if (ek8Var != null) {
                                        throw new bo1("No cached result cursor holder");
                                    }
                                    gi2VarG = vo8VarH.h(new y14(context), str, i2, new y14(ek8Var.a));
                                } else if (i3 == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    gi2VarG = vo8VarH.i(new y14(context), str, i2);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    gi2VarG = vo8VarH.g(new y14(context), str, i2);
                                }
                                objH = y14.h(gi2VarG);
                                if (objH != null) {
                                    throw new bo1("Failed to load remote module.");
                                }
                                fo1Var2 = new fo1((Context) objH);
                                fo1Var = fo1Var2;
                            }
                        }
                        if (j2 == 0) {
                            j.remove();
                        } else {
                            j.set(l2);
                        }
                        cursor = ek8Var4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        i.set(ek8Var3);
                        return fo1Var;
                    }
                }
                throw new bo1("No acceptable module " + str + " found. Local version is " + do1VarB.b + " and remote version is " + do1VarB.c + ".");
            } catch (Throwable th2) {
                th = th2;
                if (j2 == 0) {
                    j.remove();
                } else {
                    j.set(l2);
                }
                Cursor cursor3 = ek8Var4.a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                i.set(ek8Var3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j2 = jLongValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0098 A[Catch: all -> 0x0037, TryCatch #5 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:48:0x00a1, B:16:0x003c, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:30:0x005c, B:32:0x0064, B:35:0x006b, B:39:0x0080, B:40:0x0088, B:38:0x0072, B:43:0x008b, B:46:0x008e, B:47:0x0098, B:17:0x003f), top: B:138:0x0027, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0163  */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        int i2;
        Cursor cursor;
        try {
            synchronized (fo1.class) {
                Boolean bool = d;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        f(classLoader);
                                    } catch (bo1 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!g(context)) {
                                        return 0;
                                    }
                                    if (f) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iE = e(context, str, z, true);
                                                String str2 = e;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderC = vl7.c();
                                                    if (classLoaderC == null) {
                                                        String str3 = e;
                                                        ip2.i(str3);
                                                        classLoaderC = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    }
                                                    f(classLoaderC);
                                                    declaredField.set(null, classLoaderC);
                                                    d = bool2;
                                                    return iE;
                                                }
                                                return iE;
                                            } catch (bo1 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                d = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e2.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(context, str, z, false);
                    } catch (bo1 e3) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e3.getMessage());
                        return 0;
                    }
                }
                vo8 vo8VarH = h(context);
                try {
                    if (vo8VarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelC = vo8VarH.c(vo8VarH.d(), 6);
                        int i3 = parcelC.readInt();
                        parcelC.recycle();
                        if (i3 >= 3) {
                            ThreadLocal threadLocal = i;
                            ek8 ek8Var = (ek8) threadLocal.get();
                            if (ek8Var != null && (cursor = ek8Var.a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) y14.h(vo8VarH.j(new y14(context), str, z, ((Long) j.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i2 = cursor3.getInt(0);
                                        if (i2 > 0) {
                                            ek8 ek8Var2 = (ek8) threadLocal.get();
                                            if (ek8Var2 == null || ek8Var2.a != null) {
                                                z2 = false;
                                            } else {
                                                ek8Var2.a = cursor3;
                                            }
                                            cursor2 = z2 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e4) {
                                    remoteException = e4;
                                    cursor2 = cursor3;
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i3 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            y14 y14Var = new y14(context);
                            Parcel parcelD = vo8VarH.d();
                            do7.c(parcelD, y14Var);
                            parcelD.writeString(str);
                            parcelD.writeInt(z ? 1 : 0);
                            Parcel parcelC2 = vo8VarH.c(parcelD, 5);
                            i2 = parcelC2.readInt();
                            parcelC2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            y14 y14Var2 = new y14(context);
                            Parcel parcelD2 = vo8VarH.d();
                            do7.c(parcelD2, y14Var2);
                            parcelD2.writeString(str);
                            parcelD2.writeInt(z ? 1 : 0);
                            Parcel parcelC3 = vo8VarH.c(parcelD2, 3);
                            i2 = parcelC3.readInt();
                            parcelC3.recycle();
                        }
                        return i2;
                    } catch (RemoteException e5) {
                        remoteException = e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                ip2.i(context);
                throw th5;
            } catch (Exception e6) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e6);
                throw th5;
            }
        }
    }

    public static int e(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        boolean z3;
        Cursor cursor = null;
        try {
            try {
                boolean z4 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) j.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z5 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (fo1.class) {
                                    try {
                                        e = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            g = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = cursorQuery.getInt(columnIndex2) != 0;
                                            f = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                ek8 ek8Var = (ek8) i.get();
                                if (ek8Var == null || ek8Var.a != null) {
                                    z4 = false;
                                } else {
                                    ek8Var.a = cursorQuery;
                                }
                                cursor = z4 ? null : cursorQuery;
                                z5 = z3;
                            } else {
                                cursor = cursorQuery;
                            }
                            if (z2 && z5) {
                                throw new bo1("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i2;
                            if (exc instanceof bo1) {
                                throw exc;
                            }
                            throw new bo1("V2 version check failed: " + exc.getMessage(), exc);
                        }
                    } catch (Exception e2) {
                        exc = e2;
                    } catch (Throwable th3) {
                        cursor = cursorQuery;
                        th = th3;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new bo1("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e3) {
                exc = e3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void f(ClassLoader classLoader) throws bo1 {
        try {
            wp8 wp8Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                wp8Var = iInterfaceQueryLocalInterface instanceof wp8 ? (wp8) iInterfaceQueryLocalInterface : new wp8(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", (byte) 1);
            }
            m = wp8Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new bo1("Failed to instantiate dynamite loader", e2);
        }
    }

    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(h)) {
            return true;
        }
        boolean z = false;
        if (h == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (kc2.b.d(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            h = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    public static vo8 h(Context context) {
        vo8 vo8Var;
        synchronized (fo1.class) {
            vo8 vo8Var2 = l;
            if (vo8Var2 != null) {
                return vo8Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    vo8Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    vo8Var = iInterfaceQueryLocalInterface instanceof vo8 ? (vo8) iInterfaceQueryLocalInterface : new vo8(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", (byte) 1);
                }
                if (vo8Var != null) {
                    l = vo8Var;
                    return vo8Var;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new bo1("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
