package test;

import java.util.concurrent.*;
import java.util.*;

public class Q1a {
	private final ExecutorService es;
	
	public Q1a() {
		es = Executors.newSingleThreadExecutor();
	}

	public void close(){ es.shutdown(); }

	// Run f (returning V) on a separate thread and return a Future<V>
	public <V> Future<V> threadIt(Callable<V> f){
		return es.submit(f);
	}

	// Wait for all futures to complete and return their results in order;
	// if any future throws, put null in the corresponding slot.
	public <V> List<V> waitAllFutures(List<Future<V>> futures){
		List<V> out = new ArrayList<>(futures.size());
		for(Future<V> fut : futures){
			try{ out.add(fut.get()); }
			catch(Exception e){ out.add(null); }
		}
		return out;
	}
}
