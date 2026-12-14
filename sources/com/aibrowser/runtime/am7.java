package com.aibrowser.runtime;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class am7 {
    public static final mv0 a = new mv0(655337329, false, new yv0((byte) 2));
    public static final mv0 b = new mv0(-1335979200, false, new yv0((byte) 4));
    public static final mv0 c = new mv0(-467101195, false, new yv0((byte) 11));
    public static final mv0 d = new mv0(-913784942, false, new yv0((byte) 16));
    public static final mv0 e = new mv0(662782106, false, new yv0((byte) 17));
    public static final mv0 f = new mv0(-393020482, false, new yv0((byte) 19));
    public static final mv0 g = new mv0(-2145287301, false, new yv0((byte) 20));
    public static final mv0 h = new mv0(-1255324643, false, new yv0((byte) 21));
    public static final mv0 i = new mv0(-183424942, false, new yv0((byte) 22));
    public static final mv0 j = new mv0(-1349674295, false, new yv0((byte) 23));
    public static final mv0 k = new mv0(-1801754204, false, new yv0((byte) 10));
    public static final mv0 l = new mv0(1042400041, false, new yv0((byte) 18));
    public static final mv0 m = new mv0(-646000100, false, new yv0((byte) 24));
    public static final mv0 n = new mv0(-1563321773, false, new yv0((byte) 25));
    public static final mv0 o = new mv0(-2133600481, false, new xv0((byte) 14));
    public static final mv0 p = new mv0(1768367870, false, new xv0((byte) 15));
    public static final mv0 q = new mv0(967889823, false, new yv0((byte) 26));
    public static final mv0 r = new mv0(-85449251, false, new yv0((byte) 27));
    public static final mv0 s = new mv0(-2055921552, false, new xv0((byte) 16));
    public static final mv0 t = new mv0(127401200, false, new yv0((byte) 3));
    public static final mv0 u = new mv0(-761961397, false, new yv0((byte) 5));
    public static final mv0 v = new mv0(1583559860, false, new yv0((byte) 6));
    public static final mv0 w = new mv0(-176908833, false, new xv0((byte) 8));
    public static final mv0 x = new mv0(-1640893857, false, new yv0((byte) 7));
    public static final mv0 y = new mv0(-2070188253, false, new yv0((byte) 8));
    public static final mv0 z = new mv0(1358562351, false, new yv0((byte) 9));
    public static final mv0 A = new mv0(1284322578, false, new xv0((byte) 9));
    public static final mv0 B = new mv0(-2006420148, false, new xv0((byte) 10));
    public static final mv0 C = new mv0(49739591, false, new xv0((byte) 11));
    public static final mv0 D = new mv0(-949371942, false, new xv0((byte) 12));
    public static final mv0 E = new mv0(1533106840, false, new yv0((byte) 12));
    public static final mv0 F = new mv0(1655244879, false, new yv0((byte) 13));
    public static final mv0 G = new mv0(1001938872, false, new yv0((byte) 14));
    public static final mv0 H = new mv0(47604094, false, new xv0((byte) 13));
    public static final mv0 I = new mv0(-1151697410, false, new yv0((byte) 15));

    public static void a(File file, byte[] bArr) {
        File file2 = new File(file.getParentFile(), file.getName() + ".part");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
