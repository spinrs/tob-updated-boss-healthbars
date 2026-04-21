package spin.partyvengetimer;

import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;

import net.runelite.api.Client;

import net.runelite.client.ui.overlay.OverlayManager;

import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@Slf4j
@PluginDescriptor(
	name = "",
	description = ""
)

public class PartyVengeTimerPlugin extends Plugin {
	@Inject
	private Client client;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private PartyVengeTimerConfig config;

	@Override
	protected void startUp()
	{
		System.out.println("plugin started");
	}
}
