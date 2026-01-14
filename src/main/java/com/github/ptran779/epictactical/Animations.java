package com.github.ptran779.epictactical;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.types.AimAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.api.animation.AnimationManager.AnimationRegistryEvent;

@Mod.EventBusSubscriber(modid = EpicTactical.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Animations {
  public static AnimationManager.AnimationAccessor<AimAnimation> GUN_AIM;
  public static AnimationManager.AnimationAccessor<AimAnimation> GUN_HOLD;
  public static AnimationManager.AnimationAccessor<StaticAnimation> GUN_HOLD_TWO_HAND;
  public static AnimationManager.AnimationAccessor<StaticAnimation> GUN_FALL;

  @SubscribeEvent
	public static void registerAnimations(AnimationRegistryEvent event) {
		event.newBuilder(EpicTactical.MODID, Animations::build);
	}

  public static void build(AnimationManager.AnimationBuilder builder){
    GUN_AIM = builder.nextAccessor("biped/aim", (accessor) -> new AimAnimation(true, accessor, "biped/aim_mid", "biped/aim_high", "biped/aim_low", "biped/hold_lying", Armatures.BIPED));
    GUN_HOLD = builder.nextAccessor("biped/hold", (accessor) -> new AimAnimation(true, accessor, "biped/hold_mid", "biped/hold_high", "biped/hold_low", "biped/hold_lying", Armatures.BIPED));
    GUN_HOLD_TWO_HAND = builder.nextAccessor("biped/hold_two_hand", (accessor) -> new StaticAnimation(true, accessor, Armatures.BIPED));
    GUN_FALL = builder.nextAccessor("biped/fall", (accessor) -> new StaticAnimation(true, accessor, Armatures.BIPED));
  }
}
