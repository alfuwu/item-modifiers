package com.alfred.modifiers;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.fabricmc.api.ModInitializer;

public class ModifiersMod implements ModInitializer {
	@Override
	public void onInitialize() {
		AutoConfig.register(ModifiersConfig.class, JanksonConfigSerializer::new);
	}
}