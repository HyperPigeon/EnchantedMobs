package net.hyper_pigeon.enchanted_mobs.config;

import folk.sisby.kaleido.api.WrappedConfig;
import folk.sisby.kaleido.lib.quiltconfig.api.annotations.Comment;

public class EnchantedMobsConfig extends WrappedConfig {

	@Comment("Determines whether or not enchanted mobs with the kill scaling tag gain additional mob enchantments on kills.")
	public boolean killScalingEnabled = false;

	@Comment("Chance that an eligible mob spawns as an enchanted mob.")
	public double spawnChance = 0.05;

	@Comment("Min number of enchantments a mob can spawn with.")
	public int spawnMinEnchantments = 1;
	@Comment("Max number of enchantments a mob can spawn with")
	public int spawnMaxEnchantments = 3;

	@Comment("Enchanted Mob health multiplier")
	public double enchantedHealthMultiplier = 9.0;

	@Comment("Cap on how many enchantments a kill-scaling mob can gain.")
	public int maxKillScalingEnchantments = 10;

	@Comment("Enchanter's Tome max link range.")
	public double tomeRange = 16.0;

	@Comment("How many mobs one tome can link simultaneously.")
	public int tomeMaxTargets = 2;

	@Comment("How many random enchants a tome adds to a mob on top of the guaranteed enchants.")
	public int tomeRandomExtraCount = 2;

	@Comment("Scale multiplier for enchanted mobs.")
	public double enchantedScale = 1.20;

	@Comment("Render glint for enchanted mobs")
	public boolean renderGlint = true;

	@Comment("Render HUD for enchanted mobs")
	public boolean hudEnabled = true;
	@Comment("HUD distance")
	public double hudRange = 16.0;
	@Comment("Max number of stacked hud panels.")
	public int hudMaxPanels = 4;
}
