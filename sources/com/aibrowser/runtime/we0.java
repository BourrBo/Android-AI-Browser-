package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class we0 {
    public final List a;
    public final LinkedHashMap b;
    public final ArrayList c;

    public we0() {
        r90 r90Var = new r90("reduce_motion", "Reduce page motion", "Minimizes CSS transitions, animations, and smooth scrolling for calmer pages.");
        Set set = t90.a;
        List listW = qp2.W(new xe0(r90Var, new s90("reduce_motion", "\n(() => {\n  'use strict';\n  if (location.protocol !== 'https:') return;\n  const id = 'ai-browser-extension-reduce-motion';\n  const install = () => {\n    if (document.getElementById(id)) return;\n    const style = document.createElement('style');\n    style.id = id;\n    style.textContent = 'html{scroll-behavior:auto!important}*,*::before,*::after{animation-duration:.01ms!important;animation-iteration-count:1!important;transition-duration:.01ms!important}';\n    (document.head || document.documentElement).appendChild(style);\n  };\n  install();\n  if (!document.head) new MutationObserver((_, observer) => { if (document.head) { install(); observer.disconnect(); } }).observe(document.documentElement || document, {childList:true});\n})();\n", set)), new xe0(new r90("focus_outlines", "Visible keyboard focus", "Adds a strong focus indicator when navigating page controls with a keyboard."), new s90("focus_outlines", "\n(() => {\n  'use strict';\n  if (location.protocol !== 'https:') return;\n  const id = 'ai-browser-extension-focus-outlines';\n  const install = () => {\n    if (document.getElementById(id)) return;\n    const style = document.createElement('style');\n    style.id = id;\n    style.textContent = ':where(a,button,input,select,textarea,[tabindex]):focus-visible{outline:3px solid #ffbf47!important;outline-offset:3px!important}';\n    (document.head || document.documentElement).appendChild(style);\n  };\n  install();\n  if (!document.head) new MutationObserver((_, observer) => { if (document.head) { install(); observer.disconnect(); } }).observe(document.documentElement || document, {childList:true});\n})();\n", set)), new xe0(new r90("clean_print", "Clean article printing", "Hides common navigation and complementary regions only while a page is printed."), new s90("clean_print", "\n(() => {\n  'use strict';\n  if (location.protocol !== 'https:') return;\n  const id = 'ai-browser-extension-clean-print';\n  const install = () => {\n    if (document.getElementById(id)) return;\n    const style = document.createElement('style');\n    style.id = id;\n    style.textContent = '@media print{nav,aside,[role=\"navigation\"],[role=\"complementary\"]{display:none!important}}';\n    (document.head || document.documentElement).appendChild(style);\n  };\n  install();\n  if (!document.head) new MutationObserver((_, observer) => { if (document.head) { install(); observer.disconnect(); } }).observe(document.documentElement || document, {childList:true});\n})();\n", set)));
        this.a = listW;
        int iT = il3.T(js0.p0(listW, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT < 16 ? 16 : iT);
        for (Object obj : listW) {
            linkedHashMap.put(((xe0) obj).a.a, obj);
        }
        this.b = linkedHashMap;
        List list = this.a;
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((xe0) it.next()).a);
        }
        this.c = arrayList;
    }
}
