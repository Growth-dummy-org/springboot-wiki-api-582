package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 2). */
public final class WikiStats {

    private WikiStats() {
    }

    public static int count(List<Wiki> items) {
        return items == null ? 0 : items.size();
    }
}
