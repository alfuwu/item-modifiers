package com.alfred.modifiers.mixin;

import com.alfred.modifiers.ItemModifier;
import com.alfred.modifiers.ItemModifierRegistry;
import com.alfred.modifiers.ModifiersConfig;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LootTable.class)
public class LootMixin {
    @Inject(method = "supplyInventory", at = @At("RETURN"))
    private void applyLootModifiers(Inventory inventory, LootContext context, CallbackInfo ci) {
        for (int i = 0; i < inventory.size(); ++i) {
            if (!inventory.getStack(i).isEmpty()) {
                ItemStack stack = inventory.getStack(i);
                if (context.getRandom().nextFloat() < ModifiersConfig.getInstance().generalModifierChance * (1 + context.getLuck())) {
                    ItemModifier randomModifier = ItemModifierRegistry.getRandomModifier(stack);
                    if (randomModifier != null)
                        randomModifier.applyModifier(stack);
                }
            }
        }
    }
}
