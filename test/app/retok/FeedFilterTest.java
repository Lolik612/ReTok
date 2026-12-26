package app.retok;

public class FeedFilterTest {
    static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError(name);
    }

    public static void main(String[] args) {
        FeedFilter f = new FeedFilter();
        f.blockTag("#НейроСлоп");
        check(f.shouldHide(new FeedItem(true, false, false, "")), "ad");
        check(!f.shouldHide(new FeedItem(false, true, false, "")), "live allowed by default");
        check(f.shouldHide(new FeedItem(false, false, false, "топ #нейрослоп")), "tag");
        check(!f.shouldHide(new FeedItem(false, false, false, "#нейрослопы")), "whole tag only");
        check(!f.shouldHide(new FeedItem(false, false, false, null)), "no description");
        f.hideLive = true;
        f.hidePhotos = true;
        check(f.shouldHide(new FeedItem(false, true, false, "")), "live");
        check(f.shouldHide(new FeedItem(false, false, true, "")), "photo");
        System.out.println("OK");
    }
}
