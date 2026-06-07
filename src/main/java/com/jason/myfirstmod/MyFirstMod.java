package com.jason.myfirstmod;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(MyFirstMod.MODID)
public class MyFirstMod {
    public static final String MODID = "myfirstmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    // 物品注册器
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // 创造模式标签页注册器
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // 一个 Ruby 物品
    public static final DeferredItem<Item> RUBY = ITEMS.registerSimpleItem("ruby");

    // 自定义创造模式标签页
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MY_TAB =
            CREATIVE_MODE_TABS.register("my_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.myfirstmod"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> RUBY.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(RUBY.get());
                    }).build());

    public MyFirstMod(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("我的第一个模组加载成功！🦀");
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        // 把 Ruby 加到"搜藏家"标签页
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(RUBY);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("服务器启动！");
    }
}
