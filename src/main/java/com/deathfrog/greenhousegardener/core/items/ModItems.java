package com.deathfrog.greenhousegardener.core.items;

import javax.annotation.Nonnull;

import com.deathfrog.greenhousegardener.GreenhouseGardenerMod;
import com.deathfrog.greenhousegardener.core.blocks.BlockBroccoli;
import com.deathfrog.greenhousegardener.core.blocks.BlockClimateControlHub;
import com.deathfrog.greenhousegardener.core.blocks.BlockCucumber;
import com.deathfrog.greenhousegardener.core.blocks.BlockSpinach;
import com.deathfrog.greenhousegardener.core.blocks.ModBlocks;
import com.deathfrog.greenhousegardener.core.blocks.huts.BlockHutGreenhouse;
import com.deathfrog.greenhousegardener.core.blocks.huts.BlockHutRanch;
import com.minecolonies.api.items.ModTags;
import com.minecolonies.api.items.ItemBlockHut;
import com.minecolonies.core.items.ItemCrop;
import com.minecolonies.core.items.ItemFood;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems
{
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GreenhouseGardenerMod.MODID);

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemBlockHut> blockHutGreenhouseItem = ITEMS.register(
      BlockHutGreenhouse.HUT_NAME,
      () -> new ItemBlockHut(ModBlocks.blockHutGreenhouse.get(), new Item.Properties()));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemBlockHut> blockHutRanchItem = ITEMS.register(
      BlockHutRanch.HUT_NAME,
      () -> new ItemBlockHut(ModBlocks.blockHutRanch.get(), new Item.Properties()));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<BlockItem> climateControlHubItem = ITEMS.register(
      BlockClimateControlHub.BLOCK_NAME,
      () -> new BlockItem(ModBlocks.climateControlHub.get(), new Item.Properties()));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemCrop> cucumber = ITEMS.register(
      BlockCucumber.BLOCK_NAME,
      () -> new ItemCrop(ModBlocks.cucumber.get(), new Item.Properties(), ModTags.temperateBiomes));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemCrop> spinach = ITEMS.register(
      BlockSpinach.BLOCK_NAME,
      () -> new ItemCrop(ModBlocks.spinach.get(), new Item.Properties(), null));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemCrop> broccoli = ITEMS.register(
      BlockBroccoli.BLOCK_NAME,
      () -> new ItemCrop(ModBlocks.broccoli.get(), new Item.Properties(), ModTags.coldBiomes));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemCrop> blackBeans = ITEMS.register(
      "black_beans",
      () -> new ItemCrop(ModBlocks.blackBean.get(), new Item.Properties(), ModTags.coldBiomes));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemCrop> mustardSeed = ITEMS.register(
      "mustard_seed",
      () -> new ItemCrop(ModBlocks.mustard.get(), new Item.Properties(), null));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<Item> mustardGreens = ITEMS.register(
      "mustard_greens",
      () -> new Item(new Item.Properties().food(rawCropFoodProperties())));

    public static final @Nonnull DeferredItem<Item> breadcrumbs = registerIngredient("breadcrumbs");

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<ItemCropJournal> cropJournal = ITEMS.register(
      "crop_journal", () -> new ItemCropJournal(new Item.Properties()));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<Item> appleCiderVinegar = ITEMS.register(
      "apple_cider_vinegar",
      () -> new Item((new Item.Properties()).craftRemainder(com.minecolonies.api.items.ModItems.large_empty_bottle)));

    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<Item> aussieSpread = ITEMS.register(
      "aussie_spread",
      () -> new Item((new Item.Properties())));

    public static final @Nonnull DeferredItem<Item> aussieToast = registerFood("aussie_toast", 1);
    public static final @Nonnull DeferredItem<Item> baconButty = registerFood("bacon_butty", 2);
    public static final @Nonnull DeferredItem<Item> bangersAndMash = registerFood("bangers_and_mash", 3);
    public static final @Nonnull DeferredItem<Item> barbecue = registerFood("barbecue", 2);
    public static final @Nonnull DeferredItem<Item> barbecuePlate = registerFood("barbecue_plate", 3);
    public static final @Nonnull DeferredItem<Item> beanDip = registerBowlFood("bean_dip", 1);
    public static final @Nonnull DeferredItem<Item> beanQuesadilla = registerFood("bean_quesadilla", 2);
    public static final @Nonnull DeferredItem<Item> beanSoupAndCornbread = registerFood("bean_soup_and_cornbread", 3);
    public static final @Nonnull DeferredItem<Item> blackBeanBurger = registerFood("black_bean_burger", 2);
    public static final @Nonnull DeferredItem<Item> blackBeanSalsa = registerFood("black_bean_salsa", 2);
    public static final @Nonnull DeferredItem<Item> blackBeanSoup = registerBowlFood("black_bean_soup", 1);
    public static final @Nonnull DeferredItem<Item> burrito = registerFood("burrito", 3);
    public static final @Nonnull DeferredItem<Item> chili = registerBowlFood("chili", 3);
    public static final @Nonnull DeferredItem<Item> cornbread = registerFood("cornbread", 1);
    public static final @Nonnull DeferredItem<Item> cornbreadBatter = registerIngredient("cornbread_batter");
    public static final @Nonnull DeferredItem<Item> feijoada = registerFood("feijoada", 3);
    public static final @Nonnull DeferredItem<Item> huevosRancheros = registerFood("huevos_rancheros", 2);
    public static final @Nonnull DeferredItem<Item> refriedBeans = registerFood("refried_beans", 1);
    public static final @Nonnull DeferredItem<Item> riceAndBeans = registerFood("rice_and_beans", 2);
    public static final @Nonnull DeferredItem<Item> biscuits = registerFood("biscuits", 1);
    public static final @Nonnull DeferredItem<Item> biscuitsAndGravy = registerFood("biscuits_and_gravy", 3);
    public static final @Nonnull DeferredItem<Item> blitva = registerFood("blitva", 1);
    public static final @Nonnull DeferredItem<Item> brekkiePlate = registerFood("brekkie_plate", 2);
    public static final @Nonnull DeferredItem<Item> broccoliCheeseCasserole = registerFood("broccoli_cheese_casserole", 2);
    public static final @Nonnull DeferredItem<Item> broccoliCheddarSoup = registerBowlFood("broccoli_cheddar_soup", 2);
    public static final @Nonnull DeferredItem<Item> broccolislaw = registerFood("broccolislaw", 1);
    public static final @Nonnull DeferredItem<Item> cacciatore = registerFood("cacciatore", 3);
    public static final @Nonnull DeferredItem<Item> carolinaDog = registerFood("carolina_dog", 2);
    public static final @Nonnull DeferredItem<Item> catsup = registerIngredient("catsup");
    public static final @Nonnull DeferredItem<Item> chickenAndWaffles = registerFood("chicken_and_waffles", 3);
    public static final @Nonnull DeferredItem<Item> chickpeaCurry = registerFood("chickpea_curry", 2);
    public static final @Nonnull DeferredItem<Item> clubSandwich = registerFood("club_sandwich", 2);
    public static final @Nonnull DeferredItem<Item> clubSandwichPlate = registerFood("club_sandwich_plate", 3);
    public static final @Nonnull DeferredItem<Item> coleslaw = registerFood("coleslaw", 1);
    public static final @Nonnull DeferredItem<Item> cornOil = registerIngredient("corn_oil");
    public static final @Nonnull DeferredItem<Item> cottagePie = registerFood("cottage_pie", 3);
    public static final @Nonnull DeferredItem<Item> creamedSpinach = registerFood("creamed_spinach", 1);
    public static final @Nonnull DeferredItem<Item> cuban = registerFood("cuban", 2);
    public static final @Nonnull DeferredItem<Item> doner = registerFood("doner", 3);
    public static final @Nonnull DeferredItem<Item> eggplantParmagiana = registerFood("eggplant_parmagiana", 2);
    public static final @Nonnull DeferredItem<Item> friedChicken = registerFood("fried_chicken", 2);
    public static final @Nonnull DeferredItem<Item> gamekeepersPie = registerFood("gamekeepers_pie", 3);
    public static final @Nonnull DeferredItem<Item> garlicCheeseGrits = registerFood("garlic_cheese_grits", 2);
    public static final @Nonnull DeferredItem<Item> generalTsosChicken = registerFood("general_tsos_chicken", 3);
    @SuppressWarnings("null")
    public static final @Nonnull DeferredItem<Item> heartyMeal = ITEMS.register(
      "hearty_meal",
      () -> new ItemFood(
        new Item.Properties().food(new FoodProperties.Builder().nutrition(14).saturationModifier(0.3F).build()),
        3));
    public static final @Nonnull DeferredItem<Item> honeyMustard = registerIngredient("honey_mustard");
    public static final @Nonnull DeferredItem<Item> hotdog = registerFood("hotdog", 1);
    public static final @Nonnull DeferredItem<Item> mayo = registerIngredient("mayo");
    public static final @Nonnull DeferredItem<Item> mashedPotato = registerFood("mashed_potato", 2);
    public static final @Nonnull DeferredItem<Item> mintyPeas = registerFood("minty_peas", 2);
    public static final @Nonnull DeferredItem<Item> mixedGreens = registerFood("mixed_greens", 1);
    public static final @Nonnull DeferredItem<Item> mixedRice = registerFood("mixed_rice", 2);
    public static final @Nonnull DeferredItem<Item> mustard = registerIngredient("mustard");
    public static final @Nonnull DeferredItem<Item> mustardChicken = registerFood("mustard_chicken", 2);
    public static final @Nonnull DeferredItem<Item> mustardPoultice = registerIngredient("mustard_poultice");
    public static final @Nonnull DeferredItem<Item> pastie = registerFood("pastie", 3);
    public static final @Nonnull DeferredItem<Item> pastry = registerIngredient("pastry");
    public static final @Nonnull DeferredItem<Item> pickles = registerFood("pickles", 1);
    public static final @Nonnull DeferredItem<Item> ploughmansLunch = registerFood("ploughmans_lunch", 3);
    public static final @Nonnull DeferredItem<Item> popcorn = registerFood("popcorn", 1);
    public static final @Nonnull DeferredItem<Item> potatoSalad = registerFood("potato_salad", 2);
    public static final @Nonnull DeferredItem<Item> potatoChips = registerFood("potato_chips", 1);
    public static final @Nonnull DeferredItem<Item> relish = registerIngredient("relish");
    public static final @Nonnull DeferredItem<Item> rouladen = registerFood("rouladen", 2);
    public static final @Nonnull DeferredItem<Item> sabzi = registerFood("sabzi", 2);
    public static final @Nonnull DeferredItem<Item> sauteedGreens = registerFood("sauteed_greens", 1);
    public static final @Nonnull DeferredItem<Item> sausage = registerFood("sausage", 1);
    public static final @Nonnull DeferredItem<Item> sausagePizza = registerFood("sausage_pizza", 3);
    public static final @Nonnull DeferredItem<Item> sourdoughBread = registerFood("sourdough_bread", 1);
    public static final @Nonnull DeferredItem<Item> sourdoughStarter = registerIngredient("sourdough_starter");
    public static final @Nonnull DeferredItem<Item> spanakopita = registerFood("spanakopita", 2);
    public static final @Nonnull DeferredItem<Item> spinachSalad = registerFood("spinach_salad", 1);
    public static final @Nonnull DeferredItem<Item> toppedDog = registerFood("topped_dog", 2);
    public static final @Nonnull DeferredItem<Item> tzatziki = registerFood("tzatziki", 1);
    public static final @Nonnull DeferredItem<Item> waffles = registerFood("waffles", 2);

    private ModItems()
    {
        throw new IllegalStateException("Tried to initialize: ModItems but this is a Utility class.");
    }

    public static void register(final IEventBus modEventBus)
    {
        if (modEventBus == null) return;
        
        ITEMS.register(modEventBus);
        modEventBus.addListener(ModItems::modifyComponents);
    }


    private static void modifyComponents(final ModifyDefaultComponentsEvent event)
    {

    }

    @SuppressWarnings("null")
    private static @Nonnull DeferredItem<Item> registerIngredient(final @Nonnull String name)
    {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    @SuppressWarnings("null")
    private static @Nonnull DeferredItem<Item> registerFood(final String name, final int tier)
    {
        return ITEMS.register(name, () -> new ItemFood(new Item.Properties().food(foodProperties(tier)), tier));
    }

    @SuppressWarnings("null")
    private static @Nonnull DeferredItem<Item> registerBowlFood(final String name, final int tier)
    {
        return ITEMS.register(name, () -> new ItemFood(new Item.Properties().food(bowlFoodProperties(tier)), tier));
    }

    private static FoodProperties foodProperties(final int tier)
    {
        return switch (tier)
        {
            case 3 -> new FoodProperties.Builder().nutrition(12).saturationModifier(.25F).build();
            case 2 -> new FoodProperties.Builder().nutrition(9).saturationModifier(.25F).build();
            default -> new FoodProperties.Builder().nutrition(6).saturationModifier(0.1F).build();
        };
    }

    @SuppressWarnings("null")
    private static FoodProperties bowlFoodProperties(final int tier)
    {
        return switch (tier)
        {
            case 3 -> new FoodProperties.Builder().nutrition(12).saturationModifier(.25F).usingConvertsTo(Items.BOWL).build();
            case 2 -> new FoodProperties.Builder().nutrition(9).saturationModifier(.25F).usingConvertsTo(Items.BOWL).build();
            default -> new FoodProperties.Builder().nutrition(6).saturationModifier(0.1F).usingConvertsTo(Items.BOWL).build();
        };
    }

    private static FoodProperties rawCropFoodProperties()
    {
        return new FoodProperties.Builder().nutrition(1).saturationModifier(0.3F).build();
    }
}
