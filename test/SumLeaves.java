package test;

import java.util.concurrent.RecursiveTask;

public class SumLeaves extends RecursiveTask<Integer> {
	private static final long serialVersionUID = 1L;
	private final BinTree root;

	public SumLeaves(BinTree root){
		this.root = root;
	}

	@Override
	protected Integer compute(){
		if(root == null) return 0;
		if(root.left == null && root.right == null) return root.v;
		SumLeaves leftTask = new SumLeaves(root.left);
		leftTask.fork();
		int right = new SumLeaves(root.right).compute();
		int left = leftTask.join();
		return left + right;
	}
}
