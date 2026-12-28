package com.nexloottracker;

import lombok.extern.slf4j.Slf4j;
import net.runelite.client.chat.ChatClient;
import javax.inject.Inject;
import java.io.IOException;

/**
 * Shares dry-streak snapshots for {@code !nexdry} chat commands.
 */
@Slf4j
public class NexChatClient
{
	private static final String KEY = "nexdry";
	private final ChatClient chatClient;

	@Inject
	private NexChatClient(ChatClient chatClient)
	{
		this.chatClient = chatClient;
	}

	public void submitDryStreak(String username, DryStreakStats stats) throws IOException
	{
		chatClient.submit(username, KEY, stats);
	}

	public DryStreakStats getDryStreak(String username) throws IOException
	{
		return chatClient.get(username, KEY, DryStreakStats.class);
	}
}
