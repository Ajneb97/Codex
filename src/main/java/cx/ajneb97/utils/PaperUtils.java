package cx.ajneb97.utils;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.TooltipDisplay;
import org.bukkit.inventory.ItemStack;

public class PaperUtils {

    public static void setItemTooltipSplitLines(ItemStack item, boolean splitLines){
        item.setData(
                DataComponentTypes.TOOLTIP_DISPLAY,
                TooltipDisplay.tooltipDisplay()
                        .splitLines(splitLines)
                        .build()
        );
    }

    public static boolean getItemTooltipSplitLines(ItemStack item) {
        TooltipDisplay tooltipDisplay = item.getData(DataComponentTypes.TOOLTIP_DISPLAY);
        return tooltipDisplay == null || tooltipDisplay.splitLines();
    }
}
