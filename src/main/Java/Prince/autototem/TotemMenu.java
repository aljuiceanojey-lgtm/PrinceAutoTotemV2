package prince.autototem;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class TotemMenu extends Screen {

    private String selected = "AUTO TOTEM";

    public TotemMenu() {
        super(Text.literal("PRINCE AUTO TOTEM V2"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int y = 65;

        String[] categories = {
            "AUTO TOTEM",
            "CRYSTAL LEGIT V3",
            "FAST CRYSTAL",
            "ANCHOR LEGIT V3",
            "TARGET SETTINGS",
            "GENERAL SETTINGS"
        };

        for (String category : categories) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal(category),
                button -> selected = category
            ).dimensions(center - 100, y, 200, 20).build());

            y += 25;
        }

        addDrawableChild(ButtonWidget.builder(
            Text.literal("CLOSE"),
            button -> close()
        ).dimensions(center - 100, y + 5, 200, 20).build());
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        renderBackground(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
            textRenderer,
            "PRINCE AUTO TOTEM V2",
            width / 2,
            25,
            0xFF3333
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "SELECTED: " + selected,
            width / 2,
            45,
            0xFFFFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
