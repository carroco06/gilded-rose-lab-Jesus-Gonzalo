package com.gildedrose;

class GildedRose {
    Item[] items;

    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED_PREFIX = "Conjured ";
    private static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_PASS_DOUBLE_QUALITY_DAYS = 11;
    private static final int BACKSTAGE_PASS_TRIPLE_QUALITY_DAYS = 6;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (item.name.equals(SULFURAS)) {
                continue;
            }

            if (item.name.equals(AGED_BRIE)) {
                increaseQuality(item, 1);
                if (item.sellIn <= 0) {
                    increaseQuality(item, 1);
                }
            } else if (item.name.equals(BACKSTAGE_PASS)) {
                if (item.sellIn <= 0) {
                    item.quality = 0;
                } else {
                    increaseQuality(item, 1);
                    if (item.sellIn < BACKSTAGE_PASS_DOUBLE_QUALITY_DAYS) {
                        increaseQuality(item, 1);
                    }
                    if (item.sellIn < BACKSTAGE_PASS_TRIPLE_QUALITY_DAYS) {
                        increaseQuality(item, 1);
                    }
                }
            } else {
                int loss = item.name.startsWith(CONJURED_PREFIX) ? 2 : 1;
                decreaseQuality(item, loss);
                if (item.sellIn <= 0) {
                    decreaseQuality(item, loss);
                }
            }

            item.sellIn--;
        }
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }
}
