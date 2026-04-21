package spin.partyvengetimer;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.plugins.opponentinfo.HitpointsDisplayStyle;

@ConfigGroup("example")
public interface PartyVengeTimerConfig extends Config
{
	@ConfigItem(
			keyName = "",
			name = " ",
			description = "",
			position = 0
	)
	default HitpointsDisplayStyle hitpointsDisplayStyle() { return HitpointsDisplayStyle.HITPOINTS; }
}
