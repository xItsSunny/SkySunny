package com.xitssunny.config.categories;

import com.xitssunny.SkySunny;
import com.google.gson.annotations.Expose;
import com.xitssunny.features.About;
import io.github.moulberry.moulconfig.Config;
import io.github.moulberry.moulconfig.annotations.Category;

public class SkySunnyConfig extends Config {

    @Override
    public String getTitle() {
        return "Sky Sunny " + SkySunny.getVersion() + " by §cxItsSunny§r, config by §5Moulberry §rand §5nea89";
    }

    @Override
    public void saveNow() {
        SkySunny.configManager.save();
    }

    @Expose
    @Category(name = "About", desc = "Information about SkySunny and updates.")
    public About about = new About();

    @Expose
    @Category(name = "First Category", desc = "This is the first category.")
    public FirstCategory firstCategory = new FirstCategory();

    @Expose
    @Category(name = "Second Category", desc = "This is another category.")
    public SecondCategory secondCategory = new SecondCategory();
}
