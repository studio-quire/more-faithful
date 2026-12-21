package org.studioquire.faithful.worldrules.mixin;

import java.util.Map;

import net.minecraft.item.Item;
import net.minecraft.stat.PlayerStats;
import net.minecraft.stat.Stat;
import net.minecraft.stat.Stats;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * No count of broken bows is kept. Beta has no such statistic, as its bows never break: it comes of the bow's most damage ({@code BowItemMixin}), and a statistics
 * file holding one the game doesn't know fails beta's checksum, so with this mod off beta threw the whole file away, every statistic and achievement in it, after one
 * bow had broken with it on. The statistic itself stays known, so a file that has it from before still reads, and is written without it from then on.
 */
@Mixin(PlayerStats.class)
abstract class PlayerStatsMixin {
	/** Where every count is added, one from the file as one from play. */
	@Inject(method = "doIncrement(Ljava/util/Map;Lnet/minecraft/stat/Stat;I)V", at = @At("HEAD"), cancellable = true)
	private void worldrules$noBrokenBows(Map<?, ?> counts, Stat stat, int amount, CallbackInfo ci) {
		if (stat != null && stat == Stats.BROKEN[Item.BOW.id]) ci.cancel();
	}
}
