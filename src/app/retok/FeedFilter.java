package app.retok;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Решает, скрывать ли видео из ленты. */
public final class FeedFilter {
    private static final Pattern TAG = Pattern.compile("#([\\p{L}\\p{M}\\p{N}_]+)");

    public boolean hideAds = true;
    public boolean hideLive = false;
    public boolean hidePhotos = false;
    private final Set<String> blockedTags = new HashSet<>();

    public void blockTag(String tag) {
        String clean = tag.trim().replaceFirst("^#", "").toLowerCase(Locale.ROOT);
        if (!clean.isEmpty()) blockedTags.add(clean);
    }

    public boolean shouldHide(FeedItem item) {
        if (hideAds && item.ad()) return true;
        if (hideLive && item.live()) return true;
        if (hidePhotos && item.photo()) return true;
        if (item.description() == null) return false;
        Matcher m = TAG.matcher(item.description());
        while (m.find()) {
            if (blockedTags.contains(m.group(1).toLowerCase(Locale.ROOT))) return true;
        }
        return false;
    }
}
