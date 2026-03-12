package com.gildedrose;

import com.gildedrose.settings.AllItemEnum;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

class GildedRose {
    Item[] items;
    private final Map<String, AllItemEnum> itemUpdate;

    public GildedRose(Item[] items) {
        this.items = items;
        this.itemUpdate = new HashMap<>();
        this.itemUpdate.put("+5 Dexterity Vest", AllItemEnum.DEFAULT);
        this.itemUpdate.put("Elixir of the Mongoose", AllItemEnum.DEFAULT);
        this.itemUpdate.put("Aged Brie", AllItemEnum.CHEESE);
        this.itemUpdate.put("Backstage passes to a TAFKAL80ETC concert", AllItemEnum.BACKPASS);
        this.itemUpdate.put("Sulfuras, Hand of Ragnaros", AllItemEnum.LEGENDARY);
        this.itemUpdate.put("Conjured Mana Cake", AllItemEnum.CONJURED);
    }

    public void updateQuality() {

        for(Item item : items) {
            AllItemEnum itemEnum = Optional.ofNullable(itemUpdate.get(item.name)).orElseThrow(() -> new RuntimeException("Unknown item in stock : " + item.name));
            itemEnum.updateQuality(item);
        }

    }
}
