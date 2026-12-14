package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ka4 {
    public static final int[] a = new int[256];
    public static final HashMap b = new HashMap(256);

    static {
        for (int i = 0; i < 256; i++) {
            if ((i <= 23 || i >= 32) && ((i <= 126 || i >= 161) && i != 173)) {
                a((char) i, i);
            }
        }
        a((char) 728, 24);
        a((char) 711, 25);
        a((char) 710, 26);
        a((char) 729, 27);
        a((char) 733, 28);
        a((char) 731, 29);
        a((char) 730, 30);
        a((char) 732, 31);
        a((char) 65533, 127);
        a((char) 8226, 128);
        a((char) 8224, 129);
        a((char) 8225, 130);
        a((char) 8230, 131);
        a((char) 8212, 132);
        a((char) 8211, 133);
        a((char) 402, 134);
        a((char) 8260, 135);
        a((char) 8249, 136);
        a((char) 8250, 137);
        a((char) 8722, 138);
        a((char) 8240, 139);
        a((char) 8222, 140);
        a((char) 8220, 141);
        a((char) 8221, 142);
        a((char) 8216, 143);
        a((char) 8217, 144);
        a((char) 8218, 145);
        a((char) 8482, 146);
        a((char) 64257, 147);
        a((char) 64258, 148);
        a((char) 321, 149);
        a((char) 338, 150);
        a((char) 352, 151);
        a((char) 376, 152);
        a((char) 381, 153);
        a((char) 305, 154);
        a((char) 322, 155);
        a((char) 339, 156);
        a((char) 353, 157);
        a((char) 382, 158);
        a((char) 65533, 159);
        a((char) 8364, 160);
    }

    public static void a(char c, int i) {
        a[i] = c;
        b.put(Character.valueOf(c), Integer.valueOf(i));
    }
}
