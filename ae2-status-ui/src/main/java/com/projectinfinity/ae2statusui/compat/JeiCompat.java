package com.projectinfinity.ae2statusui.compat;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.projectinfinity.ae2statusui.Ae2StatusUi;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.forge.ForgeTypes;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

/**
 * Optional JEI bridge. JEI discovers this class itself, so it is never loaded when JEI is absent.
 * Callers must check ModList.isLoaded("jei") before touching it.
 */
@JeiPlugin
public class JeiCompat implements IModPlugin {
    @Nullable
    private static IJeiRuntime runtime;

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(Ae2StatusUi.MOD_ID, "jei");
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        runtime = jeiRuntime;
    }

    @Override
    public void onRuntimeUnavailable() {
        runtime = null;
    }

    /** Opens JEI's recipe screen for recipes that output this key. Returns false if not possible. */
    public static boolean showRecipes(AEKey key) {
        IJeiRuntime rt = runtime;
        if (rt == null) {
            return false;
        }
        var focusFactory = rt.getJeiHelpers().getFocusFactory();
        if (key instanceof AEItemKey item) {
            rt.getRecipesGui().show(focusFactory.createFocus(RecipeIngredientRole.OUTPUT, VanillaTypes.ITEM_STACK,
                    item.toStack()));
            return true;
        }
        if (key instanceof AEFluidKey fluid) {
            rt.getRecipesGui().show(focusFactory.createFocus(RecipeIngredientRole.OUTPUT, ForgeTypes.FLUID_STACK,
                    fluid.toStack(1000)));
            return true;
        }
        return false;
    }
}
