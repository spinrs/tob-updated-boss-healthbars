package spin.partyvengetimer;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class PartyVengeTimer
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(PartyVengeTimerPlugin.class);
		RuneLite.main(args);
	}
}