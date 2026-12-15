package com.adem.switchesnbreakers.item;

import com.adem.switchesnbreakers.SwitchesnBreakers;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SwitchesnBreakers.MODID);

    public static final DeferredItem MULTIMETER = ITEMS.register( "multimeter",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
