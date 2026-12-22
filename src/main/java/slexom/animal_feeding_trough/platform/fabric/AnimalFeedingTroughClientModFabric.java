package slexom.animal_feeding_trough.platform.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import slexom.animal_feeding_trough.platform.common.AnimalFeedingTroughMod;
import slexom.animal_feeding_trough.platform.common.world.inventory.FeedingTroughMenu;
import slexom.animal_feeding_trough.platform.common.client.gui.screens.inventory.FeedingTroughScreen;

@Environment(EnvType.CLIENT)
public class AnimalFeedingTroughClientModFabric implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		MenuScreens.ScreenConstructor<FeedingTroughMenu, FeedingTroughScreen> screen = FeedingTroughScreen::new;
		Registry.register(BuiltInClientRegistries.MENU_SCREEN, Identifier.fromNamespaceAndPath(AnimalFeedingTroughMod.MOD_ID, "feeding_trough"), screen);

	}
}
