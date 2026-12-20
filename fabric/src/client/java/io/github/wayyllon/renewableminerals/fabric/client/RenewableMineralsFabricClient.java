package io.github.wayyllon.renewableminerals.fabric.client;

import io.github.wayyllon.renewableminerals.client.GeocyclerScreen;
import io.github.wayyllon.renewableminerals.recipe.GeocyclingRecipes;
import io.github.wayyllon.renewableminerals.registry.RMContent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class RenewableMineralsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // 26.4: menu screens live in a client registry; Fabric API widens MenuScreens.register and delays freezing it
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                RMContent.GEOCYCLER_MENU, GeocyclerScreen::new);
        ClientRecipeSynchronizedEvent.EVENT.register((client, recipes) ->
                GeocyclingRecipes.setClientRecipes(recipes.getAllOfType(RMContent.GEOCYCLING)));
    }
}
