package seu.seunlock;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class RainbowCrystalRecipeSerializer implements RecipeSerializer<RainbowCrystalRecipe> {
    private static ResourceLocation seFromJson(JsonObject json) {
        String s = GsonHelper.m_13851_(json, "se", RainbowSwordEffect.ID.toString());
        return new ResourceLocation(s);
    }

    @Override
    public RainbowCrystalRecipe m_6729_(ResourceLocation id, JsonObject json) {
        return new RainbowCrystalRecipe(id, CraftingBookCategory.MISC, seFromJson(json));
    }

    @Override
    public RainbowCrystalRecipe m_8005_(ResourceLocation id, FriendlyByteBuf buf) {
        return new RainbowCrystalRecipe(id, CraftingBookCategory.MISC, buf.m_130281_());
    }

    @Override
    public void m_6178_(FriendlyByteBuf buf, RainbowCrystalRecipe recipe) {
        buf.m_130085_(recipe.getResultSe());
    }
}
