package com.modwodmm.elementals.items;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;

public class FrostSword extends SwordItem {

    public FrostSword(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Item.Settings settings){
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker){
        target.setFrozenTicks(100);
        target.addStatusEffect(new StatusEffectInstance(
           StatusEffects.SLOWNESS,
                100,
                2
        ));
        return super.postHit(stack, target, attacker);
    }

}
