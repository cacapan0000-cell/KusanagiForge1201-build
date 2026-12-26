package com.example.kusanagi;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import java.util.UUID;

@Mod(KusanagiMod.MOD_ID)
public class KusanagiMod {
    public static final String MOD_ID = "kusanagi";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(ForgeRegistries.CREATIVE_MODE_TABS, MOD_ID);

    public static final RegistryObject<Item> SWORD = ITEMS.register("sasuke_kusanagi", KusanagiSword::new);
    public static final RegistryObject<CreativeModeTab> KUSANAGI_TAB = TABS.register("kusanagi_items", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.kusanagi.kusanagi_items"))
            .icon(() -> new ItemStack(SWORD.get()))
            .displayItems((parameters, output) -> output.accept(SWORD.get()))
            .build());

    public KusanagiMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        TABS.register(bus);
    }

    public static class KusanagiSword extends Item {
        private static final UUID DAMAGE_UUID = UUID.fromString("bb7f4425-628a-4f8c-a0a7-27bf24933d01");
        private static final UUID SPEED_UUID = UUID.fromString("ba4d9135-5b8b-4d1b-9ee9-481a22779e02");
        private final Multimap<Attribute, AttributeModifier> attributes;

        public KusanagiSword() {
            super(new Item.Properties().stacksTo(1));
            this.attributes = ImmutableMultimap.<Attribute, AttributeModifier>builder()
                    .put(Attributes.ATTACK_DAMAGE, new AttributeModifier(DAMAGE_UUID, "Kusanagi damage", 1.0, AttributeModifier.Operation.ADDITION))
                    // Player base attack speed is 4.0; -3.0 makes the displayed total 1.0.
                    .put(Attributes.ATTACK_SPEED, new AttributeModifier(SPEED_UUID, "Kusanagi speed", -3.0, AttributeModifier.Operation.ADDITION))
                    .build();
        }

        @Override
        public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
            return slot == EquipmentSlot.MAINHAND ? attributes : super.getDefaultAttributeModifiers(slot);
        }
    }
}
