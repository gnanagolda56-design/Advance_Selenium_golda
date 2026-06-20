package com.DemoWebShop_genericutility;

import java.time.LocalDateTime;

public class javautility {
	public String dateandtime()
	{
		String date = LocalDateTime.now().toString().replace(":","").replace(".","").replace("-", "");
		return date;
	}

}
