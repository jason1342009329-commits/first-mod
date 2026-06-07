package com.jason.myfirstmod;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = MyFirstMod.MODID, dist = Dist.CLIENT)
public class MyFirstModClient {
    public MyFirstModClient() {
        MyFirstMod.LOGGER.info("客户端初始化完成！");
    }
}
