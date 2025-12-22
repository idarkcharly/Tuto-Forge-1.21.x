package online.charlymodding.decorock.world.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import online.charlymodding.decorock.DecoRockM;

public class ItemsR {
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DecoRockM.MODID);

	// TUS ITEMS AQUÍ
	public static final RegistryObject<Item> FIRE_GEM = ITEMS.register("fire_gem",
			() -> new Item(new Item.Properties()));
	/*
	 * ITEM SIMPLE:
	 * public static final RegistryObject<Item> CHOCOLATE =
	 * ITEMS.register("chocolate", () -> new Item(new
	 * Item.Properties().food(Foods.COOKIE)));
	 */
	public static final RegistryObject<Item> CHOCOLATE = ITEMS.register("chocolate",
			() -> new Item(new Item.Properties()
					.food(new FoodProperties.Builder().alwaysEdible().nutrition(2).saturationModifier(0.2f)
							.effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0), 1.0f).build())));
	/* ESPADA SIMPLE:
	 * public static final RegistryObject<Item> RED_SWORD =
	 * ITEMS.register("red_sword", () -> new SwordItem(Tiers.IRON, new
	 * Item.Properties()));
	 */
	public static final RegistryObject<Item> RED_SWORD = ITEMS.register("red_sword", () -> new SwordItem(Tiers.IRON,
			new Item.Properties().attributes(SwordItem.createAttributes(Tiers.IRON, 3, -2.4f))));

	public static final RegistryObject<Item> FIRE_SWORD = ITEMS.register("fire_sword", () -> new SwordItem(Tiers.IRON,
			new Item.Properties().attributes(SwordItem.createAttributes(Tiers.IRON, 3, -2.4f))) {
		@Override
		public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
			target.setRemainingFireTicks(5 * 20);
			return super.hurtEnemy(stack, target, attacker);
		}
	});

	/* EJEMPLO DE "ESPADA DE HIELO"
	 * public static final RegistryObject<Item> ICE_SWORD =
	 * ITEMS.register("ice_sword", () -> new SwordItem(Tiers.IRON, new
	 * Item.Properties().attributes(SwordItem.createAttributes(Tiers.IRON, 3,
	 * -2.4f))) {
	 *  
	 * @Override public boolean hurtEnemy(ItemStack stack, LivingEntity target,
	 * LivingEntity attacker) { // Congelar simulando slowness target.addEffect(new
	 * MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 5 * 20, 4)); // Opcional:
	 * daño extra por efecto // target.hurt(DamageSource.MAGIC, 2.0f); return
	 * super.hurtEnemy(stack, target, attacker); } });
	 */
	// HASTA AQUÍ
	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}
}
