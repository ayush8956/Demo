package com.nt.comp;

public final  class DTDC implements Courier{
    
	public DTDC() {
		 System.out.println("Con----DTDC");
	}
	@Override
	public String deliver(int oid) {
		return oid +" order items are kept for delivery by DTDC";
	}
}

