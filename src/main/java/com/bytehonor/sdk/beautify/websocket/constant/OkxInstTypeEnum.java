package com.bytehonor.sdk.beautify.websocket.constant;

/**
 * 产品类型
 * 
 * @author lijianqiang
 *
 */
public enum OkxInstTypeEnum {

	UNDEFINED("undefined", "UNDEFINED"),

	MARGIN("MARGIN", "币币杠杆"),
	
	SPOT("SPOT", "币币"),
	
	SWAP("SWAP", "永续合约"),
	
	FUTURES("FUTURES", "交割合约"),
	
	OPTION("OPTION", "期权"),

	;

	private String key;

	private String name;

	private OkxInstTypeEnum(String key, String name) {
		this.key = key;
		this.name = name;
	}

	public static OkxInstTypeEnum keyOf(String key) {
		if (key == null) {
			return UNDEFINED;
		}
		for (OkxInstTypeEnum sc : OkxInstTypeEnum.values()) {
			if (key.equals(sc.getKey())) {
				return sc;
			}
		}
		return UNDEFINED;
	}


	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
