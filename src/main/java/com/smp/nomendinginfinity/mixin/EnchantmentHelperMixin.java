package com.smp.nomendinginfinity.mixin;

import com.smp.nomendinginfinity.BannedEnchantments;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Mixin(EnchantmentHelper.class)
public abstract class EnchantmentHelperMixin {

    @Inject(method = "getPossibleEntries", at = @At("RETURN"))
    private static void nmi$removeBannedEntries(
            int power,
            ItemStack stack,
            boolean treasureAllowed,
            CallbackInfoReturnable<List<EnchantmentLevelEntry>> cir
    ) {
        List<EnchantmentLevelEntry> entries = cir.getReturnValue();
        if (entries != null) {
            entries.removeIf(entry -> BannedEnchantments.isBanned(entry.enchantment));
        }
    }

    @ModifyVariable(method = "set", at = @At("HEAD"), argsOnly = true)
    private static Map<Enchantment, Integer> nmi$filterEnchantmentMap(Map<Enchantment, Integer> enchantments) {
        if (enchantments == null || enchantments.isEmpty()) {
            return enchantments;
        }
        boolean hasBanned = false;
        for (Enchantment enchantment : enchantments.keySet()) {
            if (BannedEnchantments.isBanned(enchantment)) {
                hasBanned = true;
                break;
            }
        }
        if (!hasBanned) {
            return enchantments;
        }
        Map<Enchantment, Integer> filtered = new LinkedHashMap<>();
        for (Map.Entry<Enchantment, Integer> entry : enchantments.entrySet()) {
            if (!BannedEnchantments.isBanned(entry.getKey())) {
                filtered.put(entry.getKey(), entry.getValue());
            }
        }
        return filtered;
    }
}
