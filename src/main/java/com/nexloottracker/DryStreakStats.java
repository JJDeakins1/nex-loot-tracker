package com.nexloottracker;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DryStreakStats
{
	private int personalDry;
	private int teamDry;
	private String lastPersonalItem;
}
