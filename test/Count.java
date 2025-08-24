package test;

import java.util.concurrent.atomic.AtomicInteger;

public class Count {
	private final AtomicInteger count = new AtomicInteger(0);

	public Count() { }

	public void inc() {
		count.incrementAndGet();
	}
	
	public int get() {
		return count.get();
	}
}
