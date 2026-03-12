package com.gildedrose.settings;

import com.gildedrose.Item;
import com.gildedrose.utils.QualityUtils;

/**
 * Setting class for all the different types of items.
 */
public enum AllItemEnum {
    DEFAULT{
        @Override
        public void updateQuality(Item item){
            item.sellIn--;
            QualityUtils.decreaseQuality(item, DEFAULT_QUALITY_DECREASE);
        }
    },

    CHEESE(){
        @Override
        public void updateQuality(Item item){
            item.sellIn--;

            if(item.quality < DEFAULT_MAX_QUALITY){
                QualityUtils.increaseQuality(item, DEFAULT_QUALITY_INCREASE);

                //Quality cannot exceed DEFAULT_MAX_QUALITY.
                item.quality = Math.min(item.quality, DEFAULT_MAX_QUALITY);
            }
        }
    },

    LEGENDARY{
        @Override
        public void updateQuality(Item item){
            //Legendary is immuable.
        }
    },

    BACKPASS{
        @Override
        public void updateQuality(Item item){
            item.sellIn--;

            if(item.sellIn >=10){
                QualityUtils.increaseQuality(item, DEFAULT_QUALITY_INCREASE);           //Rate if more than 10 days
            } else if (5 < item.sellIn){
                QualityUtils.increaseQuality(item, PASS_QUALITY_INCREASE_CLOSE);        //Rate if between 10 to 5 days
            } else if (item.sellIn > 0) {
                QualityUtils.increaseQuality(item, PASS_QUALITY_INCREASE_VERY_CLOSE);   //Rate if between 5 to 0 days
            } else {
                item.quality = 0;                                                       //If expired => quality = 0
            }

            //Quality cannot exceed DEFAULT_MAX_QUALITY.
            item.quality = Math.min(item.quality, DEFAULT_MAX_QUALITY);
        }

    },

    CONJURED{
        @Override
        public void updateQuality(Item item){
            item.sellIn--;
            QualityUtils.decreaseQuality(item, CONJURED_QUALITY_DECREASE);
        }
    };

    private static final int DEFAULT_QUALITY_DECREASE = 1;
    private static final int DEFAULT_QUALITY_INCREASE = 1;
    private static final int CONJURED_QUALITY_DECREASE = 2;
    private static final int PASS_QUALITY_INCREASE_CLOSE = 2;
    private static final int PASS_QUALITY_INCREASE_VERY_CLOSE = 3;

    private static final int DEFAULT_MAX_QUALITY = 50;

    //Abstact method implemented by each item.
    public abstract void updateQuality(Item item);
}
