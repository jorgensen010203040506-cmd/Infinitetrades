package com.infinitetrades;

import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.event.entity.player.EntityInteractEvent;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.ReflectionHelper;

public class VillagerHandler {

    // Valor alto o bastante para nunca ser atingido (evita overflow em increaseMaxTradeUses)
    private static final int BIG_LIMIT = 1_000_000;

    @SubscribeEvent
    public void onInteract(EntityInteractEvent event) {
        if (event.entityPlayer.worldObj.isRemote) return;
        if (!(event.target instanceof EntityVillager)) return;

        EntityVillager villager = (EntityVillager) event.target;
        MerchantRecipeList list = villager.getRecipes(event.entityPlayer);
        if (list == null) return;

        for (Object o : list) {
            unlock((MerchantRecipe) o);
        }
    }

    private static void unlock(MerchantRecipe recipe) {
        try {
            // nomes: MCP (dev) e SRG (jogo normal)
            ReflectionHelper.setPrivateValue(MerchantRecipe.class, recipe, Integer.valueOf(0), "toolUses", "field_77400_d");
            ReflectionHelper.setPrivateValue(
                MerchantRecipe.class,
                recipe,
                Integer.valueOf(BIG_LIMIT),
                "maxTradeUses",
                "field_82786_e");
        } catch (Exception e) {
            // se falhar, só ignora para não crashar o jogo
        }
    }
}
