package com.nt.sbeans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("bDart")
public final class BlueDart implements Courier{
    
	 
	
	@Override
	public String deliver(int oid) {
		return "BlueDart courier is ready to deliver "+oid+"order number products";
	}
}
