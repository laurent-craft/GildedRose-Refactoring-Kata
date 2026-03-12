package com.gildedrose.utils;

import com.gildedrose.Item;

public class QualityUtils {

    /**
     * Decrease the item quality, double the rate if item is expired. <br>
     * Quality can't be negative.
     * @param amount amount of quality lost
     */
    public static void decreaseQuality(Item item, int amount) {
        if(item.sellIn >= 0) {
            item.quality = item.quality - amount;
        } else {
            item.quality = item.quality - 2 * amount;
        }
        //Quality cannot be negative.
        item.quality = Math.max(item.quality, 0);
    }

    /**
     * Increase the item quality, double the rate if item is expired
     * @param amount amount of quality gained
     */
    public static void increaseQuality(Item item, int amount) {
        if(item.sellIn >=0) {
            item.quality = item.quality + amount;
        } else {
            item.quality = item.quality + 2 * amount;
        }
    }

    private QualityUtils() {
        //Nothing to do here.
    }
}
