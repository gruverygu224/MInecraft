package com.example.soulreaper;

import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;

/** 特定のMobの魂。剣の専用インベントリに入れるとそのMobが即死対象になる */
public class SoulItem extends Item {
    private final EntityType<?> entityType;

    public SoulItem(Settings settings, EntityType<?> entityType) {
        super(settings);
        this.entityType = entityType;
    }

    public EntityType<?> getEntityType() {
        return entityType;
    }
}
