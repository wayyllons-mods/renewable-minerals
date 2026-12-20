package io.github.wayyllon.renewableminerals.neoforge.client;

import io.github.wayyllon.renewableminerals.Constants;
import io.github.wayyllon.renewableminerals.client.GeocyclerScreen;
import io.github.wayyllon.renewableminerals.menu.GeocyclerMenu;
import io.github.wayyllon.renewableminerals.recipe.GeocyclingRecipes;
import io.github.wayyllon.renewableminerals.registry.RMContent;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class RenewableMineralsNeoForgeClient {
    public RenewableMineralsNeoForgeClient(IEventBus modBus) {
        // 26.4: menu screens are a client registry (keyed by the menu type's id) instead of RegisterMenuScreensEvent
        modBus.addListener((RegisterEvent event) -> {
            MenuScreens.ScreenConstructor<GeocyclerMenu, GeocyclerScreen> screen = GeocyclerScreen::new;
            event.register(ClientRegistries.MENU_SCREEN, RMContent.GEOCYCLER_ID, () -> screen);
        });
        NeoForge.EVENT_BUS.addListener((RecipesReceivedEvent event) ->
                GeocyclingRecipes.setClientRecipes(event.getRecipeMap().byType(RMContent.GEOCYCLING)));
    }
}
