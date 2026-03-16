package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("dtdc")
public final class DTDC implements Courier{
   
	@Override
	public String deliver(int oid) {
		return "DTDC courier is ready to deliver "+oid+"order number products";
	}
}
